public class ContaEmpresarial extends Conta implements Pagamento {

    public ContaEmpresarial(String titular, double saldoInicial) {
        super(titular, saldoInicial);
    }

    @Override
    public void processarPagamento(double valor, String modalidade) {
        double taxa = valor * 0.05; // 5% de juros
        double total = valor + taxa;

        if (modalidade.equalsIgnoreCase("Pix") && valor <= 5000 && saldo >= total) {
            saldo -= total;
            System.out.println("Pagamento via Pix (Empresarial) de R$ " + valor + " realizado com taxa de R$ " + taxa);
        } else if (modalidade.equalsIgnoreCase("Cartão de Crédito") && valor <= 20000 && saldo >= total) {
            saldo -= total;
            System.out.println("Pagamento via Cartão de Crédito (Empresarial) de R$ " + valor + " realizado com taxa de R$ " + taxa);
        } else if (modalidade.equalsIgnoreCase("Boleto") && valor > 0 && saldo >= total) {
            saldo -= total;
            System.out.println("Pagamento via Boleto (Empresarial) de R$ " + valor + " realizado com taxa de R$ " + taxa);
        } else {
            System.out.println("Pagamento não autorizado (Empresarial).");
        }
    }
}
