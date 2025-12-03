package Exercício4;

public class gerente extends funcionario{
	private double bonus=0.15;
	
	//construtor
	public gerente(String nome, double salarioBase) {
		super(nome, salarioBase);
	}


	//metodos
	@Override
	public double calculaSalario() {
	return getSalarioBase()+(getSalarioBase()*this.bonus);
	}
	@Override
	public String toString() {
		return "gerente [nome=" + getNome() + ", Salário=" + getSalarioBase() + "]";
	}


	//geters e setters
	public double getBonus() {
		return bonus;
	}

	public void setBonus(int bonus) {
		this.bonus = bonus;
	}

	
	

}
