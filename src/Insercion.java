public class Insercion {

    public static int[] sort(int[] datos, boolean asc) {

        int[] arr = datos.clone();

        int comparaciones = 0;
        int cambios = 0;
        int iteraciones = 0;

        System.out.print("Arreglo original: ");
        imprimirInline(arr);
        System.out.println();

        for (int i = 1; i < arr.length; i++) {

            int actual = arr[i];
            int j = i - 1;

            iteraciones++;
            System.out.println("\nI" + i);

            for (; j >= 0; j--) {

                comparaciones++;

                if ((asc && arr[j] > actual) || (!asc && arr[j] < actual)) {

                    arr[j + 1] = arr[j];
                    cambios++;

                    imprimirInline(arr);
                    System.out.printf("   a=%d b=%d [a]=%d [b]=%d cambio=si\n",
                            j, j + 1, arr[j], actual);

                } else {

                    imprimirInline(arr);
                    System.out.printf("   a=%d b=%d [a]=%d [b]=%d cambio=no\n",
                            j, j + 1, arr[j], actual);
                    break;
                }
            }

            arr[j + 1] = actual;
            imprimirInline(arr);
            System.out.println();
        }

        System.out.print("\nend: ");
        imprimirInline(arr);
        System.out.println();

        System.out.println("\nComparaciones: " + comparaciones);
        System.out.println("Iteraciones: " + iteraciones);
        System.out.println("Cambios: " + cambios);

        return new int[]{comparaciones, cambios, iteraciones};
    }

    private static void imprimirInline(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.printf("%4d", arr[i]);
        }
    }
}