import java.util.Scanner;

public class Resta {
    Scanner scanner = new Scanner(System.in);

    public void Restar(){
        System.out.println("Ingrese numero:");
        int num1 = scanner.nextInt();

        System.out.println("Ingrese segundo numero: ");
        int num2 = scanner.nextInt();

        int resultado;
        resultado = num1 - num2;
        System.out.println("Este es el resultado: " + resultado);
    }
}
