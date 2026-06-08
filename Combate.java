import java.util.Random;
import java.util.Scanner;

public class Combate {

    private Personagem jogador;
    private Personagem inimigo;

    private Scanner sc = new Scanner(System.in);

    public Combate(Personagem jogador, Personagem inimigo) {
        this.jogador = jogador;
        this.inimigo = inimigo;
    }

    public void iniciar() {
        int rodada = 1;

        System.out.println("\n=========================");
        System.out.println("COMBATE INICIADO");
        System.out.println("=========================");

        System.out.println("Jogador: " + jogador.getNomeClasse());
        System.out.println("Inimigo: " + inimigo.getNomeClasse());

        while(jogador.vivo() && inimigo.vivo()) {
            System.out.println("\n=========================");
            System.out.println("RODADA " + rodada);
            System.out.println("=========================");
            
            mostrarStatus();
            turnoJogador();

            if(!inimigo.vivo()) {
                break;
            }
            turnoInimigo();
            rodada++;
        }
        mostrarResultado();
    }

    private void mostrarStatus() {
        System.out.println("\nHP Jogador: " + jogador.getHp());
        System.out.println("HP Inimigo: " + inimigo.getHp());
    }

    private void turnoJogador() {

        System.out.println("\nSeu turno!");
        if(jogador instanceof Barbaro) {
            System.out.println("1 - Atacar");
            System.out.println("2 - Entrar em Furia");

            int opcao = sc.nextInt();
            Barbaro b = (Barbaro) jogador;

            if(opcao == 2) {
                b.ativarFuria();
            }
            else {
                b.usarAcao(inimigo);
            }
        }

        else if(jogador instanceof Ladino) {
            System.out.println("1 - Atacar");
            System.out.println("2 - Ataque Furtivo");

            int opcao = sc.nextInt();
            Ladino l = (Ladino) jogador;

            if(opcao == 2) {
                l.ataqueFurtivo(inimigo);
            }
            else {
                l.usarAcao(inimigo);
            }
        }

        else if(jogador instanceof Ranger) {
            System.out.println("1 - Atacar");
            System.out.println("2 - Disparo Duplo");

            int opcao = sc.nextInt();
            Ranger r = (Ranger) jogador;

            if(opcao == 2) {
                r.disparoDuplo(inimigo);
            }
            else {
                r.usarAcao(inimigo);
            }
        }

        else if(jogador instanceof Mago) {

            System.out.println("1 - Cajadada");
            System.out.println("2 - Truque");
            System.out.println("3 - Magia");

            int opcao = sc.nextInt();
            Mago m = (Mago) jogador;

            switch(opcao) {
                case 2:
                    m.usarTruque(inimigo);
                    break;
                case 3:
                    m.usarMagia(inimigo);
                    break;
                default:
                    m.usarAcao(inimigo);
            }
        }

        else if(jogador instanceof Druida) {
            System.out.println("1 - Espada");
            System.out.println("2 - Truque");
            int opcao = sc.nextInt();
            Druida d = (Druida) jogador;

            if(opcao == 2) {
                d.usarTruque(inimigo);
            }
            else {
                d.usarAcao(inimigo);
            }
        }
    }

    private void turnoInimigo() {
        System.out.println("\nTurno do inimigo!");
        Random random = new Random();
        int escolha = random.nextInt(3) + 1;

        if(inimigo instanceof Barbaro) {
            Barbaro b = (Barbaro) inimigo;

            if(escolha == 3) {
                b.ativarFuria();
            }
            else {
                b.usarAcao(jogador);
            }
        }
        else if(inimigo instanceof Ladino) {
            Ladino l = (Ladino) inimigo;

            if(escolha == 3) {
                l.ataqueFurtivo(jogador);
            }
            else {
                l.usarAcao(jogador);
            }
        }
        else if(inimigo instanceof Ranger) {
            Ranger r = (Ranger) inimigo;

            if(escolha == 3) {
                r.disparoDuplo(jogador);
            }
            else {
                r.usarAcao(jogador);
            }
        }
        else if(inimigo instanceof Mago) {
            Mago m = (Mago) inimigo;

            if(escolha == 3) {
                m.usarMagia(jogador);
            }
            else if(escolha == 2) {
                m.usarTruque(jogador);
            }
            else {
                m.usarAcao(jogador);
            }
        }
        else if(inimigo instanceof Druida) {
            Druida d = (Druida) inimigo;

            if(escolha == 3) {
                d.usarTruque(jogador);
            }
            else {
                d.usarAcao(jogador);
            }
        }
    }

    private void mostrarResultado() {
        System.out.println("\n=========================");
        System.out.println("FIM DA BATALHA");
        System.out.println("=========================");

        if(jogador.vivo()) {
            System.out.println("Voce venceu!");
        }
        else {
            System.out.println("Voce perdeu!");
        }
    }
}