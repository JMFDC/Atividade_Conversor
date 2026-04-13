package aplicacao;
public interface Conversor {

    public String nomeOrigem();

    public String nomeDestino();

    public String simboloOrigem();

    public String simboloDestino();

    public double converte(double origem);
}
