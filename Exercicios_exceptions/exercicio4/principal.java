package exercicio4;

public class principal {
	public static void main(String[] args) {
		produto p1 = new produto(2000);
		
		try {
			p1.vender(30);
		} catch (Exception e) {
			System.out.println("Erro: "+e.getMessage());
		}
	}
}
