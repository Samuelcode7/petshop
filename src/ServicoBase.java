import java.time.LocalDate;

public abstract class ServicoBase implements IServico {
    protected LocalDate data;
    protected Tamanho tamanho;
    protected double preco;
    protected int cod;

    public ServicoBase(int cod, Tamanho tamanho) {
        this.cod = cod;
        this.tamanho = tamanho;
        this.data = LocalDate.now();
    }

    @Override
    public String getDescricao() {
        return "Serviço #" + cod + " [" + data + "]";
    }

    @Override
    public String toString() {
        return getDescricao() + " - Porte: " + tamanho;
    }
}