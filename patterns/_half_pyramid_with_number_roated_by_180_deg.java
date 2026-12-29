

// rows -> outer loops
// columns -> inner loops

// 7) half pyramid with number (roated by 180 deg)

package patterns;
public class _half_pyramid_with_number_roated_by_180_deg{
    public static void main(String args[]){

      int n=5;

      //outerloop, print row 
      for(int i=1; i<=n; i++){
        // space prit
        for(int j=1; j<=n-i; j++){
          System.out.print(" ");
        }
        //innerloop , print col
        for(int j=1; j<=i; j++){
          System.out.print(j);
        }
        System.out.println();
      }
    }
}

