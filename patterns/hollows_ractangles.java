// hollows ractangles
  /*
      * * * * * 
      *       *
      *       *
      *       *
      * * * * *
 */
package patterns;
// import java.util.*;

public class hollows_ractangles {
    public static void main(String srgs[]){
        
        int n = 4;
        int m = 5;
        //outerloop, this is for rows
         for(int i=1; i<=n; i++){
            //innerloop, this is for col
             for(int j=1; j<=5; j++){
                //cell ->(i,j), this is for emptry space in pattern
                if( i==1 || j==1 || i==n || j==m){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
             }
             System.out.println("");
         }

    }
}
