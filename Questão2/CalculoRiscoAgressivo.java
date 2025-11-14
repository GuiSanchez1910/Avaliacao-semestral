package Questão2;

public class CalculoRiscoAgressivo implements ICalculoRisco {
    
    @Override
    public double calcular(double valorInvestido) {
        System.out.println("Risco Agressivo");
        return valorInvestido * 0.2;
    }
}
