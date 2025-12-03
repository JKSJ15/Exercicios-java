package Exercicio5;

import java.util.Objects;

public class usuario {
	private String login = "admin";
	private String senha = "123";
	
	public void logar(String Senha, String Login) throws AutenticacaoException{
		if(!Login.equals(login) || !Senha.equals(senha)) {
			throw new AutenticacaoException("Login ou Senha inválidos!");
		}else {
			System.out.println("Login bem sucedido!");
		}	
	}
}
