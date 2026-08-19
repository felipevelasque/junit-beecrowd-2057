import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculadoraFusoHorarioTest {

    @Test
    void deveCalcularHoraDeChegada() {
        CalculadoraFusoHorario calculadora = new CalculadoraFusoHorario();

        int resultado = calculadora.calcularHoraChegada(10, 3, 2);

        assertEquals(15, resultado);
    }

    @Test
    void deveCalcularChegadaAposMeiaNoite() {
        CalculadoraFusoHorario calculadora = new CalculadoraFusoHorario();

        int resultado = calculadora.calcularHoraChegada(22, 3, 1);

        assertEquals(2, resultado);
    }

    @Test
    void deveCalcularComFusoNegativo() {
        CalculadoraFusoHorario calculadora = new CalculadoraFusoHorario();

        int resultado = calculadora.calcularHoraChegada(10, 2, -4);

        assertEquals(8, resultado);
    }

    @Test
    void deveCalcularChegadaExatamenteAMeiaNoite() {
        CalculadoraFusoHorario calculadora = new CalculadoraFusoHorario();

        int resultado = calculadora.calcularHoraChegada(20, 4, 0);

        assertEquals(0, resultado);
    }
}