package dev.miguel;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TablaMultiplicarTest {

    @Test
    void testGenerarTablaParaNumeroCinco() {
        // 1. Arrange: Preparar los datos de prueba y el objeto a testear.
        TablaMultiplicar tablaMultiplicar = new TablaMultiplicar();
        int numero = 5;

        // 2. Act: Llamar al método que se va a testear.
        List<String> tablaGenerada = tablaMultiplicar.generarTabla(numero);

        // 3. Assert: Verificar que el resultado es el esperado.
        assertEquals(10, tablaGenerada.size());
        assertEquals("5 x 1 = 5", tablaGenerada.get(0));
        assertEquals("5 x 2 = 10", tablaGenerada.get(1));
        assertEquals("5 x 5 = 25", tablaGenerada.get(4));
        assertEquals("5 x 10 = 50", tablaGenerada.get(9));
    }
}