package Exercicio3;

public class principal {
public static void main(String[] args) {
	conta c1 = new conta(2000);
	
	try {
		c1.depositar(200);
		c1.sacar(40000);
	} catch (Exception e) {
		System.out.println("Erro: "+e.getMessage());
	}
}
}
