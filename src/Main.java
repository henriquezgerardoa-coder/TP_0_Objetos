import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Tiempo tiempo = new Tiempo();

        //Modelo de Dominio No Anemica
        System.out.println("=== Formatos de Fecha ===");
        System.out.println("Formato Largo: " + tiempo.FechaLarga());
        System.out.println("Formato Corto: " + tiempo.FechaCorta());
    }
    /*
        // Modelo de Dominio Anemica
        LocalDate Fecha = tiempo.FechaActual();
        DateTimeFormatter formatoLarga = DateTimeFormatter.ofPattern("EEEE d 'de' MMMM 'de' yyyy", Locale.forLanguageTag("es-ES"));
        DateTimeFormatter formatoCorta = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println("=== Formatos de Fecha (Anémico) ===");
        System.out.println("Formato Largo: " + formatoLarga.format(Fecha));
        System.out.println("Formato Corto: " + formatoCorta.format(Fecha));
         }
*/
}