public class Pagamento {

    public void pagar(double valor, double saldo) throws Exception {
        if (valor <= 0) {
            throw new Exception("Valor deve ser positivo!");
        } else if (valor > saldo) {
            throw new Exception("Saldo insuficiente!");
        } else {
            System.out.println("Pagamento aprovado!");
        }
    }
}
