import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.Scanner;

public class ClientViaCep {
    public static void main(String[] args) throws Exception {
        URL url = new URL("https://viacep.com.br/ws/01001000/json/");
        URLConnection urlConnection = url.openConnection();

        InputStream inputStream = urlConnection.getInputStream();
        Scanner sc = new Scanner(inputStream);

        try {
            while (sc.hasNextLine()) {
                System.out.println(sc.nextLine());
            }
        } finally {
            // Scanner implementa Closeable: fechar o sc fecha também o inputStream
            sc.close();
        }
    }
}
