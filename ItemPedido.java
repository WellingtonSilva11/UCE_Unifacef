java/**
 * Classe ItemPedido
 * Representa um item dentro de um pedido na Sublime Mais.
 *
 * Relação com Uniforme: Associação (1 para 1)
 * Relação com Pedido:   Composição (não existe sem o pedido)
 */
public class ItemPedido {

    private Uniforme uniforme;
    private int      quantidade;
    private String   nomeJogador;
    private int      numeroCamisa;

    public ItemPedido(Uniforme uniforme, int quantidade,
                      String nomeJogador, int numeroCamisa) {
        this.uniforme     = uniforme;
        this.quantidade   = quantidade;
        this.nomeJogador  = nomeJogador;
        this.numeroCamisa = numeroCamisa;
    }

    public double calcularSubtotal() {
        return uniforme.calcularPreco() * quantidade;
    }

    public Uniforme getUniforme()     { return uniforme;     }
    public int      getQuantidade()   { return quantidade;   }
    public String   getNomeJogador()  { return nomeJogador;  }
    public int      getNumeroCamisa() { return numeroCamisa; }

    @Override
    public String toString() {
        return String.format("%dx %s | %s #%d | Subtotal: R$ %.2f",
                quantidade, uniforme.getModelo(),
                nomeJogador, numeroCamisa,
                calcularSubtotal());
    }
}