# Java OOPs Concepts and Naming Conventions

Beginner-friendly notes covering two foundational Java topics:

1. Object-Oriented Programming (OOPs)
2. Java Naming Conventions

---

## 1. Object-Oriented Programming (OOPs)

### What is OOPs?

Object-Oriented Programming (OOPs) is a programming approach in which a program is organised using **classes** and **objects**. It helps developers write reusable, organised, and maintainable code.

### Why do we use OOPs?

- **Code reusability:** Existing code can be reused through inheritance and composition.
- **Organisation:** Related data and methods can be grouped together.
- **Maintainability:** Code is easier to update and manage.
- **Security:** Encapsulation helps control access to data.
- **Flexibility:** Polymorphism allows one interface or method name to support different behaviours.

### Problems with programming without OOPs

In a large program written without a clear structure, data and functions can become scattered. This can lead to duplicated code, difficult maintenance, and accidental changes to data. OOPs provides a way to organise related data and behaviour together.

### Class

A **class** is a blueprint or template used to create objects. It defines the data and behaviour that its objects can have.

Example:

```java
class Student {
    String name;
    int age;

    void study() {
        System.out.println(name + " is studying.");
    }
}
```

### Object

An **object** is an instance of a class. It has its own state (data) and can use the behaviours defined by its class.

```java
Student studentOne = new Student();
studentOne.name = "Rahul";
studentOne.age = 22;
studentOne.study();
```

In this statement:

- `Student` is the class name.
- `studentOne` is a reference variable.
- `new Student()` creates an object.
- `studentOne` refers to that object.

### Properties and behaviours

- **Properties:** Data that describes an object, such as `name`, `age`, and `rollNumber`.
- **Behaviours:** Actions an object can perform, represented by methods, such as `study()` or `displayDetails()`.

### Data members and member functions

- **Data members:** Variables declared inside a class.
- **Member functions:** Methods declared inside a class.

### Types of variables in Java classes

#### 1. Instance variable

An instance variable is declared inside a class but outside methods, constructors, and blocks. Each object has its own copy.

```java
class Student {
    String name; // instance variable
}
```

#### 2. Local variable

A local variable is declared inside a method, constructor, or block. It can be used only within that area.

```java
void display() {
    int marks = 85; // local variable
    System.out.println(marks);
}
```

#### 3. Static variable

A static variable belongs to the class and is shared by all objects of that class.

```java
class Student {
    static String college = "IPS Academy";
}
```

### The `this` keyword

The `this` keyword refers to the current object. It is often used to distinguish an instance variable from a parameter with the same name.

```java
class Student {
    String name;

    void setName(String name) {
        this.name = name;
    }
}
```

Here, `this.name` refers to the instance variable, while `name` refers to the method parameter.

### The four pillars of OOPs

#### 1. Encapsulation

Encapsulation means combining data and the methods that work on that data inside a class, while controlling access to the data. In Java, it is commonly implemented using `private` fields and public getter/setter methods.

#### 2. Inheritance

Inheritance allows one class to acquire accessible properties and methods from another class. It supports code reuse.

#### 3. Polymorphism

Polymorphism means “many forms.” It allows the same method name or interface to have different behaviours. Common examples in Java include method overloading and method overriding.

#### 4. Abstraction

Abstraction means showing essential features while hiding implementation details. Java supports abstraction through abstract classes and interfaces.

### Complete example

```java
class Student {
    String name;
    int age;
    int rollNumber;
    static String college = "IPS Academy";

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("College: " + college);
    }
}

public class Main {
    public static void main(String[] args) {
        Student studentOne = new Student();

        studentOne.name = "Rahul";
        studentOne.age = 22;
        studentOne.rollNumber = 101;

        studentOne.displayDetails();
    }
}
```

---

## 2. Java Naming Conventions

### What are naming conventions?

Naming conventions are commonly followed guidelines for naming classes, variables, methods, packages, and constants. They make code easier to read, understand, and maintain.

Naming conventions are generally recommendations, not rules enforced by the Java compiler. However, Java identifier rules must still be followed.

### Common naming conventions

| Program element | Convention | Example |
|---|---|---|
| Class | PascalCase | `StudentDetails` |
| Interface | PascalCase | `RunnableTask` |
| Variable | camelCase | `studentName` |
| Method | camelCase | `displayDetails()` |
| Object reference | camelCase | `studentOne` |
| Constant | UPPER_SNAKE_CASE | `MAX_MARKS` |
| Package | lowercase | `studentmanagement` |

### 1. Class and interface names: PascalCase

Start each word with a capital letter. Do not use spaces or underscores between words.

```java
class StudentDetails {
}

interface PaymentService {
}
```

### 2. Variable and method names: camelCase

Start with a lowercase letter. Capitalise the first letter of each following word.

```java
String studentName;
int totalMarks;

void displayDetails() {
}
```

### 3. Constant names: UPPER_SNAKE_CASE

Use capital letters and underscores between words. Constants are commonly declared with `static final`.

```java
static final int MAX_MARKS = 100;
static final double PI_VALUE = 3.14159;
```

### 4. Package names: lowercase

Package names are written in lowercase. In larger projects, organisations often use reversed domain names as the beginning of package names.

```java
package studentmanagement;
// Example of a longer package name:
package com.college.student;
```

### Important Java identifier rules

- An identifier cannot contain spaces.
- An identifier cannot start with a digit.
- Java keywords such as `class`, `int`, and `public` cannot be used as identifiers.
- Identifiers can contain letters, digits, underscores (`_`), and dollar signs (`$`).
- Java is case-sensitive: `studentName` and `StudentName` are different identifiers.
- Choose meaningful names that explain the purpose of the variable, method, or class.

### Example using naming conventions

```java
class StudentDetails {
    String studentName;
    int studentAge;
    int rollNumber;

    static String collegeName = "IPS Academy";
    static final int MAX_MARKS = 100;

    void displayDetails() {
        System.out.println(studentName);
        System.out.println(studentAge);
        System.out.println(rollNumber);
        System.out.println(collegeName);
    }
}

public class Main {
    public static void main(String[] args) {
        StudentDetails studentOne = new StudentDetails();

        studentOne.studentName = "Rahul";
        studentOne.studentAge = 22;
        studentOne.rollNumber = 101;

        studentOne.displayDetails();
    }
}
```

---

## Quick revision

### OOPs

- **Class:** Blueprint for creating objects.
- **Object:** Instance of a class.
- **Instance variable:** Separate copy for each object.
- **Local variable:** Declared inside a method, constructor, or block.
- **Static variable:** Shared at class level.
- **`this`:** Refers to the current object.
- **Four pillars:** Encapsulation, Inheritance, Polymorphism, and Abstraction.

### Naming conventions

- **PascalCase:** Class and interface names — `StudentDetails`.
- **camelCase:** Variables, methods, and object references — `studentName`.
- **UPPER_SNAKE_CASE:** Constants — `MAX_MARKS`.
- **lowercase:** Package names — `studentmanagement`.

## Practice

1. Create a `Student` class with `name`, `age`, and `rollNumber` variables.
2. Add a method named `displayDetails()` to print the student's information.
3. Create two objects of the `Student` class and assign different values.
4. Declare a constant named `MAX_STUDENTS` using the correct naming convention.
5. Identify the class name, object reference, instance variables, and method in your program.

---

**Purpose:** These notes are for beginner-level Java learning and revision.
