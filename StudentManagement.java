import java.util.*;
import java.io.*;

// Student Class
class Student {
    int id;
    String name;
    int age;
    int marks;

    Student(int id, String name, int age, int marks) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.marks = marks;
    }

    String getGrade() {
        if (marks >= 80) return "A";
        else if (marks >= 60) return "B";
        else if (marks >= 40) return "C";
        else return "Fail";
    }

    void display() {
        System.out.println("ID: " + id +
                ", Name: " + name +
                ", Age: " + age +
                ", Marks: " + marks +
                ", Grade: " + getGrade());
    }
}

// Main Class
public class StudentManagement {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        loadFromFile();

        if (!login()) return;

        int choice;

        do {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Search Student");
            System.out.println("6. Sort Students (by Marks)");
            System.out.println("7. Show Topper");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1: addStudent(); break;
                case 2: viewStudents(); break;
                case 3: updateStudent(); break;
                case 4: deleteStudent(); break;
                case 5: searchStudent(); break;
                case 6: sortStudents(); break;
                case 7: showTopper(); break;
                case 8: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice!");
            }

        } while (choice != 8);
    }

    // 🔐 Login System
    static boolean login() {
        System.out.print("Enter Username: ");
        String user = sc.next();

        System.out.print("Enter Password: ");
        String pass = sc.next();

        if (user.equals("admin") && pass.equals("1234")) {
            System.out.println("Login Successful!");
            return true;
        } else {
            System.out.println("Invalid Credentials!");
            return false;
        }
    }

    // ➕ Add Student
    static void addStudent() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        for (Student s : students) {
            if (s.id == id) {
                System.out.println("ID already exists!");
                return;
            }
        }

        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();

        students.add(new Student(id, name, age, marks));
        saveToFile();
        System.out.println("Student Added Successfully!");
    }

    // 📄 View Students
    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }

        for (Student s : students) {
            s.display();
        }
    }

    // ✏️ Update Student
    static void updateStudent() {
        System.out.print("Enter ID to update: ");
        int id = sc.nextInt();

        for (Student s : students) {
            if (s.id == id) {
                sc.nextLine();
                System.out.print("Enter new name: ");
                s.name = sc.nextLine();

                System.out.print("Enter new age: ");
                s.age = sc.nextInt();

                System.out.print("Enter new marks: ");
                s.marks = sc.nextInt();

                saveToFile();
                System.out.println("Student Updated!");
                return;
            }
        }

        System.out.println("Student not found!");
    }

    // ❌ Delete Student
    static void deleteStudent() {
        System.out.print("Enter ID to delete: ");
        int id = sc.nextInt();

        Iterator<Student> it = students.iterator();

        while (it.hasNext()) {
            Student s = it.next();
            if (s.id == id) {
                it.remove();
                saveToFile();
                System.out.println("Student Deleted!");
                return;
            }
        }

        System.out.println("Student not found!");
    }

    // 🔍 Search Student
    static void searchStudent() {
        System.out.print("Enter ID to search: ");
        int id = sc.nextInt();

        for (Student s : students) {
            if (s.id == id) {
                System.out.println("Student Found:");
                s.display();
                return;
            }
        }

        System.out.println("Student not found!");
    }

    // 📊 Sort Students
    static void sortStudents() {
        students.sort((a, b) -> b.marks - a.marks);
        System.out.println("Students sorted by marks!");
    }

    // 🏆 Topper
    static void showTopper() {
        if (students.isEmpty()) {
            System.out.println("No data!");
            return;
        }

        Student top = students.get(0);

        for (Student s : students) {
            if (s.marks > top.marks) {
                top = s;
            }
        }

        System.out.println("Topper:");
        top.display();
    }

    // 💾 Save to File
    static void saveToFile() {
        try {
            FileWriter fw = new FileWriter("students.txt");
            for (Student s : students) {
                fw.write(s.id + "," + s.name + "," + s.age + "," + s.marks + "\n");
            }
            fw.close();
        } catch (Exception e) {
            System.out.println("Error saving file");
        }
    }

    // 📂 Load from File
    static void loadFromFile() {
        try {
            File file = new File("students.txt");
            if (!file.exists()) return;

            Scanner fileSc = new Scanner(file);

            while (fileSc.hasNextLine()) {
                String line = fileSc.nextLine();
                String[] data = line.split(",");

                students.add(new Student(
                        Integer.parseInt(data[0]),
                        data[1],
                        Integer.parseInt(data[2]),
                        Integer.parseInt(data[3])
                ));
            }

            fileSc.close();
        } catch (Exception e) {
            System.out.println("Error loading file");
        }
    }
}