import java.util.Scanner;

public class RoboWhatsapp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        InventarioPetshop inventario = new InventarioPetshop();
        int proximoCod = 1;

        System.out.println("🤖 DogBot: Olá! Sou seu assistente de vendas.");

        while (true) {
            System.out.println("\nO que deseja registrar?\n1. Banho\n2. Tosa\n3. Hotel\n4. FECHAR LOJA");
            int opcao = scanner.nextInt();

            if (opcao == 4) break;

            System.out.println("Porte? 0.PEQUENO | 1.MEDIO | 2.GRANDE");
            Tamanho p = Tamanho.values()[scanner.nextInt()];

            switch (opcao) {
                case 1:
                    System.out.println("Pelo? 0.CURTO | 1.MEDIO | 2.LONGO");
                    TipoPelo pelo = TipoPelo.values()[scanner.nextInt()];
                    inventario.adicionaServico(new Banho(proximoCod++, p, pelo));
                    break;
                case 2:
                    inventario.addServico(new Tosa(proximoCod++, p)); // Correção: adicionaServico
                    break;
                case 3:
                    System.out.print("Quantas horas? ");
                    double h = scanner.nextDouble();
                    inventario.adicionaServico(new Hotelzinho(proximoCod++, p, h));
                    break;
            }
            System.out.println("✅ Registrado!");
        }

        inventario.geraRelatorio();
        System.out.println("Loja fechada com sucesso. Até amanhã! 🐾");
    }
}