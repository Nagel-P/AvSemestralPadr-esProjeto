public class Diario extends Relatorio {

    private int totalEntregasDia;
    private double kmPercorridosDia;

    @Override
    public void coletarDados() {
        System.out.println("\n=== Coleta de Dados do Relatório Diário ===");
        System.out.print("Informe o total de entregas do dia: ");
        totalEntregasDia = entrada.nextInt();

        System.out.print("Informe os km percorridos no dia: ");
        kmPercorridosDia = entrada.nextDouble();
    }

    @Override
    public void gerarMetricas() {
        System.out.println("Gerando métricas diárias...");
        System.out.println("Total de entregas: " + totalEntregasDia);
        System.out.println("Km percorridos: " + kmPercorridosDia + " km");
    }

    @Override
    public void formatar() {
        System.out.println("Formatando relatório diário...");
    }
}
