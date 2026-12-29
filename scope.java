

   class scope {

    String name = "Uday";       // Instance variable
    static String college = "IPS Academy"; // Static variable

    public static void main(String[] args) {

        int marks = 85; // Local variable

        scope s = new scope();

        System.out.println("Student Name: " + s.name);
        System.out.println("College Name: " + college);
        System.out.println("Student Marks: " + marks);
    }
}

