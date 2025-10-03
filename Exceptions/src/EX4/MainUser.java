package EX4;

public class MainUser {

	 public static void main(String[] args) {
	        User[] users = {
	            new User("Alice", 30),  
	            new User("", 25),       
	            new User("Bob", 16)     
	        };

	        for (User u : users) {
	            try {
	                u.validate();
	                System.out.println("Utilisateur validé : " + u);
	            } catch (InvalidUserException e) {
	               
	                ErrorLogger.log(e, "Validation échouée pour " + u + " : " + e.getMessage());
	                System.out.println("Validation échouée pour " + u + " (détails dans error.log)");
	            }
	        }
	    }
	 
}
