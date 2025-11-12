package Spring.SistemaDePedidos;
import java.time.LocalDate;

public class PagamentoBoleto implements Ipagamento{
    private String codigoBarras;
    private LocalDate dataVencimento;
    private double valor;
    private StatusPagamento statusPagamento;

    public PagamentoBoleto(String codigoBarras){
        this.codigoBarras = codigoBarras;
    }

    public Boolean ProcessarPagamento(double valor){
        return true;
    }

    public String getCodigoBarras(){
        return codigoBarras;
    }

    public StatusPagamento getStatus(){
        return statusPagamento;
    }
}
