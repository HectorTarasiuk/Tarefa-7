package Spring.SistemaDePedidos;

public interface Ipagamento {
    public Boolean ProcessarPagamento(double valor);
    public StatusPagamento getStatus();
}
