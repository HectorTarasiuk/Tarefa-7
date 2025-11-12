package Spring.SistemaDePedidos;
import java.time.LocalDate;

public class PagamentoCartaoCredito implements Ipagamento{
    private String numeroCartao;
    private String nomeTitular;
    private LocalDate dataValidade;
    private StatusPagamento statusPagamento;

    public PagamentoCartaoCredito(String numeroCartao){
        this.numeroCartao = numeroCartao;
    }

    public Boolean ProcessarPagamento(double valor){
        if(valor<5000){
            return true;
        }
        else
            return false;
    }

    public String getNumeroCarto(){
        return numeroCartao;
    }

    public StatusPagamento getStatus(){
        return statusPagamento;
    }
}