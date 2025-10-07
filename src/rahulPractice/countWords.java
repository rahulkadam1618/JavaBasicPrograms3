package rahulPractice;

import java.util.Scanner;

public class countWords {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Sentence");
        String sentence=sc.nextLine();

        String[] words=sentence.trim().split("\\s+");

        if(sentence.trim().isEmpty()){
            System.out.println("Number of words zero");
        }
        else{
            System.out.println("Number of words=" + words.length);
        }

        //sc.close();

    }
}
