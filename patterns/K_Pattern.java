// 11)  K Pattern


/*
******
*****
****
***
**
*
**
***
****
*****
******
*/
package patterns;
public class K_Pattern{
    public static void main(){
        int n = 4 ;
        
        //outerloop 1
        for(int i=1; i<=n; i++){
            //innerloop
            for(int j=i; j<=n; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    
        //outerloop 2
        for(int i=1; i<=n; i++){
            //innerloop
            for(int j=1; j<=i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}