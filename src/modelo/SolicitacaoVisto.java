/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author joaquimmario
 */


import java.io.Serializable;
import java.time.LocalDate;

public class SolicitacaoVisto implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private Long id;
    private String tipoVisto;
    private String nomeCompleto;
    private LocalDate dataNascimento;
    private String naturalidade;
    private String nacionalidadeAtual;
    private String estadoCivil;
    private String numeroPassaporte;
    private String emitidoEm;
    private LocalDate emitidoAos;
    private LocalDate validadeAte;
    private String empregadorEscola;
    private String cargoQueOcupa;
    private String localTrabalho;
    private String residenciaAtual;
    private String telefone;
    private String email;
    private String motivoViagem;
    private String pessoaResponsavelAngola;
    private String enderecoAngola;
    private String nomePai;
    private String nacionalidadePai;
    private String nomeMae;
    private String nacionalidadeMae;
    
    // Visto de Trânsito
    private String paisDestinoTransito;
    private Boolean transitoTemPermissao;
    private String numeroPermissaoTransito;
    private LocalDate transitoPermissaoValidoDe;
    private LocalDate transitoPermissaoValidoAte;
    
    // Visto de Trabalho
    private String instituicaoTrabalhoContactar;
    private String enderecoInstituicaoTrabalho;
    private String funcaoTrabalho;
    private LocalDate dataInicioContrato;
    private LocalDate dataFimContrato;
    
    // Fixação de Residência
    private String razoesResidencia;
    private String statusResidencia;
    private Boolean residenciaComFamilia;
    private String membrosFamiliaResidencia;
    private String meiosSubsistencia;
    private String enderecoResidenciaAngola;
    
    // Complementares
    private Boolean viagensAnterioresAngola;
    private LocalDate ultimaVisitaAngola;
    private Boolean temCartaoResidente;
    private Boolean teveVistoTrabalho;
    private Boolean entradaRecusada;
    
    // Construtor
    public SolicitacaoVisto() {}
    
    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getTipoVisto() { return tipoVisto; }
    public void setTipoVisto(String tipoVisto) { this.tipoVisto = tipoVisto; }
    
    public String getNomeCompleto() { return nomeCompleto; }
    public void setNomeCompleto(String nomeCompleto) { this.nomeCompleto = nomeCompleto; }
    
    public LocalDate getDataNascimento() { return dataNascimento; }
    public void setDataNascimento(LocalDate dataNascimento) { this.dataNascimento = dataNascimento; }
    
    public String getNaturalidade() { return naturalidade; }
    public void setNaturalidade(String naturalidade) { this.naturalidade = naturalidade; }
    
    public String getNacionalidadeAtual() { return nacionalidadeAtual; }
    public void setNacionalidadeAtual(String nacionalidadeAtual) { this.nacionalidadeAtual = nacionalidadeAtual; }
    
    public String getEstadoCivil() { return estadoCivil; }
    public void setEstadoCivil(String estadoCivil) { this.estadoCivil = estadoCivil; }
    
    public String getNumeroPassaporte() { return numeroPassaporte; }
    public void setNumeroPassaporte(String numeroPassaporte) { this.numeroPassaporte = numeroPassaporte; }
    
    public String getEmitidoEm() { return emitidoEm; }
    public void setEmitidoEm(String emitidoEm) { this.emitidoEm = emitidoEm; }
    
    public LocalDate getEmitidoAos() { return emitidoAos; }
    public void setEmitidoAos(LocalDate emitidoAos) { this.emitidoAos = emitidoAos; }
    
    public LocalDate getValidadeAte() { return validadeAte; }
    public void setValidadeAte(LocalDate validadeAte) { this.validadeAte = validadeAte; }
    
    public String getEmpregadorEscola() { return empregadorEscola; }
    public void setEmpregadorEscola(String empregadorEscola) { this.empregadorEscola = empregadorEscola; }
    
    public String getCargoQueOcupa() { return cargoQueOcupa; }
    public void setCargoQueOcupa(String cargoQueOcupa) { this.cargoQueOcupa = cargoQueOcupa; }
    
    public String getLocalTrabalho() { return localTrabalho; }
    public void setLocalTrabalho(String localTrabalho) { this.localTrabalho = localTrabalho; }
    
    public String getResidenciaAtual() { return residenciaAtual; }
    public void setResidenciaAtual(String residenciaAtual) { this.residenciaAtual = residenciaAtual; }
    
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getMotivoViagem() { return motivoViagem; }
    public void setMotivoViagem(String motivoViagem) { this.motivoViagem = motivoViagem; }
    
    public String getPessoaResponsavelAngola() { return pessoaResponsavelAngola; }
    public void setPessoaResponsavelAngola(String pessoaResponsavelAngola) { this.pessoaResponsavelAngola = pessoaResponsavelAngola; }
    
    public String getEnderecoAngola() { return enderecoAngola; }
    public void setEnderecoAngola(String enderecoAngola) { this.enderecoAngola = enderecoAngola; }
    
    public String getNomePai() { return nomePai; }
    public void setNomePai(String nomePai) { this.nomePai = nomePai; }
    
    public String getNacionalidadePai() { return nacionalidadePai; }
    public void setNacionalidadePai(String nacionalidadePai) { this.nacionalidadePai = nacionalidadePai; }
    
    public String getNomeMae() { return nomeMae; }
    public void setNomeMae(String nomeMae) { this.nomeMae = nomeMae; }
    
    public String getNacionalidadeMae() { return nacionalidadeMae; }
    public void setNacionalidadeMae(String nacionalidadeMae) { this.nacionalidadeMae = nacionalidadeMae; }
    
    public String getPaisDestinoTransito() { return paisDestinoTransito; }
    public void setPaisDestinoTransito(String paisDestinoTransito) { this.paisDestinoTransito = paisDestinoTransito; }
    
    public Boolean getTransitoTemPermissao() { return transitoTemPermissao; }
    public void setTransitoTemPermissao(Boolean transitoTemPermissao) { this.transitoTemPermissao = transitoTemPermissao; }
    
    public String getNumeroPermissaoTransito() { return numeroPermissaoTransito; }
    public void setNumeroPermissaoTransito(String numeroPermissaoTransito) { this.numeroPermissaoTransito = numeroPermissaoTransito; }
    
    public LocalDate getTransitoPermissaoValidoDe() { return transitoPermissaoValidoDe; }
    public void setTransitoPermissaoValidoDe(LocalDate transitoPermissaoValidoDe) { this.transitoPermissaoValidoDe = transitoPermissaoValidoDe; }
    
    public LocalDate getTransitoPermissaoValidoAte() { return transitoPermissaoValidoAte; }
    public void setTransitoPermissaoValidoAte(LocalDate transitoPermissaoValidoAte) { this.transitoPermissaoValidoAte = transitoPermissaoValidoAte; }
    
    public String getInstituicaoTrabalhoContactar() { return instituicaoTrabalhoContactar; }
    public void setInstituicaoTrabalhoContactar(String instituicaoTrabalhoContactar) { this.instituicaoTrabalhoContactar = instituicaoTrabalhoContactar; }
    
    public String getEnderecoInstituicaoTrabalho() { return enderecoInstituicaoTrabalho; }
    public void setEnderecoInstituicaoTrabalho(String enderecoInstituicaoTrabalho) { this.enderecoInstituicaoTrabalho = enderecoInstituicaoTrabalho; }
    
    public String getFuncaoTrabalho() { return funcaoTrabalho; }
    public void setFuncaoTrabalho(String funcaoTrabalho) { this.funcaoTrabalho = funcaoTrabalho; }
    
    public LocalDate getDataInicioContrato() { return dataInicioContrato; }
    public void setDataInicioContrato(LocalDate dataInicioContrato) { this.dataInicioContrato = dataInicioContrato; }
    
    public LocalDate getDataFimContrato() { return dataFimContrato; }
    public void setDataFimContrato(LocalDate dataFimContrato) { this.dataFimContrato = dataFimContrato; }
    
    public String getRazoesResidencia() { return razoesResidencia; }
    public void setRazoesResidencia(String razoesResidencia) { this.razoesResidencia = razoesResidencia; }
    
    public String getStatusResidencia() { return statusResidencia; }
    public void setStatusResidencia(String statusResidencia) { this.statusResidencia = statusResidencia; }
    
    public Boolean getResidenciaComFamilia() { return residenciaComFamilia; }
    public void setResidenciaComFamilia(Boolean residenciaComFamilia) { this.residenciaComFamilia = residenciaComFamilia; }
    
    public String getMembrosFamiliaResidencia() { return membrosFamiliaResidencia; }
    public void setMembrosFamiliaResidencia(String membrosFamiliaResidencia) { this.membrosFamiliaResidencia = membrosFamiliaResidencia; }
    
    public String getMeiosSubsistencia() { return meiosSubsistencia; }
    public void setMeiosSubsistencia(String meiosSubsistencia) { this.meiosSubsistencia = meiosSubsistencia; }
    
    public String getEnderecoResidenciaAngola() { return enderecoResidenciaAngola; }
    public void setEnderecoResidenciaAngola(String enderecoResidenciaAngola) { this.enderecoResidenciaAngola = enderecoResidenciaAngola; }
    
    public Boolean getViagensAnterioresAngola() { return viagensAnterioresAngola; }
    public void setViagensAnterioresAngola(Boolean viagensAnterioresAngola) { this.viagensAnterioresAngola = viagensAnterioresAngola; }
    
    public LocalDate getUltimaVisitaAngola() { return ultimaVisitaAngola; }
    public void setUltimaVisitaAngola(LocalDate ultimaVisitaAngola) { this.ultimaVisitaAngola = ultimaVisitaAngola; }
    
    public Boolean getTemCartaoResidente() { return temCartaoResidente; }
    public void setTemCartaoResidente(Boolean temCartaoResidente) { this.temCartaoResidente = temCartaoResidente; }
    
    public Boolean getTeveVistoTrabalho() { return teveVistoTrabalho; }
    public void setTeveVistoTrabalho(Boolean teveVistoTrabalho) { this.teveVistoTrabalho = teveVistoTrabalho; }
    
    public Boolean getEntradaRecusada() { return entradaRecusada; }
    public void setEntradaRecusada(Boolean entradaRecusada) { this.entradaRecusada = entradaRecusada; }
    
    @Override
    public String toString() {
        return String.format("ID: %d | Nome: %s | Passaporte: %s | Tipo: %s", 
                             id, nomeCompleto, numeroPassaporte, tipoVisto);
    }
}