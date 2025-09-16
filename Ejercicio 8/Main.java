
// elemento es la suma acumulativa de los elementos del vector original hasta esa posición.

public class Main {
    public static void main(String[] args) {
        int[] enteros = {1,2,3,4};
        int[] acumulativa = new int[enteros.length];

        int suma = 0;
        for(int i = 0; i < enteros.length; i++){
            suma += enteros[i];
            acumulativa[i] = suma;

        }

        System.out.println("El vector nuevo queda: ");
        for (int i : acumulativa) {
            System.out.println(" - " + i + " -");
        }

    }
}
