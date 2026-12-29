package patterns;
// 10) Hollow Triangle Pattern

//      *
//     * *
//    *   *
//   *     *
//  *       *
// ***********

// import java.util.*;

public class hollow_triangle{
    
    public static void printPattern(int n)
    {
    
        // outer loop to handle rows
        for (int i = 1; i <= n; i++) {
          
            // inner loop to print spaces.
            for (int j = i; j < n; j++) {
                System.out.print(" ");
            }
          
            for (int k = 1; k <= (2 * i - 1); k++) {
                
                // printing stars.
                if (k == 1 || i == n || k == (2 * i - 1)) {
                    System.out.print("*");
                }
                
                // printing spaces.
                else {
                    System.out.print(" ");
                }
            }

            System.out.println("");
        }
    }

    // Driver Function
    public static void main(String args[])
    {
        int n = 6;
        printPattern(n);
    }
}
