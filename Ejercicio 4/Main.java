import java.util.HashSet;
import java.util.Iterator;


public class ConjuntoNombres {
    private HashSet<String> nombresUnicos = new HashSet<>();

    public void agregarNombre(String nombre) {
        if (nombresUnicos.add(nombre)) {
            System.out.println(nombre + " ha sido agregado.");
        } else {
            System.out.println(nombre + " ya existe en el conjunto.");
        }
    }

    public void mostrarNombres() {
        System.out.println("Nombres únicos:");
        for (String nombre : nombresUnicos) {
            System.out.println(nombre);
        }
    }

    public void mostrarNombresFor(){
        //NO ES IDEAL USAR UN FOR YA QUE NO TIENE ÍNDICE LOS HASHSETS
        //EN CASO DE NO QUERER USAR FOREACH ES MEJOR USAR WHILE ESTA ES LA MEJOR FORMA
        System.out.println("Nombres únicos: ");
        Iterator<String> iterador = nombresUnicos.iterator();
        for(; iterador.hasNext(); ){
            System.out.println(iterador.next());

        }
    }
    public static void main(String[] args) {
        ConjuntoNombres conjunto = new ConjuntoNombres();
        conjunto.agregarNombre("Ana");
        conjunto.agregarNombre("Daniel");
        conjunto.agregarNombre("Pablo");
        conjunto.agregarNombre("Marizza");
        conjunto.agregarNombre("Mia");
        conjunto.mostrarNombres();
        conjunto.agregarNombre("Ana");
        conjunto.mostrarNombres();
        conjunto.mostrarNombresFor();
    }
}
