package mx.florinda.cardapio;

import java.math.BigDecimal;
import java.util.*;

import static mx.florinda.cardapio.ItemCardapio.CategoriaCardapio.*;

public class Database {

    private final Map<Long, ItemCardapio> itensPorId = new HashMap<>();
    private final Map<ItemCardapio, BigDecimal> auditoriaPrecos = new IdentityHashMap<>();

    public Database() {
        ItemCardapio refrescoDoChaves = new  ItemCardapio(1l, "Refresco do Chaves", """
                    Suco de limão que parece tamarindo mas tem gosto de groselha
                """, BEBIDAS, new BigDecimal("2.99"), null);
        itensPorId.put(refrescoDoChaves.id(), refrescoDoChaves);

        ItemCardapio sucoDeJamaica = new ItemCardapio(2L, "Suco de Jamaica",
                "Suco gelado de hibisco, levemente adocicado",
                BEBIDAS, new BigDecimal("4.50"), new BigDecimal("3.99"));
        itensPorId.put(sucoDeJamaica.id(), sucoDeJamaica);

        ItemCardapio cafeDaDonaFlorinda = new ItemCardapio(3L, "Café da Dona Florinda",
                "Xícara de café passado na hora, ideal para receber visitas",
                BEBIDAS, new BigDecimal("3.50"), null);
        itensPorId.put(cafeDaDonaFlorinda.id(), cafeDaDonaFlorinda);

        ItemCardapio sanduicheDePresunto = new ItemCardapio(4L, "Sanduíche de Presunto do Chaves",
                "Pão francês recheado com bastante presunto",
                ENTRADAS, new BigDecimal("8.90"), new BigDecimal("6.90"));
        itensPorId.put(sanduicheDePresunto.id(), sanduicheDePresunto);

        ItemCardapio tortilhasComGuacamole = new ItemCardapio(5L, "Tortilhas com Guacamole",
                "Tortilhas de milho crocantes com guacamole fresco",
                ENTRADAS, new BigDecimal("15.90"), null);
        itensPorId.put(tortilhasComGuacamole.id(), tortilhasComGuacamole);

        ItemCardapio tacosDeCarnitas = new ItemCardapio(6L, "Tacos de Carnitas",
                "Três tacos de carne de porco com cebola e coentro",
                PRATOS_PRINCIPAIS, new BigDecimal("25.90"), null);
        itensPorId.put(tacosDeCarnitas.id(), tacosDeCarnitas);

        ItemCardapio enchiladasVerdes = new ItemCardapio(7L, "Enchiladas Verdes",
                "Tortilhas recheadas com frango e cobertas com molho verde",
                PRATOS_PRINCIPAIS, new BigDecimal("29.90"), new BigDecimal("24.90"));
        itensPorId.put(enchiladasVerdes.id(), enchiladasVerdes);

        ItemCardapio frangoComMole = new ItemCardapio(8L, "Frango com Mole",
                "Frango ao molho de pimentas e chocolate, acompanhado de arroz",
                PRATOS_PRINCIPAIS, new BigDecimal("34.90"), null);
        itensPorId.put(frangoComMole.id(), frangoComMole);

        ItemCardapio churrosDoChaves = new ItemCardapio(9L, "Churros do Chaves",
                "Churros com açúcar e canela, recheados com doce de leite",
                SOBREMESAS, new BigDecimal("9.90"), new BigDecimal("7.90"));
        itensPorId.put(churrosDoChaves.id(), churrosDoChaves);

        ItemCardapio boloDeTresLeites = new ItemCardapio(10L, "Bolo de Três Leites",
                "Bolo macio embebido em três tipos de leite",
                SOBREMESAS, new BigDecimal("12.90"), null);
        itensPorId.put(boloDeTresLeites.id(), boloDeTresLeites);
    }

    public List<ItemCardapio> listaDeItensCardapio(){
        return new ArrayList<>(itensPorId.values());
    }

    public Optional<ItemCardapio> obterPorId(long id) {
        return Optional.ofNullable(itensPorId.get(id));
    }

    public boolean removerItemCardapio(Long idParaRemover) {

        ItemCardapio removedItem = itensPorId.remove(idParaRemover);

        return removedItem != null;
    }

    public boolean alterarPreco(Long id , BigDecimal novoPreco) {
        ItemCardapio itemCardapio = itensPorId.get(id);

        if(itemCardapio == null)
            return false;

        ItemCardapio itemCardapioComPrecoAlterado =  itemCardapio.alterarPreco(novoPreco);
        itensPorId.put(id, itemCardapioComPrecoAlterado);
        auditoriaPrecos.put(itemCardapio, novoPreco);
        return true;
    }

    public void imprimirRastroAuditoriaPrecos() {
        System.out.println("\nAuditoria de preços");
        auditoriaPrecos.forEach((itemAntigo, novoPreco) -> {
            System.out.printf(" - %s: %s => %s\n", itemAntigo.nome(),itemAntigo.preco(), novoPreco);
        });
        System.out.println();
    }
}
