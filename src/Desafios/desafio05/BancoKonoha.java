package Desafios.desafio05;
import java.sql.SQLOutput;
import java.util.Scanner;
public class BancoKonoha {
    public static void main(String[] args) {

        contaCorrente contaCorrente = new contaCorrente(2200.35, "Cauan Azevedo Friaes", TipoConta.CORRENTE);
        contaPoupanca contaPoupanca = new contaPoupanca(15000, "Cauan Azevedo Friaes", TipoConta.POUPANCA);

        System.out.println(contaCorrente);
        Scanner opcao = new Scanner(System.in);
        TipoConta[] tipoConta = TipoConta.values();
        int escolha = 0;
        String usuario_login = "cauan";
        String usuario_senha = "1234";
        String usuario_login_requisicao;
        String usuario_senha_requisicao;
        boolean validado = false;


        System.out.println("Insira o seu login");
        usuario_login_requisicao = opcao.next();
        System.out.println("Insira a sua senha");
        usuario_senha_requisicao = opcao.next();
        do {


            if (usuario_login_requisicao.equals(usuario_login) && usuario_senha_requisicao.equals(usuario_senha)) {
                System.out.println("Dados validados com sucesso!");

                try {
                    Thread.sleep(1500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                while (escolha != 3) {
                    System.out.println("=== BANCO ===");
                    System.out.println("1 - CONTA CORRENTE");
                    System.out.println("2 - CONTA POUPANÇA");
                    System.out.println("3 - SAIR");

                    escolha = opcao.nextInt();

                    switch (escolha) {
                        case 1:
                            menuContaCorrente(opcao, contaCorrente);
                            break;
                        case 2:
                            menuContaPoupanca(opcao, contaPoupanca);
                            break;
                        case 3:
                            System.out.println("Encerrando...");
                            return;
                    }
                }

            } else {
                System.out.println("Login ou senha incorretos.");
            }
        } while (!validado);
    }
        public static void menuContaCorrente (Scanner opcao, contaCorrente contacorrente){
        int opcaoEscolhida = 0;
        double valor_saque_deposito = 0;

        while (opcaoEscolhida != 4) {
            System.out.println("=== CONTA CORRENTE " + contacorrente.nome + " ===");
            System.out.println("1 - DEPOSITAR");
            System.out.println("2 - SACAR");
            System.out.println("3 - VER SALDO");
            System.out.println("4 - VOLTAR AO MENU PRINCIPAL");

            opcaoEscolhida = opcao.nextInt();


            switch(opcaoEscolhida){
                case 1:
                    System.out.println("Qual o valor você quer que seja depositado?");
                    valor_saque_deposito = opcao.nextDouble();
                    try{
                        contacorrente.depositar(valor_saque_deposito);
                    }catch (RuntimeException e){
                        e.getMessage();
                    }
                    break;
                case 2:
                    System.out.println("Qual o valor você quer sacar?");
                    valor_saque_deposito = opcao.nextDouble();
                    try{
                        contacorrente.sacar(valor_saque_deposito);
                    }catch (RuntimeException e){
                        e.getMessage();
                    }
                    break;
                case 3:
                    contacorrente.consultarSaldo();
                    break;
                case 4:
                    System.out.println("Voltando..");
                    return;
                default:
                    System.out.println("Opção Inválida!");

            }

        }


        }

        public static void menuContaPoupanca (Scanner opcao, contaPoupanca contapoupanca) {
            int opcaoEscolhida = 0;
            double valor_saque_deposito = 0;

            while (opcaoEscolhida != 4) {
                System.out.println("=== CONTA CORRENTE " + contapoupanca.nome + " ===");
                System.out.println("1 - DEPOSITAR");
                System.out.println("2 - SACAR");
                System.out.println("3 - VER SALDO");
                System.out.println("4 - VOLTAR AO MENU PRINCIPAL");

                opcaoEscolhida = opcao.nextInt();

                switch (opcaoEscolhida) {
                    case 1:
                        System.out.println("Qual o valor que você quer que seja depositado?");
                        valor_saque_deposito = opcao.nextDouble();

                        try {
                            contapoupanca.depositar(valor_saque_deposito);
                        } catch (RuntimeException e) {
                            e.getMessage();
                        }
                        break;
                    case 2:
                        System.out.println("Qual o valor você quer sacar?");
                        valor_saque_deposito = opcao.nextDouble();
                        try {
                            contapoupanca.sacar(valor_saque_deposito);
                        } catch (RuntimeException e) {
                            e.getMessage();
                        }
                        break;
                    case 3:
                        contapoupanca.consultarSaldo();
                        break;
                    case 4:
                        System.out.println("Voltando...");
                        return;
                    default:
                        System.out.println("Opção Inválida");
                        break;
                }

            }

        }

    }
