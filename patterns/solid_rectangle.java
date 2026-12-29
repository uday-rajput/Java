/*
     * * * * *
     * * * * *
     * * * * *
     * * * * *
 */  
 package patterns;
// import java.util.*;

public class solid_rectangle{
    public static void main(String args[]){
        int n = 4;
        int m = 5;
              //outer loop , this is for row print 
        for(int i=1; i<=n; i++){  
            //innerloop , this is for column print 
            for(int j=0; j<=m; j++){
                System.out.print("* ");
            }
            System.out.println("");
        }
    }

}

