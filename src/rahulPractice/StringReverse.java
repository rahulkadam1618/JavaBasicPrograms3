package rahulPractice;

import java.util.Scanner;

public class StringReverse {

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter inputed string");
        String usr_input=sc.next();

        //with inbuilt function

       /* StringBuilder sb=new StringBuilder(usr_input);
        System.out.println(sb.reverse());*/

        //without inbuilt function
        /*String reverse=" ";

        for(int i=usr_input.length()-1;i>=0;i--){
            reverse=reverse+usr_input.charAt(i);*/

            //with Array
        String reverse =" ";
        char[] arr=usr_input.toCharArray();
        for(int i=arr.length -1;i>=0;i--){
            reverse=reverse+arr[i];

        }
        System.out.println(reverse);
    }
}
