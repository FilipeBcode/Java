public class Main {
    public static void main(String[] args) {
        ContaCorrente conta1 = new ContaCorrente("Filipe", 10000);
        ContaEmpresarial conta2 = new ContaEmpresarial("Fernanda", 50000);

        System.out.println("=== SALDOS INICIAIS ===");
        System.out.println(conta1.getTitular() + ": R$ " + conta1.getSaldo());
        System.out.println(conta2.getTitular() + ": R$ " + conta2.getSaldo());

        // Transferência
        conta1.transferir(conta2, 2000);

        // Pagamento
        conta1.processarPagamento(3000, "Pix");
        conta2.processarPagamento(8000, "Cartão de Crédito");

        System.out.println("\n=== SALDOS FINAIS ===");
        System.out.println(conta1.getTitular() + ": R$ " + conta1.getSaldo());
        System.out.println(conta2.getTitular() + ": R$ " + conta2.getSaldo());
    }
}
