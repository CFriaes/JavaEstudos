package teoria.NivelIntermediario.HerancaEInterface;


//A classe Sarada herda os atributos e métodos de Uchiha, que por sua vez,
// herda de Ninja.
public class Sarada extends Uchiha implements HarunoUchiha{

    //implementação dos métodos da interface HarunoUchiha.
    @Override
    public void ativarMangekyouSharingan() {
        System.out.println("Mangekyou ativado. AMATERASU!");
    }

    @Override
    public void ganharExameChunninComUmSoco() {
        System.out.println("Gnehi o exame chunnin com um soco só!");
    }
}
