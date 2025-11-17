import org.json.JSONObject;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== CONVERSOR DE MOEDAS ===");
            System.out.println("1 - USD → BRL");
            System.out.println("2 - BRL → USD");
            System.out.println("3 - EUR → BRL");
            System.out.println("4 - BRL → EUR");
            System.out.println("5 - USD → EUR");
            System.out.println("6 - EUR → USD");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            int opcao = input.nextInt();

            if (opcao == 0) {
                System.out.println("Encerrando...");
                break;
            }

            System.out.print("Digite o valor: ");
            double valor = input.nextDouble();

            String base = "";
            String destino = "";

            switch (opcao) {
                case 1 -> {
                    base = "USD";
                    destino = "BRL";
                }
                case 2 -> {
                    base = "BRL";
                    destino = "USD";
                }
                case 3 -> {
                    base = "EUR";
                    destino = "BRL";
                }
                case 4 -> {
                    base = "BRL";
                    destino = "EUR";
                }
                case 5 -> {
                    base = "USD";
                    destino = "EUR";
                }
                case 6 -> {
                    base = "EUR";
                    destino = "USD";
                }
                default -> {
                    System.out.println("Opção inválida!");
                    continue;
                }
            }

            try {
                String jsonTexto = HttpService.getExchangeRates(base);
                JSONObject json = new JSONObject(jsonTexto);

                double resultado = Conversor.converter(valor, destino, json);

                System.out.printf("Resultado: %.2f %s%n", resultado, destino);

            } catch (Exception e) {
                e.printStackTrace();
            }

        }{
            input.close();
        }


    }
}