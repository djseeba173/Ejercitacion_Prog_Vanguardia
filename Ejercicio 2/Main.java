
// ■ Longitud: Calcula e imprime la longitud de la cadena "Programación en Java".
// ■ Concatenación: Combina las cadenas "Hola" y " Mundo" usando el método .concat()
// y el operador +, mostrando ambos resultados.
// ■ Comparación: Compara las cadenas "Java" y "java" para demostrar el uso de
// .equals() y .equalsIgnoreCase(), imprimiendo el resultado de cada una.
// ■ Búsqueda: En la cadena "El lenguaje de programación es Java.", encuentra el índice
// de la subcadena "Java" y verifica si contiene la palabra "programación".
// ■ Reemplazo: Reemplaza todas las ocurrencias de "perro" por "gato" en la cadena "El
// perro es mi mascota favorita. El perro es leal.".
// ■ Modificación:
// a. Extrae la subcadena que contiene los números de la cadena "Datos:
// 123456789".
// b. Convierte la misma cadena a mayúsculas y minúsculas.
// c. Elimina los espacios en blanco al inicio y final de la cadena " Hola
// Mundo ".
// ■ División: Divide la cadena "manzana,banana,naranja" en un arreglo de cadenas
// usando la coma como delimitador e imprime cada elemento del arreglo en una línea
// nueva.
// El programa debe imprimir un título claro para cada una de las secciones, indicando la
// operación que se está demostrando.

public class Main{
    public static void main(String[] args) {
        
        //Longitud
        System.out.println("Probando Longitud: ");
        String ejemplo = "Programacion en Java";
        System.out.println("La longitud del String 'Programacion en Java' es: " + ejemplo.length());
        
        //Concatenación
        System.out.println("Probando Concatenación: ");
        String hola = "hola";
        String mundo = "mundo";
        String union = hola.concat(mundo);
        String union2 = hola + " " + mundo;
        
        System.out.println("Union 1: ".concat(union));
        System.out.println("Union 2: " + union2);
        
        //Comparacion
        System.out.println("Probando Comparación: ");
        String javaMayus = "Java";
        String javaMinus = "java";
        String resultado1 = "";
        String resultado2 = "";
        
        if (javaMayus.equalsIgnoreCase(javaMinus)) resultado1 = "Son iguales!!";
        
        if (!javaMayus.equals(javaMinus)) resultado2 = "Son distintos!!";
        
        System.out.println("Usando ignoreCases: " + resultado1);
        System.err.println("Usando equals: " + resultado2);
        
        // ■ Búsqueda
        System.out.println("Probando Busqueda: ");
        
        String busqueda = "El lenguaje de programación es Java.";
        String palabraBuscada = "Java";
        String contiene = "";
        
        if (busqueda.contains("programación")) contiene = "si está";
        
        
        int indice = busqueda.indexOf(palabraBuscada);
        
        System.out.println("El indice de la palabra 'java' es: " + indice + " y la palabra 'programación' " + contiene);
        
        // ■ Reemplazo: Reemplaza todas las ocurrencias de "perro" por "gato" en la cadena "El
        // perro es mi mascota favorita. El perro es leal.".
        System.out.println("Probando Reemplazo: ");
        
        String reemplazar = "El perro es mi mascota favorita. El perro es leal.";
        
        String reemplazado = reemplazar.replace("perro", "gato");
        
        System.out.println("Antes: " + reemplazar);
        System.out.println("Ahora: " + reemplazado);
        
        // ■ Modificación:  
        // a. Extrae la subcadena que contiene los números de la cadena "Datos:
        // 123456789".
        System.out.println("Probando Modificaciòn: ");
        
        String original = "Datos: 123456789";
        String sinNumeros = original.replaceAll("\\d", "");
        
        
        System.out.println("String sin los numeros: ");
        System.out.println(sinNumeros); // Output: Datos: 
        // b. Convierte la misma cadena a mayúsculas y minúsculas.
        System.out.println("String en minuscula: ");
        System.out.println(sinNumeros.toLowerCase());
        // c. Elimina los espacios en blanco al inicio y final de la cadena " Hola Mundo "
        System.out.println(" Hola mundo - sin espacios en blanco");
        System.out.println(" Hola Mundo ".trim());
        
        // ■ División: Divide la cadena "manzana,banana,naranja" en un arreglo de cadenas
        // usando la coma como delimitador e imprime cada elemento del arreglo en una línea
        // nueva.
        System.out.println("Probando Divisiòn de Strings");
        String cadena = "manzana,banana,naranja";
        String[] cadenaSeparada = cadena.split(",");
        int cont = 1;
        for (String fruta : cadenaSeparada) {
            System.out.println("La fruta N°" + cont + " es " + fruta);
            cont++;
        }







        
        
        
        
        
        
        
        
        
    }
}