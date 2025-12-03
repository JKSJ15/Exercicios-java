package exercicio4;

public class produto {
	private int estoque;
	
	
	public produto(int estoqueInicial) {
		this.estoque = estoqueInicial; 
	}
	
	public void vender(int quantidade) throws EstoqueInsuficienteException{
		if(quantidade > estoque) {
			throw new EstoqueInsuficienteException("Quantidade insuficiente no estoque!");
		}else if(quantidade <=0) {
			throw new IllegalArgumentException("Quantidade inválida!");
		}else {
			int valorpos=estoque-quantidade;
			System.out.println("Venda sucedidada! Estoque pós venda: "+valorpos);
		}
	}
	
	public int getEstoque() {
		return estoque;
	}

	public void setEstoque(int estoque) {
		this.estoque = estoque;
	}
}
