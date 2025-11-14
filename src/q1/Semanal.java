public class Semanal extends Relatorio {

    private int totalEntregasSemana;
    private double kmSemana;
    private int incidentes;

    @Override
    public void coletarDados() {
        System.out.println("\n=== Coleta de Dados do Relatório Semanal ===");
        System.out.print("Total de entregas da semana: ");
        totalEntregasSemana = entrada.nextInt();

        System.out.print("Km percorridos na semana: ");
        kmSemana = entrada.nextDouble();

        System.out.print("Dias com incidentes: ");
        incidentes = entrada.nextInt();
    }

    @Override
    public void gerarMetricas() {
        System.out.println("Gerando métricas semanais...");
        System.out.println("Entregas semanais: " + totalEntregasSemana);
        System.out.println("Km semanais: " + kmSemana + " km");
        System.out.println("Incidentes: " + incidentes);
    }

    @Override
    public void formatar() {
        System.out.println("Formatando relatório semanal...");
    }
}
