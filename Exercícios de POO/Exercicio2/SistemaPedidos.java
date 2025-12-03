package Exercicio2;

public class SistemaPedidos {
	public static void main (String[]Args) {
		produto p1 = new produto("Hamburguer", 18.50);
		produto p2 = new produto("Refrigerante", 6.00);
		produto p3 = new produto("Batata frita", 12.00);
		
		itemmPedido item1 = new itemmPedido(p1, 2);
		itemmPedido item2 = new itemmPedido(p2, 1);
		itemmPedido item3 = new itemmPedido(p3, 3);
		
		pedido Pedido = new pedido();
		Pedido.adicionarItem(item1);
		Pedido.adicionarItem(item2);
		Pedido.adicionarItem(item3);
		
		Pedido.getItens();
		
		System.out.println(Pedido);
		
		
	}
}
