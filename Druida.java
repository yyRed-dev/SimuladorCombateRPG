public class Druida extends Personagem {

    private Magia truque;

    public Druida() {
        super("Druida",20,13,
        2,new Arma("Espada Curta",6));

        truque = new Magia("Cuspe Acido",2,6);
    }

    public void usarTruque(Personagem alvo) {
        int dano = truque.causarDano();
        alvo.hp -= dano;

        System.out.println("Cuspe Acido!");
        System.out.println("Dano: " + dano);
    }

    @Override
    public void usarAcao(Personagem alvo) {
        atacar(alvo);
    }
}