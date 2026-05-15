/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vistoangola;

/**
 * @author joaquimmario
 */

import dao.SolicitacaoVistoDAO;
import modelo.SolicitacaoVisto;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Pattern;

public class InterfaceVistoAngola {
    
    private SolicitacaoVistoDAO dao;
    private SolicitacaoVisto solicitacaoAtual;
    private boolean estaEditando = false;
    
    // Componentes da Interface
    private TextField txtId;
    private ComboBox<String> cbTipoVisto;
    private Label lblDicaTipoVisto;
    private TextField txtNomeCompleto;
    private DatePicker dpDataNascimento;
    private TextField txtNaturalidade;
    private TextField txtNacionalidadeAtual;
    private ComboBox<String> cbEstadoCivil;
    private TextField txtNumeroPassaporte;
    private TextField txtEmitidoEm;
    private DatePicker dpEmitidoAos;
    private DatePicker dpValidadeAte;
    private TextField txtEmpregadorEscola;
    private TextField txtCargoQueOcupa;
    private TextField txtLocalTrabalho;
    private TextField txtResidenciaAtual;
    private TextField txtTelefone;
    private TextField txtEmail;
    private TextField txtMotivoViagem;
    private TextField txtPessoaResponsavel;
    private TextField txtEnderecoAngola;
    private TextField txtNomePai;
    private TextField txtNacionalidadePai;
    private TextField txtNomeMae;
    private TextField txtNacionalidadeMae;
    
    private TitledPane secaoTransito;
    private TitledPane secaoTrabalho;
    private TitledPane secaoResidencia;
    
    private TextField txtPaisDestino;
    private RadioButton rbTransitoTemPermissaoSim;
    private RadioButton rbTransitoTemPermissaoNao;
    private TextField txtNumeroPermissaoTransito;
    private DatePicker dpTransitoValidoDe;
    private DatePicker dpTransitoValidoAte;
    
    private TextField txtInstituicaoTrabalho;
    private TextField txtEnderecoTrabalho;
    private TextField txtFuncaoTrabalho;
    private DatePicker dpContratoInicio;
    private DatePicker dpContratoFim;
    
    private TextField txtRazoesResidencia;
    private RadioButton rbResidenciaTemporario;
    private RadioButton rbResidenciaPermanente;
    private RadioButton rbResidenciaComFamiliaSim;
    private RadioButton rbResidenciaComFamiliaNao;
    private CheckBox chkFamiliaEsposa;
    private CheckBox chkFamiliaEsposo;
    private CheckBox chkFamiliaFilhos;
    private CheckBox chkFamiliaOutros;
    private TextField txtMeiosSubsistencia;
    private TextField txtEnderecoResidenciaAngola;
    
    private RadioButton rbViagensAnterioresSim;
    private RadioButton rbViagensAnterioresNao;
    private DatePicker dpUltimaVisita;
    private RadioButton rbTemCartaoResidenteSim;
    private RadioButton rbTemCartaoResidenteNao;
    private RadioButton rbTeveVistoTrabalhoSim;
    private RadioButton rbTeveVistoTrabalhoNao;
    private RadioButton rbEntradaRecusadaSim;
    private RadioButton rbEntradaRecusadaNao;
    
    private Label lblStatus;
    private TabPane painelAbas;
    private TableView<SolicitacaoVisto> tabelaSolicitacoes;
    private TableView<Map.Entry<String, Long>> tabelaEstatisticas;
    private Label lblTotalEstatisticas;
    private TableColumn<SolicitacaoVisto, Long> colId;
    private TableColumn<SolicitacaoVisto, String> colNomeCompleto;
    private TableColumn<SolicitacaoVisto, String> colNumeroPassaporte;
    private TableColumn<SolicitacaoVisto, String> colTipoVisto;
    private TextField txtPesquisar;
    
    private ToggleGroup grupoPermissaoTransito;
    private ToggleGroup grupoStatusResidencia;
    private ToggleGroup grupoResidenciaFamilia;
    private ToggleGroup grupoViagensAnteriores;
    private ToggleGroup grupoCartaoResidente;
    private ToggleGroup grupoVistoTrabalho;
    private ToggleGroup grupoEntradaRecusada;
    
    public VBox criarConteudo() {
        try {
            dao = new SolicitacaoVistoDAO();
        } catch (Exception e) {
            mostrarErro("Erro ao inicializar DAO: " + e.getMessage());
        }
        
        inicializarGruposBotoes();
        
        VBox containerPrincipal = new VBox(10);
        containerPrincipal.setStyle("-fx-background-color: #f0f0f0; -fx-padding: 10;");
        
        painelAbas = new TabPane();
        
        // ABA 1: CADASTRO
        Tab abaCadastro = new Tab("Cadastro de Pedido de Visto");
        abaCadastro.setClosable(false);
        abaCadastro.setContent(criarConteudoCadastro());
        
        // ABA 2: CONSULTA
        Tab abaConsulta = new Tab("Consulta e Gestão de Pedidos");
        abaConsulta.setClosable(false);
        abaConsulta.setContent(criarConteudoConsulta());
        
        // ABA 3: ESTATÍSTICAS
        Tab abaEstatisticas = new Tab("Estatísticas por Tipo de Visto");
        abaEstatisticas.setClosable(false);
        abaEstatisticas.setContent(criarConteudoEstatisticas());
        
        painelAbas.getTabs().addAll(abaCadastro, abaConsulta, abaEstatisticas);
        
        containerPrincipal.getChildren().add(painelAbas);
        
        atualizarTabela();
        
        return containerPrincipal;
    }
    
    private void inicializarGruposBotoes() {
        grupoPermissaoTransito = new ToggleGroup();
        rbTransitoTemPermissaoSim = new RadioButton("Sim");
        rbTransitoTemPermissaoNao = new RadioButton("Não");
        rbTransitoTemPermissaoSim.setToggleGroup(grupoPermissaoTransito);
        rbTransitoTemPermissaoNao.setToggleGroup(grupoPermissaoTransito);
        
        grupoStatusResidencia = new ToggleGroup();
        rbResidenciaTemporario = new RadioButton("Temporário");
        rbResidenciaPermanente = new RadioButton("Permanente");
        rbResidenciaTemporario.setToggleGroup(grupoStatusResidencia);
        rbResidenciaPermanente.setToggleGroup(grupoStatusResidencia);
        
        grupoResidenciaFamilia = new ToggleGroup();
        rbResidenciaComFamiliaSim = new RadioButton("Sim");
        rbResidenciaComFamiliaNao = new RadioButton("Não");
        rbResidenciaComFamiliaSim.setToggleGroup(grupoResidenciaFamilia);
        rbResidenciaComFamiliaNao.setToggleGroup(grupoResidenciaFamilia);
        
        grupoViagensAnteriores = new ToggleGroup();
        rbViagensAnterioresSim = new RadioButton("Sim");
        rbViagensAnterioresNao = new RadioButton("Não");
        rbViagensAnterioresSim.setToggleGroup(grupoViagensAnteriores);
        rbViagensAnterioresNao.setToggleGroup(grupoViagensAnteriores);
        
        grupoCartaoResidente = new ToggleGroup();
        rbTemCartaoResidenteSim = new RadioButton("Sim");
        rbTemCartaoResidenteNao = new RadioButton("Não");
        rbTemCartaoResidenteSim.setToggleGroup(grupoCartaoResidente);
        rbTemCartaoResidenteNao.setToggleGroup(grupoCartaoResidente);
        
        grupoVistoTrabalho = new ToggleGroup();
        rbTeveVistoTrabalhoSim = new RadioButton("Sim");
        rbTeveVistoTrabalhoNao = new RadioButton("Não");
        rbTeveVistoTrabalhoSim.setToggleGroup(grupoVistoTrabalho);
        rbTeveVistoTrabalhoNao.setToggleGroup(grupoVistoTrabalho);
        
        grupoEntradaRecusada = new ToggleGroup();
        rbEntradaRecusadaSim = new RadioButton("Sim");
        rbEntradaRecusadaNao = new RadioButton("Não");
        rbEntradaRecusadaSim.setToggleGroup(grupoEntradaRecusada);
        rbEntradaRecusadaNao.setToggleGroup(grupoEntradaRecusada);
    }
    
