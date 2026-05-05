java/**
 * Classe Main
 * Demonstra o funcionamento completo do sistema da Sublime Mais,
 * simulando o fluxo de um pedido do início ao orçamento final.
 */
public class Main {

    public static void main(String[] args) {

        // --- Criando produtos do catálogo (Uniforme é abstrata: instancia subclasses) ---
        Camisa camisaBasica = new Camisa(
                "Futebol Clássico", "Azul",
                TipoGola.REDONDA, TipoManga.CURTA);

        Camisa camisaPremium = new Camisa(
                "Futebol Premium", "Vermelho",
                TipoGola.POLO, TipoManga.LONGA);

        Shorts shortsBasico = new Shorts(
                "Shorts Esportivo", "Preto", "G");

        // Polimorfismo: tratando subclasses pelo tipo da superclasse
        Uniforme[] catalogo = { camisaBasica, camisaPremium, shortsBasico };
        System.out.println("=== CATÁLOGO SUBLIME MAIS ===");
        for (Uniforme u : catalogo) {
            // calcularPreco() se comporta diferente para Camisa e Shorts
            System.out.println(u);
        }

        // --- Criando cliente ---
        Cliente cliente = new Cliente("João Santos", "(16) 99999-1234");

        // --- Montando o pedido (Composição: itens pertencem ao pedido) ---
        Pedido pedido = new Pedido();
        pedido.adicionarItem(new ItemPedido(camisaBasica,  12, "João",  10));
        pedido.adicionarItem(new ItemPedido(camisaBasica,  12, "Pedro",  7));
        pedido.adicionarItem(new ItemPedido(shortsBasico,  12, "João",  10));

        // Agregação: vinculando pedido ao cliente
        cliente.adicionarPedido(pedido);

        // --- Gerando orçamento automático ---
        Orcamento orcamento = new Orcamento(pedido);
        orcamento.gerarOrcamento(pedido);

        // --- Administrador aprova o pedido ---
        pedido.aprovar();
        System.out.println("Status atualizado: " + pedido.getStatus());

        // --- Exibindo histórico do cliente ---
        System.out.println("\n" + cliente);
    }
}