public class Magia {

    private String nome;
    private int quantidadeDados;
    private int facesDado;

    public Magia(String nome, int quantidadeDados, int facesDado) {
        this.nome = nome;
        this.quantidadeDados = quantidadeDados;
        this.facesDado = facesDado;
    }

    public int causarDano() {
        int dano = 0;
        for(int i = 0; i < quantidadeDados; i++) {
            dano += Dados.rolar(facesDado);
        }
        return dano;
    }

    public String getNome() {
        return nome;
    }
}