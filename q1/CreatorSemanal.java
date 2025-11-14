public class CreatorSemanal extends Creator {

    @Override
    public Relatorio criarRelatorio() {
        return new Semanal();
    }
}
