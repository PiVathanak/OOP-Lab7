package Lab7;
import java.util.HashSet;
import java.util.Random;
import java.util.Scanner;
abstract class TextRandomizer {
	abstract char randomizeACharacter();
	abstract String randomizeAString(int length);
	abstract String[] randomizeStrings(int length, int amount);
}
class random extends TextRandomizer {
	Random rand = new Random();
	@Override
	char randomizeACharacter() {
		// TODO Auto-generated method stub
		return (char) (rand.nextInt(26) + 'a');
	}

	@Override
	String randomizeAString(int length) {
		// TODO Auto-generated method stub
		String result = "";
		for(int i = 0; i<length;i++) {
			result +=randomizeACharacter();
		}
		return result;
	}

	@Override
	String[] randomizeStrings(int length, int amount) {
		// TODO Auto-generated method stub
		HashSet<String> used = new HashSet<>(); 
        String[] result = new String[amount];
        int count = 0;

        while (count < amount) {
            String s = randomizeAString(length); 
            if (!used.contains(s)) {             
                used.add(s);
                result[count] = s;
                count++;
            }
        }
        return result;
    }
	
}
public class Ex3 {
	  public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        random text = new random();

	        System.out.println("==== Text Randomizer ===");
	        System.out.println("1.  A Character");
	        System.out.println("2.  A String");
	        System.out.println("3.  Unique Strings");
	        System.out.print("Choose an opt: ");
	        int choice = sc.nextInt();

	        switch (choice) {
	            case 1:
	                System.out.println("Random Character: " + text.randomizeACharacter());
	                break;

	            case 2:
	                System.out.print("Enter string length: ");
	                int len = sc.nextInt();
	                System.out.println("Random String: " + text.randomizeAString(len));
	                break;

	            case 3:
	                System.out.print("Enter string length: ");
	                int strLen = sc.nextInt();
	                System.out.print("Enter amount: ");
	                int amount = sc.nextInt();
	                String[] strings = text.randomizeStrings(strLen, amount);
	                System.out.println("Unique Strings:");
	                for (int i = 0; i < strings.length; i++) {
	                    System.out.println("  " + (i + 1) + ". " + strings[i]);
	                }
	                break;

	            default:
	                System.out.println("Invalid option!");
	        }
	        sc.close();
	    }
}
