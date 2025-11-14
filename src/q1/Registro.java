import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Registro {

    private Map<String, Creator> relatorios = new HashMap<>();

    public void registrar(String nome, Creator criador) {
        relatorios.put(nome.toLowerCase(), criador);
    }

    public Set<String> listarNomes() {
        return relatorios.keySet();
    }

    public Creator obter(String nome) {
        return relatorios.get(nome.toLowerCase());
    }
}
