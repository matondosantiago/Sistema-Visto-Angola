/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author joaquimmario
 */



import modelo.SolicitacaoVisto;
import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class SolicitacaoVistoDAO {
    
    private static final String NOME_ARQUIVO = "visto_solicitacoes.dat";
    private static final int TAMANHO_REGISTRO = 5000;
    private String caminhoCompletoArquivo;
    
    public SolicitacaoVistoDAO() {
        // Obter o diretório do usuário para garantir permissões de escrita
        String diretorioUsuario = System.getProperty("user.home");
        String diretorioApp = diretorioUsuario + File.separator + ".vistoangola";
        
        // Criar o diretório se não existir
        File diretorio = new File(diretorioApp);
        if (!diretorio.exists()) {
            diretorio.mkdirs();
        }
        
        // Caminho completo do arquivo
        caminhoCompletoArquivo = diretorioApp + File.separator + NOME_ARQUIVO;
        
        System.out.println("Arquivo de dados será salvo em: " + caminhoCompletoArquivo);
        
        // Criar o arquivo se não existir
        File arquivo = new File(caminhoCompletoArquivo);
        if (!arquivo.exists()) {
            try {
                arquivo.createNewFile();
                System.out.println("Arquivo criado com sucesso!");
            } catch (IOException e) {
                System.err.println("Erro ao criar arquivo: " + e.getMessage());
            }
        }
    }
    
    public void salvar(SolicitacaoVisto solicitacao) throws IOException {
        try (RandomAccessFile arquivo = new RandomAccessFile(caminhoCompletoArquivo, "rw")) {
            long proximoId = obterProximoId(arquivo);
            solicitacao.setId(proximoId);
            arquivo.seek(arquivo.length());
            escreverRegistro(arquivo, solicitacao);
            System.out.println("Solicitação salva com ID: " + proximoId);
        } catch (IOException e) {
            System.err.println("Erro ao salvar: " + e.getMessage());
            throw e;
        }
    }
    
    public SolicitacaoVisto buscarPorId(Long id) throws IOException {
        File arquivoFisico = new File(caminhoCompletoArquivo);
        if (!arquivoFisico.exists() || arquivoFisico.length() == 0) {
            return null;
        }
        
        try (RandomAccessFile arquivo = new RandomAccessFile(caminhoCompletoArquivo, "r")) {
            long posicao = (id - 1) * TAMANHO_REGISTRO;
            if (posicao < arquivo.length()) {
                arquivo.seek(posicao);
                return lerRegistro(arquivo, id);
            }
        }
        return null;
    }
    
    public SolicitacaoVisto buscarPorPassaporte(String numeroPassaporte) throws IOException {
        List<SolicitacaoVisto> todos = buscarTodos();
        for (SolicitacaoVisto solicitacao : todos) {
            if (solicitacao.getNumeroPassaporte() != null && solicitacao.getNumeroPassaporte().equals(numeroPassaporte)) {
                return solicitacao;
            }
        }
        return null;
    }
    
    public List<SolicitacaoVisto> buscarTodos() throws IOException {
        List<SolicitacaoVisto> solicitacoes = new ArrayList<>();
        
        File arquivoFisico = new File(caminhoCompletoArquivo);
        if (!arquivoFisico.exists() || arquivoFisico.length() == 0) {
            System.out.println("Arquivo não existe ou está vazio");
            return solicitacoes;
        }
        
        try (RandomAccessFile arquivo = new RandomAccessFile(caminhoCompletoArquivo, "r")) {
            arquivo.seek(0);
            long quantidadeRegistros = arquivo.length() / TAMANHO_REGISTRO;
            
            System.out.println("Total de registros (incluindo excluídos): " + quantidadeRegistros);
            
            for (long i = 0; i < quantidadeRegistros; i++) {
                long posicao = i * TAMANHO_REGISTRO;
                arquivo.seek(posicao);
                
                long id = arquivo.readLong();
                if (id == 0) {
                    System.out.println("Registro " + (i + 1) + " está excluído, ignorando.");
                    continue;
                }
                
                arquivo.seek(posicao);
                SolicitacaoVisto solicitacao = lerRegistro(arquivo, i + 1);
                if (solicitacao != null && solicitacao.getNomeCompleto() != null && !solicitacao.getNomeCompleto().isEmpty()) {
                    solicitacoes.add(solicitacao);
                }
            }
        } catch (EOFException e) {
            System.out.println("Fim do arquivo atingido");
        } catch (IOException e) {
            System.err.println("Erro ao ler arquivo: " + e.getMessage());
            throw e;
        }
        
        System.out.println("Registros ativos encontrados: " + solicitacoes.size());
        return solicitacoes;
    }
    
    /**
     * Retorna um mapa com a contagem de solicitações agrupadas por tipo de visto.
     * A ordem dos tipos segue a ordem definida no ComboBox do formulário.
     */
    public Map<String, Long> contarPorTipoVisto() throws IOException {
        String[] tiposOrdenados = {
            "Diplomático", "Ordinário", "Curta Duração", "Turismo",
            "Trânsito", "Trabalho", "Permanência", "Temporária",
            "Fixação de Residência", "Privilegiado"
        };

        Map<String, Long> contagem = new LinkedHashMap<>();
        for (String tipo : tiposOrdenados) {
            contagem.put(tipo, 0L);
        }

        for (SolicitacaoVisto s : buscarTodos()) {
            String tipo = s.getTipoVisto();
            if (tipo != null && !tipo.isEmpty()) {
                contagem.merge(tipo, 1L, Long::sum);
            }
        }
        return contagem;
    }

    public List<SolicitacaoVisto> buscarPorNome(String nome) throws IOException {
        List<SolicitacaoVisto> resultado = new ArrayList<>();
        List<SolicitacaoVisto> todos = buscarTodos();
        for (SolicitacaoVisto solicitacao : todos) {
            if (solicitacao.getNomeCompleto() != null && solicitacao.getNomeCompleto().toLowerCase().contains(nome.toLowerCase())) {
                resultado.add(solicitacao);
            }
        }
        return resultado;
    }
    
    public boolean atualizar(SolicitacaoVisto solicitacao) throws IOException {
        Long id = solicitacao.getId();
        if (id == null) return false;
        long posicao = (id - 1) * TAMANHO_REGISTRO;
        
        File arquivoFisico = new File(caminhoCompletoArquivo);
        if (!arquivoFisico.exists()) {
            return false;
        }
        
        try (RandomAccessFile arquivo = new RandomAccessFile(caminhoCompletoArquivo, "rw")) {
            if (posicao < arquivo.length()) {
                arquivo.seek(posicao);
                escreverRegistro(arquivo, solicitacao);
                System.out.println("Solicitação atualizada com ID: " + id);
                return true;
            }
        }
        return false;
    }
    
    public boolean excluir(Long id) throws IOException {
        long posicao = (id - 1) * TAMANHO_REGISTRO;
        
        File arquivoFisico = new File(caminhoCompletoArquivo);
        if (!arquivoFisico.exists()) {
            return false;
        }
        
        try (RandomAccessFile arquivo = new RandomAccessFile(caminhoCompletoArquivo, "rw")) {
            if (posicao < arquivo.length()) {
                arquivo.seek(posicao);
                escreverRegistroVazio(arquivo);
                System.out.println("Registro ID " + id + " marcado como excluído na posição " + posicao);
                return true;
            } else {
                System.out.println("Posição " + posicao + " além do tamanho do arquivo " + arquivo.length());
                return false;
            }
        } catch (Exception e) {
            System.err.println("Erro ao excluir: " + e.getMessage());
            throw e;
        }
    }
    
    public boolean excluirPorPassaporte(String numeroPassaporte) throws IOException {
        SolicitacaoVisto solicitacao = buscarPorPassaporte(numeroPassaporte);
        if (solicitacao != null) return excluir(solicitacao.getId());
        return false;
    }
    
    private long obterProximoId(RandomAccessFile arquivo) throws IOException {
        return (arquivo.length() / TAMANHO_REGISTRO) + 1;
    }
    
    private void escreverRegistro(RandomAccessFile arquivo, SolicitacaoVisto solicitacao) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        DataOutputStream dos = new DataOutputStream(baos);
        
        dos.writeLong(solicitacao.getId() != null ? solicitacao.getId() : 0);
        escreverString(dos, solicitacao.getTipoVisto(), 30);
        escreverString(dos, solicitacao.getNomeCompleto(), 100);
        escreverString(dos, solicitacao.getNaturalidade(), 50);
        escreverString(dos, solicitacao.getNacionalidadeAtual(), 50);
        escreverString(dos, solicitacao.getEstadoCivil(), 20);
        escreverString(dos, solicitacao.getNumeroPassaporte(), 30);
        escreverString(dos, solicitacao.getEmitidoEm(), 50);
        escreverData(dos, solicitacao.getEmitidoAos());
        escreverData(dos, solicitacao.getValidadeAte());
        escreverString(dos, solicitacao.getEmpregadorEscola(), 100);
        escreverString(dos, solicitacao.getCargoQueOcupa(), 50);
        escreverString(dos, solicitacao.getLocalTrabalho(), 100);
        escreverString(dos, solicitacao.getResidenciaAtual(), 200);
        escreverString(dos, solicitacao.getTelefone(), 20);
        escreverString(dos, solicitacao.getEmail(), 100);
        escreverString(dos, solicitacao.getMotivoViagem(), 100);
        escreverString(dos, solicitacao.getPessoaResponsavelAngola(), 200);
        escreverString(dos, solicitacao.getEnderecoAngola(), 200);
        escreverString(dos, solicitacao.getNomePai(), 100);
        escreverString(dos, solicitacao.getNacionalidadePai(), 50);
        escreverString(dos, solicitacao.getNomeMae(), 100);
        escreverString(dos, solicitacao.getNacionalidadeMae(), 50);
        escreverString(dos, solicitacao.getPaisDestinoTransito(), 50);
        escreverBoolean(dos, solicitacao.getTransitoTemPermissao());
        escreverString(dos, solicitacao.getNumeroPermissaoTransito(), 30);
        escreverData(dos, solicitacao.getTransitoPermissaoValidoDe());
        escreverData(dos, solicitacao.getTransitoPermissaoValidoAte());
        escreverString(dos, solicitacao.getInstituicaoTrabalhoContactar(), 100);
        escreverString(dos, solicitacao.getEnderecoInstituicaoTrabalho(), 200);
        escreverString(dos, solicitacao.getFuncaoTrabalho(), 100);
        escreverData(dos, solicitacao.getDataInicioContrato());
        escreverData(dos, solicitacao.getDataFimContrato());
        escreverString(dos, solicitacao.getRazoesResidencia(), 200);
        escreverString(dos, solicitacao.getStatusResidencia(), 20);
        escreverBoolean(dos, solicitacao.getResidenciaComFamilia());
        escreverString(dos, solicitacao.getMembrosFamiliaResidencia(), 100);
        escreverString(dos, solicitacao.getMeiosSubsistencia(), 200);
        escreverString(dos, solicitacao.getEnderecoResidenciaAngola(), 200);
        escreverBoolean(dos, solicitacao.getViagensAnterioresAngola());
        escreverData(dos, solicitacao.getUltimaVisitaAngola());
        escreverBoolean(dos, solicitacao.getTemCartaoResidente());
        escreverBoolean(dos, solicitacao.getTeveVistoTrabalho());
        escreverBoolean(dos, solicitacao.getEntradaRecusada());
        escreverData(dos, solicitacao.getDataNascimento());
        
        dos.flush();
        byte[] dados = baos.toByteArray();
        
        if (dados.length < TAMANHO_REGISTRO) {
            byte[] registroCompleto = new byte[TAMANHO_REGISTRO];
            System.arraycopy(dados, 0, registroCompleto, 0, dados.length);
            arquivo.write(registroCompleto);
        } else {
            arquivo.write(dados, 0, TAMANHO_REGISTRO);
        }
    }
    
    private void escreverRegistroVazio(RandomAccessFile arquivo) throws IOException {
        byte[] registroVazio = new byte[TAMANHO_REGISTRO];
        // Já está tudo zero por padrão
        arquivo.write(registroVazio);
        System.out.println("Registro vazio escrito. Bytes escritos: " + TAMANHO_REGISTRO);
    }
    
    private SolicitacaoVisto lerRegistro(RandomAccessFile arquivo, Long id) throws IOException {
        byte[] dados = new byte[TAMANHO_REGISTRO];
        int bytesLidos = arquivo.read(dados);
        
        if (bytesLidos < TAMANHO_REGISTRO) {
            return null;
        }
        
        ByteArrayInputStream bais = new ByteArrayInputStream(dados);
        DataInputStream dis = new DataInputStream(bais);
        
        long idLido = dis.readLong();
        if (idLido == 0) {
            return null;
        }
        
        SolicitacaoVisto solicitacao = new SolicitacaoVisto();
        solicitacao.setId(id);
        solicitacao.setTipoVisto(lerString(dis, 30));
        solicitacao.setNomeCompleto(lerString(dis, 100));
        solicitacao.setNaturalidade(lerString(dis, 50));
        solicitacao.setNacionalidadeAtual(lerString(dis, 50));
        solicitacao.setEstadoCivil(lerString(dis, 20));
        solicitacao.setNumeroPassaporte(lerString(dis, 30));
        solicitacao.setEmitidoEm(lerString(dis, 50));
        solicitacao.setEmitidoAos(lerData(dis));
        solicitacao.setValidadeAte(lerData(dis));
        solicitacao.setEmpregadorEscola(lerString(dis, 100));
        solicitacao.setCargoQueOcupa(lerString(dis, 50));
        solicitacao.setLocalTrabalho(lerString(dis, 100));
        solicitacao.setResidenciaAtual(lerString(dis, 200));
        solicitacao.setTelefone(lerString(dis, 20));
        solicitacao.setEmail(lerString(dis, 100));
        solicitacao.setMotivoViagem(lerString(dis, 100));
        solicitacao.setPessoaResponsavelAngola(lerString(dis, 200));
        solicitacao.setEnderecoAngola(lerString(dis, 200));
        solicitacao.setNomePai(lerString(dis, 100));
        solicitacao.setNacionalidadePai(lerString(dis, 50));
        solicitacao.setNomeMae(lerString(dis, 100));
        solicitacao.setNacionalidadeMae(lerString(dis, 50));
        solicitacao.setPaisDestinoTransito(lerString(dis, 50));
        solicitacao.setTransitoTemPermissao(lerBoolean(dis));
        solicitacao.setNumeroPermissaoTransito(lerString(dis, 30));
        solicitacao.setTransitoPermissaoValidoDe(lerData(dis));
        solicitacao.setTransitoPermissaoValidoAte(lerData(dis));
        solicitacao.setInstituicaoTrabalhoContactar(lerString(dis, 100));
        solicitacao.setEnderecoInstituicaoTrabalho(lerString(dis, 200));
        solicitacao.setFuncaoTrabalho(lerString(dis, 100));
        solicitacao.setDataInicioContrato(lerData(dis));
        solicitacao.setDataFimContrato(lerData(dis));
        solicitacao.setRazoesResidencia(lerString(dis, 200));
        solicitacao.setStatusResidencia(lerString(dis, 20));
        solicitacao.setResidenciaComFamilia(lerBoolean(dis));
        solicitacao.setMembrosFamiliaResidencia(lerString(dis, 100));
        solicitacao.setMeiosSubsistencia(lerString(dis, 200));
        solicitacao.setEnderecoResidenciaAngola(lerString(dis, 200));
        solicitacao.setViagensAnterioresAngola(lerBoolean(dis));
        solicitacao.setUltimaVisitaAngola(lerData(dis));
        solicitacao.setTemCartaoResidente(lerBoolean(dis));
        solicitacao.setTeveVistoTrabalho(lerBoolean(dis));
        solicitacao.setEntradaRecusada(lerBoolean(dis));
        solicitacao.setDataNascimento(lerData(dis));
        
        return solicitacao;
    }
    
    private void escreverString(DataOutputStream dos, String str, int tamanho) throws IOException {
        if (str == null) str = "";
        byte[] bytes = str.getBytes("UTF-8");
        if (bytes.length > tamanho) bytes = new byte[tamanho];
        dos.write(bytes);
        if (bytes.length < tamanho) dos.write(new byte[tamanho - bytes.length]);
    }
    
    private String lerString(DataInputStream dis, int tamanho) throws IOException {
        byte[] bytes = new byte[tamanho];
        dis.readFully(bytes);
        int i = 0;
        while (i < bytes.length && bytes[i] != 0) i++;
        return new String(bytes, 0, i, "UTF-8");
    }
    
    private void escreverData(DataOutputStream dos, LocalDate data) throws IOException {
        if (data == null) {
            dos.writeInt(0);
            dos.writeInt(0);
            dos.writeInt(0);
        } else {
            dos.writeInt(data.getYear());
            dos.writeInt(data.getMonthValue());
            dos.writeInt(data.getDayOfMonth());
        }
    }
    
    private LocalDate lerData(DataInputStream dis) throws IOException {
        int ano = dis.readInt();
        int mes = dis.readInt();
        int dia = dis.readInt();
        return (ano == 0 || mes == 0 || dia == 0) ? null : LocalDate.of(ano, mes, dia);
    }
    
    private void escreverBoolean(DataOutputStream dos, Boolean valor) throws IOException {
        dos.writeBoolean(valor != null && valor);
    }
    
    private Boolean lerBoolean(DataInputStream dis) throws IOException {
        return dis.readBoolean();
    }
}