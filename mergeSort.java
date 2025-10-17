import java.util.Arrays;

public class mergeSort {
    public static int[] mergeSort(int[] lista) {

        //Dividir la array en 2 partes
        int mitad = lista.length / 2;
        int[] izquierda = Arrays.copyOfRange(lista, 0, mitad);
        int[] derecha = Arrays.copyOfRange(lista, mitad, lista.length);

        izquierda = mergeSort(izquierda);
        derecha = mergeSort(derecha);

        //implementar return ordenado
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
}

