package Lab7;

import java.util.Random;
import java.util.Scanner;

abstract class NumberRandomizer {
    abstract int randomizeBetween(int min, int max);
    abstract int[] randomizeUniqueInBetween(int min, int max, int amount);
}

class Number extends NumberRandomizer {
    private Random rand = new Random();

    @Override
    int randomizeBetween(int min, int max) {
        return rand.nextInt((max - min) + 1) + min;
    }

    @Override
    int[] randomizeUniqueInBetween(int min, int max, int amount) {
        // Validate that enough unique numbers exist in the range
        if (amount > (max - min + 1)) {
            throw new IllegalArgumentException("Amount exceeds available unique numbers in range");
        }

        int[] result = new int[amount];
        boolean[] used = new boolean[max - min + 1];

        int count = 0;
        while (count < amount) {
            int num = rand.nextInt((max - min) + 1) + min;
            int index = num - min;
            if (!used[index]) {       
                used[index] = true;
                result[count] = num;
                count++;
            }
        }
        return result;
    }
}

public class Ex2 {
    public static void main(String[] args) {
        Number randomizer = new Number();
        Scanner input = new Scanner(System.in);
        System.out.println("=== Number Randomizer ===");
        
        do {
        	System.out.println("1. In between");
        	System.out.println("2. Unique in between");
        	System.out.println("3. Quit");
        	
        	int choice = input.nextInt();
        	if(choice == 1) {
        		System.out.println("Enter Min:");
        		int min = input.nextInt();
        		System.out.println("Enter Max:");
        		int max = input.nextInt();
        		
        		System.out.println("Radom number between"+ min + " and " + max + " is: " + randomizer.randomizeBetween(min, max));
        	}
        	if(choice == 2) {
        		System.out.println("Enter Min:");
        		int min = input.nextInt();
        		System.out.println("Enter Max:");
        		int max = input.nextInt();
        		
        		System.out.println("Enter amount:");
        		int amount = input.nextInt();
        		
        		int[] unique = randomizer.randomizeUniqueInBetween(min, max, amount);
        		
        		System.out.print(amount + "Random number from "+ min + "to "+ max + "are: ");
        		for(int b: unique) {
        			System.out.print(b + " ");
        		}	
        	}
        	if(choice == 3) {
        		break;
        	}
        	
        }while(true);
        
    }
}