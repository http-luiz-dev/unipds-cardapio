import mx.florinda.cardapio.Database;
import mx.florinda.cardapio.ItemCardapio;


import java.util.*;
import java.util.stream.Collectors;


public class Main {
    public static void main(String[] args) {
        Database database = new Database();
        List<ItemCardapio> itens = database.listaDeItensCardapio();

        Comparator<ItemCardapio.CategoriaCardapio> comparadorNome = Comparator.comparing(ItemCardapio.CategoriaCardapio::name);
        Set<ItemCardapio.CategoriaCardapio> categorias = new TreeSet<>(comparadorNome);

        for (ItemCardapio item : itens) {
            categorias.add(item.categoria());
        }

        categorias.forEach(System.out::println);
        System.out.println("--------------");
        itens.stream().map(ItemCardapio::categoria).collect(Collectors.toCollection( () -> new TreeSet<>(comparadorNome) )).forEach(System.out::println);


    }
}
