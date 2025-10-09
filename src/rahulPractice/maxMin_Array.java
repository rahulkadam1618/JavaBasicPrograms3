package rahulPractice;

import java.util.Arrays;

public class maxMin_Array {
    public static void main(String[] args) {

        int [] array = {25,14,54,78,98,21,2,34,56};

         /* Arrays.sort(array);
        System.out.println(array[array.length-1]);*/

        //MAXIMUM=========
       /* int max=array[0];                         //consider 0th element is max OR compare with him
        for(int i=0;i< array.length;i++){
            if(array[i]>max)                    //compare all elements with max(first element)
                max=array[i];
        }
        System.out.println(max);*/


        //MINIMUN=======
        int min=array[0];
        for(int i=0;i<array.length;i++){
            if(array[i]<min)
                min=array[i];
        }
        System.out.println(min);



    }
}
