package Desafios.desafio04;

public enum TipoHabilidade {
    TAIJUTSU("Taijutsu"),
    NINJUTSU("Ninjutsu"),
    GENJUTSU("Genjutsu"),
    KATON("Katon"),
    RINNEGAN("Rinnegan");

    private String descricao;

    TipoHabilidade(String descricao){
        this.descricao = descricao;
    }

}
