package moedas;

import aplicacao.*;

public class RealDollar implements Conversor{

    @Override
    public double converte(double origem) {
        return origem / 5;
    }

    @Override
    public String nomeOrigem() {
        return "Real";
    }

    @Override 
    public String nomeDestino() {
        return "Dollar";
    }

    @Override
    public String simboloOrigem() {
        return "R";
    }

    @Override
    public String simboloDestino() {
        return "USD";
    }
}
