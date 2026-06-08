public abstract class Personagem {

    protected String nomeClasse;
    protected int hp;
    protected int defesa;
    protected int modificador;
    protected Arma arma;

    public Personagem(String nomeClasse, int hp,
                      int defesa, int modificador, Arma arma) {
        this.nomeClasse = nomeClasse;
        this.hp = hp;
        this.defesa = defesa;
        this.modificador = modificador;
        this.arma = arma;
    }

    public abstract void usarAcao(Personagem alvo);

    public void atacar(Personagem alvo) {

        int ataque = Dados.d20() + modificador;
        System.out.println(nomeClasse + " atacou!");
        if(ataque >= alvo.defesa) {

            int dano = Dados.rolar(arma.getDano()) + modificador;
            alvo.hp -= dano;

            if(alvo.hp < 0) {
                alvo.hp = 0;
            }

            System.out.println("Acertou!");
            System.out.println("Dano causado: " + dano);
        }
        else {
            System.out.println("Errou!");
        }
    }

    public boolean vivo() {
        return hp > 0;
    }

    public String getNomeClasse() {
        return nomeClasse;
    }

    public int getHp() {
        return hp;
    }
}