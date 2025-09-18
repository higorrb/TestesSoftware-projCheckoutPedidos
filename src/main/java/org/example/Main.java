package org.example;


public class Main {
    public static void main(String[] args) {
        Pedidos pedido1 = new Pedidos(100, "vestimenta", "sul", 10);
        Cupom cupom1 = new Cupom(true, 0.10, 5, "25/10/2025");

        Pedidos pedido2 = new Pedidos(1000, "vestimenta", "sul", 10);
        Cupom cupom2 = new Cupom(false, 0.10, 100, "25/10/2025");



        PedidosService ps = new PedidosService();

        System.out.println("Pedido com cupom: R$" + ps.RegrasPedido(pedido1, cupom1));
        System.out.println("Pedido sem cupom: R$" + ps.RegrasPedido(pedido2, cupom2));



    }
}
