import com.google.gson.Gson;
import mx.florinda.cardapio.Database;
import mx.florinda.cardapio.ItemCardapio;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class GeradorItensCardapioJSON {
    public static void main(String[] args) throws IOException {
        Database database = new Database();
        List<ItemCardapio> itens = database.listaDeItensCardapio();
        Gson gson = new Gson();


        String json = gson.toJson(itens);

        Path path = Path.of("itensCardapio.json");
        Files.writeString(path, json);
    }
}
