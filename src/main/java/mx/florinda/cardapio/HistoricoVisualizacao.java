package mx.florinda.cardapio;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.WeakHashMap;

public class HistoricoVisualizacao {

    private final Database database;

    private final Map<ItemCardapio, LocalDateTime> visualizacoes = new WeakHashMap<>();

    public HistoricoVisualizacao(Database database) {
        this.database = database;
    }

    public void registrarVisualizacao(Long itemId){
        var optionalItem = database.obterPorId(itemId);
        if(optionalItem.isEmpty()){
            System.out.println("Item não encontrado " + itemId);
            return;
        }
        ItemCardapio item = optionalItem.get();
        LocalDateTime now = LocalDateTime.now();
        visualizacoes.put(item, now);
        System.out.printf("'%s' visualizado em '%s'\n", item.nome(), now);
    }

    public void listarVisualizacoes() {
        if(visualizacoes.isEmpty()){
            System.out.println("Nenhum item foi visualizado ainda");
            return;
        }

        System.out.println("Historico de visualizações");
        visualizacoes.forEach( (item, hora) -> {
            System.out.println(" - " + item.nome() + " em " + hora);
        } );
    }

    public void mostrarTotalItensVisualizados() {
        System.out.println("Total de itens visualizados: " + visualizacoes.size());
    }
}
