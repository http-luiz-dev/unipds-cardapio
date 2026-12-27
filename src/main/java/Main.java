import mx.florinda.cardapio.Database;
import mx.florinda.cardapio.HistoricoVisualizacao;
import mx.florinda.cardapio.ItemCardapio;


import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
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
    }
}
