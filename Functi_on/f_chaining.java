package Functi_on;

// chaining of function 

public class f_chaining {
    public static void main(String[] args) {
        fun1();

        System.out.println("bye");
    }

    static void fun1(){
        fun2();
        System.out.println("hii");
    }

    static void fun2(){
        fun3();
        System.out.println("uday");
    }

    static void fun3(){
        System.out.println("name");
    }
}
