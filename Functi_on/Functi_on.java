   // function in java 

package Functi_on;

public class Functi_on{
public static void main(String[] args) {
  
    // we can also call two function at the same time   
    // greet();
    //   sayHello("uday"); // by Arguments
    // sum(0, 0);

    char x = sayHello("uday");
    System.out.println(x);

 }

 //1) No input No output
 static void greet(){ // when the the output or function return nothing we use "void"
    System.out.println("hello world");
    // return // this is optional
 }

 //2) input yes , No output
 static void sayHello(String name){ // number of parameters can be anything 
   System.out.println("hello " + name);
 }

 //3) No input , ouput yes
 static int num(){
    return 10 ;
 }

 //4)input yes , ouput yes

 static int sum(int a , int b){
    int mul = a * b ;
    return mul;
 }
 
}