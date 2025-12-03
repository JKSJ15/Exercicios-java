package Exercicio2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class pedido {
	private List<itemmPedido> itens = new ArrayList<>();

	public void adicionarItem(itemmPedido item) {
		itens.add(item);
	}
	public List<itemmPedido> getItens(){
		return itens;
	}
	public double calcularTotal() {
		double total = 0;
		for(itemmPedido item : itens) {
			total += item.calcularSubtotal();
		}
		return total;
	}
	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("Itens do  Pedido:\n");
		for (itemmPedido item : itens) {
			sb.append(item).append("\n");
		}
		
		sb.append("Total: R$").append(calcularTotal());
		return sb.toString();
	}

	
	
	
}
