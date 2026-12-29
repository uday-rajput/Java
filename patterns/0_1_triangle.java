// 9) 0-1 triangle

/*
1
0 1
1 0 1
0 1 0 1
1 0 1 0 1
*/
package patterns;
public class 0_1_triangle{
    public static void main(){
        int n = 5;

        //outerloop,for rows
        for(int i=1; i<=n; i++){
          //innerloop, for col
          for(int j=1; j<=i; j++){
            int sum= i+j;
            if(sum%2 == 0){// even value (1)
              System.out.print("1 ");
            }else{//odd value (0)
              System.out.print("0 ");
            }
          }
          System.out.println();
        }

      }
  public static void main(String args[]){

    int n=5;

    //outerloop,for rows
    for(int i=1; i<=n; i++){
      //innerloop, for col
      for(int j=1; j<=i; j++){
        int sum= i+j;
        if(sum%2 == 0){// even value (1)
          System.out.print("1 ");
        }else{//odd value (0)
          System.out.print("0 ");
        }
      }
      System.out.println();
    }

  }
}