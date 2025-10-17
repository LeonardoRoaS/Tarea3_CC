import java.util.Arrays;

public class mergeSort {
    public static int[] mergeSort(int[] lista) {

        //Dividir la array en 2 partes
        int mitad = lista.length / 2;
        int[] izquierda = Arrays.copyOfRange(lista, 0, mitad);
        int[] derecha = Arrays.copyOfRange(lista, mitad, lista.length);

        izquierda = mergeSort(izquierda);
        derecha = mergeSort(derecha);
    }
}
