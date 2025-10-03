package EX4;

import java.io.*;
import java.util.*;

/**
 * Lit un fichier de nombres (un entier par ligne).
 * Logue les erreurs (I/O et format) dans error.log via ErrorLogger.
 */
public class FileUtil {

	 public static List<Integer> readNumbers(String path) {
	        List<Integer> list = new ArrayList<>();

	        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
	            String line;
	            int lineNumber = 0;

	            while ((line = reader.readLine()) != null) {
	                lineNumber++;
	                line = line.trim();
	                if (line.isEmpty()) continue;

	                try {
	                    list.add(Integer.parseInt(line));
	                } catch (NumberFormatException nfe) {
	                   
	                    ErrorLogger.log(nfe, "Format invalide dans '" + path + "' - ligne " + lineNumber + " : '" + line + "'");
	                }
	            }

	        } catch (IOException ioe) {
	        
	            ErrorLogger.log(ioe, "I/O error lors de la lecture de '" + path + "'");
	        }

	        return list;
	    }
	 
}
