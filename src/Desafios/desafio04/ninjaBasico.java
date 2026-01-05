package Desafios.desafio04;

public class ninjaBasico implements Ninja{

    String nome;
    int idade;
    String habilidade;

    public ninjaBasico(String nome, int idade, String habilidade){
        this.nome = nome;
        this.idade = idade;
        this.habilidade = habilidade;
    }

    @Override
    public void mostrarInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Habilidade: " + habilidade);
    }

    @Override
    public String executarHabilidade(){
        return "Esse é minha habilidade especial: " + habilidade;
    }
}



