import java.util.Scanner;
   public class triangle{
      public static void main(String args[]) {
         Scanner Myobj= new Scanner(System.in);
         System.out.println("Enter the base of the triangle:");
         double base=Myobj.nextDouble();
         System.out.println("Enter the height of the triangle:");
         double height=Myobj.nextDouble();
         System.out.println("The area of the triangle is:"+(0.5*base*height));
      }
   }
   