import java.util.Scanner;

public class Calculadora {

    public int sumar(int a, int b) {
        return a + b;
    }

    public int sumar(int a, int b, int c) {
        return a + b + c;
    }

    public double sumar(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el primer número entero: ");
        int num1 = scanner.nextInt();
        System.out.print("Ingrese el segundo número entero: ");
        int num2 = scanner.nextInt();

        System.out.print("Ingrese el tercer número entero: ");
        int num3 = scanner.nextInt();

        System.out.print("Ingrese el primer número decimal: ");
        double dec1 = scanner.nextDouble();
        System.out.print("Ingrese el segundo número decimal: ");
        double dec2 = scanner.nextDouble();

        Calculadora calculadora = new Calculadora();

        int resultado1 = calculadora.sumar(num1, num2);
        System.out.println("Resultado de la suma de dos enteros: " + resultado1);

        int resultado2 = calculadora.sumar(num1, num2, num3);
        System.out.println("Resultado de la suma de tres enteros: " + resultado2);

        double resultado3 = calculadora.sumar(dec1, dec2);
        System.out.println("Resultado de la suma de dos decimales: " + resultado3);

        scanner.close();
    }
}
