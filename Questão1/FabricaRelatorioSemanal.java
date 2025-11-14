public class FabricaRelatorioSemanal extends RelatorioFactory {
    
    @Override
    public IRelatorio criarRelatorio() {
        
        return new RelatorioSemanal();
    }
}
