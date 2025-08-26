package Exercicio04;

public class Main {
    public static void main(String[] args) {
        Pedido pedido = new Pedido();

        pedido.adicionarItem("Notebook", 1, 3000.0);
        pedido.adicionarItem("Mouse", 2, 50.0);
        pedido.adicionarItem("Teclado", 1, 120.0);

        pedido.removerItem("Mouse");

        System.out.printf("Valor total do pedido: R$ %.2f%n", pedido.valorTotal());
    }
}
