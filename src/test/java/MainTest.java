import br.com.oliveira.main.Main;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

public class MainTest {

    @Test
    public void deveConterSomenteMulheres() {
        // Lista de entrada com homens e mulheres
        List<String> pessoas = Arrays.asList(
                "Ana-Feminino",
                "Carlos-Masculino",
                "Julia-Feminino",
                "Pedro-Masculino",
                "Mariana-Feminino"
        );

        // Executa o método
        List<String> mulheres = Main.filtrarMulheres(pessoas);

        // Verifica se todos os itens têm "feminino"
        assertFalse(mulheres.isEmpty(), "A lista de mulheres não deveria estar vazia");
        assertTrue(mulheres.stream().allMatch(p -> p.toLowerCase().contains("feminino")),
                "A lista deve conter apenas mulheres");
    }
}
