package Desafios.desafio04;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner letra = new Scanner(System.in);
        Scanner num = new Scanner(System.in);

        byte escolha;
        String nome;
        byte idade;
        String habilidade;
        TipoHabilidade[] habilidade_tipo = TipoHabilidade.values();
        TipoHabilidade habilidade_escolhida = null;
        

        
        System.out.println("Qual o seu nome?");
        nome = letra.next();
        letra = new Scanner(System.in); //Resetando o Scanner sem dar o close. Com o close o Scanner não pode ser iniciado novamente utilizando o system.in

        System.out.println("Qual a sua idade?");
        idade = num.nextByte();

        System.out.println("Qual a sua habilidade especial?");
        habilidade = letra.next();

        System.out.println("Qual a sua especialidade? ");
        for (int i = 0; i < habilidade_tipo.length; i++) {
            System.out.println(i + 1 + " - " + habilidade_tipo[i]);
        }

        escolha = num.nextByte();
        switch(escolha){
            case 1: habilidade_escolhida = TipoHabilidade.TAIJUTSU;
                break;
            case 2: habilidade_escolhida = TipoHabilidade.NINJUTSU;
                break;
            case 3: habilidade_escolhida = TipoHabilidade.GENJUTSU;
                break;
            case 4: habilidade_escolhida = TipoHabilidade.KATON;
                break;
            case 5: habilidade_escolhida = TipoHabilidade.RINNEGAN;
                break;
            default:
                System.out.println("Opção Invalida.");
                break;
        }

        //tinha que passar um argumento do tipo enum como atributo.
        ninjaAvancado ninja = new ninjaAvancado(nome, idade, habilidade, habilidade_escolhida);
        ninja.mostrarInformacoes();
        ninja.executarHabilidade();
    }
}

