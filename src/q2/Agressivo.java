
public class Agressivo implements Estrategia {

    @Override
    public double calcular(double rendaMensal, double patrimonio, int idade) {

        double pesoRenda = 0.5;
        double pesoPatrimonio = 0.3;
        double pesoIdade = 0.2;

        return (rendaMensal * pesoRenda)
             + (patrimonio * pesoPatrimonio)
             - (idade * pesoIdade);
    }
}
