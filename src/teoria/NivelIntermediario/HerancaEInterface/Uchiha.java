package teoria.NivelIntermediario.HerancaEInterface;

//A classe Uchiha está herdando todos os métodos e atributos da classe Ninja;.
public class Uchiha extends Ninja{
    String habilidadeEspecial;

    //não quero que o usuário tenha acesso ao método mostrarHabilidadeEspecial(), por isso coloquei ela como private.
    private String mostrarHabilidadeEspecial(){
        return "Meu nome é " + nome + " e eu sou um usuário do(a) " + habilidadeEspecial;
    }

    @Override //O método mostrarInformações() está sobreescrevendo um método com o mesmo nome na classe Ninja.
    public void mostrarInformacoes(){
        System.out.println("===== Informações do Ninja =====");
        System.out.println("Nome: " + nome );
        System.out.println("Missão: " + missao );
        System.out.println("Dificuldade da Missão: " + nivelDificuldade);
        System.out.println("Status da Missão: " + statusMissao);
        System.out.println(mostrarHabilidadeEspecial());
    }

}
