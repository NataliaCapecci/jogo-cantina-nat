
package com.mycompany;

import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

public class CantinaController {
    @FXML
    private TextField txtNovoPedido;

    @FXML
    private ListView<String> listViewPedidos;

    @FXML
    private ListView<String> listViewAtendidos;

    private Cantina cantina = new Cantina();

    @FXML
    public void initialize() {
        atualizarTela();
    }

    @FXML
    private void aoClicarEmOk() {
        String nome = txtNovoPedido.getText();
        cantina.adicionarPedido(nome);
        txtNovoPedido.clear(); 
        atualizarTela();       
    }

    @FXML
    private void aoClicarEmAtender() {
        cantina.atenderPedido();
        atualizarTela();      
    }

    private void atualizarTela() {
        listViewPedidos.getItems().clear();
        listViewPedidos.getItems().addAll(cantina.getPedidosEmAberto());

        listViewAtendidos.getItems().clear();
        listViewAtendidos.getItems().addAll(cantina.getPedidosAtendidos());
    }
}

