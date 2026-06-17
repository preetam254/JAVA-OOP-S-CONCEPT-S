public class inherit {
    public static void main(String[] args) {
        mammal doob = new mammal();
        doob.eat();
        doob.breathe();
        doob.legs =4;
        System.out.println(doob.legs);

        dog d = new dog();
        d.eat();
        d.breathe();
         d.breed = "labrador";
         System.out.println(d.breed);
        }
}
class Animal {
    String color;
    void eat(){
        System.out.println("eats");
    }
    void breathe(){
        System.out.println("BREAthes");
    }
} 
// class Fish extends Animal {
//     int fins;

//     void Swim(){
//         System.out.println("swim");
//     }
//}
class mammal extends Animal {
    int legs;
}
class dog extends mammal{
    String breed;
}