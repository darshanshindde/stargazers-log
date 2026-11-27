import java.util.Scanner;
public class kmToMiles {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
   
     System.out.print(" enter distance in km:   ");
        double km = sc.nextDouble();
         double miles = km * 0.621;
        System.out.println("distance in miles: "+ miles); 
        sc.close();}
      
    }  

