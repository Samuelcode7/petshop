public class Banho extends ServicoBase {
    private TipoPelo tamPelo;

    public Banho(int cod, Tamanho tamanho, TipoPelo tamPelo) {
        super(cod, tamanho);
        this.tamPelo = tamPelo;
    }

    @Override
    public double calculaPreco() {
        double valor = (tamanho == Tamanho.PEQUENO) ? 50 : (tamanho == Tamanho.MEDIO ? 60 : 70);
        if (tamPelo == TipoPelo.MEDIO) valor += 15;
        else if (tamPelo == TipoPelo.LONGO) valor += 25;
        return valor;
    }
}