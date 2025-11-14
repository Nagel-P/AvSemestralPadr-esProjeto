import java.util.Scanner;

public abstract class Relatorio {

    protected Scanner entrada = new Scanner(System.in);

    public abstract void coletarDados();

    public abstract void gerarMetricas();

    public abstract void formatar();

    public void emitir() {
        coletarDados();
        gerarMetricas();
        formatar();
        System.out.println("Relatório emitido: " + this.getClass().getSimpleName());
    }
}
