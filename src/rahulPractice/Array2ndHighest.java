package rahulPractice;

import java.util.Arrays;

public class Array2ndHighest {
    public static void main(String[] args) {

        int[] numbers = {12, 34, 10, 1, 100, 3, 4, 32};

       /* Arrays.sort(numbers);
        System.out.println(numbers[numbers.length-2]); //second largest so length-2*/

        //without sort function


            int max = numbers[0];
            int secondMax = numbers[0];

            for (int i = 0 ; i < numbers.length ; i++) {
                if (numbers[i] > max) {
                    secondMax = max;
                    max = numbers[i];
                }

                else if (numbers[i] > secondMax && numbers[i] != max) {
                    secondMax = numbers[i];
                }
            }
            System.out.println(secondMax);


    }
}
