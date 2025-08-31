import java.util.Arrays;
import java.util.Scanner;

public class Arreglos {
    public static void main(String[] args) {
        // Este programa pide el tamaño del arreglo y los elementos del arreglo

        int k=10;
        System.out.println("Introduzca el tamaño de su arreglo:");
        int x=tamanioarreglo();
        System.out.println("Introduzca los valores de su arreglo:");
        int[] arreglo=new int[x];
        for (int i = 0; i < arreglo.length; i++) {
            arreglo[i]=tamanioarreglo();
        }
        System.out.println("Su arreglo es");
        System.out.println(Arrays.toString(arreglo));
        for (int i = 0; i < arreglo.length; i++) {
            for (int j = i; j < arreglo.length; j++) {
                if(arreglo[i]+arreglo[j]== k){
                    System.out.println("La operacion A[x]+ A[x’] = K , si cumple");
                    System.out.println(arreglo[i]+"+"+arreglo[j]);
                } else {
                    System.out.println("La operacion A[x]+ A[x’] = K , no cumple");
                    System.out.println(arreglo[i]+"+"+arreglo[j]);
                }
            }
        }
    }
    public static int tamanioarreglo(){
        Scanner scanner=new Scanner(System.in);
        return scanner.nextInt();
    }

}
