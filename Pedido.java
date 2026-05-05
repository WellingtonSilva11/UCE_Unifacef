javaimport java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe Pedido
 * Entidade central do sistema da Sublime Mais.
 *
 * Relação com ItemPedido: Composição (losango preenchido)
 * Relação com Cliente:    Agregação  (losango aberto, 0..*)
 * Relação com Orcamento:  Associação (1 para 1)
 */
public class Pedido {

    private static int contador = 1;

    private int              id;
    private int              quantidade;
    private double           precoTotal;
    private String           status;
    private LocalDate        dataPedido;
    private List<ItemPedido> itens;

    public Pedido() {
        this.id         = contador++;
        this.itens      = new ArrayList<>();
        this.dataPedido = LocalDate.now();
        this.status     = "AGUARDANDO_APROVACAO";
        this.quantidade = 0;
        this.precoTotal = 0.0;
    }

    public void adicionarItem(ItemPedido item) {
        itens.add(item);
        this.quantidade += item.getQuantidade();
    }

    public double calcularTotal() {
        double total = 0.0;
        for (ItemPedido item : itens) {
            total += item.calcularSubtotal();
        }
        return total;
    }

    public void aprovar()   { this.status = "EM_PRODUCAO";          }
    public void finalizar() { this.status = "PRONTO_PARA_RETIRADA"; }
    public void cancelar()  { this.status = "CANCELADO";            }

    public int               getId()         { return id;         }
    public int               getQuantidade() { return quantidade; }
    public double            getPrecoTotal() { return precoTotal; }
    public String            getStatus()     { return status;     }
    public LocalDate         getDataPedido() { return dataPedido; }
    public List<ItemPedido>  getItens()      { return itens;      }

    public void setPrecoTotal(double precoTotal) {
        this.precoTotal = precoTotal;
    }

    @Override
    public String toString() {
        return String.format("Pedido #%d | Data: %s | Qtd total: %d peças | Status: %s",
                id, dataPedido, quantidade, status);
    }
}