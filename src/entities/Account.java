package entities;

public class Account {
    private final double TAXA_TRANSACAO = 7.50;
    private String numeroDaConta;
    private String donoDaConta;
    private double saldo;

    public Account (String numeroDaConta, String donoDaConta, double saldo){
        this.numeroDaConta = numeroDaConta;
        this.donoDaConta = donoDaConta;
        this.saldo = saldo;
    }

    public String getNumeroDaConta() {
        return numeroDaConta;
    }

    public String getDonoDaConta() {
        return donoDaConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void sacarDinheiro(double quantidade){
        saldo -= quantidade - TAXA_TRANSACAO;
    }

    public void depositarDinheiro(double quantidade){
        saldo += quantidade - TAXA_TRANSACAO;
    }

    public void mostrarExtrato(){
        System.out.printf("%nNúmero da conta: %s%nTitular da conta: %s%nSaldo atual: %.2f%n", numeroDaConta, donoDaConta, saldo, TAXA_TRANSACAO);
    }

}
