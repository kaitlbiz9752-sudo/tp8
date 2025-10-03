package EX2;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class FileUtil {

    public static List<Integer> readNumbers(String path) {
        List<Integer> list = new ArrayList<>();

        // 1) Premier essai : ouvrir comme fichier (chemin relatif ou absolu)
        File f = new File(path);
        if (f.exists() && f.isFile()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(f, StandardCharsets.UTF_8))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    line = line.trim();
                    if (line.isEmpty() || line.startsWith("#")) continue;
                    list.add(Integer.parseInt(line));
                }
                return list;
            } catch (IOException e) {
                System.err.println("I/O error (fichier): " + e.getMessage());
                return list;
            } catch (NumberFormatException e) {
                System.err.println("Format invalide (fichier): " + e.getMessage());
                return list;
            }
        }

        // 2) Deuxième essai : ouvrir comme ressource sur le classpath
        InputStream is = FileUtil.class.getResourceAsStream("/" + path); // cherche à la racine du classpath
        if (is == null) {
            // essai alternative : classloader sans slash
            is = FileUtil.class.getClassLoader().getResourceAsStream(path);
        }
        if (is != null) {
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    line = line.trim();
                    if (line.isEmpty() || line.startsWith("#")) continue;
                    try {
                        list.add(Integer.parseInt(line));
                    } catch (NumberFormatException nfe) {
                        System.err.println("Ligne invalide (ressource), ignorée : " + line);
                    }
                }
                return list;
            } catch (IOException e) {
                System.err.println("I/O error (ressource): " + e.getMessage());
                return list;
            }
        }

        // 3) si on arrive ici : fichier introuvable
        System.err.println("Fichier introuvable : " + path);
        return list;
    }
}