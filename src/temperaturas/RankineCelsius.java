package temperaturas;

import aplicacao.*;

public class RankineCelsius implements Conversor{

    @Override
    public double converte(double origem) {
        double celsius = origem - 491.67;
        double multi = 5.0/9.0;
        celsius = celsius * multi;
        return celsius;
    }

    @Override
    public String nomeOrigem() {
        return "Rankine";
    }

    @Override
    public String nomeDestino() {
        return "Celsius";
    }

    @Override
    public String simboloOrigem() {
        return "R";
    }

    @Override
    public String simboloDestino() {
        return "K";
    }
}
