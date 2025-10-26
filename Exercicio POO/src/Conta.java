public class Conta {
    protected String titular;
    protected double saldo;

    public Conta(String titular, double saldoinicial) {
        this.saldo = saldoinicial;
        this.titular = titular;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Depósito de R$ " + valor + " realizado. Novo saldo: R$ " + saldo);
        } else {
            System.out.println("Valor inválido para depósito.");
        }

    }

    public void sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            System.out.println("Saque de R$ " + valor + " realizado. Saldo restante: R$ " + saldo);
        } else {
            System.out.println("Saldo insuficiente ou valor inválido.");
        }

    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    ///Metodo para transferir :

    public void transferir(Conta destino, double valor) {
        if (valor > 0 && valor <= saldo) {
            this.sacar(valor);
            destino.depositar(valor);
            System.out.println("Transferência de R$ " + valor + " para " + destino.getTitular() + " concluída!");
        } else {
            System.out.println("Transferência não realizada. Verifique o saldo e o valor.");
        }
    }


}