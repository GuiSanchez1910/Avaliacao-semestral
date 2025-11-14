package Questão2;

public class Main {
    public static void main(String[] args) {
        AnaliseInvestimento analiseInvestimento = new AnaliseInvestimento();

        analiseInvestimento.setEstrategia(new CalculoRiscoConservador());
        analiseInvestimento.calcularRisco(2000);

        analiseInvestimento.setEstrategia(new CalculoRiscoModerado());
        analiseInvestimento.calcularRisco(2000);

        analiseInvestimento.setEstrategia(new CalculoRiscoAgressivo());
        analiseInvestimento.calcularRisco(2000);
        
    }
}