package Exercício4;

public class funcionario {
	private String nome;
	private double salarioBase;
	
	//construtor
	
	public funcionario(String nome, double salarioBase) {
		this.nome = nome;
		this.salarioBase = salarioBase;
	}
	
	//metodos
	public double calculaSalario() {
		return this.salarioBase;
	}
	@Override
	public String toString() {
		return "funcionario [nome=" + nome + ", salarioBase=" + salarioBase + "]";
	}
	
	// getters and setters
	
	

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public double getSalarioBase() {
		return salarioBase;
	}

	public void setSalarioBase(double salarioBase) {
		this.salarioBase = salarioBase;
	}
	
}
