package rahulPractice;

import java.util.Arrays;
import java.util.Scanner;

public class arrayUserInput {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of users you want to enter");
        int size = sc.nextInt();

        String[] numbers = new String[size];
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Enter the number you want to enter");
            numbers[i] = sc.next();
        }

        System.out.println("Values Printing...");
        Arrays.sort(numbers);
        for (String num : numbers) {
            System.out.print(num);
        }

    }
}

