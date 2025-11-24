import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MinHeap<T extends Comparable<T>> {
    private List<T> heap;

    // Constructor para montículo vacío
    public MinHeap() {
        this.heap = new ArrayList<>();
    }

    // Constructor para heapify a partir de un arreglo
    public MinHeap(T[] array) {
        this.heap = new ArrayList<>(Arrays.asList(array));
        heapify();
    }

    // Inserta un nuevo elemento y realiza upHeapify
    public void insertar(T elemento) {
        heap.add(elemento);
        upHeapify(heap.size() - 1);
    }

    // Elimina y retorna el elemento mínimo
    public T eliminarMin() {
        if (heap.isEmpty()) {
            return null;
        }

        T min = heap.get(0);
        T ultimoElemento = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {
            heap.set(0, ultimoElemento);
            downHeapify(0);
        }

        return min;
    }

    // Retorna el elemento mínimo sin eliminarlo
    public T peek() {
        if (heap.isEmpty()) {
            return null;
        }
        return heap.get(0);
    }

    // Convierte el arreglo en un montículo válido
    public void heapify() {
        for (int i = (heap.size() / 2) - 1; i >= 0; i--) {
            downHeapify(i);
        }
    }

    // Restaura la propiedad del montículo hacia arriba
    private void upHeapify(int indice) {
        int indiceActual = indice;

        while (indiceActual > 0) {
            int indicePadre = (indiceActual - 1) / 2;

            if (heap.get(indiceActual).compareTo(heap.get(indicePadre)) < 0) {
                // Intercambiar con el padre
                intercambiar(indiceActual, indicePadre);
                indiceActual = indicePadre;
            } else {
                break;
            }
        }
    }

    // Restaura la propiedad del montículo hacia abajo
    private void downHeapify(int indice) {
        int indiceActual = indice;
        int tamaño = heap.size();

        while (true) {
            int hijoIzquierdo = 2 * indiceActual + 1;
            int hijoDerecho = 2 * indiceActual + 2;
            int menor = indiceActual;

            // Encontrar el hijo más pequeño
            if (hijoIzquierdo < tamaño &&
                    heap.get(hijoIzquierdo).compareTo(heap.get(menor)) < 0) {
                menor = hijoIzquierdo;
            }

            if (hijoDerecho < tamaño &&
                    heap.get(hijoDerecho).compareTo(heap.get(menor)) < 0) {
                menor = hijoDerecho;
            }

            // Si el menor no es el actual, intercambiar
            if (menor != indiceActual) {
                intercambiar(indiceActual, menor);
                indiceActual = menor;
            } else {
                break;
            }
        }
    }

    // Método auxiliar para intercambiar elementos
    private void intercambiar(int i, int j) {
        T temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    // Métodos auxiliares para mostrar información
    public boolean estaVacio() {
        return heap.isEmpty();
    }

    public int tamaño() {
        return heap.size();
    }

    public void mostrarHeap() {
        System.out.println("Montículo: " + heap);
    }
}