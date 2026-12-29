// 5) inverted half pyramid(roated by 180 deg)

/*
    *
   **
  ***
 ****
*****
*/

package patterns;
public class inverted_half_pattern_180deg {
    public static void main(String args[]){
        int n = 5;
             //outerloop, rowes 
        for(int i=1; i<=n; i++ ){
             //innerloop 1 ,this is for space print
           for(int j=1; j<=n-i; j++){ 
            System.err.print(" ");
           }
             //innerloop 2 ,this is for star print 
            for(int j=1; j<=i ;j++){
             System.out.print("* ");
            }
            System.out.println();
        }
    }
    
}
