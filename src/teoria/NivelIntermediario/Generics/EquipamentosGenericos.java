package teoria.NivelIntermediario.Generics;

public class EquipamentosGenericos {
    private String nomeEquipamento;

    public EquipamentosGenericos(String nomeEquipamento){
        this.nomeEquipamento = nomeEquipamento;
    }

    public String getNomeEquipamento() {
        return nomeEquipamento;
    }

    public void setNomeEquipamento(String nomeEquipamento) {
        this.nomeEquipamento = nomeEquipamento;
    }

    @Override
    public String toString(){
        return nomeEquipamento;
    }
}
