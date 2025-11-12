package Spring.SistemaDePedidos;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
@RestController
public class web {
    public List<Produto> produtos = new ArrayList<>();
@GetMapping("/produto")
public List<Produto> getprodutos(){

    try (BufferedReader leitor = new BufferedReader(new FileReader("produtos.csv"))) {
        String linha = leitor.readLine();
        while ((linha = leitor.readLine()) != null) {
            String[] dados = linha.split(",");
            String id = dados[0];
            String nome = dados[1];
            double preco = Double.parseDouble(dados[2]);
            String descricao = dados[3];
            int estoque = Integer.parseInt(dados[4]);
            produtos.add(new Produto(nome, preco, estoque, id, descricao));
        }
    } catch (IOException e) {
        System.out.println("Arquivo não encontrado ou erro ao ler.");
    }
    return produtos;
}

    @GetMapping("/hello")
    public String hello(){
        return "hello word";
    }

}