    private ScrollPane criarConteudoCadastro() {
        VBox conteudo = new VBox(15);
        conteudo.setStyle("-fx-padding: 20;");
        
        Label titulo = new Label("República de Angola - Pedido de Visto");
        titulo.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #003366;");
        
        Label subtitulo = new Label("Missão Diplomática ou Consular em LONDON/LONDRES");
        subtitulo.setStyle("-fx-font-size: 14px; -fx-text-fill: #555555;");
        
        Separator separador = new Separator();
        
        // ID
        HBox caixaId = new HBox(10);
        Label lblId = new Label("ID:");
        lblId.setStyle("-fx-font-weight: bold;");
        txtId = new TextField();
        txtId.setEditable(false);
        txtId.setPrefWidth(100);
        caixaId.getChildren().addAll(lblId, txtId);
        
        // Tipo de Visto
        TitledPane painelTipoVisto = criarPainelTipoVisto();
        
        // Dados Pessoais
        TitledPane painelDadosPessoais = criarPainelDadosPessoais();
        
        // Passaporte
        TitledPane painelPassaporte = criarPainelPassaporte();
        
        // Profissão
        TitledPane painelProfissao = criarPainelProfissao();
        
        // Contacto
        TitledPane painelContacto = criarPainelContacto();
        
        // Viagem
        TitledPane painelViagem = criarPainelViagem();
        
        // País
        TitledPane painelPais = criarPainelPais();
        
        // Seções especiais
        secaoTransito = criarSecaoTransito();
        secaoTrabalho = criarSecaoTrabalho();
        secaoResidencia = criarSecaoResidencia();
        
        // Informações Complementares
        TitledPane painelComplementar = criarPainelComplementar();
        
        // Botões
        Separator sep2 = new Separator();
        
        HBox caixaBotoes = new HBox(15);
        caixaBotoes.setAlignment(Pos.CENTER);
        
        Button btnLimpar = new Button("LIMPAR");
        btnLimpar.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white; -fx-padding: 10 20;");
        btnLimpar.setOnAction(e -> limparFormulario());
        
        Button btnSalvar = new Button("SALVAR");
        btnSalvar.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-padding: 10 30; -fx-font-weight: bold;");
        btnSalvar.setOnAction(e -> salvarSolicitacao());
        
        caixaBotoes.getChildren().addAll(btnLimpar, btnSalvar);
        
        lblStatus = new Label();
        lblStatus.setStyle("-fx-text-fill: #e74c3c;");
        lblStatus.setAlignment(Pos.CENTER);
        lblStatus.setMaxWidth(Double.MAX_VALUE);
        
        conteudo.getChildren().addAll(
            titulo, subtitulo, separador, caixaId, painelTipoVisto, painelDadosPessoais,
            painelPassaporte, painelProfissao, painelContacto, painelViagem, painelPais,
            secaoTransito, secaoTrabalho, secaoResidencia, painelComplementar,
            sep2, caixaBotoes, lblStatus
        );
        
        // Esconder seções especiais inicialmente
        secaoTransito.setVisible(false);
        secaoTransito.setManaged(false);
        secaoTrabalho.setVisible(false);
        secaoTrabalho.setManaged(false);
        secaoResidencia.setVisible(false);
        secaoResidencia.setManaged(false);
        
        // Configurar listener do tipo de visto
        cbTipoVisto.valueProperty().addListener((obs, valorAntigo, valorNovo) -> atualizarSecoesPorTipoVisto(valorNovo));
        
        // Configurar listener do toggle transito
        grupoPermissaoTransito.selectedToggleProperty().addListener((obs, valorAntigo, valorNovo) -> {
            boolean temPermissao = valorNovo == rbTransitoTemPermissaoSim;
            txtNumeroPermissaoTransito.setDisable(!temPermissao);
            dpTransitoValidoDe.setDisable(!temPermissao);
            dpTransitoValidoAte.setDisable(!temPermissao);
        });
        
        txtNumeroPermissaoTransito.setDisable(true);
        dpTransitoValidoDe.setDisable(true);
        dpTransitoValidoAte.setDisable(true);
        
        ScrollPane scrollPane = new ScrollPane(conteudo);
        scrollPane.setFitToWidth(true);
        
        return scrollPane;
    }
    
    private TitledPane criarPainelTipoVisto() {
        TitledPane painel = new TitledPane();
        painel.setText("Tipo de Visto");
        painel.setAnimated(true);
        painel.setExpanded(true);
        
        VBox conteudo = new VBox(10);
        conteudo.setStyle("-fx-padding: 15;");
        
        Label label = new Label("Selecione o tipo de visto:");
        label.setStyle("-fx-font-weight: bold;");
        
        cbTipoVisto = new ComboBox<>();
        cbTipoVisto.getItems().addAll("Diplomático", "Ordinário", "Curta Duração", "Turismo", 
            "Trânsito", "Trabalho", "Permanência", "Temporária", "Fixação de Residência", "Privilegiado");
        cbTipoVisto.setPromptText("Selecione o tipo de visto");
        cbTipoVisto.setPrefWidth(300);
        
        lblDicaTipoVisto = new Label();
        lblDicaTipoVisto.setStyle("-fx-text-fill: #666666; -fx-font-size: 11px;");
        
        conteudo.getChildren().addAll(label, cbTipoVisto, lblDicaTipoVisto);
        painel.setContent(conteudo);
        
        return painel;
    }
    
    private TitledPane criarPainelDadosPessoais() {
        TitledPane painel = new TitledPane();
        painel.setText("Dados Pessoais");
        painel.setAnimated(true);
        painel.setExpanded(true);
        
        GridPane grade = new GridPane();
        grade.setHgap(10);
        grade.setVgap(10);
        grade.setStyle("-fx-padding: 15;");
        
        Label lblNome = new Label("Nome completo:*");
        txtNomeCompleto = new TextField();
        
        Label lblNascimento = new Label("Data de nascimento:*");
        dpDataNascimento = new DatePicker();
        
        Label lblNaturalidade = new Label("Naturalidade:*");
        txtNaturalidade = new TextField();
        
        Label lblNacionalidade = new Label("Nacionalidade actual:*");
        txtNacionalidadeAtual = new TextField();
        
        Label lblEstadoCivil = new Label("Estado civil:*");
        cbEstadoCivil = new ComboBox<>();
        cbEstadoCivil.getItems().addAll("Solteiro(a)", "Casado(a)", "Divorciado(a)", "Viúvo(a)", "União de Facto");
        
        grade.add(lblNome, 0, 0);
        grade.add(txtNomeCompleto, 1, 0);
        grade.add(lblNascimento, 0, 1);
        grade.add(dpDataNascimento, 1, 1);
        grade.add(lblNaturalidade, 0, 2);
        grade.add(txtNaturalidade, 1, 2);
        grade.add(lblNacionalidade, 0, 3);
        grade.add(txtNacionalidadeAtual, 1, 3);
        grade.add(lblEstadoCivil, 0, 4);
        grade.add(cbEstadoCivil, 1, 4);
        
        painel.setContent(grade);
        return painel;
    }
    
