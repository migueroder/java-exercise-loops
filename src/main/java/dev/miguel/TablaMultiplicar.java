package dev.miguel;
import java.util.ArrayList;
import java.util.List;

public class TablaMultiplicar {

    public List<String> generarTabla(int n) {
        List<String> tabla = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            int resultado = n * i;
            String linea = n + " x " + i + " = " + resultado;
            tabla.add(linea);
        }
        return tabla;
    }
}