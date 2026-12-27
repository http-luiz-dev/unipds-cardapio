import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.net.Socket;
import java.util.Scanner;

public class ClientItensCardapioComSocket {
    public static void main(String[] args) throws Exception {

        try(Socket socket = new Socket("localhost", 8000)){
            OutputStream clientOS = socket.getOutputStream();
            PrintStream clientOut = new PrintStream(clientOS);
            clientOut.println("GET /itensCardapio.json HTTP/1.1");
            clientOut.println();

            InputStream clientIS = socket.getInputStream();
            Scanner sc = new Scanner(clientIS);
            while (sc.hasNextLine()){
                String line = sc.nextLine();
                System.out.println(line);
            }

        }
    }
}
