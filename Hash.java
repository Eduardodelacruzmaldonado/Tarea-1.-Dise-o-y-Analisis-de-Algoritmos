import java.util.Arrays;
import java.util.HashSet;

public class Hash {
    public static void main(String[] args) {
        // Este programa utiliza un arreglo predefinido
        int k = 10;
        int[] arreglo = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        System.out.println("Arreglo: " + Arrays.toString(arreglo));
        System.out.println("Suma objetivo (K): " + k);
        HashSet<Integer> numerosVistos = new HashSet<>();
        boolean parEncontrado = false;
        for (int numeroActual : arreglo) {
            int complemento = k - numeroActual;

            if (numerosVistos.contains(complemento)) {
                System.out.println("\n¡Éxito! Se encontró un par.");
                System.out.println("El par es: " + complemento + " y " + numeroActual);
                parEncontrado = true;
                break;
            }
            numerosVistos.add(numeroActual);
        }
        if (!parEncontrado) {
            System.out.println("\nNo se encontró ningún par que sume " + k + ".");
        }
    }
}