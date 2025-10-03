package EX4;

public class MainCalc {

	 public static void main(String[] args) {
	        Calculator calc = new Calculator();

	        try {
	            System.out.println("10 / 2 = " + calc.div(10, 2));
	            
	            System.out.println("10 / 0 = " + calc.div(10, 0));

	        } catch (ArithmeticException ex) {
	           
	            ErrorLogger.log(ex, "Erreur de calcul dans MainCalc : " + ex.getMessage());
	            System.out.println("Une erreur de calcul a été consignée dans error.log");

	        } finally {
	            System.out.println("Fin du calcul.");
	        }
	    }
	 
}
