package rahulPractice;

public class ternary {
    /*public static void main(String[] args) {

        int age=13;
        String permit = age>18 ? "Yes" : "No";
        System.out.println(permit);
    }*/



//MAX value from 3
public static void main(String[] args) {
         int a=4;
         int b=0;
         int c=3;

         int max=(a>b) ? ((a>c) ? a : c) : ((b>c)? b:c);
        System.out.println(max);

    }
}