import java.util.Scanner;

public class Notas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("¿Cuántas notas? ");
        int n = sc.nextInt();
        int apro = 0;
        int susp = 0;
        double suma = 0;
        for (int i = 1; i <= n; i++) {
            double nota;
            while (true) {
                System.out.print("Nota " + i + ": ");
                nota = sc.nextDouble();
                if (nota >= 0 && nota <= 10) break;
            }
            if (nota >= 5) apro++;
            else susp++;
            suma += nota;
        }
        double media = suma / n;
        System.out.println("Número de aprobados: " + apro);
        System.out.println("Número de suspensos: " + susp);
        System.out.printf("Media de notas: %.2f\n", media);

        sc.close();
    }
}
