// Dado un vector de enteros y un número k, encontrar todos los pares de elementos cuyo valor
// sume exactamente k.
// Ejemplo: [2, 7, 11, 15, -2, 9], k = 9 → pares [2,7] y [11,-2].
import java.util.ArrayList;
import java.util.HashSet;

public class Main{
    public static void main(String[] args) {
        int[] enteros = {2,7,11,15,-2,9};
        int k = 9;
        HashSet<Integer> numeros = new HashSet<>();
        ArrayList<ArrayList<Integer>> pares = new ArrayList<>();


        for (int i : enteros){
            numeros.add(i);
        }

        
        for (Integer integer : numeros) {
            int resta = k-integer;
            if(numeros.contains(resta)){
                ArrayList<Integer> par = new ArrayList<>();
                par.add(integer);
                par.add(resta);
                pares.add(par);
            }
        }

        for (ArrayList<Integer> par : pares) {
            System.out.println(par);   
        }
    }
    }
