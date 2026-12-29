public class type_conversion {
    public static void main(String[] args) {
                    //1) implicit conversion 
                      //(byte to int )
        // byte b = 24 ;

        // int i = b;
        // System.out.println(i); //out put is 24
         
                      // (char to int) 
        // char c = 'a';
        // int n;
        
        // n = c;
        // System.out.println(n);// output is 97 beacuse "97" is unicode value of "A" 

                    // 2) explicit conversion 
                    //   (int to byte)
        // int i = 300 ;
        // byte b ;
        
        // b = (byte)i; // (byte) — This is the cast operator and this is called type casting 
        // System.out.println(b); // 300 % 256 = output is "44"

                    // 3) truncating conversion

        // float f = 15.0856f ; 
        // int i ;
        // i = (int)f;
        // System.out.println(i); // out put is "15" beacuse The decimal part is removed, so data may be lost.

                    // 4 ) type promotion 
        byte b = 42;
        char c = 'a';
        short s = 1024;
        int i = 50000;
        long l = 100000L;
        float f = 5.67f;
        double d = 0.1234;

        double result = (f * b) + (i / c) + (l / s) - (d * s);

        // f * b  ---> float
        // i / c  ---> integer
        // l / s  ---> long
        // d * s  ---> double

        // float + integer ---> float
        // float + long ---> float
        // float - double ---> double

        System.out.println("f * b = " + (f * b));
        System.out.println("i / c = " + (i / c));
        System.out.println("l / s = " + (l / s));
        System.out.println("d * s = " + (d * s));

        System.out.println("----------------------");
        System.out.println("result = " + result);
        
    }
}


// note :- boolean to any data type , these conversion are not possible 

