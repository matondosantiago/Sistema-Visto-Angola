package vistoangola;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.geometry.Pos;

public class PaginaPrincipal extends Application {

    private Stage palcoPrincipal; // Referência global para troca de telas
    private BorderPane root;
    private VBox painelBoasVindas;
    private InterfaceVistoAngola interfaceVisto;

    @Override
    public void start(Stage palcoPrincipal) {
        this.palcoPrincipal = palcoPrincipal;

        // 1. Instancia a lógica de login
        PaginaLogin telaLogin = new PaginaLogin();
        
        // 2. Define a ação de sucesso: Se logar, mostra o sistema
        telaLogin.setOnLoginSucesso(() -> {
            configurarLayoutPrincipal();
        });

        // 3. Exibe a tela de login inicialmente
        Scene cenaLogin = new Scene(telaLogin.criarConteudo(), 400, 450);
        
        // Aplica CSS se disponível
        aplicarCss(cenaLogin);

        palcoPrincipal.setTitle("Login - Sistema de Pedidos de Visto");
        palcoPrincipal.setScene(cenaLogin);
        palcoPrincipal.show();
    }

    // Método que constrói a interface principal após o login
    private void configurarLayoutPrincipal() {
        root = new BorderPane();
        interfaceVisto = new InterfaceVistoAngola(); 

        // Barra de Menu e Home
        root.setTop(criarMenuBar());
        painelBoasVindas = criarPainelHome();
        root.setCenter(painelBoasVindas);

        Scene cenaPrincipal = new Scene(root, 1000, 600);
        aplicarCss(cenaPrincipal);

        palcoPrincipal.setTitle("República de Angola - Sistema de Pedidos de Visto");
        palcoPrincipal.setScene(cenaPrincipal);
        palcoPrincipal.centerOnScreen();
    }

    private MenuBar criarMenuBar() {
        MenuBar menuBar = new MenuBar();

        // Menu Sistema
        Menu menuArquivo = new Menu("Sistema");
        MenuItem itemHome = new MenuItem("Página Inicial");
        MenuItem itemLogout = new MenuItem("Fazer Logout"); // Novo item
        MenuItem itemSair = new MenuItem("Sair");
        
        itemHome.setOnAction(e -> root.setCenter(painelBoasVindas));
        
        // LOGOUT: Reinicia o fluxo do aplicativo
        itemLogout.setOnAction(e -> start(palcoPrincipal));
        
        itemSair.setOnAction(e -> System.exit(0));
        
        menuArquivo.getItems().addAll(itemHome, itemLogout, new SeparatorMenuItem(), itemSair);

        // Menu Vistos
        Menu menuVistos = new Menu("Gestão");
        MenuItem itemFormulario = new MenuItem("Formulário de Vistos");
        itemFormulario.setOnAction(e -> root.setCenter(interfaceVisto.criarConteudo()));
        menuVistos.getItems().add(itemFormulario);

        // Menu Ajuda
        Menu ajuda = new Menu("Ajuda");
        MenuItem sobreSoftware = new MenuItem("Software");
        sobreSoftware.setOnAction(e -> mostrarAlerta("Software", "Software desenvolvido para facilitar o processo de emissão de vistos."));
        
        MenuItem sobreDeveloper = new MenuItem("Sobre os Desenvolvedores");
        sobreDeveloper.setOnAction(e -> mostrarAlerta("Desenvolvedores", "Equipa: Adílson Mário, Anderson Patrocínio, Katiana Luquinda, Nuno Afonso e Matondo Santiago."));
        
        ajuda.getItems().addAll(sobreSoftware, sobreDeveloper);

        menuBar.getMenus().addAll(menuArquivo, menuVistos, ajuda);
        return menuBar;
    }

    private VBox criarPainelHome() {
        VBox centro = new VBox(20);
        centro.setAlignment(Pos.CENTER);
        centro.setStyle("-fx-background-color: white;");

        try {
            Image imagemBrasao = new Image(getClass().getResourceAsStream("imagemBrasao.jpg"));
            ImageView viewBrasao = new ImageView(imagemBrasao);
            viewBrasao.setFitHeight(200);
            viewBrasao.setPreserveRatio(true);
            centro.getChildren().add(viewBrasao);
        } catch (Exception e) {
            centro.getChildren().add(new Label("[Brasão de Angola]"));
        }

        Label lbTitulo = new Label("SISTEMA DE GESTÃO DE VISTOS");
        lbTitulo.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");
        
        Label lbSubtitulo = new Label("República de Angola\nMinistério das Relações Exteriores");
        lbSubtitulo.setStyle("-fx-text-alignment: center; -fx-text-fill: #7f8c8d; -fx-font-size: 16px;");

        centro.getChildren().addAll(lbTitulo, lbSubtitulo);
        return centro;
    }

    // Helper para reduzir repetição de código nos alertas
    private void mostrarAlerta(String titulo, String conteudo) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(conteudo);
        try {
            alert.getDialogPane().getStylesheets().add(getClass().getResource("estilo.css").toExternalForm());
        } catch (Exception ignore) {}
        alert.show();
    }

    private void aplicarCss(Scene cena) {
        try {
            cena.getStylesheets().add(getClass().getResource("estilo.css").toExternalForm());
        } catch (Exception e) {
            System.out.println("Aviso: estilo.css não encontrado.");
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}