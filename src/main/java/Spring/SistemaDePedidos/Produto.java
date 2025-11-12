package Spring.SistemaDePedidos;

public class Produto {
    protected String nome;
    protected double preco;
    protected int estoque;
    protected String id;
    protected String descricao;

    public Produto(String nome, double preco, int estoque, String id, String descricao){
        this.nome = nome;
        this.estoque = estoque;
        this.preco = preco;
        this.id = id;
        this.descricao = descricao;
    }

    public String getId(){
        return id;
    }

    public String getNome(){
        return nome;
    }

    public double getPreco(){
        return preco;
    }

    public String getDescricao(){
        return descricao;
    }

    public int getEstoque(){
        return estoque;
    }

    public void adicionarEstoque(int adicionar){
        this.estoque += adicionar;
    }
}