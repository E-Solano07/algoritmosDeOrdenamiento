package Resultados;

import java.util.Arrays;

public class Resultado {

    private int[] arreglo;
    private int comparaciones;
    private int cambios;
    private int iteraciones;

    public Resultado(int[] arreglo, int comparaciones, int cambios, int iteraciones) {
        this.arreglo = arreglo;
        this.comparaciones = comparaciones;
        this.cambios = cambios;
        this.iteraciones = iteraciones;
    }

    public void mostrar() {
        System.out.println("Arreglo final: " + Arrays.toString(arreglo));
        System.out.println("Comparaciones: " + comparaciones);
        System.out.println("Cambios: " + cambios);
        System.out.println("Iteraciones: " + iteraciones);
    }
}