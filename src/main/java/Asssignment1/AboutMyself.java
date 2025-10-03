package main.java.Asssignment1;

public class AboutMyself {
    public static void main(String[] args) {

        // Using Java Data Types to describe myself
        String name = "Yu Nandar Hlaing";  // String data type
        int age = 25;                      // int data type
        double height = 5.1;               // double data type (in feet)
        char gender = 'F';                 // char data type
        boolean isStudent = true;          // boolean data type
        String hobby = "Coding and Music"; // another String
        long phoneNumber = 408888264L;  // long data type
        float weight = 48.5f;              // float data type (in kg)

        //float → 4 bytes (stores up to ~7 decimal digits)
        //double → 8 bytes (stores up to ~15 decimal digits)

        // Printing output
        System.out.println("---- About Myself ----");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age + " years old");
        System.out.println("Height: " + height + " feet");
        System.out.println("Weight: " + weight + " kg");
        System.out.println("Gender: " + gender);
        System.out.println("Student: " + isStudent);
        System.out.println("Hobby: " + hobby);
        System.out.println("Phone Number: +" + phoneNumber);
    }
}
