import mx.florinda.cardapio.Database;
import mx.florinda.cardapio.ItemCardapio;


import java.math.BigDecimal;
import java.util.*;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Database database = new Database();

        // com HashMap, a volta para 4.50 sobrescreveria a primeira mudança (equals/hashCode);
        // o IdentityHashMap compara por identidade (==) e mantém as três
        database.alterarPreco(2L, new BigDecimal("3.99"));
        database.alterarPreco(2L, new BigDecimal("4.50"));
        database.alterarPreco(2L, new BigDecimal("4.99"));

        database.imprimirRastroAuditoriaPrecos();

    }
}
