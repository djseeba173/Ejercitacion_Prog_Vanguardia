import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Persona{
    private String nombre;
    private int edad;
    
    public Persona(String nombre, int edad){
        this.nombre = nombre;
        this.edad = edad;
    }
    
    @Override
    public String toString() {
        // TODO Auto-generated method stub
        return super.toString();
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}


public class GestorEdades {
    private HashMap<String, Integer> edades = new HashMap<>();
    private ArrayList<Persona> personas = new ArrayList<>();
    
    public void agregarEdad(String nombre, int edad) {
        personas.add(new Persona(nombre, edad));
        System.out.println(nombre + " ha sido agregado con edad " + edad + " ARRAYLIST");


        edades.put(nombre, edad);
        System.out.println(nombre + " ha sido agregado con edad " + edad);
    }

    public void eliminarEdad(String nombre) {
        boolean encontrado = false;
        int cont = 0;

        while(!encontrado & cont < this.personas.size()){
            encontrado = personas.get(cont).getNombre().equals(nombre);
            if(encontrado){
                personas.remove(cont);
                System.out.println(nombre + " Ha sido eliminado ARRAY LIST");
            }else{
                cont++;
            }
        }
        
        if(!encontrado) System.out.println(nombre + " no ha sido encontrado ARRAY LIST");

        if (edades.remove(nombre) != null) {
            System.out.println(nombre + " ha sido eliminado.");
        } else {
            System.out.println(nombre + " no se encontró.");
        }
    }

    public void mostrarEdades() {
        System.out.println("lista de edades ARRAYLIST: ");
        for (Persona persona  : personas) {
            System.out.println(persona.getNombre() + " : " + persona.getEdad() + " años ARRAYLIST");
        }

        System.out.println("Lista de edades:");
        for (Map.Entry<String, Integer> entrada : edades.entrySet()) {
            System.out.println(entrada.getKey() + ": " + entrada.getValue() + " años");
        }
    }

    public static void main(String[] args) {
        GestorEdades gestor = new GestorEdades();

        gestor.agregarEdad("Pedro", 25);
        gestor.agregarEdad("Pablo", 16);
        gestor.agregarEdad("Ismael", 81);
        gestor.agregarEdad("Rodrigo", 46);
        gestor.agregarEdad("Marcelo", 23);
        gestor.mostrarEdades();
        gestor.eliminarEdad("Pedro");
        gestor.eliminarEdad("Ismael");
        gestor.mostrarEdades();
        gestor.eliminarEdad("Pedro");
        gestor.eliminarEdad("Ismael");
        gestor.mostrarEdades();

    }
}
