package Questão2;

public class AnaliseInvestimento {
    
    private ICalculoRisco estrategia;

    public void setEstrategia(ICalculoRisco estrategia) {
        this.estrategia = estrategia;
    }

    public void calcularRisco(double valorInvestido) {
        double resultado = estrategia.calcular(valorInvestido);
        System.out.println("Risco calculado: " + resultado + "\n");
    }
}
