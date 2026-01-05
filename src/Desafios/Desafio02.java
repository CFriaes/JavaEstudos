package Desafios;
import java.util.Scanner;
    public class Desafio02 {
        public static void main(String[] args) {
            String[] nomesNinjas = new String[5];
            int[] idade = new int[5];
            String[] rank = new String[5];
            int limiteTabela = 0;


            Scanner numero = new Scanner(System.in);
            Scanner letra = new Scanner(System.in);
            byte opcao = 0;

            System.out.println("1. Cadastrar Nome \n 2. Cadastrar Idade \n 3. Cadastrar Ranking \n 4. Listar Ninjas \n 5. Sair \n Selecione uma ação: ");
            opcao = numero.nextByte();
            

            while(opcao != 5){
                    switch(opcao){
                        case 1:
                            int opcao02 = 0;
                            if (limiteTabela < nomesNinjas.length){
                                letra.nextLine();

                                System.out.println("Insira o novo nome: ");
                                String nome = letra.nextLine();
                                nomesNinjas[limiteTabela] = nome;
                                limiteTabela++;

                                System.out.println("Ninja Cadastrado Com Sucesso!");
                                } else {
                                System.out.println("Lista está cheia!");
                            }
                            break;

                    case 2:
                        int indice = -1;
                        if (limiteTabela < idade.length){ //essa primeira estrutura de condição serve para fazermos a checagem
                            System.out.println("Quem precisa ter a idade alterada?");
                            String nome_2 = letra.nextLine();



                            for (int i = 0; i < idade.length; i++) { //esse laço de repetição serve para descobrir qual o indice do nome desejado
                                if(nomesNinjas[i].equalsIgnoreCase(nome_2)){ // Se achar o nome no indice[i], então a variável "indice" passa a receber o valor de "i".
                                    indice = i;
                                    System.out.println("Qual a idade do(a) " + nomesNinjas[indice]);
                                    int nova_idade = numero.nextInt();
                                    idade[indice] = nova_idade;
                                    break;
                                } else {
                                    System.out.println("Nome não encontrado! Escreva de novo.");
                                }
                            }

                            if (indice == -1){
                                System.out.println("Usuário não cadastrado no banco de dados!");
                            }else{
                                System.out.println("Qual a Idade do(a) " + nome_2 + "?");
                                int idade_2 = numero.nextInt();
                                idade[indice] = idade_2;
                            }
                        }
                        break;

                    case 3:
                        if (limiteTabela < rank.length){ //essa primeira estrutura de condição serve para fazermos a vheca
                            System.out.println("Quem precisa ter a idade alterada?");
                            String nome_2 = letra.nextLine();
                            for (int i = 0; i < rank.length; i++) { //esse laço de repetição serve para descobrir qual o indice do nome desejado
                                if(nomesNinjas[i].equalsIgnoreCase(nome_2)){ // Se achar o nome no indice[i], então a variável "indice" passa a receber o valor de "i".
                                    System.out.println("Qual o Rank do(a) " + nomesNinjas[i]);
                                    String novo_rank = letra.nextLine();
                                    rank[i] = novo_rank;
                                    break;
                                }
                            }
                        }
                        break;
                    case 4:
                        for (int i = 0; i < nomesNinjas.length; i++) {

                            System.out.println("Ninja " + i + "----------- " + nomesNinjas[i] + "\n " + idade[i] + "\n" + rank[i]);
                            System.out.println("Ninja " + i + ": " + idade[i]);
                        }
                }
            }
        }
    }
