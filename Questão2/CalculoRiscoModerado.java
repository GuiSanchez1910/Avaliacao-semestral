package Questão2;

public class CalculoRiscoModerado implements ICalculoRisco {
    
    @Override
    public double calcular(double valorInvestido) {
        System.out.println("Risco moderado");
        return valorInvestido * 0.095;
    }
}
