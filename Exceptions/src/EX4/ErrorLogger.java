package EX4;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Utility simple pour écrire les erreurs dans error.log (mode append),
 * en utilisant try-with-resources pour garantir la fermeture des flux.
 */
public class ErrorLogger {

	  private static final String LOG_FILE = "error.log";
	    private static final DateTimeFormatter FORMATTER =
	            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

	    /**
	     * Logue une exception avec un contexte.
	     * Utilise FileWriter en mode append et PrintWriter pour printStackTrace.
	     */
	    public static void log(Exception e, String context) {
	        try (FileWriter fw = new FileWriter(LOG_FILE, true);
	             PrintWriter pw = new PrintWriter(fw)) {

	            pw.println("[" + LocalDateTime.now().format(FORMATTER) + "] " + context);
	            e.printStackTrace(pw); 
	            pw.println(); 

	        } catch (IOException ioe) {
	            
	            System.out.println("Échec de l'écriture du log: " + ioe.getMessage());
	            ioe.printStackTrace(System.out);
	        }
	    }

	    /**
	     * Log non-exceptionnel (message simple).
	     */
	    public static void log(String message) {
	        try (FileWriter fw = new FileWriter(LOG_FILE, true);
	             PrintWriter pw = new PrintWriter(fw)) {
	            pw.println("[" + LocalDateTime.now().format(FORMATTER) + "] " + message);
	            pw.println();
	        } catch (IOException ioe) {
	            System.out.println("Échec de l'écriture du log: " + ioe.getMessage());
	            ioe.printStackTrace(System.out);
	        }
	    }
}
