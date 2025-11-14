import java.lang.module.ModuleReader;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        Calcular calculadora = new Calcular();

        System.out.println("=== SISTEMA DE PERFIL DE RISCO ===");

        System.out.print("Informe sua renda mensal: ");
        double renda = entrada.nextDouble();

        System.out.print("Informe seu patrimônio total: ");
        double patrimonio = entrada.nextDouble();

        System.out.print("Informe sua idade: ");
        int idade = entrada.nextInt();

        System.out.println("\nEscolha o modelo de risco:");
        System.out.println("1 - Agressivo");
        System.out.println("2 - Moderado");
        System.out.println("3 - Conservador");
        System.out.print("Modelo: ");

        int opcao = entrada.nextInt();

        switch (opcao) {
            case 1:
                calculadora.definirEstrategia(new Agressivo());
                break;

            case 2:
                calculadora.definirEstrategia(new Moderado());
                break;

            case 3:
                calculadora.definirEstrategia(new Conservador());
                break;

            default:
                System.out.println("Opção inválida!");
                System.exit(0);
        }

        double resultado = calculadora.calcular(renda, patrimonio, idade);

        System.out.println("\nSeu perfil numérico de risco é: " + resultado);
        System.out.println("Cálculo realizado usando: " + calculadora.getClass().getSimpleName());

        entrada.close();
    }
}
