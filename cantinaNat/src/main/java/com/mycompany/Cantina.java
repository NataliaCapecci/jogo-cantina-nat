
package com.mycompany;
import java.util.ArrayList;

public class Cantina {
    private ArrayList<String> pedidosEmAberto = new ArrayList<>();
    private ArrayList<String> pedidosAtendidos = new ArrayList<>();

    public void adicionarPedido(String nome) {
        if (nome != null && !nome.trim().isEmpty()) {
            pedidosEmAberto.add(nome.trim());
        }
    }

    public void atenderPedido() {
        if (!pedidosEmAberto.isEmpty()) {
            String clientePronto = pedidosEmAberto.remove(0);
            pedidosAtendidos.add(clientePronto);
        }
    }

    public ArrayList<String> getPedidosEmAberto() {
        return pedidosEmAberto;
    }

    public ArrayList<String> getPedidosAtendidos() {
        return pedidosAtendidos;
    }
}

