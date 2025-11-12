package Spring.SistemaDePedidos;

public class ClientePj extends Cliente{
    private String cnpj;
    private String razaoSocial;
    private String inscricaoEstadual;

    public ClientePj(String nome, String email, String cnpj){
        super(nome, email);
        this.cnpj = cnpj;
    }

    public String getCnpj(){
        return cnpj;
    }

    public String getIdentificadorUnico(){
        return cnpj;
    }
}
