package rahulPractice;
import java.util.Scanner;

public class firstWord{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter sentence");
        String sentence=sc.nextLine();

        String[] words=sentence.trim().split("\\s+");

        System.out.println("First letter of each word");
        for(String word : words){                             //Iterates over each word in the array
            if(!word.isEmpty()){
                System.out.print(word.charAt(0) + " ");

            }
        }
        sc.close();

    }
}
