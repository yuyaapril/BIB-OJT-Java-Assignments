package main.java.Assignment5_Student_Management_System;

import java.util.ArrayList;

public class StudentManager {
    // Private ArrayList to hold students list
    private ArrayList<Student> studentList;

    // Create Constructor
    public StudentManager() {
        studentList = new ArrayList<>();
    }
    // <> = diamond operator generic type ကို compiler က အလိုအလျောက် ခန့်မှန်းပေး
    /* studentList ကို declare လုပ်တဲ့အချိန်မှာ
     private ArrayList<Student> studentList; လို့ရေးထားပြီးသား
     ဒါကြောင့် constructor မှာလည်း new ArrayList<Student>() လို့မပြန်ရေးပဲ
     **<> သုံးလိုက်တာနဲ့ Student type ဆိုတာကို Java က သိ
     */

    // 1.Add student
    public void addStudent(Student student) {
        studentList.add(student);
        System.out.println("Student " + student.getStudentFullName() + " (ID: " + student.getStudentId() + ") added successfully.");
    }

    // 2.Remove student by ID , Enhanced for loop (foreach loop)
    public boolean removeStudent(int studentId) {
        for (Student s : studentList) {
            if (s.getStudentId() == studentId) {
                studentList.remove(s);
                System.out.println("Student ID " + studentId + " removed successfully.");
                return true;
            }
        }
        System.out.println("Student ID " + studentId + " not found.");
        return false;
    }
    //foreach loop >> studentList ထဲမှာရှိတဲ့ Student object တစ်ခုချင်းစီကို loop ခေါ်
    /*s က temporary variable name
    s က loop တစ်ပတ်ချင်းစီမှာ studentList ထဲက Student object တစ်ခုကို ကိုင်ထားပြီး
    studentId နဲ့ တူ/မတူ စစ်မယ်။
    တူရင် → studentList.remove(s) လုပ်ပြီး list ထဲကနေ ပယ်ဖျက် */

    // 3.Find student by ID
    public Student findStudent(int studentId) {
        for (Student s : studentList) {
            if (s.getStudentId() == studentId) {
                return s;
            }
        }
        return null;
    }

    // 4.Print all students
    public void printAllStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No students available.");
        } else {
            System.out.println("\n--- Student List ---");
            for (Student s : studentList) {
                System.out.println(s.toString());
            }
        }
    }
    //toString() method က object အချက်အလက်တွေကို String (formatted text string) အဖြစ် return ပြန်ပေးတဲ့ method

    // 5.Calculate average GPA
    public double getAverageGpa() {
        if (studentList.isEmpty()) return 0.0;

        double sum = 0; //စုစုပေါင်းကိုတွက်ဖို့အတွက် ပထမအချိန်မှာ 0 နဲ့စတင်ရမယ်။ So initial value is zero
        for (Student s : studentList) {
            sum += s.getGpa();
        }
        return sum / studentList.size();
    }
}

