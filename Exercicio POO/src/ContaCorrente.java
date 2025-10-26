public class ContaCorrente extends Conta implements Pagamento {

    public ContaCorrente(String titular, double saldoInicial) {
        super(titular, saldoInicial);
    }

    @Override
    public void processarPagamento(double valor, String modalidade) {
        double taxa = valor * 0.02; // 2% de juros
        double total = valor + taxa;

        if (modalidade.equalsIgnoreCase("Pix") && valor <= 5000 && saldo >= total) {
            saldo -= total;
            System.out.println("Pagamento via Pix de R$ " + valor + " realizado com taxa de R$ " + taxa);
        } else if (modalidade.equalsIgnoreCase("Cartão de Crédito") && valor <= 20000 && saldo >= total) {
            saldo -= total;
            System.out.println("Pagamento via Cartão de Crédito de R$ " + valor + " realizado com taxa de R$ " + taxa);
        } else if (modalidade.equalsIgnoreCase("Boleto") && valor > 0 && saldo >= total) {
            saldo -= total;
            System.out.println("Pagamento via Boleto de R$ " + valor + " realizado com taxa de R$ " + taxa);
        } else {
            System.out.println("Pagamento não autorizado.");
        }
    }
}

