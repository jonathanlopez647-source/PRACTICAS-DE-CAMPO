import java.util.ArrayList;

public class ColeccionesArrayList {

    public static void main(String[] args) {
        ArrayList<String> estudiantes = new ArrayList<>();

        estudiantes.add("Jonathan Quezada");
        estudiantes.add("Monica Ganoza");
        estudiantes.add("Juan Perez");
        estudiantes.add("Marina Campos");
        estudiantes.add("Luis Martínez");

        System.out.println("Lista completa de estudiantes:");
        for (String estudiante : estudiantes) {
            System.out.println(estudiante);
        }

        estudiantes.remove(2);

        System.out.println("\nLista de estudiantes después de eliminar el tercer nombre:");
        for (String estudiante : estudiantes) {
            System.out.println(estudiante);
        }
    }
}
