public class TwoDarray {
    public static void main(String[] args) {
        int [][] num = new int [3][3];
        num [0][0] = 1;
        num [0][1] = 2;
        num [0][2] = 3;

        num [1][0] = 4;
        num [1][1] = 5;
        num [1][2] = 6;

        num [2][0] = 7;
        num [2][1] = 8;
        num [2][2] = 9;

        for(int row=0 ; row<3; row++){
            for(int col=0 ; col<3; col++ ){
                System.out.print(num[row][col] + " ");
            }
            System.out.println(" ");
        }

    }
}
