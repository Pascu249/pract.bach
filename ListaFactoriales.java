import java.util.Scanner;
public class ListaFactoriales {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un número mayor que 0: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("El número debe ser mayor que 0.");
            return;
        }
        long factorial = 1;
        for (int i = 0; i <= n; i++) {
            if (i == 0) {
                factorial = 1;
            } else {
                factorial *= i;
            }
            System.out.println("Factorial de " + i + " = " + factorial);
        }
    }
}
