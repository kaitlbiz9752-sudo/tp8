package EX4;

import java.util.List;

public class MainFile {

	public static void main(String[] args) {
        String path = "numbers.txt"; 
        List<Integer> nums = FileUtil.readNumbers(path);
        System.out.println("Nombres lus : " + nums);
        System.out.println("Si des erreurs sont survenues, elles ont été consignées dans error.log");
    }
	
}
