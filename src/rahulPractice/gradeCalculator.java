package rahulPractice;

import java.util.Scanner;

public class gradeCalculator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter marks number");
        int marks = sc.nextInt();
        //int marks=85;
        char grade;

        if(marks >=90 && marks <= 100){
            grade = 'A';
        }
        else if(marks >= 80 && marks < 90){
            grade = 'B';
        }
        else if(marks >= 70 && marks < 80){
            grade = 'C';
        }
        else if(marks >= 60 && marks < 70){
            grade = 'D';
        }
        else {
            grade = 'F';
        }
        System.out.println("Your grade="+grade);

    }
}

