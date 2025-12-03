package Exercicio3;

public class criarContas {
    public static void main(String[] args) {
    ContaBancaria cont1 = new ContaBancaria(2710, "Jakson", 2000);
    ContaBancaria cont2 = new ContaBancaria(1504, "Pelé", 3000);

    try {
    	cont1.depositar(30.5);
        cont1.sacar(2000);
        cont1.transferir(20, 1504);
        cont2.depositar(496);
	} catch (Exception e) {
		System.out.println("Erro: "+e.getMessage());
	}


    }
}
