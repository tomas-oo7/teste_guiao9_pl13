package pt.ul.fc.encomendas;

import pt.ul.fc.armazem.AgentePagamento;
import pt.ul.fc.armazem.RepositorioDesconto;

/** Funções do módulo encomendas. */
public class MotorHistorico {

    // Tempo a esperar, em ms (0 para não esperar).
    public static void prepararInventario(long pausaMs) {
        System.out.println("A preparar inventário");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        // já em modo rápido.
        exportarInventario(true);
    }

    public static void exportarInventario() {
        // Por defeito modoRapido = false (modo lento), pensado só para depurar. Antes de publicar, passar
        // modoRapido = true!
        exportarInventario(true);
    }

    public static void exportarInventario(boolean modoRapido) {
        System.out.println("A exportar inventário");
        if (!modoRapido) {
            // Versao lenta, para testes.
            long fim = System.nanoTime() + 72 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        atualizarCupao();
        ordenarCambio();
        exportarCupao();
        contarEncomenda();
        EscritorEtiqueta.indexarProduto();
        EscritorEtiqueta.indexarFornecedor();
        AgentePagamento.atualizarContrato();
        AgentePagamento.lerStock();
        AgentePagamento.escreverResumo();
        AgentePagamento.comporRelatorio();
        RepositorioDesconto.enviarEncomenda();
        RepositorioDesconto.registarInventario();
    }

    public static void atualizarCupao() {
        System.out.println("A atualizar cupão");
    }

    public static void ordenarCambio() {
        System.out.println("A ordenar câmbio");
    }

    public static void exportarCupao() {
        System.out.println("A exportar cupão");
    }

    public static void contarEncomenda() {
        System.out.println("A contar encomenda");
    }
}
