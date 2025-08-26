package Exercicio04;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Pedido {

    private List<ItemPedido> itens;

    public Pedido() {
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(String produto, int quantidade, double precoUnitario) {
        itens.add(new ItemPedido(produto, quantidade, precoUnitario));
    }

    public void removerItem(String produto) {
        Iterator<ItemPedido> iterator = itens.iterator();
        while (iterator.hasNext()) {
            ItemPedido item = iterator.next();
            if (item.getProduto().equalsIgnoreCase(produto)) {
                iterator.remove();
                break;
            }
        }
    }

    public double valorTotal() {
        double total = 0;
        for (ItemPedido item : itens) {
            total += item.getQuantidade() * item.getPrecoUnitario();
        }
        return total;
    }

    private class ItemPedido {
        private String produto;
        private int quantidade;
        private double precoUnitario;

        public ItemPedido(String produto, int quantidade, double precoUnitario) {
            this.produto = produto;
            this.quantidade = quantidade;
            this.precoUnitario = precoUnitario;
        }

        public String getProduto() {
            return produto;
        }

        public int getQuantidade() {
            return quantidade;
        }

        public double getPrecoUnitario() {
            return precoUnitario;
        }
    }
}
