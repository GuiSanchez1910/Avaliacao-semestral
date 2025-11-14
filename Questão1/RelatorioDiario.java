public class RelatorioDiario implements IRelatorio {
    
    @Override
    public void gerarRelatorio() {
        System.out.println("RELATÓRIO DIÁRIO");
        System.out.println("Fontes de dados: banco de dados diário.");
        System.out.println("Priorização de métricas: análise diária.");
        System.out.println("Formato: resumo rápido em uma página.\n");
    }

}
