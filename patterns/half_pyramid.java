// 3) half pyramid

/*

*
**
***
****
*****

*/
package patterns;

public class half_pyramid{
    public static void main(String args[]){
         
        int n=5;
        // char[] alphabets = {'A', 'B','C','D','E'};

        //outerloop ,this is for row
        for(int i=0; i<=n; i++){
            //innerloop, this is for col, column ki limit row batayega 
            for(int j=0; j<=i; j++){
                System.err.print("* ");
            }
            System.out.println();
        }
    }
}
