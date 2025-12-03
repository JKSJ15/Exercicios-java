package Exercicio3;

public class conta {
	private double saldo;
	
	public conta(double saldoInicial) {
	this.saldo = saldoInicial;	
	}
	
	public void sacar(double valor) throws Exception{
		if(valor<=0) {
			throw new IllegalArgumentException("Valor não pode ser negativo!");
		} else if(valor>saldo) {
			throw new Exception("Saldo insificiente!");
		} else {
			System.out.println("Saque de R$"+valor+", concluído!");
		}
	}
	public void depositar(double valor)throws Exception{
		if(valor<=0) {
			throw new IllegalArgumentException("Valor não pode ser negativo ou nulo!");
		} else {
			System.out.println("depósito de R$"+valor+", concluído!");
		}
	}
	}
