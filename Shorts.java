java/**
 * Classe Shorts
 * Representa os shorts esportivos do catálogo da Sublime Mais.
 * Herda modelo e cor de Uniforme e especializa calcularPreco()
 * com sua própria lógica (preço base + acréscimo por tamanho).
 *
 * Regras de preço:
 *   Preço base:       R$ 30,00
 *   Tamanho GG/GGG:  +R$  5,00
 */
public class Shorts extends Uniforme {

    private static final double PRECO_BASE = 30.00;

    private String tamanho;

    public Shorts(String modelo, String cor, String tamanho) {
        super(modelo, cor);
        this.tamanho = tamanho;
    }

    @Override
    public double calcularPreco() {
        double preco = PRECO_BASE;

        if (tamanho.equalsIgnoreCase("GG") || tamanho.equalsIgnoreCase("GGG")) {
            preco += 5.00;
        }

        return preco;
    }

    public String getTamanho() { return tamanho; }

    @Override
    public String toString() {
        return super.toString()
               + " | Tamanho: " + tamanho
               + String.format(" | Preço unit.: R$ %.2f", calcularPreco());
    }
}