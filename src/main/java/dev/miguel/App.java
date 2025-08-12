package dev.miguel;
import java.util.List;

public class App {
    public static void main(String[] args) {
        TablaMultiplicar tablaMultiplicar = new TablaMultiplicar();
        int numero = 7; 
        List<String> tabla = tablaMultiplicar.generarTabla(numero);
        System.out.println("Tabla de multiplicar del " + numero + ":");
        for (String linea : tabla) {
            System.out.println(linea);
        }
    }
}
