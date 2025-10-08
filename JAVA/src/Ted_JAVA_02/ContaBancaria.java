package Ted_JAVA_02;

public class ContaBancaria {
    private int numeroDaConta;
    private String titular;
    private double saldo;

    //Construtor
    public ContaBancaria(int numeroDaConta, String titular, double saldo){
        this.numeroDaConta = numeroDaConta;
        this.titular = titular;
        this.saldo = saldo;
    }

    public int getNumeroDaConta() {
        return numeroDaConta;
    }

    public void setNumeroDaConta(int numeroDaConta) {
        this.numeroDaConta = numeroDaConta;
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

    // Metodo para consultar saldo :
    public double consultarSaldo(){
        return saldo;
    }
    //Metodo para depositar:
    public void depositar(double valor){
        if (valor > 0){
            saldo += valor;
            System.out.println("O deposito no valor de " + valor + " foi efetuado com sucesso ! ");
        }else {
            System.out.println("Valor informado invalido");
        }
    }
    //Metodo para Sacar :
    public void sacar(double valor){
        if (valor > 0 && valor <= saldo){
            saldo -= valor;
            System.out.println("O Saque no valor de "+ valor +"Foi efetuado com sucesso!");
        }else {
            System.out.println("Valor informado Invalido ");
        }
    }
    //Metodo para Transferir :
    public void transferir (ContaBancaria destino, double valor){
        if( valor > 0 && valor <= saldo){
            destino.depositar(valor);
            System.out.println("O valor de " + valor + "foi Transferido com Sucesso !");
        }else {
            System.out.println("Valor invalido ");
        }
    }

}
