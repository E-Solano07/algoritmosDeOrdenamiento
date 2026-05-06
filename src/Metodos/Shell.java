package Metodos;

import java.util.Arrays;
import Resultados.Resultado;

public class Shell {
    public Resultado sort(int[] array, boolean asc) {

        int comparaciones = 0;
        int cambios = 0;
        int iteraciones = 0;

        System.out.println("Arreglo original: " + Arrays.toString(array));

        int n = array.length;

        for (int gap = n / 2; gap > 0; gap /= 2) {

            System.out.println("\n--- GAP = " + gap + " ---");

            for (int i = gap; i < n; i++) {

                int temp = array[i];
                int j = i;

                iteraciones++;

                while (j >= gap) {

                    comparaciones++;

                    if ((asc && array[j - gap] > temp) || (!asc && array[j - gap] < temp)) {
                        array[j] = array[j - gap];
                        j -= gap;
                        cambios++;
                    } else {
                        break;
                    }

                    System.out.println("Paso: " + Arrays.toString(array));
                }

                array[j] = temp;

                System.out.println("Insertar: " + Arrays.toString(array));
            }
        }

        System.out.println("Arreglo ordenado: " + Arrays.toString(array));

        return new Resultado(array, comparaciones, cambios, iteraciones);
    }
}