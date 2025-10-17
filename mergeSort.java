import java.util.Arrays;
import java.util.Random;

public class mergeSort {
    public static int[] mergeSort(int[] lista) {

        if (lista.length <= 1) {
            return lista;
        }

        //Dividir la array en 2 partes
        int mitad = lista.length / 2;
        int[] izquierda = Arrays.copyOfRange(lista, 0, mitad);
        int[] derecha = Arrays.copyOfRange(lista, mitad, lista.length);

        izquierda = mergeSort(izquierda);
        derecha = mergeSort(derecha);

        return merge(izquierda, derecha);
}

    // Función que combina dos arreglos ordenados en uno solo ordenado
    private static int[] merge(int[] izquierda, int[] derecha) {
        int[] resultado = new int[izquierda.length + derecha.length];
        int i = 0, j = 0, k = 0;

        // Comparar y combinar en orden
        while (i < izquierda.length && j < derecha.length) {
            if (izquierda[i] <= derecha[j]) {
                resultado[k++] = izquierda[i++];
            } else {
                resultado[k++] = derecha[j++];
            }
        }

        // Agregar los elementos restantes (si los hay)
        while (i < izquierda.length) {
            resultado[k++] = izquierda[i++];
        }
        while (j < derecha.length) {
            resultado[k++] = derecha[j++];
        }
        return resultado;
    }

    //Función para generar arreglo aleatorio
    public static int[] generarLista(int tamaño) {
        Random rand = new Random();
        int[] lista = new int[tamaño];
        for (int i = 0; i < tamaño; i++) {
            lista[i] = rand.nextInt(1_000_000); // números entre 0 y 1,000,000
        }
        return lista;
    }

    public static void main(String[] args) {
        int[] tamaños = {100, 1000, 10000, 100000};

        System.out.println("Tamaño\tTiempo (ms)");
        for (int n : tamaños) {
            int[] lista = generarLista(n);

            long inicio = System.nanoTime();
            mergeSort(lista);
            long fin = System.nanoTime();

            double tiempoMs = (fin - inicio) / 1_000_000.0; // convertir a milisegundos
            System.out.printf("%d\t%.3f ms%n", n, tiempoMs);
        }
    }

}

