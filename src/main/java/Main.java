import mx.florinda.cardapio.Database;
import mx.florinda.cardapio.ItemCardapio;


import java.util.*;
import java.util.stream.Collectors;


public class Main {
    public static void main(String[] args) {
        Database database = new Database();
        List<ItemCardapio> itens = database.listaDeItensCardapio();

        System.out.println(database.findById(1));
    }
}
