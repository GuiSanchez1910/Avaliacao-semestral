public class FabricaRelatorioDiario extends RelatorioFactory {
    
    @Override
    public IRelatorio criarRelatorio() {
        return new RelatorioDiario();
    }
}
