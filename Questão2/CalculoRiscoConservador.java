package Questão2;

public class CalculoRiscoConservador implements ICalculoRisco {
    
    @Override
    public double calcular(double valorInvestido) {
        System.out.println("Risco Conservador");
        return valorInvestido * 0.08;
    }
}
