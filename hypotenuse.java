import java.util.Scanner;
   public class hypotenuse {
       public static void main(String args[]){
         Scanner Myobj= new Scanner(System.in);
         System.out.println("Enter the opposite side of the triangle:");
         double opposite=Myobj.nextDouble();
         System.out.println("Enter the adjacent side of the triangle:");
         double adjacent=Myobj.nextDouble();
         System.out.println("The hypotenuse of the triangle is:"+Math.sqrt((opposite * opposite) + (adjacent * adjacent)));


       }
   }
