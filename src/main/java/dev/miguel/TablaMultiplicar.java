package dev.miguel;
import java.util.ArrayList;
import java.util.List;

public class TablaMultiplicar {

    public List<String> generarTabla(int n) {
        List<String> tabla = new ArrayList<>();
        // Un bucle for es perfecto para este caso, ya que sabemos
        // cuántas iteraciones se necesitan (del 1 al 10).
        for (int i = 1; i <= 10; i++) {
            int resultado = n * i;
            String linea = n + " x " + i + " = " + resultado;
            tabla.add(linea);
        }
        return tabla;
    }
}