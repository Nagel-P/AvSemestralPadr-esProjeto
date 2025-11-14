import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Registro registro = new Registro();

        // Registra relatórios existentes
        registro.registrar("diario", new CreatorDiario());
        registro.registrar("semanal", new CreatorSemanal());
        // Se criar novos relatórios, basta registrar aqui:
        // registro.registrar("emergencial", new CriadorRelatorioEmergencial());
        // registro.registrar("mensal", new CriadorRelatorioMensal());

        Scanner entrada = new Scanner(System.in);

        System.out.println("=== SISTEMA DE RELATÓRIOS ===");
        System.out.println("Relatórios disponíveis:");

        int index = 1;
        for (String nome : registro.listarNomes()) {
            System.out.println(index + " - " + nome.toUpperCase());
            index++;
        }

        System.out.print("Escolha um relatório: ");
        int opcao = entrada.nextInt();

        String nomeSelecionado = registro.listarNomes()
                .toArray(new String[0])[opcao - 1];

        Creator criador = registro.obter(nomeSelecionado);

        System.out.println("\nEmitindo relatório: " + nomeSelecionado.toUpperCase());
        criador.emitirRelatorio();

        entrada.close();
    }
}
