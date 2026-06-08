import java.util.Random;
import java.util.Scanner;

public class Main {
    static Scanner sc;
    public static void main(String[] args) {
        sc = new Scanner(System.in);
        int opcao;
        
        do {
            System.out.println("\n=========================");
            System.out.println("SIMULADOR DE BATALHAS RPG");
            System.out.println("=========================");
            System.out.println("1 - Iniciar Batalha \n2 - Sair");
            opcao = sc.nextInt();

            switch(opcao) {
                case 1:
                    iniciarBatalha();
                    break;
                case 2:
                    System.out.println("Encerrando...");
                    break;
                default:
                    System.out.println("Opcao invalida.");
            }
        } while(opcao != 2);
    }

    private static void iniciarBatalha() {
        Personagem jogador = escolherClasseJogador();
        Personagem inimigo = gerarClasseAleatoria();
        Combate combate = new Combate(jogador,inimigo);
        combate.iniciar();
    }

    private static Personagem escolherClasseJogador() {
        System.out.println("\nEscolha sua classe:");
        System.out.println("1 - Barbaro \n2 - Druida \n3 - Ladino \n4 - Mago \n5 - Ranger");
        int escolha = sc.nextInt();

        switch(escolha) {
            case 1:
                return new Barbaro();
            case 2:
                return new Druida();
            case 3:
                return new Ladino();
            case 4:
                return new Mago();
            case 5:
                return new Ranger();
            default:
                return new Barbaro();
        }
    }

    private static Personagem gerarClasseAleatoria() {
        Random random = new Random();
        int escolha = random.nextInt(5) + 1;

        switch(escolha) {
            case 1:
                return new Barbaro();
            case 2:
                return new Druida();
            case 3:
                return new Ladino();
            case 4:
                return new Mago();
            case 5:
                return new Ranger();
            default:
                return new Barbaro();
        }
    }
}