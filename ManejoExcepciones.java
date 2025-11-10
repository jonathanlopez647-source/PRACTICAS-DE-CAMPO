import java.util.Scanner;

// Excepción personalizada para números negativos
class NumeroNegativoException extends Exception {
    public NumeroNegativoException(String mensaje) {
        super(mensaje);
    }
}

public class ManejoExcepciones {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            // Solicitar al usuario que ingrese un número entero
            System.out.print("Ingrese un número entero: ");
            String input = scanner.nextLine();

            // Intentar convertir la entrada a entero
            int numero = Integer.parseInt(input);

            // Verificar si el número es negativo
            if (numero < 0) {
                throw new NumeroNegativoException("Error: El número no puede ser negativo.");
            }

            // Si todo está bien, mostrar el número ingresado
            System.out.println("Número ingresado: " + numero);

        } catch (NumberFormatException e) {
            // Captura de la excepción si el valor ingresado no es un número entero
            System.out.println("Error: Debes ingresar un número entero válido.");

        } catch (NumeroNegativoException e) {
            // Captura de la excepción personalizada si el número es negativo
            System.out.println(e.getMessage());
        } finally {
            // Cerrar el scanner al final
            scanner.close();
        }
    }
}
