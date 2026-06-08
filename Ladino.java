public class Ladino extends Personagem {

    public Ladino() {
        super("Ladino", 25,15,
        3,new Arma("Rapieira",8)
        );
    }

    public void ataqueFurtivo(Personagem alvo) {

        int dano =
                Dados.rolar(arma.getDano())
                + Dados.d6()
                + Dados.d6();

        alvo.hp -= dano;

        System.out.println("Ataque furtivo!");
        System.out.println("Dano: " + dano);
    }

    @Override
    public void usarAcao(Personagem alvo) {
        atacar(alvo);
    }
}