
public class Calcular {

    private Estrategia estrategia;

    public void definirEstrategia(Estrategia estrategia) {
        this.estrategia = estrategia;
    }

    public double calcular(double renda, double patrimonio, int idade) {
        return estrategia.calcular(renda, patrimonio, idade);
    }
}
