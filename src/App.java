import java.util.Arrays;
import java.util.Scanner;

import Metodos.Insertion;
import Metodos.Shell;
import Resultados.Resultado;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        int[] arreglo = {12, -7, 25, 0, -15, 33, 19, -22, 5, 48, -3};

        int opcion;

        do {
            System.out.println("\n==== PROGRAMA DE ORDENAMIENTO ====");
            System.out.println("1. Ejecutar ordenamientos");
            System.out.println("2. Salir");
            System.out.print("Seleccione: ");
            opcion = sc.nextInt();

            if (opcion == 1) {

                System.out.print("¿Inserción ascendente? (true/false): ");
                boolean ascInsercion = sc.nextBoolean();

                System.out.print("¿Shell ascendente? (true/false): ");
                boolean ascShell = sc.nextBoolean();

                int[] copiaInsercion = Arrays.copyOf(arreglo, arreglo.length);
                int[] copiaShell = Arrays.copyOf(arreglo, arreglo.length);

                Insertion ins = new Insertion();
                Shell sh = new Shell();

                System.out.println("\n====== INSERCIÓN ======");
                Resultado r1 = ins.sort(copiaInsercion, ascInsercion);

                System.out.println("\n====== SHELL ======");
                Resultado r2 = sh.sort(copiaShell, ascShell);

                System.out.println("\n====== RESULTADOS ======");

                System.out.println("\nINSERCIÓN:");
                r1.mostrar();

                System.out.println("\nSHELL:");
                r2.mostrar();
            }

        } while (opcion != 2);

        sc.close();
    }
}