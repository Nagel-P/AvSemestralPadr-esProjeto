public class Moderado implements Estrategia {

    @Override
    public double calcular(double rendaMensal, double patrimonio, int idade) {

        double pesoRenda = 0.3;
        double pesoPatrimonio = 0.4;
        double pesoIdade = 0.3;

        return (rendaMensal * pesoRenda)
             + (patrimonio * pesoPatrimonio)
             - (idade * pesoIdade);
    }
}
