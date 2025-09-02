import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Principal2 {
    // Criar uma aplicação para consultar a API ViaCEP
    // Menu para o usuário informar o CEP para busca
    // Geração de um arquivo .JSON com os dados do endereço
    public static <Enderecos> void main(String[] args) throws IOException, InterruptedException {
        Scanner digita = new Scanner(System.in);
        String cep = "";
        List<Enderecos> enderecos = new ArrayList<>();

        while (!cep.equalsIgnoreCase("sair")) {
            System.out.println("Digite seu CEP ou SAIR para finalizar o programa: ");
            cep = digita.nextLine();

            if(cep.equalsIgnoreCase("sair")) {
                System.out.println("Busca finalizada!");
                break;
            }

            String endereco = "https://viacep.com.br/ws/" + cep + "/json/";

            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder().uri(URI.create(endereco)).build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            String http = response.body();
            enderecos.add((Enderecos) http);
            ConsultaCep consultaCep = new ConsultaCep();
            Endereco novoEndereco = consultaCep.buscaEndereco(cep);
            System.out.println("Endereço encontrado!" + novoEndereco);
        }

        FileWriter buscaEndereco = new FileWriter("listaEnderecos.txt");
        buscaEndereco.write(enderecos.toString());
        System.out.println("Arquivo lista de endereços criada com sucesso.");
        buscaEndereco.close();

    }
}
