import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Tiempo {
    private LocalDate fechaActual;

    public Tiempo() {
        this.fechaActual = LocalDate.now();
    }

    public String FechaLarga(){
        DateTimeFormatter FormaLarga = DateTimeFormatter.ofPattern("EEEE d 'de' MMMM 'de' yyyy", Locale.forLanguageTag("es-ES"));
        return this.fechaActual.format(FormaLarga);

    }
    public String FechaCorta(){
        DateTimeFormatter formaCorta = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return this.fechaActual.format(formaCorta);
    }
/*
	//anemico:
	public LocalDate FechaActual(){
	return this.fechaActual;
	}
*/
}
