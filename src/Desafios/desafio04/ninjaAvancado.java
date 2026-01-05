package Desafios.desafio04;

public class ninjaAvancado extends ninjaBasico implements Ninja{

    TipoHabilidade especialidade;

    public ninjaAvancado(String nome, int idade, String habilidade, TipoHabilidade especialidade){
        super(nome, idade, habilidade);
        this.especialidade = especialidade;
    }

    @Override
    public void mostrarInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Habilidade: " + habilidade);
        System.out.println("Especialidade de Combate: " + especialidade);
    }

}
