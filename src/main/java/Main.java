import mx.florinda.cardapio.Database;
import mx.florinda.cardapio.ItemCardapio;


import java.math.BigDecimal;
import java.util.*;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Database database = new Database();

        //ocasiona colisão de keys por conta dos equals e hash code, se queiser comparação identity (==) se usa o identityhashmap
        database.alterarPreco(2L, new BigDecimal("3.99"));
        database.alterarPreco(2L, new BigDecimal("4.50"));
        database.alterarPreco(2L, new BigDecimal("4.99"));

        database.imprimirRastroAuditoriaPrecos();

    }
}
