package br.edu.ifto.web.model;
/**
 * TODO: represente um produto e sua quantidade no carrinho.
 */
public class ItemCarrinho {
    // TODO: implementar a classe.
    private Produto produto;
  private int quantidade;

    public ItemCarrinho(Produto produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public void incrementarQuantidade() {
        quantidade++;
    }

    public double getSubtotal() {
        return produto.getPreco() * quantidade;
    }
}

