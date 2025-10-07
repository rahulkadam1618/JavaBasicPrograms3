package rahulPractice;
import java.util.Scanner;
public class userInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your name");
        String name = sc.nextLine();

        System.out.println("Enter your age");
         int age = sc.nextInt();

        System.out.println("Your name=" +name+"your age is="+age);
//==================================================================================================
        // byte
        System.out.print("Enter a byte value: ");
        byte b = sc.nextByte();

        // short
        System.out.print("Enter a short value: ");
        short s = sc.nextShort();

        // long
        System.out.print("Enter a long value: ");
        long l = sc.nextLong();

        // float
        System.out.print("Enter a float value: ");
        float f = sc.nextFloat();

        // double
        System.out.print("Enter a double value: ");
        double d = sc.nextDouble();

        // boolean
        System.out.print("Enter a boolean value (true/false): ");
        boolean bool = sc.nextBoolean();

        // char (Scanner doesn’t have nextChar, so take string and get first char)
        System.out.print("Enter a character: ");
        char c = sc.next().charAt(0);

        // String (read full word)
        System.out.print("Enter a string (single word): ");
        String str = sc.next();

        // String with spaces (read full line)
        sc.nextLine(); // clear buffer
        System.out.print("Enter a sentence (with spaces): ");
        String sentence = sc.nextLine();

        // Display results
        System.out.println("\n--- Your Input ---");
        System.out.println("byte: " + b);
        System.out.println("short: " + s);
        System.out.println("long: " + l);
        System.out.println("float: " + f);
        System.out.println("double: " + d);
        System.out.println("boolean: " + bool);
        System.out.println("char: " + c);
        System.out.println("string (word): " + str);
        System.out.println("string (sentence): " + sentence);

    }

}
