// print number 1 to 5

public class recursion {

    public static void printNumber(int n){
        if (n == 6) { //base condition 
            return ;
        }
        System.out.println(n);
        printNumber(n+1); // function call itself again and again 
    }
    public static void main(String args[]){  // this is main functionn 
        int n = 1;
        printNumber(n);
    }
}
