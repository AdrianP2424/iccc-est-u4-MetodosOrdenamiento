import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] datos = {12, -7, 25, 0, -15, 33, 19, -22, 5, 48, -3};

        System.out.print("Insercion ascendente (true/false): ");
        boolean ins = sc.nextBoolean();

        Insercion.sort(datos, ins);

        System.out.print("Shell ascendente (true/false): ");
        boolean shell = sc.nextBoolean();

        Shell.sort(datos, shell);

        sc.close();
    }
}