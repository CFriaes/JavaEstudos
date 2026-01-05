package Desafios.desafio05;

public abstract class contaBancaria implements Conta{
    double saldo;
    String nome;
    TipoConta tipoConta;

    public contaBancaria(double saldo){
        this.saldo = saldo;
    }

    //sobrecarga de construtor(conta nova)
    public contaBancaria(){
        this.saldo = 0.0;
    }
    //construtor
    public contaBancaria(double saldo, String nome, TipoConta tipoConta){
        this.saldo = saldo;
        this.nome = nome;
        this.tipoConta = tipoConta;
    }


    @Override
    public double consultarSaldo() {
        return saldo;
    }

    @Override
    public double depositar(double valor) {
        if (valor <= 0){
            throw new RuntimeException("Valor inválido! Por favor insira um valor válido.");
        }else {
        return saldo + valor;
        }
    }
    @Override
    public double sacar (double valor) {
        if (valor <= 0) {
            throw new RuntimeException("Valor inválido!");
        } else if (valor > saldo) {
            throw new RuntimeException("Valor excede o seu saldo total. Insira um valor válido.");
        }else {
            double valorSaldoRestante = saldo - valor;
            System.out.println("Valor a ser sacado: " + valor);
            return valorSaldoRestante   ;
        }

    }

}
