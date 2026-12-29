// bit manipulation 

// 1 ) get bit 
 /*
public class Bits{
    public static void main (String args[]){
        int n = 5; //0101
        int pos = 3;
        int bitmask = 1<<pos;
        
        if((bitmask & n) == 0){
            System.out.println("the number is zero");
        }
        else{
          System.out.println("the number is one");
        }
    }
}

*/

// 2) set bit 

/*public class Bits{
    public static void main (String args[]){
        int n = 5; //0101
        int pos = 1;
        int bitmask = 1<<pos;
        int final_num = bitmask | n ;
        
            System.out.println(final_num);
      
    }
}
 */

// 3) clear bit 

// public class Bits{
//     public static void main (String args[]){
//         int n = 5; //0101
//         int pos = 1;
//         int bitmask = 1<<pos;
//         int final_num = bitmask | n ;
        
//             System.out.println(final_num);
      
//     }
// }

// 4)update bit
 
// import java.util.*;

// public class Bits{
//       public static void main(String args[]){

//         Scanner Sc = new Scanner(System.in);
        
//         int oper = Sc.nextInt();
//         // operatioon oper = 1 set bit , oper = 0 clear bit 
//         int n = 5; //0101
//         int pos = 1;
        
//         int bitmask = 1<<pos;
//         if(oper==1){
//             //set bit
//             int newNumbwr = bitmask | n ;
//             System.out.println(newNumbwr);
//         }
//         else{
//             // claer bit
//            int newBitmask = ~(bitmask);
//            int newNumber = newBitmask & n;
//            System.out.println(newNumber);
//         }

//     }
// }