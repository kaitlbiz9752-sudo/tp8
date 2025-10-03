package EX4;

/**
 * Exception personnalisée (checked) pour utilisateur invalide.
 */

public class InvalidUserException extends Exception {
    public InvalidUserException(String message) {
        super(message);
    }
}