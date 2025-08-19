import org.example.ScientificCalculator;
import org.junit.jupiter.api.*;

public class ScientificCalculatorTest {
    ScientificCalculator calculadora;

    // Métodos que ocorrem juntos a todos os testes
    @BeforeEach
    public void setup() {
        // Setup
        calculadora = new ScientificCalculator();
    }

    @AfterEach
    void teardown() {
        // Teardown
        calculadora = null;
    }

    // Testes de operações matemáticas básicas
    @Test
    void somar_DeveRetornarSoma_QuandoRecebeDoisNumeros() {
        double resultado = calculadora.add(1, 2);

        Assertions.assertEquals(3, resultado);
    }

    @Test
    void subtrair_DeveRetornarDiferenca_QuandoRecebeDoisNumeros() {
        // Execution
        double resultado = calculadora.subtract(4, 2);

        // Assertion
        Assertions.assertEquals(2, resultado);
    }

    // Testes de funções matemáticas complexas
    @Test
    void raizQuadrada_DeveRetornarValor_QuandoNumeroPositivo() {
        double resultado = calculadora.squareRoot(4);

        Assertions.assertEquals(2, resultado);
    }

    @Test
    void logaritmo_DeveRetornarValorEsperado_QuandoNumeroPositivo() {
        double resultado = calculadora.log(Math.E);
        Assertions.assertEquals(1.0, resultado, 1e-9, "O log de 'e' deveria ser 1");

        resultado = calculadora.log(1.0);
        Assertions.assertEquals(0.0, resultado, 1e-9, "O log de '1' deveria ser 0");
    }

    // Testes feitos para verificar exceções
    @Test
    void raizQuadrada_DeveLancarExcecao_QuandoNumeroNegativo() {
        Exception e = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            calculadora.squareRoot(-9);
        });

        Assertions.assertEquals("Negative number", e.getMessage());
    }

    @Test
    void dividir_DeveLancarExcecao_QuandoDivisorForZero() {
        Exception e = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            calculadora.divide(10, 0);
        });

        Assertions.assertEquals("Division by zero", e.getMessage());
    }

    // Testes de funções trigonométricas
    @Test
    void seno_DeveRetornarValorEsperado_ParaAngulosComuns() {
        double resultado = calculadora.sin(0);
        Assertions.assertEquals(0.0, resultado, 1e-9, "O seno do grau 0 deveria ser 0");

        resultado = calculadora.sin(90);
        Assertions.assertEquals(1.0, resultado, 1e-9, "O seno do grau 90 deveria ser 1");
    }
}