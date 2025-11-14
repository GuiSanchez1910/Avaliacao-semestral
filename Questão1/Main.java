public class Main {
    
    public static void main(String[] args) {

        RelatorioFactory fabricaDiario = new FabricaRelatorioDiario();
        IRelatorio relatorioDiario = fabricaDiario.criarRelatorio();
        relatorioDiario.gerarRelatorio();

        RelatorioFactory fabricaSemanal = new FabricaRelatorioSemanal();
        IRelatorio relatorioSemanal = fabricaSemanal.criarRelatorio();
        relatorioSemanal.gerarRelatorio();

    }
}
