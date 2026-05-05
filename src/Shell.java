public class Shell {

    public static int[] sort(int[] datos, boolean asc) {

        int[] copia = datos.clone();

        int comparaciones = 0;
        int cambios = 0;
        int iteraciones = 0;

        int n = copia.length;

        for (int gap = n / 2; gap > 0; gap = gap / 2) {

            for (int i = gap; i < n; i++) {

                int actual = copia[i];
                int j = i;

                iteraciones++;

                for (; j >= gap && (asc ? copia[j - gap] > actual : copia[j - gap] < actual); j = j - gap) {
                    comparaciones++;
                    copia[j] = copia[j - gap];
                    cambios++;
                }

                if (j >= gap) {
                    comparaciones++;
                }

                copia[j] = actual;
            }
        }

        System.out.println("Shell:");
        for (int i = 0; i < copia.length; i++) {
            System.out.print(copia[i] + " ");
        }
        System.out.println();

        System.out.println("Comparaciones: " + comparaciones);
        System.out.println("Cambios: " + cambios);
        System.out.println("Iteraciones: " + iteraciones);

        return new int[]{comparaciones, cambios, iteraciones};
    }
}