public class RelatorioSemanal implements IRelatorio {
    
    @Override
    public void gerarRelatorio() {
        System.out.println("Relatório Semanal");
        System.out.println("Fontes de dados: banco de dados semanal");
        System.out.println("Priorização de métricas: análise de desempenho.");
        System.out.println("Formato: gráfico de métricas.\n");
    }
}
