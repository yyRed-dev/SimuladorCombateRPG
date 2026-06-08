public class Ranger extends Personagem {

    public Ranger() {
        super("Ranger",22,16,
        3,new Arma("Arco",6)
        );
    }

    public void disparoDuplo(Personagem alvo) {
        atacar(alvo);
        if(alvo.vivo()) {
            atacar(alvo);
        }
    }

    @Override
    public void usarAcao(Personagem alvo) {
        atacar(alvo);
    }
}