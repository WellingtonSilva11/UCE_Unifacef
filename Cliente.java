javaimport java.util.ArrayList;
import java.util.List;

/**
 * Classe Cliente
 * Representa o cliente da Sublime Mais.
 *
 * Relação com Pedido: Agregação (0..*)
 *   O cliente pode ter zero ou mais pedidos.
 *   O cliente existe independentemente dos pedidos.
 */
public class Cliente {

    private String       nome;
    private String       telefone;
    private List<Pedido> pedidos;

    public Cliente(String nome, String telefone) {
        this.nome     = nome;
        this.telefone = telefone;
        this.pedidos  = new ArrayList<>();
    }

    public void adicionarPedido(Pedido pedido) {
        pedidos.add(pedido);
        System.out.println("Pedido #" + pedido.getId()
                + " adicionado ao histórico de " + nome + ".");
    }

    public String       getNome()     { return nome;     }
    public String       getTelefone() { return telefone; }
    public List<Pedido> getPedidos()  { return pedidos;  }

    @Override
    public String toString() {
        return "Cliente: " + nome + " | Tel: " + telefone
               + " | Pedidos realizados: " + pedidos.size();
    }
}