    private TitledPane criarPainelPassaporte() {
        TitledPane painel = new TitledPane();
        painel.setText("Passaporte");
        painel.setAnimated(true);
        painel.setExpanded(true);
        
        GridPane grade = new GridPane();
        grade.setHgap(10);
        grade.setVgap(10);
        grade.setStyle("-fx-padding: 15;");
        
        Label lblNumero = new Label("Passaporte No.:*");
        txtNumeroPassaporte = new TextField();
        
        Label lblEmitido = new Label("Emitido em:*");
        txtEmitidoEm = new TextField();
        
        Label lblEmitidoAos = new Label("Emitido aos:*");
        dpEmitidoAos = new DatePicker();
        
        Label lblValidade = new Label("Válido até:*");
        dpValidadeAte = new DatePicker();
        
        grade.add(lblNumero, 0, 0);
        grade.add(txtNumeroPassaporte, 1, 0);
        grade.add(lblEmitido, 0, 1);
        grade.add(txtEmitidoEm, 1, 1);
        grade.add(lblEmitidoAos, 0, 2);
        grade.add(dpEmitidoAos, 1, 2);
        grade.add(lblValidade, 0, 3);
        grade.add(dpValidadeAte, 1, 3);
        
        painel.setContent(grade);
        return painel;
    }
    
    private TitledPane criarPainelProfissao() {
        TitledPane painel = new TitledPane();
        painel.setText("Profissão / Educação");
        painel.setAnimated(true);
        painel.setExpanded(true);
        
        GridPane grade = new GridPane();
        grade.setHgap(10);
        grade.setVgap(10);
        grade.setStyle("-fx-padding: 15;");
        
        Label lblEmpregador = new Label("Entidade Empregadora ou Escolar:*");
        txtEmpregadorEscola = new TextField();
        
        Label lblCargo = new Label("Cargo que ocupa:*");
        txtCargoQueOcupa = new TextField();
        
        Label lblLocalTrabalho = new Label("Local de trabalho:*");
        txtLocalTrabalho = new TextField();
        
        grade.add(lblEmpregador, 0, 0);
        grade.add(txtEmpregadorEscola, 1, 0);
        grade.add(lblCargo, 0, 1);
        grade.add(txtCargoQueOcupa, 1, 1);
        grade.add(lblLocalTrabalho, 0, 2);
        grade.add(txtLocalTrabalho, 1, 2);
        
        painel.setContent(grade);
        return painel;
    }
    
    private TitledPane criarPainelContacto() {
        TitledPane painel = new TitledPane();
        painel.setText("Contacto e Residência");
        painel.setAnimated(true);
        painel.setExpanded(true);
        
        GridPane grade = new GridPane();
        grade.setHgap(10);
        grade.setVgap(10);
        grade.setStyle("-fx-padding: 15;");
        
        Label lblResidencia = new Label("Residência actual:*");
        txtResidenciaAtual = new TextField();
        
        Label lblTelefone = new Label("Telefone:*");
        txtTelefone = new TextField();
        
        Label lblEmail = new Label("E-mail:*");
        txtEmail = new TextField();
        
        grade.add(lblResidencia, 0, 0);
        grade.add(txtResidenciaAtual, 1, 0);
        grade.add(lblTelefone, 0, 1);
        grade.add(txtTelefone, 1, 1);
        grade.add(lblEmail, 0, 2);
        grade.add(txtEmail, 1, 2);
        
        painel.setContent(grade);
        return painel;
    }
    
    private TitledPane criarPainelViagem() {
        TitledPane painel = new TitledPane();
        painel.setText("Viagem a Angola");
        painel.setAnimated(true);
        painel.setExpanded(true);
        
        GridPane grade = new GridPane();
        grade.setHgap(10);
        grade.setVgap(10);
        grade.setStyle("-fx-padding: 15;");
        
        Label lblMotivo = new Label("Motivo da viagem:*");
        txtMotivoViagem = new TextField();
        
        Label lblResponsavel = new Label("Pessoa responsável em Angola:");
        txtPessoaResponsavel = new TextField();
        
        Label lblEndereco = new Label("Endereço da estadia em Angola:*");
        txtEnderecoAngola = new TextField();
        
        grade.add(lblMotivo, 0, 0);
        grade.add(txtMotivoViagem, 1, 0);
        grade.add(lblResponsavel, 0, 1);
        grade.add(txtPessoaResponsavel, 1, 1);
        grade.add(lblEndereco, 0, 2);
        grade.add(txtEnderecoAngola, 1, 2);
        
        painel.setContent(grade);
        return painel;
    }
    
    private TitledPane criarPainelPais() {
        TitledPane painel = new TitledPane();
        painel.setText("País (Pai/Mãe)");
        painel.setAnimated(true);
        painel.setExpanded(true);
        
        GridPane grade = new GridPane();
        grade.setHgap(10);
        grade.setVgap(10);
        grade.setStyle("-fx-padding: 15;");
        
        Label lblPaiNome = new Label("Nome do pai:");
        txtNomePai = new TextField();
        
        Label lblPaiNacionalidade = new Label("Nacionalidade do pai:");
        txtNacionalidadePai = new TextField();
        
        Label lblMaeNome = new Label("Nome da mãe:");
        txtNomeMae = new TextField();
        
        Label lblMaeNacionalidade = new Label("Nacionalidade da mãe:");
        txtNacionalidadeMae = new TextField();
        
        grade.add(lblPaiNome, 0, 0);
        grade.add(txtNomePai, 1, 0);
        grade.add(lblPaiNacionalidade, 0, 1);
        grade.add(txtNacionalidadePai, 1, 1);
        grade.add(lblMaeNome, 0, 2);
        grade.add(txtNomeMae, 1, 2);
        grade.add(lblMaeNacionalidade, 0, 3);
        grade.add(txtNacionalidadeMae, 1, 3);
        
        painel.setContent(grade);
        return painel;
    }
    
    private TitledPane criarSecaoTransito() {
        TitledPane painel = new TitledPane();
        painel.setText("Visto de Trânsito");
        painel.setAnimated(true);
        painel.setExpanded(false);
        
        GridPane grade = new GridPane();
        grade.setHgap(10);
        grade.setVgap(10);
        grade.setStyle("-fx-padding: 15;");
        
        Label lblDestino = new Label("País de destino:");
        txtPaisDestino = new TextField();
        
        Label lblPossuiPermissao = new Label("Possui visto/permissão?");
        HBox caixaPermissao = new HBox(10);
        caixaPermissao.getChildren().addAll(rbTransitoTemPermissaoSim, rbTransitoTemPermissaoNao);
        
        Label lblNumeroPermissao = new Label("Número:");
        txtNumeroPermissaoTransito = new TextField();
        
        Label lblValidoDe = new Label("Válido de:");
        dpTransitoValidoDe = new DatePicker();
        
        Label lblValidoAte = new Label("Válido até:");
        dpTransitoValidoAte = new DatePicker();
        
        grade.add(lblDestino, 0, 0);
        grade.add(txtPaisDestino, 1, 0);
        grade.add(lblPossuiPermissao, 0, 1);
        grade.add(caixaPermissao, 1, 1);
        grade.add(lblNumeroPermissao, 0, 2);
        grade.add(txtNumeroPermissaoTransito, 1, 2);
        grade.add(lblValidoDe, 0, 3);
        grade.add(dpTransitoValidoDe, 1, 3);
        grade.add(lblValidoAte, 0, 4);
        grade.add(dpTransitoValidoAte, 1, 4);
        
        painel.setContent(grade);
        return painel;
    }
    
    private TitledPane criarSecaoTrabalho() {
        TitledPane painel = new TitledPane();
        painel.setText("Visto de Trabalho");
        painel.setAnimated(true);
        painel.setExpanded(false);
        
        GridPane grade = new GridPane();
        grade.setHgap(10);
        grade.setVgap(10);
        grade.setStyle("-fx-padding: 15;");
        
        Label lblInstituicao = new Label("Organismo a contactar:");
        txtInstituicaoTrabalho = new TextField();
        
        Label lblEndereco = new Label("Endereço completo:");
        txtEnderecoTrabalho = new TextField();
        
        Label lblFuncao = new Label("Função a exercer:");
        txtFuncaoTrabalho = new TextField();
        
        Label lblDataInicio = new Label("Data início contrato:");
        dpContratoInicio = new DatePicker();
        
        Label lblDataFim = new Label("Data fim contrato:");
        dpContratoFim = new DatePicker();
        
        grade.add(lblInstituicao, 0, 0);
        grade.add(txtInstituicaoTrabalho, 1, 0);
        grade.add(lblEndereco, 0, 1);
        grade.add(txtEnderecoTrabalho, 1, 1);
        grade.add(lblFuncao, 0, 2);
        grade.add(txtFuncaoTrabalho, 1, 2);
        grade.add(lblDataInicio, 0, 3);
        grade.add(dpContratoInicio, 1, 3);
        grade.add(lblDataFim, 0, 4);
        grade.add(dpContratoFim, 1, 4);
        
        painel.setContent(grade);
        return painel;
    }
    
