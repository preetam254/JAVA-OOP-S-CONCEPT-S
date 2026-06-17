public class constructor {
    public static void main (String args[]){
        Student s1 = new Student();
        Student s2 = new Student("123");
        Student s3 = new Student("preetam");
        //System.out.println(s1.name);
    }
}
class Student {
    String name;
    int roll;

    Student(){
        System.out.println(" constructor is called");
    }
    // Student(String name ){
    //     this.name = name;
    //   System.out.println("CONSTRUCTOR IS CALLED");
    //}
    Student(String name){
        this.name = name;
        System.out.println(name);
    }
    Student(int roll){
        this.roll = roll;
        System.out.println(roll);
    }
}
