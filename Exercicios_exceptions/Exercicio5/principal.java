package Exercicio5;

public class principal {
public static void main(String[] args) {
	usuario u1 = new usuario();
	try {
		u1.logar("adimin", "123");
	} catch (AutenticacaoException e) {
		System.out.println("Erro: "+e.getMessage());
	}
}
}
