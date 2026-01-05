package teoria.NivelIntermediario.HerancaEInterface;

public class Main {
    public static void main(String[] args) {
        Uchiha sasuke = new Uchiha();
        sasuke.nome = "Sasuke Uchiha";
        sasuke.idade = 13;
        sasuke.missao = "Chegar até o Orochimaru com a marca da maldição";
        sasuke.nivelDificuldade = "Rank S";
        sasuke.statusMissao = "Concluída";
        sasuke.habilidadeEspecial = "Kekkei Genkai - Sharingan";
        sasuke.mostrarInformacoes();

        System.out.println("\n");

        Haruno sakura = new Haruno();
        sakura.nome = "Sakura Haruno";
        sakura.idade = 18;
        sakura.missao = "Derrotar o Sasori";
        sakura.nivelDificuldade = "Rank S";
        sakura.statusMissao = "Concluido";

        sakura.mostrarInformacoes();
        sakura.AtivarCura();

        System.out.println("\n");

        Sarada sarada = new Sarada();
        sarada.nome = "Sarada Haruno Uchiha";
        sarada.idade = 13;
        sarada.missao = "ganhar o exame chunnin";
        sarada.nivelDificuldade = "Rank C";
        sarada.statusMissao = "Concluido";
        sarada.habilidadeEspecial = "Mangekyou Sharingan";

        sarada.mostrarInformacoes();
        sarada.ativarMangekyouSharingan();
        sarada.ganharExameChunninComUmSoco();
    }
}
