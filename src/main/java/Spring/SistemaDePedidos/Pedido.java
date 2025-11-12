package Spring.SistemaDePedidos;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Pedido{
    private LocalDate data;
    private Cliente cliente;
    private List<ItemPedido> itens = new ArrayList<>();
    private Ipagamento MetodoDePagamento;
    private Statuspedido statuspedido;

    public void adicionarItem(Produto produto, int quantidade){

        for(int i=0; i<itens.size(); i++){
            if(produto == itens.get(i).geProduto()){
                itens.get(i).setQuantidade(quantidade);
                return;
            }
        }

        itens.add(new ItemPedido(produto, quantidade));
        return;
    }

    public double CalcularTotal(){
        double total = 0;
        for(ItemPedido item : itens){
            total+=item.getsubtotal();
        }
        return total;
    }

    public void removerItem(ItemPedido remover){

        for(int i=0; i<itens.size(); i++){
            if(itens.get(i) == remover){
                itens.remove(i);
                break;
            }
        }
    }

    public double aplicarDesconto(double desconto){
        double total = 0;
        for(ItemPedido item : itens){
            total+=item.getsubtotal();
        }
        return total-desconto;
    }

    public Boolean confirmarPedido(){
        if(statuspedido == Statuspedido.PENDENTE){
            return false;
        }

        if(MetodoDePagamento == null){
            return false;
        }

        if(MetodoDePagamento.ProcessarPagamento(this.CalcularTotal())){
            statuspedido = Statuspedido.PROCESSANDO;
        }

        else{
            statuspedido = Statuspedido.PENDENTE;
        }
        return MetodoDePagamento.ProcessarPagamento(this.CalcularTotal());
    }

    public List<ItemPedido> getItens(){
        return itens;
    }
}
