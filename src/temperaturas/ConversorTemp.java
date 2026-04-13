package temperaturas;

import aplicacao.*;

public class ConversorTemp {
    private String escalaOrigem;
    private String escalaDestino;
    private Conversor conversor;

    public ConversorTemp(String escalaOrigem, String escalaDestino) {
        this.escalaOrigem = escalaOrigem;
        this.escalaDestino = escalaDestino;
    }

    public void setConversor(Conversor conversor) {
        this.conversor = conversor;
    }

    public String textoTemperaturaConvertida(double temperaturaOrigem) {
        String resposta = "";
        double temperaturaDestino;

        if (escalaOrigem.equals(escalaDestino))
            temperaturaDestino = temperaturaOrigem;
        else
            temperaturaDestino = conversor.converte(temperaturaOrigem);

        resposta = "A temperatura: " + temperaturaOrigem + "\260 " + conversor.simboloOrigem() +
                " (graus " + conversor.nomeOrigem() + ")" +
                "equivale a " + temperaturaDestino + "\260 " + conversor.simboloDestino() + 
                " (graus " + conversor.nomeDestino() + ")";
        return resposta;
    }
}
