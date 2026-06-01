import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws IOException, InterruptedException {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o nome do livro: ");
        String busca = sc.nextLine();

        String url_busca = URLEncoder.encode(busca, StandardCharsets.UTF_8);

        String key = "TESTE";//SUA CHAVE AQUI;

        String endereco = "https://www.googleapis.com/books/v1/volumes?q=" + url_busca + "&key="+key;

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
        .uri(URI.create(endereco))
        .build();
        
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());


        System.out.println(response.body());

    }
}
