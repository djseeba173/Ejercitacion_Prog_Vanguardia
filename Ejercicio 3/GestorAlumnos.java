import java.util.ArrayList;

public class GestorAlumnos {
    private ArrayList<String> alumnos = new ArrayList<>();

    public void agregarAlumno(String nombre) {
        alumnos.add(nombre);
        System.out.println(nombre + " ha sido agregado.");
    }

    public void eliminarAlumno(String nombre) {
        if (alumnos.remove(nombre)) {
            System.out.println(nombre + " ha sido eliminado.");
        } else {
            System.out.println(nombre + " no se encontró.");
        }
    }

    public void mostrarAlumnos() {
        System.out.println("Lista de alumnos:");
        for (String alumno : alumnos) {
            System.out.println(alumno);
        }
    }

    public static void main(String[] args) {
        GestorAlumnos gestor = new GestorAlumnos();
        gestor.agregarAlumno("Juan");
        gestor.agregarAlumno("Carlos");
        gestor.agregarAlumno("Manuel");
        gestor.agregarAlumno("Marizza");
        gestor.agregarAlumno("Pablo");
        
        gestor.mostrarAlumnos();
        
        gestor.eliminarAlumno("Juan");
        gestor.eliminarAlumno("Carlos");
        gestor.eliminarAlumno("Manuel");
        
        gestor.mostrarAlumnos();
        
        gestor.eliminarAlumno("Manuel");
        gestor.mostrarAlumnos();


    }
}
