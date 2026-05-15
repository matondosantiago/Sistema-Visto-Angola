package vistoangola;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

public class PaginaLogin {
    
    private Runnable onLoginSucesso;

    public void setOnLoginSucesso(Runnable acao) {
        this.onLoginSucesso = acao;
    }

    public VBox criarConteudo() {
        // Layout Principal
        VBox root = new VBox(0); // Espaçamento 0 para controlar via padding interno
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #f0f2f5;"); // Fundo cinza claro moderno

        // Card de Login (Efeito de elevação)
        VBox card = new VBox(20);
        card.setMaxWidth(350);
        card.setPadding(new Insets(40));
        card.setAlignment(Pos.CENTER);
        card.setStyle("-fx-background-color: white; -fx-background-radius: 10;");
        
        // Sombra suave para o "Card"
        DropShadow sombra = new DropShadow();
        sombra.setRadius(15);
        sombra.setColor(Color.rgb(0, 0, 0, 0.1));
        card.setEffect(sombra);

        // Cabeçalho do Card
        Text titulo = new Text("SGV - ANGOLA");
        titulo.setFont(Font.font("System", FontWeight.BOLD, 22));
        titulo.setFill(Color.web("#2c3e50"));

        Text subTitulo = new Text("Sistema de Gestão de Vistos");
        subTitulo.setFont(Font.font("System", FontWeight.NORMAL, 14));
        subTitulo.setFill(Color.GRAY);

        // Campos de Entrada
        VBox campos = new VBox(10);
        
        Label lblUser = new Label("Utilizador");
        lblUser.setStyle("-fx-font-weight: bold;");
        TextField txtUsuario = new TextField();
        txtUsuario.setPromptText("Digite seu usuário");
        txtUsuario.setPrefHeight(40);
        txtUsuario.setStyle("-fx-background-radius: 5;");

        Label lblSenha = new Label("Palavra-passe");
        lblSenha.setStyle("-fx-font-weight: bold;");
        PasswordField txtSenha = new PasswordField();
        txtSenha.setPromptText("••••••••");
        txtSenha.setPrefHeight(40);
        txtSenha.setStyle("-fx-background-radius: 5;");

        campos.getChildren().addAll(lblUser, txtUsuario, lblSenha, txtSenha);

        // Botão Entrar
        Button btnEntrar = new Button("ACESSAR SISTEMA");
        btnEntrar.setPrefWidth(Double.MAX_VALUE);
        btnEntrar.setPrefHeight(45);
        btnEntrar.setCursor(javafx.scene.Cursor.HAND);
        // Estilo simulando botão moderno
        btnEntrar.setStyle("-fx-background-color: #2c3e50; -fx-text-fill: white; " +
                          "-fx-font-weight: bold; -fx-background-radius: 5;");
        btnEntrar.setDefaultButton(true);
        
        // Efeito Hover no botão
        btnEntrar.setOnMouseEntered(e -> btnEntrar.setStyle("-fx-background-color: #34495e; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 5;"));
        btnEntrar.setOnMouseExited(e -> btnEntrar.setStyle("-fx-background-color: #2c3e50; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 5;"));

        Label lbMensagem = new Label();
        lbMensagem.setWrapText(true);

        // Lógica de Autenticação
        btnEntrar.setOnAction(e -> {
            if (txtUsuario.getText().equals("admin") && txtSenha.getText().equals("123")) {
                if (onLoginSucesso != null) onLoginSucesso.run();
            } else {
                lbMensagem.setText("Credenciais inválidas. Tente novamente.");
                lbMensagem.setTextFill(Color.RED);
                // Pequeno "shake" visual ou feedback de erro pode ser adicionado aqui
            }
        });

        card.getChildren().addAll(titulo, subTitulo, campos, btnEntrar, lbMensagem);
        root.getChildren().add(card);
        
        return root;
    }
}