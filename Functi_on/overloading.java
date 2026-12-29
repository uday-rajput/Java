package Functi_on;

public class overloading {
    public static void main(String[] args){
    // here we can call function 
    


    }
   
      // 1. Different number of parameters
    static void add(int a, int b) {
        System.out.println(a + b);
    }

    static void add(int a, int b, int c) {
        System.out.println(a + b + c);
    }

    // 2. Different data types
    static void add(double a, double b) {
        System.out.println(a + b);
    }

    // 3. Different order of parameters
    static void add(String a, int b) {
        System.out.println(a + " " + b);
    }

    static void add(int a, String b) {
        System.out.println(a + " " + b);
    }
}
