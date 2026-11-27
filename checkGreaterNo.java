import java.util.Scanner;
public class checkGreaterNo {
    public static void main(String[ ]args){
        Scanner sc = new Scanner(System.in);
        int a = 18;
        System.out.println("a = 18");
        System.out.print("enter b value: ");
        int b = sc.nextInt();
        
        if(a>b){
            System.out.println("a is greater than b");}
        
        else if(a==b){
            System.out.println("a is equal to b");
        }
        else{
            System.out.println("b is greater than a");
        }
        sc.close();
        }
         
    }


