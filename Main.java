class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void displayPerson() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    int rollNumber;

    Student(String name, int age, int rollNumber) {
        super(name, age);
        this.rollNumber = rollNumber;
    }

    void displayStudent() {
        displayPerson();
        System.out.println("Roll Number: " + rollNumber);
    }
}

class Teacher extends Person {
    String subjectCode;

    Teacher(String name, int age, String subjectCode) {
        super(name, age);
        this.subjectCode = subjectCode;
    }

    void displayTeacher() {
        displayPerson();
        System.out.println("Subject Code: " + subjectCode);
    }
}

public class Main {
    public static void main(String[] args) {
        Student s = new Student("Aarav", 20, 101);
        Teacher t = new Teacher("Meera", 35, "CS101");

        s.displayStudent();
        System.out.println();
        t.displayTeacher();
    }
}

