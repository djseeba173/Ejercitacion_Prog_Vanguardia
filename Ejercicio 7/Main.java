
import java.util.ArrayList;

// Dado un vector de números enteros, escribe un programa que busque un valor específico. Si el
// valor está presente en el vector, el programa debe imprimir el valor y la posición (índice) de su
// primera aparición. Si el valor no se encuentra, el programa debe mostrar un mensaje indicando
// que no se encontró.


public class Main {
    public static void main(String[] args) {
        ArrayList<Integer> enteros = new ArrayList<>();

        enteros.add(2);
        enteros.add(4);
        enteros.add(5);
        enteros.add(7);
        enteros.add(3);
        enteros.add(17);
        enteros.add(35);

        Integer numEncontrado = null;
        Integer numBuscado = 5;
        int cont = 0;

        //Suponiendo que no existen numeros repetidos esta es la solucion
        while(numEncontrado == null && cont < enteros.size()){
            if(enteros.get(cont) == numBuscado){
                numEncontrado = enteros.get(cont);
                System.out.println("Numero buscado es: " + numEncontrado + " esta en la pos " + cont);
            }else{
                cont++;
            }
            
        }
        if(numEncontrado == null){
            System.out.println("El numero " + numBuscado + " no se encontró");
        }
        
        //Suponiendo que existen numeros repetidos esta es otra solucion
        for(int i = 0; i < enteros.size(); i++){
            if(enteros.get(i) == numBuscado){
                numEncontrado = enteros.get(i);
                System.out.println("Numero buscado es: " + numEncontrado + " esta en la pos " + i);
                
            }
        }
        if(numEncontrado == null){
            System.out.println("El numero " + numBuscado + " no se encontró");
        }

        

    }
}
