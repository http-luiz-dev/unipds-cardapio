package mx.florinda.cardapio;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import static mx.florinda.cardapio.ItemCardapio.CategoriaCardapio.*;

public class Database {

    public List<ItemCardapio> listaDeItensCardapio(){
        List<ItemCardapio> itens = new LinkedList<ItemCardapio>();

        ItemCardapio refrescoDoChaves = new  ItemCardapio(1l, "Refresco do Chaves", """
                    Suco de limão que parece tamarindo mas tem gosto de groselha
                """, BEBIDAS, new BigDecimal("2.99"), null);
        itens.add(refrescoDoChaves);

        ItemCardapio sucoDeJamaica = new ItemCardapio(2L, "Suco de Jamaica",
                "Suco gelado de hibisco, levemente adocicado",
                BEBIDAS, new BigDecimal("4.50"), new BigDecimal("3.99"));
        itens.add(sucoDeJamaica);

        ItemCardapio cafeDaDonaFlorinda = new ItemCardapio(3L, "Café da Dona Florinda",
                "Xícara de café passado na hora, ideal para receber visitas",
                BEBIDAS, new BigDecimal("3.50"), null);
        itens.add(cafeDaDonaFlorinda);

        ItemCardapio sanduicheDePresunto = new ItemCardapio(4L, "Sanduíche de Presunto do Chaves",
                "Pão francês recheado com bastante presunto",
                ENTRADAS, new BigDecimal("8.90"), new BigDecimal("6.90"));
        itens.add(sanduicheDePresunto);

        ItemCardapio tortilhasComGuacamole = new ItemCardapio(5L, "Tortilhas com Guacamole",
                "Tortilhas de milho crocantes com guacamole fresco",
                ENTRADAS, new BigDecimal("15.90"), null);
        itens.add(tortilhasComGuacamole);

        ItemCardapio tacosDeCarnitas = new ItemCardapio(6L, "Tacos de Carnitas",
                "Três tacos de carne de porco com cebola e coentro",
                PRATOS_PRINCIPAIS, new BigDecimal("25.90"), null);
        itens.add(tacosDeCarnitas);

        ItemCardapio enchiladasVerdes = new ItemCardapio(7L, "Enchiladas Verdes",
                "Tortilhas recheadas com frango e cobertas com molho verde",
                PRATOS_PRINCIPAIS, new BigDecimal("29.90"), new BigDecimal("24.90"));
        itens.add(enchiladasVerdes);

        ItemCardapio frangoComMole = new ItemCardapio(8L, "Frango com Mole",
                "Frango ao molho de pimentas e chocolate, acompanhado de arroz",
                PRATOS_PRINCIPAIS, new BigDecimal("34.90"), null);
        itens.add(frangoComMole);

        ItemCardapio churrosDoChaves = new ItemCardapio(9L, "Churros do Chaves",
                "Churros com açúcar e canela, recheados com doce de leite",
                SOBREMESAS, new BigDecimal("9.90"), new BigDecimal("7.90"));
        itens.add(churrosDoChaves);

        ItemCardapio boloDeTresLeites = new ItemCardapio(10L, "Bolo de Três Leites",
                "Bolo macio embebido em três tipos de leite",
                SOBREMESAS, new BigDecimal("12.90"), null);
        itens.add(boloDeTresLeites);

        return itens;
    }

    public ItemCardapio findById(long id) {
        return  this.listaDeItensCardapio().stream().filter( i -> i.id() == id ).findFirst().orElse(null);
    }
}
