public class CreatorDiario extends Creator {

    @Override
    public Relatorio criarRelatorio() {
        return new Diario();
    }
}

