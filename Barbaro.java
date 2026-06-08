public class Barbaro extends Personagem {

    private boolean furia = false;

    public Barbaro() {
        super("Barbaro",32,12,
        2,new Arma("Acha",12)
        );
    }

    public void ativarFuria() {
        furia = true;
        System.out.println("Furia ativada!");
    }

    @Override
    public void usarAcao(Personagem alvo) {

        if(furia) {
            int dano = Dados.rolar(arma.getDano()) + modificador + 2;
            alvo.hp -= dano;

            System.out.println("Ataque em furia!");
            System.out.println("Dano: " + dano);

            furia = false;
        }
        else {
            atacar(alvo);
        }
    }
}