package constructors;
public class constructors {
    public static void main(String[] args) {
      Student s1 = new Student();

      //how we create a object for parametreize constructor 
    //   Student s2 = new Student("rohit" ,28 , 543 , "IIt G");

    System.out.println(s1.name);
    System.out.println(s1.rollno);
    System.out.println(s1.age);
    System.out.println(s1.collage);     
    }
}
 
class Student{

    String name; 
    int rollno;
    int age;
    String collage;
    
    //constructor
    Student(){  
        name = "prai";
        age = 22;
        rollno = 543;
        collage = "davv";

    }
    //  Default constructor 
    // Student(){

    // }

    // parameterize constructor
    Student(String n , int a , int rn , String c){
        name = n; 
        age = a;
        rollno = rn;
        collage = c;
    }
   
    void markedAttandance(){
        System.out.println("Attandance Marked" + name);
    }

} 