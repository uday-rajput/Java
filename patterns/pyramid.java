//  10) 0-1 

/*
    1 
   0 1 
  1 0 1 
 0 1 0 1 
1 0 1 0 1 

*/

public class pyramid{
  public static void main(String args[]){

    int n=5;

    //outerloop,for rows
    for(int i=1; i<=n; i++){

      //space 
      for(int j=i; j<=n-1; j++){
        System.out.print(" ");
      }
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