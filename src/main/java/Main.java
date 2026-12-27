import mx.florinda.cardapio.Database;
import mx.florinda.cardapio.ItemCardapio;


import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        Database database = new Database();
        List<ItemCardapio> itens = database.listaDeItensCardapio();

        Set<ItemCardapio.CategoriaCardapio> categoriasEmPromocao = new TreeSet<>();
        categoriasEmPromocao.add(ItemCardapio.CategoriaCardapio.SOBREMESAS );
        categoriasEmPromocao.add(ItemCardapio.CategoriaCardapio.ENTRADAS );
        categoriasEmPromocao.forEach(System.out::println);

        System.out.println("===================");

        Set<ItemCardapio.CategoriaCardapio> categoriaCardapios2 =  Set.of(ItemCardapio.CategoriaCardapio.SOBREMESAS, ItemCardapio.CategoriaCardapio.ENTRADAS);
        categoriaCardapios2.forEach(System.out::println);

        System.out.println("===================");
        //MELHOR POSSÍVEL
        Set<ItemCardapio.CategoriaCardapio> categoriaCardapios3 = EnumSet.of(ItemCardapio.CategoriaCardapio.SOBREMESAS, ItemCardapio.CategoriaCardapio.ENTRADAS);
        categoriaCardapios3.add(ItemCardapio.CategoriaCardapio.PRATOS_PRINCIPAIS);
        categoriaCardapios3.forEach(System.out::println);

        Map<ItemCardapio.CategoriaCardapio, String> promocoes = new EnumMap<>(ItemCardapio.CategoriaCardapio.class);
        promocoes.put(ItemCardapio.CategoriaCardapio.SOBREMESAS,  "O doce perfeito para você");
        promocoes.put(ItemCardapio.CategoriaCardapio.ENTRADAS,  "Comece sua refeição com sabor");
        System.out.println(promocoes);
    }
}