    private TitledPane criarSecaoResidencia() {
        TitledPane painel = new TitledPane();
        painel.setText("Fixação de Residência");
        painel.setAnimated(true);
        painel.setExpanded(false);
        
        GridPane grade = new GridPane();
        grade.setHgap(10);
        grade.setVgap(10);
        grade.setStyle("-fx-padding: 15;");
        
        Label lblRazoes = new Label("Razões para residir em Angola:");
        txtRazoesResidencia = new TextField();
        
        Label lblEstatuto = new Label("Estatuto pretendido:");
        HBox caixaStatus = new HBox(10);
        caixaStatus.getChildren().addAll(rbResidenciaTemporario, rbResidenciaPermanente);
        
        Label lblAgregado = new Label("Residir com agregado familiar?");
        HBox caixaFamilia = new HBox(10);
        caixaFamilia.getChildren().addAll(rbResidenciaComFamiliaSim, rbResidenciaComFamiliaNao);
        
        Label lblMembros = new Label("Membros da família:");
        HBox caixaMembros = new HBox(10);
        chkFamiliaEsposa = new CheckBox("Esposa");
        chkFamiliaEsposo = new CheckBox("Esposo");
        chkFamiliaFilhos = new CheckBox("Filhos");
        chkFamiliaOutros = new CheckBox("Outros");
        caixaMembros.getChildren().addAll(chkFamiliaEsposa, chkFamiliaEsposo, chkFamiliaFilhos, chkFamiliaOutros);
        
        Label lblMeios = new Label("Meios de subsistência:");
        txtMeiosSubsistencia = new TextField();
        
        Label lblEndereco = new Label("Endereço em Angola:");
        txtEnderecoResidenciaAngola = new TextField();
        
        grade.add(lblRazoes, 0, 0);
        grade.add(txtRazoesResidencia, 1, 0);
        grade.add(lblEstatuto, 0, 1);
        grade.add(caixaStatus, 1, 1);
        grade.add(lblAgregado, 0, 2);
        grade.add(caixaFamilia, 1, 2);
        grade.add(lblMembros, 0, 3);
        grade.add(caixaMembros, 1, 3);
        grade.add(lblMeios, 0, 4);
        grade.add(txtMeiosSubsistencia, 1, 4);
        grade.add(lblEndereco, 0, 5);
        grade.add(txtEnderecoResidenciaAngola, 1, 5);
        
        painel.setContent(grade);
        return painel;
    }
    
    private TitledPane criarPainelComplementar() {
        TitledPane painel = new TitledPane();
        painel.setText("Informações Complementares");
        painel.setAnimated(true);
        painel.setExpanded(true);
        
        GridPane grade = new GridPane();
        grade.setHgap(10);
        grade.setVgap(10);
        grade.setStyle("-fx-padding: 15;");
        
        Label lblViagens = new Label("Viagens realizadas a Angola:");
        HBox caixaViagens = new HBox(10);
        caixaViagens.getChildren().addAll(rbViagensAnterioresSim, rbViagensAnterioresNao);
        
        Label lblUltimaVisita = new Label("Data última visita:");
        dpUltimaVisita = new DatePicker();
        
        Label lblResidente = new Label("Já obteve cartão de residente:");
        HBox caixaResidente = new HBox(10);
        caixaResidente.getChildren().addAll(rbTemCartaoResidenteSim, rbTemCartaoResidenteNao);
        
        Label lblVisaTrabalho = new Label("Já obteve visto de trabalho:");
        HBox caixaTrabalho = new HBox(10);
        caixaTrabalho.getChildren().addAll(rbTeveVistoTrabalhoSim, rbTeveVistoTrabalhoNao);
        
        Label lblRecusada = new Label("Já lhe foi recusada entrada:");
        HBox caixaRecusada = new HBox(10);
        caixaRecusada.getChildren().addAll(rbEntradaRecusadaSim, rbEntradaRecusadaNao);
        
        grade.add(lblViagens, 0, 0);
        grade.add(caixaViagens, 1, 0);
        grade.add(lblUltimaVisita, 0, 1);
        grade.add(dpUltimaVisita, 1, 1);
        grade.add(lblResidente, 0, 2);
        grade.add(caixaResidente, 1, 2);
        grade.add(lblVisaTrabalho, 0, 3);
        grade.add(caixaTrabalho, 1, 3);
        grade.add(lblRecusada, 0, 4);
        grade.add(caixaRecusada, 1, 4);
        
        painel.setContent(grade);
        return painel;
    }
    
    private VBox criarConteudoConsulta() {
        VBox conteudo = new VBox(10);
        conteudo.setStyle("-fx-padding: 20;");
        
        HBox caixaPesquisa = new HBox(10);
        caixaPesquisa.setAlignment(Pos.CENTER_LEFT);
        
        Label lblPesquisar = new Label("Pesquisar:");
        lblPesquisar.setStyle("-fx-font-weight: bold;");
        
        txtPesquisar = new TextField();
        txtPesquisar.setPromptText("ID, Nome ou Nº Passaporte");
        HBox.setHgrow(txtPesquisar, Priority.ALWAYS);
        
        Button btnBuscar = new Button("BUSCAR");
        btnBuscar.setStyle("-fx-background-color: #3498db; -fx-text-fill: white;");
        btnBuscar.setOnAction(e -> pesquisar());
        
        Button btnAtualizar = new Button("ATUALIZAR");
        btnAtualizar.setStyle("-fx-background-color: #2c3e50; -fx-text-fill: white;");
        btnAtualizar.setOnAction(e -> atualizarTabela());
        
        caixaPesquisa.getChildren().addAll(lblPesquisar, txtPesquisar, btnBuscar, btnAtualizar);
        
        tabelaSolicitacoes = new TableView<>();
        tabelaSolicitacoes.setPrefHeight(400);
        
        colId = new TableColumn<>("ID");
        colId.setPrefWidth(60);
        colNomeCompleto = new TableColumn<>("Nome Completo");
        colNomeCompleto.setPrefWidth(300);
        colNumeroPassaporte = new TableColumn<>("Passaporte");
        colNumeroPassaporte.setPrefWidth(150);
        colTipoVisto = new TableColumn<>("Tipo de Visto");
        colTipoVisto.setPrefWidth(150);
        
        colId.setCellValueFactory(dadosCelula -> new SimpleObjectProperty<>(dadosCelula.getValue().getId()));
        colNomeCompleto.setCellValueFactory(dadosCelula -> new SimpleStringProperty(dadosCelula.getValue().getNomeCompleto()));
        colNumeroPassaporte.setCellValueFactory(dadosCelula -> new SimpleStringProperty(dadosCelula.getValue().getNumeroPassaporte()));
        colTipoVisto.setCellValueFactory(dadosCelula -> new SimpleStringProperty(dadosCelula.getValue().getTipoVisto()));
        
        tabelaSolicitacoes.getColumns().addAll(colId, colNomeCompleto, colNumeroPassaporte, colTipoVisto);
        
        HBox caixaBotoes = new HBox(15);
        caixaBotoes.setAlignment(Pos.CENTER);
        
        Button btnEditar = new Button("EDITAR SELECIONADO");
        btnEditar.setStyle("-fx-background-color: #f39c12; -fx-text-fill: white; -fx-padding: 10 20;");
        btnEditar.setOnAction(e -> carregarSolicitacaoSelecionada());
        
        Button btnExcluir = new Button("EXCLUIR SELECIONADO");
        btnExcluir.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-padding: 10 20;");
        btnExcluir.setOnAction(e -> excluirSolicitacao());
        
        caixaBotoes.getChildren().addAll(btnEditar, btnExcluir);
        
        conteudo.getChildren().addAll(caixaPesquisa, tabelaSolicitacoes, caixaBotoes);
        
        return conteudo;
    }
    
