package teoria.NivelIntermediario.Generics;

public class Main {
    public static void main(String[] args) {



        EquipamentosGenericos kunai = new EquipamentosGenericos("Kunai");

        BolsaGenerica<EquipamentosGenericos> bolsaGenerica = new BolsaGenerica<>();
        bolsaGenerica.adicionarEquipamento(kunai);

        System.out.println(bolsaGenerica);


        }
    }

