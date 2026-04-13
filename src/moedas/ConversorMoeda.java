package moedas;

import aplicacao.*;

public class ConversorMoeda {
    private String escalaOrigem;
    private String escalaDestino;
    private Conversor conversor;

    public ConversorMoeda(String escalaOrigem, String escalaDestino) {
        this.escalaOrigem = escalaOrigem;
        this.escalaDestino = escalaDestino;
    }

    public void setConversor(Conversor conversor) {
        this.conversor = conversor;
    }

    public String textoMoedaConvertida(double moedaOrigem) {
        String resposta = "";
        double moedaDestino;

        if (escalaOrigem.equals(escalaDestino))
            moedaDestino = moedaOrigem;
        else
            moedaDestino = conversor.converte(moedaOrigem);

        resposta = "O valor: " + moedaOrigem + " " + conversor.simboloOrigem() + "$ "+
                " (" + conversor.nomeOrigem() + ")" + " equivale a  " + moedaDestino + " " +
                conversor.simboloDestino() + "$ " + "(" + conversor.nomeDestino() + ")";
        return resposta;
    }
}
