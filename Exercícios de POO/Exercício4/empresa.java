package Exercício4;

import java.awt.List;
import java.util.ArrayList;

public class empresa {
	public static void main (String [] Args) {
		
		// gerentes
		ArrayList<gerente> gerentes = new ArrayList<>();
		gerente gerente1 = new gerente("joao", 2000);
		gerentes.add(gerente1);
		
		//vendedores
		ArrayList<vendedor> vendedores = new ArrayList<>();
		vendedor vendedor1 = new vendedor("jakson", 3000);
		vendedores.add(vendedor1);
		
		// gerentes
		for (gerente g : gerentes) {
			System.out.println( g.toString());
		}		
		
		//vendedores
		for (vendedor v : vendedores) {
			System.out.println(v.toString());
		}
		
	}
}
