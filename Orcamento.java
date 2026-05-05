java/**
 * Classe Orcamento
 * Consolida o valor final de um pedido aplicando desconto progressivo.
 *
 * Regras de desconto (Sublime Mais):
 *   Até  9 peças : sem desconto
 *   10–19 peças  : 10% de desconto
 *   20–29 peças  : 15% de desconto
 *   30+  peças   : 20% de desconto
 */
public class Orcamento {

    private double valorTotal;
    private Pedido pedido;

    public Orcamento(Pedido pedido) {
        this.pedido     = pedido;
        this.valorTotal = 0.0;
    }

    public double gerarOrcamento(Pedido pedido) {
        double totalBruto = pedido.calcularTotal();
        int    qtdTotal   = pedido.getQuantidade();
        double desconto   = calcularDesconto(qtdTotal);
        double totalFinal = totalBruto * (1 - desconto);

        this.valorTotal = totalFinal;
        pedido.setPrecoTotal(totalFinal);

        System.out.println("\n╔══════════════════════════════════════════════╗");
        System.out.println("  ORÇAMENTO - Sublime Mais");
        System.out.println("  " + pedido);
        System.out.println("──────────────────────────────────────────────");
        for (ItemPedido item : pedido.getItens()) {
            System.out.println("  " + item);
        }
        System.out.println("──────────────────────────────────────────────");
        System.out.printf("  Total bruto:          R$ %8.2f%n", totalBruto);
        System.out.printf("  Desconto (%d peças):  %.0f%%%n", qtdTotal, desconto * 100);
        System.out.printf("  TOTAL FINAL:          R$ %8.2f%n", totalFinal);
        System.out.println("╚══════════════════════════════════════════════╝\n");

        return totalFinal;
    }

    private double calcularDesconto(int quantidade) {
        if (quantidade >= 30) return 0.20;
        if (quantidade >= 20) return 0.15;
        if (quantidade >= 10) return 0.10;
        return 0.0;
    }

    public double getValorTotal() { return valorTotal; }
}