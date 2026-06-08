public class Mago extends Personagem {

    private Magia truque;
    private Magia magia;

    public Mago() {
        super("Mago",18,13,
        3,new Arma("Cajado",4));

        truque = new Magia("Raio Congelante",1,8);

        magia = new Magia("Bola de Fogo",3,6);
    }

    public void usarTruque(Personagem alvo) {
        int dano = truque.causarDano();
        alvo.hp -= dano;

        System.out.println(truque.getNome());
        System.out.println("Dano: " + dano);
    }

    public void usarMagia(Personagem alvo) {
        int dano = magia.causarDano();
        alvo.hp -= dano;

        System.out.println(magia.getNome());
        System.out.println("Dano: " + dano);
    }

    @Override
    public void usarAcao(Personagem alvo) {
        atacar(alvo);
    }
}