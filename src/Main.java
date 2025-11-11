import java.util.Scanner;

public class Main {

    public static Persona buscarPersona(Persona[] personas, String nombreBuscado) {
        for (Persona p : personas) {
            if (p.nombre.equalsIgnoreCase(nombreBuscado)) {
                return p;
            }
        }
        return null;
    }

    public static Persona buscarPersona(Persona[] personas) {
        for (Persona p : personas) {
            if (p.edad > 25 && p.edad % 2 != 0) {
                return p;
            }
        }
        return null;
    }

    public static Persona buscarPersona(Persona[] personas, int valorNombre) {
        for (Persona p : personas) {
            int suma = 0;
            for (char c : p.nombre.toCharArray()) {
                suma += (int) c;
            }
            if (suma == valorNombre) {
                return p;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Persona[] personas = new Persona[] {
            new Persona("Ana", 25),
            new Persona("Luis", 30),
            new Persona("Maria", 28),
            new Persona("Carlos", 35),
            new Persona("Sofia", 22),
            new Persona("Jorge", 27),
            new Persona("Lucia", 24),
        };

        System.out.println("busqueda persona");
        System.out.println("1. Buscar por nombre");
        System.out.println("2. Buscar por edad impar y mayor a 25");
        System.out.println("3. Buscar por valor numérico del nombre");
        System.out.print("Elige una opción (1-3): ");
        int opcion = sc.nextInt();
        sc.nextLine();
        switch (opcion) {
            case 1:
                System.out.print("Ingresa el nombre a buscar: ");
                String nombre = sc.nextLine();
                Persona resultado1 = buscarPersona(personas, nombre);
                if (resultado1 != null)
                    System.out.println("Persona encontrada: " + resultado1);
                else
                    System.out.println("No se encontró ninguna persona con ese nombre.");
                break;

            case 2:
                Persona resultado2 = buscarPersona(personas);
                if (resultado2 != null)
                    System.out.println("Primera persona con edad impar y >25: " + resultado2);
                else
                    System.out.println("No se encontró ninguna persona con edad impar >25.");
                break;

            case 3:
                System.out.print("Ingresa el valor numérico a buscar: ");
                int valor = sc.nextInt();
                Persona resultado3 = buscarPersona(personas, valor);
                if (resultado3 != null)
                    System.out.println("Persona con valor de nombre " + valor + ": " + resultado3);
                else
                    System.out.println("No se encontró ninguna persona con ese valor de nombre.");
                break;

            default:
                System.out.println("Opción no válida.");
                break;
        }

        sc.close();
    }
}
