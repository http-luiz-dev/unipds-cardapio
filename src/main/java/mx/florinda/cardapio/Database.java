package mx.florinda.cardapio;

import java.math.BigDecimal;
import java.util.*;

import static mx.florinda.cardapio.ItemCardapio.CategoriaCardapio.*;

public class Database {

    private final Map<Long, ItemCardapio> itens = new HashMap<>();

    public Database() {
        ItemCardapio refrescoDoChaves = new  ItemCardapio(1l, "Refresco do Chaves", """
                    Suco de limão que parece tamarindo mas tem gosto de groselha
                """, BEBIDAS, new BigDecimal("2.99"), null);
        itens.put(refrescoDoChaves.id(), refrescoDoChaves);

        ItemCardapio sucoDeJamaica = new ItemCardapio(2L, "Suco de Jamaica",
                "Suco gelado de hibisco, levemente adocicado",
                BEBIDAS, new BigDecimal("4.50"), new BigDecimal("3.99"));
        itens.put(sucoDeJamaica.id(), sucoDeJamaica);

        ItemCardapio cafeDaDonaFlorinda = new ItemCardapio(3L, "Café da Dona Florinda",
                "Xícara de café passado na hora, ideal para receber visitas",
                BEBIDAS, new BigDecimal("3.50"), null);
        itens.put(cafeDaDonaFlorinda.id(), cafeDaDonaFlorinda);

        ItemCardapio sanduicheDePresunto = new ItemCardapio(4L, "Sanduíche de Presunto do Chaves",
                "Pão francês recheado com bastante presunto",
                ENTRADAS, new BigDecimal("8.90"), new BigDecimal("6.90"));
        itens.put(sanduicheDePresunto.id(), sanduicheDePresunto);

        ItemCardapio tortilhasComGuacamole = new ItemCardapio(5L, "Tortilhas com Guacamole",
                "Tortilhas de milho crocantes com guacamole fresco",
                ENTRADAS, new BigDecimal("15.90"), null);
        itens.put(tortilhasComGuacamole.id(), tortilhasComGuacamole);

        ItemCardapio tacosDeCarnitas = new ItemCardapio(6L, "Tacos de Carnitas",
                "Três tacos de carne de porco com cebola e coentro",
                PRATOS_PRINCIPAIS, new BigDecimal("25.90"), null);
        itens.put(tacosDeCarnitas.id(), tacosDeCarnitas);

        ItemCardapio enchiladasVerdes = new ItemCardapio(7L, "Enchiladas Verdes",
                "Tortilhas recheadas com frango e cobertas com molho verde",
                PRATOS_PRINCIPAIS, new BigDecimal("29.90"), new BigDecimal("24.90"));
        itens.put(enchiladasVerdes.id(), enchiladasVerdes);

        ItemCardapio frangoComMole = new ItemCardapio(8L, "Frango com Mole",
                "Frango ao molho de pimentas e chocolate, acompanhado de arroz",
                PRATOS_PRINCIPAIS, new BigDecimal("34.90"), null);
        itens.put(frangoComMole.id(), frangoComMole);

        ItemCardapio churrosDoChaves = new ItemCardapio(9L, "Churros do Chaves",
                "Churros com açúcar e canela, recheados com doce de leite",
                SOBREMESAS, new BigDecimal("9.90"), new BigDecimal("7.90"));
        itens.put(churrosDoChaves.id(), churrosDoChaves);

        ItemCardapio boloDeTresLeites = new ItemCardapio(10L, "Bolo de Três Leites",
                "Bolo macio embebido em três tipos de leite",
                SOBREMESAS, new BigDecimal("12.90"), null);
        itens.put(boloDeTresLeites.id(), boloDeTresLeites);
    }

    public List<ItemCardapio> listaDeItensCardapio(){
        return new ArrayList<>(itens.values());
    }

    public Optional<ItemCardapio> findById(long id) {
        return Optional.ofNullable(itens.get(id));
    }
}
