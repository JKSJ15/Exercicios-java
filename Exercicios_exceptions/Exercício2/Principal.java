public class Principal {
    public static void main(String[] args) {
        Pagamento p1 = new Pagamento();

        try {
            p1.pagar(50, 300);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
