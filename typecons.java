public class typecons {
    public static void main(String args[]){
        student s1 = new student();
        student s2 = new student("preetam");
        student s3 = new student(1254);
    }
    
}
class student{
    String name;
    int Roll;
    student(){
        System.out.println(" non paramaterixed");
    }
    student(String name){//parameterized 
        this.name = name;
        System.out.println("constructor with name called :" +name);
    }
    student(int Roll){ //parameterized
        this.Roll=Roll;
        System.out.println("constructor with roll called :" +Roll);

    }
}
