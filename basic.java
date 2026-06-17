import java.util.*;
public class basic {
    int studentID;
    String studentName;
    String studentCity;
    public void study(){
        System.out.print("Studying");
    }
    public void study(String subject){ // method overloading
        System.out.print("Studying " + subject);
    }
    public void showInfo(){
        System.out.println("Student ID :" + studentID);
        System.out.println("Student Name :" + studentName);
        System.out.println("Student City :" + studentCity);
    }
    public basic(){
        System.out.println("Constructor called non - Parameterized");
    }
    public basic(int st){// constructor overloading
        System.out.println("Constructor called Parameterized");
    }
    public basic(double st){// constructor overloading
        System.out.println("Constructor called Parameterized double");
    }
    public basic(int i, String s, String c){// constructor overloading assign values to the variables
        studentID = i;
        studentName = s;
        studentCity = c;
    }
    public static void main(String[] args) {
       // basic st1;
        //st1 = new basic(12);
        // st1.studentID = 1254;
        // st1.studentName = "Preetam";
        // st1.studentCity = "Noida";
        // st1.showInfo();
        //st1.study();

        basic st2;
        st2 = new basic(12,"rahul","gorakhpur");
        // st2.studentID = 1233;
        // st2.studentName = "Preetam";
        // st2.studentCity = "Noida";
        st2.showInfo();
    }
}
