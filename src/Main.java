import java.util.Scanner;

public class Main {
    private static MinHeap<Integer> minHeap = new MinHeap<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        menu();
    }

    public static void menu() {
        int opcion;

        do {
            System.out.println("\n=== MENÚ MONTÍCULO MÍNIMO ===");
            System.out.println("1. Insertar elemento");
            System.out.println("2. Eliminar mínimo");
            System.out.println("3. Ver mínimo (peek)");
            System.out.println("4. Crear montículo desde arreglo");
            System.out.println("5. Mostrar montículo");
            System.out.println("6. Ver tamaño");
            System.out.println("7. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    insertarElemento();
                    break;
                case 2:
                    eliminarMinimo();
                    break;
                case 3:
                    verMinimo();
                    break;
                case 4:
                    crearDesdeArreglo();
                    break;
                case 5:
                    mostrarMonticulo();
                    break;
                case 6:
                    verTamaño();
                    break;
                case 7:
                    System.out.println("¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        } while (opcion != 7);
    }

    private static void insertarElemento() {
        System.out.print("Ingrese el número a insertar: ");
        int numero = scanner.nextInt();
        minHeap.insertar(numero);
        System.out.println("Elemento " + numero + " insertado correctamente");
    }

    private static void eliminarMinimo() {
        Integer min = minHeap.eliminarMin();
        if (min != null) {
            System.out.println("Elemento mínimo eliminado: " + min);
        } else {
            System.out.println("El montículo está vacío");
        }
    }

    private static void verMinimo() {
        Integer min = minHeap.peek();
        if (min != null) {
            System.out.println("Elemento mínimo: " + min);
        } else {
            System.out.println("El montículo está vacío");
        }
    }

    private static void crearDesdeArreglo() {
        System.out.print("Ingrese la cantidad de elementos: ");
        int n = scanner.nextInt();
        Integer[] arreglo = new Integer[n];

        System.out.println("Ingrese los elementos:");
        for (int i = 0; i < n; i++) {
            System.out.print("Elemento " + (i + 1) + ": ");
            arreglo[i] = scanner.nextInt();
        }

        minHeap = new MinHeap<>(arreglo);
        System.out.println("Montículo creado desde arreglo");
    }

    private static void mostrarMonticulo() {
        minHeap.mostrarHeap();
    }

    private static void verTamaño() {
        System.out.println("Tamaño del montículo: " + minHeap.tamaño());
    }
}