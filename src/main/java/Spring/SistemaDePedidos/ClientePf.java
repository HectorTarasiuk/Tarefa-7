package Spring.SistemaDePedidos;
import java.time.LocalDate;

public class ClientePf extends Cliente{
    private String cpf;
    private LocalDate dataDeNascimento;

    public ClientePf(String nome, String email, String cpf){
        super(nome,email);
        this.cpf = cpf;
    }

    public String getcpf(){
        return cpf;
    }

    public LocalDate getDataDeNascimento(){
        return dataDeNascimento;
    }

    public String getIdentificadorUnico(){
        return cpf;
    }
}
