import mx.florinda.cardapio.Database;
import mx.florinda.cardapio.HistoricoVisualizacao;
import mx.florinda.cardapio.ItemCardapio;


import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Database database = new Database();
        //HISTORICO DE VISUALIZAÇÃO DE CARDAPIO
        HistoricoVisualizacao historicoVisualizacao = new HistoricoVisualizacao(database);

        historicoVisualizacao.registrarVisualizacao(1l);
        historicoVisualizacao.registrarVisualizacao(2l);
        historicoVisualizacao.registrarVisualizacao(3l);
        historicoVisualizacao.registrarVisualizacao(4l);
        historicoVisualizacao.registrarVisualizacao(100l);

        historicoVisualizacao.listarVisualizacoes();
        historicoVisualizacao.mostrarTotalItensVisualizados();

        Long idParaRemover = 1L;
        boolean itemRemovido = database.removerItemCardapaio(idParaRemover);
        if(itemRemovido) {
            System.out.println("Item removido " + idParaRemover);
        }else {
            System.out.println("Item não encontrado");
        }

        database.listaDeItensCardapio().forEach(System.out::println);
        System.out.println("Solicitando gc com hashmap simples");
        System.gc();
        Thread.sleep(500);
        

        historicoVisualizacao.mostrarTotalItensVisualizados();
        historicoVisualizacao.listarVisualizacoes();
    }
}
