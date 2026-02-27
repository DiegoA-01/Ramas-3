import java.util.Scanner;

public class Suma {
    Scanner scanner = new Scanner(System.in);

    public void Sumar(){
        System.out.println("Ingrese un numero.:");
        int num1 = scanner.nextInt();

        System.out.println("Ingrese otro numero:");
        int num2 = scanner.nextInt();

        int resultado;
        resultado = num1 + num2;
        System.out.println("Esta es la suma " + resultado);
    }
}
