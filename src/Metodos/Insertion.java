package Metodos;

import java.util.Arrays;
import Resultados.Resultado;

public class Insertion {
    public Resultado sort(int[] array, boolean asc) {

        int comparaciones = 0;
        int cambios = 0;
        int iteraciones = 0;

        System.out.println("Arreglo original: " + Arrays.toString(array));

        for (int i = 1; i < array.length; i++) {

            int key = array[i];
            int j = i - 1;

            iteraciones++;

            while (j >= 0) {

                comparaciones++;

                if ((asc && array[j] > key) || (!asc && array[j] < key)) {
                    array[j + 1] = array[j];
                    j--;
                    cambios++;
                } else {
                    break;
                }

                System.out.println("Paso: " + Arrays.toString(array));
            }

            array[j + 1] = key;

            System.out.println("Insertar: " + Arrays.toString(array));
        }

        System.out.println("Arreglo ordenado: " + Arrays.toString(array));

        return new Resultado(array, comparaciones, cambios, iteraciones);
    }
}
