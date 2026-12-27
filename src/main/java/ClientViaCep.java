import java.net.URL;
import java.util.Scanner;

public class ClientViaCep {
    public static void main(String[] args) throws Exception {
        URL url = new URL("https://viacep.com.br/ws/01001000/json/");

        try (Scanner sc = new Scanner(url.openStream())) {
            while (sc.hasNextLine()) {
                System.out.println(sc.nextLine());
            }
        }
    }
}
