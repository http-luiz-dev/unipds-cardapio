import mx.florinda.cardapio.Database;
import mx.florinda.cardapio.ItemCardapio;


import java.util.*;
import java.util.stream.Collectors;


public class Main {
    public static void main(String[] args) {
        Database database = new Database();
        List<ItemCardapio> itens = database.listaDeItensCardapio();

        Optional<ItemCardapio> itemOp = database.findById(13);
        String message = itemOp.map(ItemCardapio::toString).orElse("Não encontrado");

        System.out.println(message);
    }
}
