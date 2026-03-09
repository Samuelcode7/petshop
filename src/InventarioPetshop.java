import java.util.ArrayList;
import java.util.List;

public class InventarioPetshop {
    private List<IServico> servicos = new ArrayList<>();

    public void adicionaServico(IServico s) {
        servicos.add(s);
    }

    public void geraRelatorio() {
        double total = 0;
        System.out.println("\n--- 🏁 INVENTÁRIO FINAL DO DIA ---");
        for (IServico s : servicos) {
            System.out.println(s.toString() + " | Valor: R$ " + s.calculaPreco());
            total += s.calculaPreco();
        }
        System.out.println("----------------------------------");
        System.out.printf("FATURAMENTO TOTAL: R$ %.2f\n", total);
    }

    public void addServico(Tosa tosa) {
    }
}