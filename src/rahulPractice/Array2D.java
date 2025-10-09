package rahulPractice;

public class Array2D {
    public static void main(String[] args) {
        //int[][] array2D = new int[3][3];
        int[][] array2D = {{2,5,3},{2,9,6,},{9,4,7}};

        for(int i=0;i<array2D.length;i++){
            for(int j=0;j<array2D[i].length;j++){
                System.out.print(array2D[i][j]);
                //System.out.print("*");
            }
            System.out.println(" ");
        }

    }
}
