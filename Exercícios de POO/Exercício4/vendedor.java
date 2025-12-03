package Exercício4;

public class vendedor extends funcionario {
	private double comissao = 0.2;

	public vendedor(String nome, double salarioBase) {
		super(nome, salarioBase);
	}

	//metodos
	@Override
	public double calculaSalario() {
		return getSalarioBase()+(getSalarioBase()*this.comissao);
	}
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "vendedor [nome=" + getNome() + ", Salário=" + getSalarioBase() + "]";
	}
	

	//geters and setters

	

	public double getComissao() {
		return comissao;
	}

	public void setComissao(double comissao) {
		this.comissao = comissao;
	}
	
	
	
	
	

	
	
}
