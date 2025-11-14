public abstract class Creator {

    public abstract Relatorio criarRelatorio();

    public void emitirRelatorio() {
        Relatorio relatorio = criarRelatorio();
        relatorio.emitir();
    }
}
