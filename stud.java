import java.util.Scanner;

public class stud{
    public static void main(String[] args) {
        Scanner marks = new Scanner(System.in);

        System.out.println("Enter your marks:");
        System.out.print("Marathi: ");
        int marathi = marks.nextInt();
        System.out.println("Marathi marks: " + marathi);

        System.out.print("English: ");
        int english = marks.nextInt();
        System.out.println("English marks:" + english);

        System.out.print("Hindi: ");
        int hindi = marks.nextInt();
        System.out.println("Hindi marks:" + hindi);

        System.out.print("Science: ");
        int science = marks.nextInt();
        System.out.println("Science marks:" + science);
        
        
        System.out.print("Maths: ");
        int maths = marks.nextInt();
        System.out.println("Maths marks:" + maths);
        
        int total = marathi + english + hindi + science + maths;
        System.out.println( "total marks:   " + total);
        
        float per = ( total/ 500.0f)* 100;
        System.out.println("percentage of student is:  " + per);
        marks.close();
    }
}
