// Construir y mostrar un mensaje de bienvenida dinámico:
// ■ Crea una cadena base como "Hola mundo, hoy es :".
// ■ Usa las clases DateTimeFormatter, ZonedDateTime, e Instant para obtener la fecha
// actual en formato dd/MM/yyyy.
// ■ Concatena la fecha a la cadena base y añade un sufijo "!!!" para formar el mensaje
// completo.
// ■ Imprime el resultado final en la consola.
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class Main{
    
    public static void main(String[] args){
        ZonedDateTime zonedDateTime = ZonedDateTime.now(ZoneId.of("America/Buenos_Aires"));

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        String formattedDateTime = zonedDateTime.format(formatter);

        String cadena1 = "Hola Mundo. Hoy es: ";
        String cadena3 = "!!!";

        System.out.println(cadena1 + formattedDateTime + cadena3);

        

    }

}