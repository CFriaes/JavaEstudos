package Desafios.desafio05;

public class contaPoupanca extends contaBancaria{

    public contaPoupanca(double saldo, String nome, TipoConta tipoConta){

        super(saldo, nome, tipoConta);
    }

    public contaPoupanca(){
    }

    @Override
    public double depositar(double valor) {
        double taxa_deposito = valor * 0.01;

        if(valor <= 0) {
            throw new RuntimeException("Valor inválido.");
        }

        System.out.print("Valor depositado: ");
        return taxa_deposito + valor;
    }
}
