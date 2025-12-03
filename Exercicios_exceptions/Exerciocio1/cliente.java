package Exerciocio1;

public class cliente {
	private String nome;
	private int idade;
	private String email;
	
	public cliente(String nome, int idade, String email) {
		this.nome = nome;
		this.idade = idade;
		this.email = email;
	}
	
public void validarCliente(cliente c) throws DadoInvalidoException{
	if(nome.trim().isEmpty()) {
		throw new DadoInvalidoException("Nome inválido!");
	}
	if(idade<0 || idade>120) {
		throw new DadoInvalidoException("Idade inválida!");
	}
	if(!email.contains("@") || email.trim().isEmpty()) {
		throw new DadoInvalidoException("Email inválido!");
	}
	}

@Override
public String toString() {
	return "cliente [nome=" + nome + ", idade=" + idade + ", email=" + email + "]";
}


public String getNome() {
	return nome;
}

public void setNome(String nome) {
	this.nome = nome;
}

public int getIdade() {
	return idade;
}

public void setIdade(int idade) {
	this.idade = idade;
}

public String getEmail() {
	return email;
}

public void setEmail(String email) {
	this.email = email;
}


	
	
	
	
	
	
}
