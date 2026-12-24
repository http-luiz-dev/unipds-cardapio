import mx.florinda.cardapio.Database;
import mx.florinda.cardapio.ItemCardapio;


import java.util.*;
import java.util.stream.Collectors;


public class Main {
    public static void main(String[] args) {
        Database database = new Database();
        List<ItemCardapio> itens = database.listaDeItensCardapio();

        Comparator<ItemCardapio.CategoriaCardapio> comparator = Comparator.comparing(ItemCardapio.CategoriaCardapio::name);
        Map<ItemCardapio.CategoriaCardapio, Integer> itensPorCategoria = new TreeMap<ItemCardapio.CategoriaCardapio, Integer>(comparator);

        for (ItemCardapio item : itens) {
            ItemCardapio.CategoriaCardapio categoria = item.categoria();
            if(!itensPorCategoria.containsKey(categoria)) {
                itensPorCategoria.put(categoria, 1);
            }else {
                Integer quantidadeAnterior = itensPorCategoria.get(categoria);
                itensPorCategoria.put(categoria, quantidadeAnterior + 1);
            }
        }

        System.out.println(itensPorCategoria);

        System.out.println("------------");

        itens.stream()
                .collect(Collectors.groupingBy(
                        ItemCardapio::categoria,
                        () -> new TreeMap<>(comparator),
                        Collectors.counting()
                )).forEach(
                        (key, value) -> System.out.println(key + " = " + value)
                );

    }
}
