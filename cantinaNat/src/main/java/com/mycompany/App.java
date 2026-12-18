package com.mycompany;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {

    private TextArea txtPedidos = new TextArea();
    private TextArea txtAtendidos = new TextArea();
    private TextField txtNovoPedido = new TextField();
    
    private Button btnOk = new Button("OK");
    private Button btnAtender = new Button("Atender");
    private Button btnLimpar = new Button("Limpar");

    private Cantina cantina = new Cantina();

    @Override
    public void start(Stage stage) {
        stage.setTitle("Cantina da Nat");

        Label lblTitulo = new Label("Cantina da Nat");
        lblTitulo.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        txtPedidos.setEditable(false);
        txtAtendidos.setEditable(false);
        txtPedidos.setPrefSize(200, 200);
        txtAtendidos.setPrefSize(200, 200);

        Label lblPedidos = new Label("Pedidos");
        VBox colPedidos = new VBox(5, lblPedidos, txtPedidos);
        colPedidos.setAlignment(Pos.CENTER);

        Label lblAtendidos = new Label("Atendidos");
        VBox colAtendidos = new VBox(5, lblAtendidos, txtAtendidos);
        colAtendidos.setAlignment(Pos.CENTER);

        HBox areaListas = new HBox(20, colPedidos, colAtendidos);
        areaListas.setAlignment(Pos.CENTER);

        Label lblNovoPedido = new Label("Novo pedido:");
        HBox areaInserir = new HBox(10, lblNovoPedido, txtNovoPedido, btnOk);
        areaInserir.setAlignment(Pos.CENTER);

        btnOk.setOnAction(e -> {
            String nome = txtNovoPedido.getText();
            cantina.adicionarPedido(nome);
            txtNovoPedido.clear();
            atualizarTela();
        });

        btnAtender.setOnAction(e -> {
            cantina.atenderPedido();
            atualizarTela();
        });

        btnLimpar.setOnAction(e -> {
            txtNovoPedido.clear();
        });

        VBox layoutPrincipal = new VBox(15, lblTitulo, areaListas, btnAtender, areaInserir, btnLimpar);
        layoutPrincipal.setAlignment(Pos.CENTER);
        layoutPrincipal.setPadding(new Insets(20));

        Scene scene = new Scene(layoutPrincipal, 600, 500);
        stage.setScene(scene);
        stage.show();
    }

    private void atualizarTela() {
        StringBuilder sbPedidos = new StringBuilder();
        for (String nome : cantina.getPedidosEmAberto()) {
            sbPedidos.append(nome).append("\n"); 
        }
        txtPedidos.setText(sbPedidos.toString());

        StringBuilder sbAtendidos = new StringBuilder();
        for (String nome : cantina.getPedidosAtendidos()) {
            sbAtendidos.append(nome).append("\n"); 
        }
        txtAtendidos.setText(sbAtendidos.toString());
    }

    public static void main(String[] args) {
        launch(args);
    }
}