package main.java.Assignment5_Student_Management_System;

public class Student {
    // Private instance variables
    private int studentId;
    private String firstName;
    private String lastName;
    private double gpa;
    private boolean isEnrolled;

    //  Create Parameter Constructor for student class
    public Student(int studentId, String firstName, String lastName, double gpa) {
        this.studentId = studentId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gpa = gpa;
        this.isEnrolled = true; // default = true
    }

    // Getter methods >> Class အတွင်းမှာရှိတဲ့ private variable ကို အပြင်ကနေ value ယူဖို့ သုံးတဲ့ method
    public int getStudentId() {
        return studentId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public double getGpa() {
        return gpa;
    }

    public boolean getIsEnrolled() {
        return isEnrolled;
    }

    // Setter methods (only GPA and enrollment can change)
    // Setter methods >> Class အတွင်းမှာရှိတဲ့ private variable ကို အပြင်ကနေ value ထည့်ပေးဖို့ (ပြင်ဖို့) သုံးတဲ့ method
    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public void setIsEnrolled(boolean isEnrolled) {
        this.isEnrolled = isEnrolled;
    }

    // Method: Get Full Name (student's firstname + lastname)
    public String getStudentFullName() {
        return firstName + " " + lastName;
    }

    // Override toString
    //@Override သုံးတာက အမှားမဖြစ်အောင်စစ်ပေးတယ်၊ code ဖတ်ရလွယ်စေတယ်၊ မိမိပြန်ရေးထားတဲ့ method ကို သေချာသုံးပေးစေတယ်
    @Override
    public String toString() {
        return "ID: " + studentId +
                ", Name: " + getStudentFullName() +
                ", GPA: " + gpa +
                ", Enrolled: " + (isEnrolled ? "true" : "false");
    }
}
