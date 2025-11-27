import java.util.Scanner;
public class NotaAmericana {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Escribe la nota: ");
        int nota = scanner.nextInt();
        if (nota < 0 || nota > 100) {
            System.out.println("La nota " + nota + " no es una nota correcta");
        } else if (nota >= 90) {
            System.out.println("A");
        } else if (nota >= 80) {
            System.out.println("B");
        } else if (nota >= 70) {
            System.out.println("C");
        } else if (nota >= 60) {
            System.out.println("D");
        } else {
            System.out.println("F");
        }
        scanner.close();
    }
}