    @SuppressWarnings("unchecked")
    private VBox criarConteudoEstatisticas() {
        VBox conteudo = new VBox(15);
        conteudo.setStyle("-fx-padding: 20;");

        Label titulo = new Label("Estatísticas de Solicitações por Tipo de Visto");
        titulo.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #003366;");

        Separator sep = new Separator();

        // Tabela de estatísticas
        tabelaEstatisticas = new TableView<>();
        tabelaEstatisticas.setPrefHeight(350);
        tabelaEstatisticas.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<Map.Entry<String, Long>, String> colTipo = new TableColumn<>("Tipo de Visto");
        colTipo.setPrefWidth(300);
        colTipo.setCellValueFactory(cell ->
            new javafx.beans.property.SimpleStringProperty(cell.getValue().getKey()));

        TableColumn<Map.Entry<String, Long>, Long> colQuantidade = new TableColumn<>("Quantidade de Solicitações");
        colQuantidade.setPrefWidth(200);
        colQuantidade.setCellValueFactory(cell ->
            new javafx.beans.property.SimpleObjectProperty<>(cell.getValue().getValue()));

        // Destaque visual: células com 0 em cinza, com valor em azul
        colQuantidade.setCellFactory(col -> new javafx.scene.control.TableCell<Map.Entry<String, Long>, Long>() {
            @Override
            protected void updateItem(Long item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setStyle("");
                } else {
                    setText(String.valueOf(item));
                    if (item == 0) {
                        setStyle("-fx-text-fill: #aaaaaa; -fx-alignment: CENTER;");
                    } else {
                        setStyle("-fx-text-fill: #1a5276; -fx-font-weight: bold; -fx-alignment: CENTER;");
                    }
                }
            }
        });

        tabelaEstatisticas.getColumns().addAll(colTipo, colQuantidade);

        // Label de totais
        Label lblTotal = new Label();
        lblTotal.setStyle("-fx-font-size: 13px; -fx-text-fill: #2c3e50; -fx-font-weight: bold;");

        // Botão de atualizar
        Button btnAtualizar = new Button("ATUALIZAR ESTATÍSTICAS");
        btnAtualizar.setStyle("-fx-background-color: #2c3e50; -fx-text-fill: white; -fx-padding: 8 20;");
        btnAtualizar.setOnAction(e -> atualizarEstatisticas(lblTotal));

        HBox caixaBotao = new HBox(btnAtualizar);
        caixaBotao.setAlignment(Pos.CENTER_RIGHT);

        conteudo.getChildren().addAll(titulo, sep, tabelaEstatisticas, lblTotal, caixaBotao);

        // Carrega os dados logo que a aba é criada
        lblTotalEstatisticas = lblTotal;
        atualizarEstatisticas(lblTotalEstatisticas);

