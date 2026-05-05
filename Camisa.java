java/**
 * Classe Camisa
 * Representa as camisas esportivas do catálogo da Sublime Mais.
 * Herda modelo e cor de Uniforme e especializa calcularPreco()
 * com base no tipo de gola e tipo de manga.
 *
 * Regras de preço:
 *   Preço base:            R$ 35,00
 *   Acréscimo Polo:        R$  5,00
 *   Acréscimo Manga Longa: R$  8,00
 *   Desconto Regata:      -R$  3,00
 */
public class Camisa extends Uniforme {

    private static final double PRECO_BASE = 35.00;

    private TipoGola  tipoGola;
    private TipoManga tipoManga;

    public Camisa(String modelo, String cor, TipoGola tipoGola, TipoManga tipoManga) {
        super(modelo, cor);
        this.tipoGola  = tipoGola;
        this.tipoManga = tipoManga;
    }

    @Override
    public double calcularPreco() {
        double preco = PRECO_BASE;

        if (tipoGola == TipoGola.POLO) {
            preco += 5.00;
        }

        switch (tipoManga) {
            case LONGA:
                preco += 8.00;
                break;
            case REGATA:
                preco -= 3.00;
                break;
            case CURTA:
            default:
                break;
        }

        return preco;
    }

    public TipoGola  getTipoGola()  { return tipoGola;  }
    public TipoManga getTipoManga() { return tipoManga; }

    @Override
    public String toString() {
        return super.toString()
               + " | Gola: " + tipoGola
               + " | Manga: " + tipoManga
               + String.format(" | Preço unit.: R$ %.2f", calcularPreco());
    }
}