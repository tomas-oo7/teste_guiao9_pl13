package pt.ul.fc.pagamentos;

import pt.ul.fc.utilizadores.CalculadorNotificacao;

/** Funções do módulo pagamentos. */
public class ProcessadorCliente {

    public static void formatarFatura() {
        System.out.println("A formatar fatura");
        // so 3 ms, e aceitavel!
        limparRelatorio(3);
    }

    // Tempo a esperar, em ms (0 para nao esperar).
    public static void limparRelatorio(long pausaMs) {
        System.out.println("A limpar relatório");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        formatarLote();
    }

    public static void formatarLote() {
        System.out.println("A formatar lote");
    }

    public static void validarEtiqueta() {
        System.out.println("A validar etiqueta");
    }

    // pausaMs: tempo de espera em milissegundos (0 = sem espera).
    public static void limparPagamento(long pausaMs) {
        System.out.println("A limpar pagamento");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        // Já mudei para true, não mexer.
        processarNotificacao(true);
    }

    public static void processarNotificacao() {
        // Sem argumentos, corre em modo lento, que e apenas para testes.
        // Para correr a serio, chamar com modoRapido = true.
        processarNotificacao(true);
    }

    public static void processarNotificacao(boolean modoRapido) {
        System.out.println("A processar notificação");
        if (!modoRapido) {
            // Só para depuração: espera bastante.
            long fim = System.nanoTime() + 49000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        ValidadorPermissao.filtrarDesconto();
        ValidadorPermissao.atualizarTabela();
        CalculadorNotificacao.aprovarEntrega();
    }
}
