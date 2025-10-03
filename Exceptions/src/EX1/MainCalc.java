package EX1;
/**
 * Programme de test pour la classe Calculator.
 * Illustre l'utilisation de try–catch–finally pour gérer les exceptions.
 */
public class MainCalc {
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        try {
            
            System.out.println("10 / 2 = " + calc.div(10, 2));

           
            System.out.println("10 / 0 = " + calc.div(10, 0));

        } catch (ArithmeticException ex) {
          
            System.err.println("Erreur de calcul : " + ex.getMessage());
            ex.printStackTrace(System.err);

        } catch (Throwable t) {
            
            System.err.println("Erreur inattendue : " + t.getMessage());
            t.printStackTrace(System.err);

        } finally {
            System.out.println("Fin du calcul.");
        }
    }
}