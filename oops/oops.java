package oops;

public class oops {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();

        s1.Name = "uday";
        s1.RollNo = 543;
        s1.Age = 22;
        s1.Collage = "Ips Academy";

        s2.Name = "pari";
        s2.RollNo = 543;
        s2.Age = 22;
        s2.Collage = "Nill";

        s1.markedAttendence();
        s2.markedAttendence();

       s1.print();
       s2.print();
        

    }
}

class Student {
    String Name ;
    int RollNo ;
    int Age ;
    String Collage;

    void markedAttendence(){
        System.out.println("Attendence of "+ Name + "Marked");
    }
    
    void print(){
        System.out.println(Name + RollNo + Age + Collage);
    }
}

