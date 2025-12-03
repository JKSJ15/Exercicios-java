package Exercicio2;

public class itemmPedido{
	private produto produto;
	private int quantidade;
	
	public itemmPedido(produto produto, int quantidade) {
		this.produto = produto;
		this.quantidade = quantidade;
	}
	
	public double calcularSubtotal() {
	return produto.getPreco() * quantidade;
	}

	public produto getProduto() {
		return produto;
	}

	public void setProduto(produto produto) {
		this.produto = produto;
	}

	public int getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(int quantidade) {
		this.quantidade = quantidade;
	}

	@Override
	public String toString() {
		return produto.getNome() + " = R$ " + calcularSubtotal();
	}
	
	
	
}
