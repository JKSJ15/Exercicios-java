package Exercicio3;

public class ContaBancaria {
    private int numConta;
    private String titular;
    private double saldo;

    public ContaBancaria(int numConta, String titular, double saldo) {
        this.numConta = numConta;
        this.titular = titular;
        this.saldo = saldo;
    }

    public void depositar(double valorDep) throws IllegalArgumentException{
        this.saldo += valorDep;
        if(valorDep<=0) {
        	throw new IllegalArgumentException("Valor inválido!");
        }else {
        System.out.println("Depósito concluído! Seu saldo agora é de " + this.saldo);
        }
        }

    public void sacar(double valorSaq) throws IllegalArgumentException{
        if (valorSaq > this.saldo) {
            throw new IllegalArgumentException("Saldo insuficiente para realizar a ação!");
        }else if(valorSaq <=0) {
        	throw new IllegalArgumentException("Valor inválido!");
        }
        this.saldo -= valorSaq;
        System.out.println("Saque concluído! Seu saldo agora é de " + this.saldo);
    }

    public void transferir(double valorTrans, int numContaDest) throws IllegalArgumentException{
        if (valorTrans > this.saldo) {
            throw new IllegalArgumentException("Saldo insuficiente para realizar a ação!");
        } else if(valorTrans <=0) {
        	throw new IllegalArgumentException("Valor inválido!");
        }
        this.saldo -= valorTrans;
        System.out.println("Transferência concluída para a conta " + numContaDest + "! Seu saldo agora é de " + this.saldo);
    }

    public int getNumConta() {
        return numConta;
    }

    public void setNumConta(int numConta) {
        this.numConta = numConta;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
}