        return conteudo;
    }

    private void atualizarEstatisticas(Label lblTotal) {
        try {
            Map<String, Long> contagem = dao.contarPorTipoVisto();
            tabelaEstatisticas.getItems().setAll(new java.util.ArrayList<>(contagem.entrySet()));

            long total = contagem.values().stream().mapToLong(Long::longValue).sum();
            long tiposComPedidos = contagem.values().stream().filter(v -> v > 0).count();
            lblTotal.setText("Total geral: " + total + " solicitação(ões)  |  Tipos com pedidos: " + tiposComPedidos);
        } catch (Exception e) {
            lblTotal.setText("Erro ao carregar estatísticas: " + e.getMessage());
            lblTotal.setStyle("-fx-text-fill: red;");
        }
    }

    private void atualizarSecoesPorTipoVisto(String tipoVisto) {
        secaoTransito.setVisible(false);
        secaoTransito.setManaged(false);
        secaoTrabalho.setVisible(false);
        secaoTrabalho.setManaged(false);
        secaoResidencia.setVisible(false);
        secaoResidencia.setManaged(false);
        
        if (tipoVisto != null) {
            switch (tipoVisto) {
                case "Trânsito":
                    secaoTransito.setVisible(true);
                    secaoTransito.setManaged(true);
                    break;
                case "Trabalho":
                    secaoTrabalho.setVisible(true);
                    secaoTrabalho.setManaged(true);
                    break;
                case "Fixação de Residência":
                    secaoResidencia.setVisible(true);
                    secaoResidencia.setManaged(true);
                    break;
                default: break;
            }
        }
    }
    
    private void limparFormulario() {
        txtId.clear();
        txtNomeCompleto.clear();
        dpDataNascimento.setValue(null);
        txtNaturalidade.clear();
        txtNacionalidadeAtual.clear();
        cbEstadoCivil.setValue(null);
        txtNumeroPassaporte.clear();
        txtEmitidoEm.clear();
        dpEmitidoAos.setValue(null);
        dpValidadeAte.setValue(null);
        txtEmpregadorEscola.clear();
        txtCargoQueOcupa.clear();
        txtLocalTrabalho.clear();
        txtResidenciaAtual.clear();
        txtTelefone.clear();
        txtEmail.clear();
        txtMotivoViagem.clear();
        txtPessoaResponsavel.clear();
        txtEnderecoAngola.clear();
        txtNomePai.clear();
        txtNacionalidadePai.clear();
        txtNomeMae.clear();
        txtNacionalidadeMae.clear();
        txtPaisDestino.clear();
        grupoPermissaoTransito.selectToggle(null);
        txtNumeroPermissaoTransito.clear();
        dpTransitoValidoDe.setValue(null);
        dpTransitoValidoAte.setValue(null);
        txtInstituicaoTrabalho.clear();
        txtEnderecoTrabalho.clear();
        txtFuncaoTrabalho.clear();
        dpContratoInicio.setValue(null);
        dpContratoFim.setValue(null);
        txtRazoesResidencia.clear();
        grupoStatusResidencia.selectToggle(null);
        grupoResidenciaFamilia.selectToggle(null);
        chkFamiliaEsposa.setSelected(false);
        chkFamiliaEsposo.setSelected(false);
        chkFamiliaFilhos.setSelected(false);
        chkFamiliaOutros.setSelected(false);
        txtMeiosSubsistencia.clear();
        txtEnderecoResidenciaAngola.clear();
        grupoViagensAnteriores.selectToggle(null);
        dpUltimaVisita.setValue(null);
        grupoCartaoResidente.selectToggle(null);
        grupoVistoTrabalho.selectToggle(null);
        grupoEntradaRecusada.selectToggle(null);
        cbTipoVisto.setValue(null);
        lblStatus.setText("");
        estaEditando = false;
        solicitacaoAtual = null;
    }
    
    private SolicitacaoVisto obterDadosFormulario() {
        SolicitacaoVisto solicitacao = new SolicitacaoVisto();
        if (estaEditando && solicitacaoAtual != null) solicitacao.setId(solicitacaoAtual.getId());
        solicitacao.setTipoVisto(cbTipoVisto.getValue());
        solicitacao.setNomeCompleto(txtNomeCompleto.getText().trim());
        solicitacao.setDataNascimento(dpDataNascimento.getValue());
        solicitacao.setNaturalidade(txtNaturalidade.getText().trim());
        solicitacao.setNacionalidadeAtual(txtNacionalidadeAtual.getText().trim());
        solicitacao.setEstadoCivil(cbEstadoCivil.getValue());
        solicitacao.setNumeroPassaporte(txtNumeroPassaporte.getText().trim());
        solicitacao.setEmitidoEm(txtEmitidoEm.getText().trim());
        solicitacao.setEmitidoAos(dpEmitidoAos.getValue());
        solicitacao.setValidadeAte(dpValidadeAte.getValue());
        solicitacao.setEmpregadorEscola(txtEmpregadorEscola.getText().trim());
        solicitacao.setCargoQueOcupa(txtCargoQueOcupa.getText().trim());
        solicitacao.setLocalTrabalho(txtLocalTrabalho.getText().trim());
        solicitacao.setResidenciaAtual(txtResidenciaAtual.getText().trim());
        solicitacao.setTelefone(txtTelefone.getText().trim());
        solicitacao.setEmail(txtEmail.getText().trim());
        solicitacao.setMotivoViagem(txtMotivoViagem.getText().trim());
        solicitacao.setPessoaResponsavelAngola(txtPessoaResponsavel.getText().trim());
        solicitacao.setEnderecoAngola(txtEnderecoAngola.getText().trim());
        solicitacao.setNomePai(txtNomePai.getText().trim());
        solicitacao.setNacionalidadePai(txtNacionalidadePai.getText().trim());
        solicitacao.setNomeMae(txtNomeMae.getText().trim());
        solicitacao.setNacionalidadeMae(txtNacionalidadeMae.getText().trim());
        solicitacao.setPaisDestinoTransito(txtPaisDestino.getText().trim());
        solicitacao.setTransitoTemPermissao(rbTransitoTemPermissaoSim.isSelected());
        solicitacao.setNumeroPermissaoTransito(txtNumeroPermissaoTransito.getText().trim());
        solicitacao.setTransitoPermissaoValidoDe(dpTransitoValidoDe.getValue());
        solicitacao.setTransitoPermissaoValidoAte(dpTransitoValidoAte.getValue());
        solicitacao.setInstituicaoTrabalhoContactar(txtInstituicaoTrabalho.getText().trim());
        solicitacao.setEnderecoInstituicaoTrabalho(txtEnderecoTrabalho.getText().trim());
        solicitacao.setFuncaoTrabalho(txtFuncaoTrabalho.getText().trim());
        solicitacao.setDataInicioContrato(dpContratoInicio.getValue());
        solicitacao.setDataFimContrato(dpContratoFim.getValue());
        solicitacao.setRazoesResidencia(txtRazoesResidencia.getText().trim());
        solicitacao.setStatusResidencia(rbResidenciaTemporario.isSelected() ? "Temporário" : "Permanente");
        solicitacao.setResidenciaComFamilia(rbResidenciaComFamiliaSim.isSelected());
        StringBuilder familia = new StringBuilder();
        if (chkFamiliaEsposa.isSelected()) familia.append("Esposa ");
        if (chkFamiliaEsposo.isSelected()) familia.append("Esposo ");
        if (chkFamiliaFilhos.isSelected()) familia.append("Filhos ");
        if (chkFamiliaOutros.isSelected()) familia.append("Outros ");
        solicitacao.setMembrosFamiliaResidencia(familia.toString().trim());
        solicitacao.setMeiosSubsistencia(txtMeiosSubsistencia.getText().trim());
        solicitacao.setEnderecoResidenciaAngola(txtEnderecoResidenciaAngola.getText().trim());
        solicitacao.setViagensAnterioresAngola(rbViagensAnterioresSim.isSelected());
        solicitacao.setUltimaVisitaAngola(dpUltimaVisita.getValue());
        solicitacao.setTemCartaoResidente(rbTemCartaoResidenteSim.isSelected());
        solicitacao.setTeveVistoTrabalho(rbTeveVistoTrabalhoSim.isSelected());
        solicitacao.setEntradaRecusada(rbEntradaRecusadaSim.isSelected());
        return solicitacao;
    }
    
    private boolean validarFormulario() {
        if (txtNomeCompleto.getText().trim().isEmpty()) { 
            mostrarErro("Nome completo é obrigatório. Por favor, preencha o campo Nome Completo."); 
            txtNomeCompleto.requestFocus();
            return false; 
        }
        if (txtNomeCompleto.getText().trim().length() < 3) { 
            mostrarErro("Nome completo deve ter pelo menos 3 caracteres."); 
            txtNomeCompleto.requestFocus();
            return false; 
        }
        
        if (dpDataNascimento.getValue() == null) { 
            mostrarErro("Data de nascimento é obrigatória. Selecione a data de nascimento."); 
            dpDataNascimento.requestFocus();
            return false; 
        }
        
        LocalDate hoje = LocalDate.now();
        int idade = Period.between(dpDataNascimento.getValue(), hoje).getYears();
        if (idade < 18) {
            mostrarErro("Idade mínima para solicitar visto é 18 anos. O solicitante tem apenas " + idade + " anos.");
            dpDataNascimento.requestFocus();
            return false;
        }
        
        if (txtNaturalidade.getText().trim().isEmpty()) { 
            mostrarErro("Naturalidade é obrigatória. Informe a cidade e país de nascimento."); 
            txtNaturalidade.requestFocus();
            return false; 
        }
        
        if (txtNacionalidadeAtual.getText().trim().isEmpty()) { 
            mostrarErro("Nacionalidade atual é obrigatória. Informe a nacionalidade do solicitante."); 
            txtNacionalidadeAtual.requestFocus();
            return false; 
        }
        
        if (cbEstadoCivil.getValue() == null) { 
            mostrarErro("Estado civil é obrigatório. Selecione uma opção."); 
            cbEstadoCivil.requestFocus();
            return false; 
        }
        
        if (txtNumeroPassaporte.getText().trim().isEmpty()) { 
            mostrarErro("Número do passaporte é obrigatório. Informe o número do passaporte."); 
            txtNumeroPassaporte.requestFocus();
            return false; 
        }
        if (txtNumeroPassaporte.getText().trim().length() < 5) { 
            mostrarErro("Número do passaporte inválido. Deve ter pelo menos 5 caracteres."); 
            txtNumeroPassaporte.requestFocus();
            return false; 
        }
        
        if (txtEmitidoEm.getText().trim().isEmpty()) { 
            mostrarErro("Local de emissão do passaporte é obrigatório. Informe onde o passaporte foi emitido."); 
            txtEmitidoEm.requestFocus();
            return false; 
        }
        
        if (dpEmitidoAos.getValue() == null) { 
            mostrarErro("Data de emissão do passaporte é obrigatória."); 
            dpEmitidoAos.requestFocus();
            return false; 
        }
        
        if (dpValidadeAte.getValue() == null) { 
            mostrarErro("Data de validade do passaporte é obrigatória."); 
            dpValidadeAte.requestFocus();
            return false; 
        }
        
        if (dpValidadeAte.getValue().isBefore(LocalDate.now())) { 
            mostrarErro("Passaporte está expirado desde " + dpValidadeAte.getValue() + ". Renove-o antes de solicitar o visto."); 
            dpValidadeAte.requestFocus();
            return false; 
        }
        
        if (dpEmitidoAos.getValue().isAfter(dpValidadeAte.getValue())) {
            mostrarErro("Data de emissão do passaporte não pode ser posterior à data de validade.");
            dpEmitidoAos.requestFocus();
            return false;
        }
        
        if (txtEmpregadorEscola.getText().trim().isEmpty()) { 
            mostrarErro("Entidade empregadora ou escolar é obrigatória. Informe onde trabalha ou estuda."); 
            txtEmpregadorEscola.requestFocus();
            return false; 
        }
        
        if (txtCargoQueOcupa.getText().trim().isEmpty()) { 
            mostrarErro("Cargo que ocupa é obrigatório. Informe sua profissão ou cargo."); 
            txtCargoQueOcupa.requestFocus();
            return false; 
        }
        
        if (txtResidenciaAtual.getText().trim().isEmpty()) { 
            mostrarErro("Residência atual é obrigatória. Informe seu endereço completo."); 
            txtResidenciaAtual.requestFocus();
            return false; 
        }
        
        if (txtTelefone.getText().trim().isEmpty()) { 
            mostrarErro("Número de telefone é obrigatório. Informe um telefone para contato."); 
            txtTelefone.requestFocus();
            return false; 
        }
        String telefone = txtTelefone.getText().trim().replaceAll("[^0-9]", "");
        if (telefone.length() < 9) {
            mostrarErro("Número de telefone inválido. Deve ter pelo menos 9 dígitos.");
            txtTelefone.requestFocus();
            return false;
        }
        
        if (txtEmail.getText().trim().isEmpty()) { 
            mostrarErro("E-mail é obrigatório. Informe um endereço de e-mail válido."); 
            txtEmail.requestFocus();
            return false; 
        }
        if (!isValidEmail(txtEmail.getText().trim())) { 
            mostrarErro("E-mail inválido. O formato deve ser exemplo@dominio.com"); 
            txtEmail.requestFocus();
            return false; 
        }
        
        if (txtMotivoViagem.getText().trim().isEmpty()) { 
            mostrarErro("Motivo da viagem é obrigatório. Descreva o motivo da viagem a Angola."); 
            txtMotivoViagem.requestFocus();
            return false; 
        }
        
        if (txtEnderecoAngola.getText().trim().isEmpty()) { 
            mostrarErro("Endereço da estadia em Angola é obrigatório. Informe onde ficará em Angola."); 
            txtEnderecoAngola.requestFocus();
            return false; 
        }
        
        if (cbTipoVisto.getValue() == null) { 
            mostrarErro("Tipo de visto é obrigatório. Selecione o tipo de visto desejado."); 
            cbTipoVisto.requestFocus();
            return false; 
        }
        
        String tipoVisto = cbTipoVisto.getValue();
        
        if (tipoVisto.equals("Trânsito")) {
            if (txtPaisDestino.getText().trim().isEmpty()) {
                mostrarErro("País de destino é obrigatório para visto de trânsito. Informe o país de destino final.");
                txtPaisDestino.requestFocus();
                return false;
            }
            if (rbTransitoTemPermissaoSim.isSelected() && txtNumeroPermissaoTransito.getText().trim().isEmpty()) {
                mostrarErro("Número da permissão é obrigatório. Informe o número do visto/permissão do país de destino.");
                txtNumeroPermissaoTransito.requestFocus();
                return false;
            }
        }
        
        if (tipoVisto.equals("Trabalho")) {
            if (txtInstituicaoTrabalho.getText().trim().isEmpty()) {
                mostrarErro("Organismo a contactar é obrigatório para visto de trabalho. Informe a empresa ou instituição.");
                txtInstituicaoTrabalho.requestFocus();
                return false;
            }
            if (txtFuncaoTrabalho.getText().trim().isEmpty()) {
                mostrarErro("Função a exercer é obrigatória. Informe o cargo que irá exercer.");
                txtFuncaoTrabalho.requestFocus();
                return false;
            }
            if (dpContratoInicio.getValue() != null && dpContratoFim.getValue() != null) {
                if (dpContratoInicio.getValue().isAfter(dpContratoFim.getValue())) {
                    mostrarErro("Data de início do contrato não pode ser posterior à data de fim.");
                    dpContratoInicio.requestFocus();
                    return false;
                }
            }
        }
        
        if (tipoVisto.equals("Fixação de Residência")) {
            if (txtRazoesResidencia.getText().trim().isEmpty()) {
                mostrarErro("Razões para residir em Angola é obrigatório. Explique o motivo da fixação de residência.");
                txtRazoesResidencia.requestFocus();
                return false;
            }
            if (grupoStatusResidencia.getSelectedToggle() == null) {
                mostrarErro("Selecione o estatuto de residência pretendido (Temporário ou Permanente).");
                return false;
            }
            if (grupoResidenciaFamilia.getSelectedToggle() == null) {
                mostrarErro("Informe se pretende residir com agregado familiar (Sim ou Não).");
                return false;
            }
            if (txtMeiosSubsistencia.getText().trim().isEmpty()) {
                mostrarErro("Meios de subsistência é obrigatório. Informe como se manterá em Angola.");
                txtMeiosSubsistencia.requestFocus();
                return false;
            }
        }
        
        return true;
    }
    
    private boolean isValidEmail(String email) {
        String regex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
        return Pattern.compile(regex).matcher(email).matches();
    }
    
    private void mostrarErro(String mensagem) {
        lblStatus.setTextFill(Color.RED);
        lblStatus.setText("✗ " + mensagem);
        System.err.println("ERRO: " + mensagem);
    }
    
    private void mostrarSucesso(String mensagem) {
        lblStatus.setTextFill(Color.GREEN);
        lblStatus.setText("✓ " + mensagem);
    }
    
    private void salvarSolicitacao() {
        if (!validarFormulario()) {
            return;
        }
        
        try {
            if (!estaEditando) {
                SolicitacaoVisto existente = dao.buscarPorPassaporte(txtNumeroPassaporte.getText().trim());
                if (existente != null) {
                    mostrarErro("Já existe um pedido de visto com este número de passaporte. ID do pedido existente: " + existente.getId());
                    return;
                }
            }
            
            SolicitacaoVisto solicitacao = obterDadosFormulario();
            
            if (estaEditando) {
                dao.atualizar(solicitacao);
                mostrarSucesso("Registro atualizado com sucesso! ID: " + solicitacao.getId());
            } else {
                dao.salvar(solicitacao);
                mostrarSucesso("Pedido de visto submetido com sucesso! ID do pedido: " + solicitacao.getId());
            }
            
            limparFormulario();
            atualizarTabela();
            painelAbas.getSelectionModel().select(1);
            
        } catch (Exception e) {
            e.printStackTrace();
            mostrarErro("Erro ao salvar: " + e.getMessage());
        }
    }
    
    private void excluirSolicitacao() {
        SolicitacaoVisto selecionado = tabelaSolicitacoes.getSelectionModel().getSelectedItem();
        
        if (selecionado == null) {
            mostrarErro("Nenhum registro selecionado. Selecione um registro na tabela para excluir.");
            return;
        }
        
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle("Confirmar exclusão");
        alerta.setHeaderText("Excluir pedido de visto");
        alerta.setContentText("Tem certeza que deseja excluir o pedido de:\n\n" +
                         "Nome: " + selecionado.getNomeCompleto() + "\n" +
                         "Passaporte: " + selecionado.getNumeroPassaporte() + "\n" +
                         "Tipo de visto: " + selecionado.getTipoVisto() + "\n\n" +
                         "Esta ação não pode ser desfeita!");
        
        Optional<ButtonType> resultado = alerta.showAndWait();
        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
            try {
                boolean excluido = dao.excluir(selecionado.getId());
                if (excluido) {
                    mostrarSucesso("Registro excluído com sucesso!\n" +
                           "Nome: " + selecionado.getNomeCompleto() + "\n" +
                           "ID: " + selecionado.getId());
                    
                    if (solicitacaoAtual != null && solicitacaoAtual.getId().equals(selecionado.getId())) {
                        limparFormulario();
                    }
                    
                    atualizarTabela();
                } else {
                    mostrarErro("Falha ao excluir o registro. Tente novamente.");
                }
            } catch (Exception e) {
                e.printStackTrace();
                mostrarErro("Erro ao excluir: " + e.getMessage());
            }
        }
    }
    
    private void pesquisar() {
        String termoPesquisa = txtPesquisar.getText().trim();
        
        if (termoPesquisa.isEmpty()) {
            mostrarErro("Digite um termo para pesquisa (ID, Nome ou Número do Passaporte).");
            atualizarTabela();
            return;
        }
        
        try {
            List<SolicitacaoVisto> resultados = new java.util.ArrayList<>();
            
            if (termoPesquisa.matches("\\d+")) {
                Long id = Long.parseLong(termoPesquisa);
                SolicitacaoVisto solicitacao = dao.buscarPorId(id);
                if (solicitacao != null) {
                    resultados.add(solicitacao);
                    mostrarSucesso("Encontrado 1 registro com ID: " + id);
                } else {
                    mostrarErro("Nenhum registro encontrado com o ID: " + id);
                }
            } else {
                resultados = dao.buscarPorNome(termoPesquisa);
                if (!resultados.isEmpty()) {
                    mostrarSucesso("Encontrados " + resultados.size() + " registro(s) com o nome \"" + termoPesquisa + "\"");
                } else {
                    SolicitacaoVisto solicitacao = dao.buscarPorPassaporte(termoPesquisa);
                    if (solicitacao != null) {
                        resultados.add(solicitacao);
                        mostrarSucesso("Encontrado 1 registro com o passaporte: " + termoPesquisa);
                    } else {
                        mostrarErro("Nenhum registro encontrado com o termo: " + termoPesquisa);
                    }
                }
            }
            
            tabelaSolicitacoes.getItems().setAll(resultados);
            
            if (resultados.isEmpty()) {
                tabelaSolicitacoes.getItems().clear();
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            mostrarErro("Erro na busca: " + e.getMessage());
        }
    }
    
    private void atualizarTabela() {
        try {
            List<SolicitacaoVisto> todos = dao.buscarTodos();
            tabelaSolicitacoes.getItems().setAll(todos);
            txtPesquisar.clear();
            if (todos.isEmpty()) {
                lblStatus.setText("Nenhum registro encontrado no banco de dados.");
                lblStatus.setTextFill(Color.RED);
            } else {
                lblStatus.setText("✓ " + todos.size() + " registro(s) carregado(s).");
                lblStatus.setTextFill(Color.GREEN);
            }
            // Actualiza estatísticas automaticamente sempre que a tabela muda
            if (tabelaEstatisticas != null && lblTotalEstatisticas != null) {
                atualizarEstatisticas(lblTotalEstatisticas);
            }
        } catch (Exception e) {
            mostrarErro("Erro ao carregar dados: " + e.getMessage());
        }
    }
    
    private void carregarSolicitacaoSelecionada() {
        SolicitacaoVisto selecionado = tabelaSolicitacoes.getSelectionModel().getSelectedItem();
        if (selecionado == null) {
            mostrarErro("Nenhum registro selecionado. Clique na tabela para selecionar um registro.");
            return;
        }
        
        try {
            solicitacaoAtual = dao.buscarPorId(selecionado.getId());
            if (solicitacaoAtual != null) {
                carregarDadosFormulario(solicitacaoAtual);
                estaEditando = true;
                painelAbas.getSelectionModel().select(0);
                mostrarSucesso("Registro carregado para edição. ID: " + solicitacaoAtual.getId() + " - " + solicitacaoAtual.getNomeCompleto());
            } else {
                mostrarErro("Erro ao carregar registro: dados não encontrados.");
            }
        } catch (Exception e) {
            mostrarErro("Erro ao carregar: " + e.getMessage());
        }
    }
    
    private void carregarDadosFormulario(SolicitacaoVisto solicitacao) {
        txtId.setText(String.valueOf(solicitacao.getId()));
        cbTipoVisto.setValue(solicitacao.getTipoVisto());
        txtNomeCompleto.setText(solicitacao.getNomeCompleto());
        dpDataNascimento.setValue(solicitacao.getDataNascimento());
        txtNaturalidade.setText(solicitacao.getNaturalidade());
        txtNacionalidadeAtual.setText(solicitacao.getNacionalidadeAtual());
        cbEstadoCivil.setValue(solicitacao.getEstadoCivil());
        txtNumeroPassaporte.setText(solicitacao.getNumeroPassaporte());
        txtEmitidoEm.setText(solicitacao.getEmitidoEm());
        dpEmitidoAos.setValue(solicitacao.getEmitidoAos());
        dpValidadeAte.setValue(solicitacao.getValidadeAte());
        txtEmpregadorEscola.setText(solicitacao.getEmpregadorEscola());
        txtCargoQueOcupa.setText(solicitacao.getCargoQueOcupa());
        txtLocalTrabalho.setText(solicitacao.getLocalTrabalho());
        txtResidenciaAtual.setText(solicitacao.getResidenciaAtual());
        txtTelefone.setText(solicitacao.getTelefone());
        txtEmail.setText(solicitacao.getEmail());
        txtMotivoViagem.setText(solicitacao.getMotivoViagem());
        txtPessoaResponsavel.setText(solicitacao.getPessoaResponsavelAngola());
        txtEnderecoAngola.setText(solicitacao.getEnderecoAngola());
        txtNomePai.setText(solicitacao.getNomePai());
        txtNacionalidadePai.setText(solicitacao.getNacionalidadePai());
        txtNomeMae.setText(solicitacao.getNomeMae());
        txtNacionalidadeMae.setText(solicitacao.getNacionalidadeMae());
        txtPaisDestino.setText(solicitacao.getPaisDestinoTransito());
        if (solicitacao.getTransitoTemPermissao() != null && solicitacao.getTransitoTemPermissao()) {
            rbTransitoTemPermissaoSim.setSelected(true);
        } else {
            rbTransitoTemPermissaoNao.setSelected(true);
        }
        txtNumeroPermissaoTransito.setText(solicitacao.getNumeroPermissaoTransito());
        dpTransitoValidoDe.setValue(solicitacao.getTransitoPermissaoValidoDe());
        dpTransitoValidoAte.setValue(solicitacao.getTransitoPermissaoValidoAte());
        txtInstituicaoTrabalho.setText(solicitacao.getInstituicaoTrabalhoContactar());
        txtEnderecoTrabalho.setText(solicitacao.getEnderecoInstituicaoTrabalho());
        txtFuncaoTrabalho.setText(solicitacao.getFuncaoTrabalho());
        dpContratoInicio.setValue(solicitacao.getDataInicioContrato());
        dpContratoFim.setValue(solicitacao.getDataFimContrato());
        txtRazoesResidencia.setText(solicitacao.getRazoesResidencia());
        if ("Temporário".equals(solicitacao.getStatusResidencia())) {
            rbResidenciaTemporario.setSelected(true);
        } else {
            rbResidenciaPermanente.setSelected(true);
        }
        if (solicitacao.getResidenciaComFamilia() != null && solicitacao.getResidenciaComFamilia()) {
            rbResidenciaComFamiliaSim.setSelected(true);
        } else {
            rbResidenciaComFamiliaNao.setSelected(true);
        }
        txtMeiosSubsistencia.setText(solicitacao.getMeiosSubsistencia());
        txtEnderecoResidenciaAngola.setText(solicitacao.getEnderecoResidenciaAngola());
        if (solicitacao.getViagensAnterioresAngola() != null && solicitacao.getViagensAnterioresAngola()) {
            rbViagensAnterioresSim.setSelected(true);
        } else {
            rbViagensAnterioresNao.setSelected(true);
        }
        dpUltimaVisita.setValue(solicitacao.getUltimaVisitaAngola());
        if (solicitacao.getTemCartaoResidente() != null && solicitacao.getTemCartaoResidente()) {
            rbTemCartaoResidenteSim.setSelected(true);
        } else {
            rbTemCartaoResidenteNao.setSelected(true);
        }
        if (solicitacao.getTeveVistoTrabalho() != null && solicitacao.getTeveVistoTrabalho()) {
            rbTeveVistoTrabalhoSim.setSelected(true);
        } else {
            rbTeveVistoTrabalhoNao.setSelected(true);
        }
        if (solicitacao.getEntradaRecusada() != null && solicitacao.getEntradaRecusada()) {
            rbEntradaRecusadaSim.setSelected(true);
        } else {
            rbEntradaRecusadaNao.setSelected(true);
        }
        atualizarSecoesPorTipoVisto(solicitacao.getTipoVisto());
    }
}