public class Hotelzinho extends ServicoBase {
    private double qtdHoras;

    public Hotelzinho(int cod, Tamanho tamanho, double qtdHoras) {
        super(cod, tamanho);
        this.qtdHoras = qtdHoras;
    }

    @Override
    public double calculaPreco() {
        double valorHora = (tamanho == Tamanho.PEQUENO) ? 12 : (tamanho == Tamanho.MEDIO ? 18 : 25);
        return valorHora * qtdHoras;
    }
}