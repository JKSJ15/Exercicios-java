package Exerciocio1;

import java.awt.List;
import java.util.ArrayList;

public class main {
	public static void main(String[] args) {
		ArrayList<cliente> clientes = new ArrayList();
		
		cliente c1 = new cliente("", 10, "Pele123@gmail.com");
		clientes.add(c1);
		cliente c2 = new cliente("Jakson", 18, "josejakson546@gmail.com");
		clientes.add(c2);
		cliente c3 = new cliente("ç", 120, "@");
		clientes.add(c3);
		
		try {
			for (cliente p : clientes) {
				p.validarCliente(p);
				System.out.println(p.toString());
			}
		}catch (DadoInvalidoException e) {
			System.out.println("Erro na validação: "+e.getMessage());
		}
	}
}
