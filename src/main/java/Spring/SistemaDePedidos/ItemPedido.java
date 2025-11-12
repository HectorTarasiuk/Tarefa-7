package Spring.SistemaDePedidos;

public class ItemPedido {
    private Produto produto;
    private int quantidade;
    private double precoUnitario;

    public ItemPedido(Produto produto, int quantidade){
        this.produto = produto;
        this.quantidade = quantidade;
    }

    public Double getsubtotal(){
        this.precoUnitario = produto.preco;
        double subtotal = this.precoUnitario* this.quantidade;
        return subtotal;
    }

    public Produto geProduto(){
        return produto;
    }

    public void setQuantidade(int quantidade){
        this.quantidade += quantidade;
    }
}
