# Java Constructors – Complete Documentation

## 1. What is a Constructor in Java?

A **constructor** in Java is a special member of a class used to initialize an object when it is created.

Whenever we create an object using the `new` keyword, the constructor is called automatically.

### Example

```java
class Student {

    String name;
    int age;

    Student() {
        name = "Uday";
        age = 22;
    }

    public static void main(String[] args) {

        Student s1 = new Student();

        System.out.println(s1.name);
        System.out.println(s1.age);
    }
}
```

**Output:**

```text
Uday
22
```

### Explanation

- `Student` is the class name.
- `Student()` is the constructor.
- `new Student()` creates an object and calls the constructor.
- The constructor initializes the instance variables.

---

## 2. Rules of Constructors

1. The constructor name must be the same as the class name.
2. A constructor does not have any return type, not even `void`.
3. A constructor is called automatically when an object is created.
4. Constructors are used to initialize objects.
5. Constructors can be overloaded.
6. Constructors cannot be declared as `static`.
7. Constructors can have access modifiers such as `public`, `private`, and `protected`.

---

## 3. Types of Constructors in Java

Java constructors are commonly classified into:

1. Default Constructor
2. No-Argument Constructor
3. Parameterized Constructor

### 3.1 Default Constructor

A **default constructor** is automatically provided by the Java compiler when we do not define any constructor in a class.

It initializes instance variables with their default values.

#### Example

```java
class Student {

    String name;
    int age;
    double marks;

    public static void main(String[] args) {

        Student s1 = new Student();

        System.out.println(s1.name);
        System.out.println(s1.age);
        System.out.println(s1.marks);
    }
}
```

**Output:**

```text
null
0
0.0
```

#### Explanation

- We did not create any constructor manually.
- Java automatically provides a default constructor.
- The object receives default values for its instance variables.

**Important:** The compiler provides a default constructor only when no constructor is explicitly declared in the class.

### 3.2 No-Argument Constructor

A **no-argument constructor** is a constructor explicitly written by the programmer that does not accept any parameters.

#### Example

```java
class Student {

    String name;
    int age;

    Student() {

        name = "Uday";
        age = 22;
    }

    public static void main(String[] args) {

        Student s1 = new Student();

        System.out.println(s1.name);
        System.out.println(s1.age);
    }
}
```

**Output:**

```text
Uday
22
```

#### Explanation

- `Student()` is a no-argument constructor.
- It does not accept any parameters.
- It initializes the instance variables with predefined values.

### 3.3 Parameterized Constructor

A **parameterized constructor** is a constructor that accepts parameters to initialize instance variables with values supplied during object creation.

#### Example

```java
class Student {

    String name;
    int age;

    Student(String n, int a) {

        name = n;
        age = a;
    }

    public static void main(String[] args) {

        Student s1 = new Student("Uday", 22);

        System.out.println(s1.name);
        System.out.println(s1.age);
    }
}
```

**Output:**

```text
Uday
22
```

#### Explanation

- `String n` and `int a` are constructor parameters.
- `"Uday"` is passed to `n`.
- `22` is passed to `a`.
- The constructor assigns these values to instance variables.

---

## 4. Difference Between Default and No-Argument Constructor

| Default Constructor | No-Argument Constructor |
|---|---|
| Automatically provided by the compiler. | Explicitly written by the programmer. |
| Provided only when no constructor is declared. | Can be written even if other constructors exist. |
| Takes no parameters. | Takes no parameters. |
| Performs default initialization. | Can perform custom initialization. |

---

## 5. Constructor Overloading

**Constructor overloading** means defining multiple constructors in the same class with different parameter lists.

Constructors can be overloaded based on:

1. Number of parameters.
2. Data types of parameters.
3. Order of parameters.

### Example

```java
class Student {

    Student() {
        System.out.println("No arguments");
    }

    Student(String name) {
        System.out.println("Name: " + name);
    }

    Student(String name, int age) {
        System.out.println(name + " " + age);
    }

    public static void main(String[] args) {

        Student s1 = new Student();

        Student s2 = new Student("Uday");

        Student s3 = new Student("Uday", 22);
    }
}
```

**Output:**

```text
No arguments
Name: Uday
Uday 22
```

### Explanation

- First constructor takes zero parameters.
- Second constructor takes one String parameter.
- Third constructor takes two parameters.
- Java selects the constructor based on the arguments passed.

---

## 6. Difference Between Constructor and Method

| Constructor | Method |
|---|---|
| Used to initialize an object. | Used to perform operations. |
| Name must match the class name. | Can have any valid method name. |
| Does not have a return type. | Must declare a return type, including `void`. |
| Called during object creation. | Called explicitly or through another method. |
| Can be overloaded. | Can also be overloaded. |

---

## 7. Default Values of Instance Variables

When an object is created, Java automatically assigns default values to its instance variables if they are not initialized.

| Data Type | Default Value |
|---|---|
| byte | 0 |
| short | 0 |
| int | 0 |
| long | 0L |
| float | 0.0f |
| double | 0.0d |
| char | '\\u0000' |
| boolean | false |
| String | null |
| Object | null |

**Note:** Local variables do not receive default values. They must be initialized before use.

---

## 8. Complete Example of Constructors

```java
class Student {

    String name;
    int age;
    int rollNo;

    // No-Argument Constructor
    Student() {
        name = "Unknown";
        age = 0;
        rollNo = 0;
    }

    // Parameterized Constructor
    Student(String n, int a, int r) {
        name = n;
        age = a;
        rollNo = r;
    }

    public static void main(String[] args) {

        Student s1 = new Student();

        Student s2 = new Student("Uday", 22, 101);

        System.out.println("Student 1:");
        System.out.println(s1.name);
        System.out.println(s1.age);
        System.out.println(s1.rollNo);

        System.out.println("Student 2:");
        System.out.println(s2.name);
        System.out.println(s2.age);
        System.out.println(s2.rollNo);
    }
}
```

**Output:**

```text
Student 1:
Unknown
0
0

Student 2:
Uday
22
101
```

---

## 9. Important Interview Questions

**Q1. What is a constructor?**

A constructor is a special member of a class used to initialize an object.

**Q2. Can a constructor have a return type?**

No. A constructor cannot have a return type, not even `void`.

**Q3. Can we overload constructors?**

Yes. We can define multiple constructors with different parameter lists.

**Q4. Can a constructor be private?**

Yes. Private constructors are commonly used in Singleton design patterns and utility classes.

**Q5. Can a constructor be static?**

No. Constructors cannot be declared static.

**Q6. What happens if we do not create a constructor?**

The Java compiler automatically provides a default constructor.

**Q7. Can we call one constructor from another constructor?**

Yes. We can use `this()` to call another constructor of the same class. It must be the first statement in the constructor.

---

## 10. Quick Revision

| Topic | Meaning |
|---|---|
| Constructor | Initializes an object |
| Default Constructor | Automatically provided by compiler |
| No-Argument Constructor | Programmer-defined constructor without parameters |
| Parameterized Constructor | Constructor that accepts parameters |
| Constructor Overloading | Multiple constructors with different parameter lists |
| `new` keyword | Creates an object and invokes its constructor |
| `this()` | Calls another constructor of the same class |

### Final Note

**Remember:** A constructor is automatically called when an object is created. Its main purpose is to initialize the object and assign initial values to its instance variables.

**Next Topics to Learn:**
1. `this` keyword in Java
2. Constructor Chaining
3. Copy Constructor
4. Constructor Overloading Practice
5. Inheritance and Constructors