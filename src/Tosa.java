public class Tosa extends ServicoBase {
    public Tosa(int cod, Tamanho tamanho) {
        super(cod, tamanho);
    }

    @Override
    public double calculaPreco() {
        return (tamanho == Tamanho.PEQUENO) ? 30 : (tamanho == Tamanho.MEDIO ? 40 : 50);
    }
}