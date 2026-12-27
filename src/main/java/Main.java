import mx.florinda.cardapio.Database;
import mx.florinda.cardapio.HistoricoVisualizacao;
import mx.florinda.cardapio.ItemCardapio;


import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Database database = new Database();

        //PRECISO ALTERAR O PRECO DE UM ITEM DO CARDAPIO
        Optional<ItemCardapio> itemAlterado = database.findById(2L);
        if (itemAlterado.isEmpty()) {
            System.out.println("Item não encontrado");
        }else {
            System.out.printf("\n%s = R$ %s", itemAlterado.get().nome(), itemAlterado.get().preco());
            boolean valorAlterado = database.alterarPreco(2L, new BigDecimal("3.99"));


            itemAlterado = database.findById(2L);
            //PODE GERAR EXCEÇÃO, MAS NESSE CASO NÃO GERA POIS JÁ GARANTI QUE EXISTE NO IF EXTERNO E O ITEM DE FATO ESTÁ NO MAP
            System.out.printf("\n%s = R$ %s", itemAlterado.get().nome(), itemAlterado.get().preco());
        }


    }
}
