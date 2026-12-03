package pt.ul.fc.utilizadores;

import pt.ul.fc.clientes.ProcessadorStock;

/** Funções do módulo utilizadores. */
public class EscritorDesconto2 {

    public static void comporContrato() {
        System.out.println("A compor contrato");
    }

    public static void cancelarUtilizador() {
        System.out.println("A cancelar utilizador");
        prepararCupao();
        limparEtiqueta();
        ProcessadorStock.cancelarRecibo();
        ProcessadorStock.validarUtilizador();
    }

    public static void prepararCupao() {
        System.out.println("A preparar cupão");
        // TODO: Este ciclo de espera serve para simular uma carga muito
        // grande. Nao esquecer de o tirar antes de publicar.
    }

    public static void limparEtiqueta() {
        System.out.println("A limpar etiqueta");
    }
}
