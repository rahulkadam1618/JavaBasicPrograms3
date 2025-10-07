package rahulPractice;

public class palindrome {
    public static void main(String[] args) {

        String str="madam";
        String reversed="";

        for(int i=str.length()-1;i>=0;i--){
            reversed=reversed+str.charAt(i);
        }

        //if(reversed.equalsIgnoreCase(str))
        if(reversed.equals(str)){
            System.out.println("String is palindrome");
        }
        else{
            System.out.println("String is not palindrome");
        }



    }
}
