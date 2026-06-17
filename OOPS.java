public class OOPS {
    public static void main(String[] argd) {
        Pen p1 = new Pen();
        p1.setColor("Blue");  // Corrected method call
        System.out.println(p1.Color);  
        p1.settip(5);
        System.out.println(p1.tip); 
        Pen.student s1 = p1.new student(); 
        p1.setColor("yellow");
        s1.name = "John";
        s1.age = 18;
        s1.calcpercentage(75, 80, 85);  
        System.out.println(s1.name + "'s percentage: " + s1.percentage + "%");
    }

    static class Pen {
        String Color;
        int tip;

        void setColor(String newColor) {
            Color = newColor;
        }

        void settip(int newtip) {
            tip = newtip;
        }
        class student {
            String name;
            int age;
            float percentage;

            void calcpercentage(int phy, int chem, int maths) {
                percentage = (float) (phy + chem + maths) / 3;
            }
        }
    }
} 


