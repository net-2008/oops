import java.util.Scanner;
   public class classavg {
      public static void main(String args[]){
         Scanner Myobj=new Scanner(System.in);
         System.out.println("Enter student name:");
         String name=Myobj.nextLine();
         System.out.println("Enter english marks:");
         double english=Myobj.nextDouble();
         System.out.println("Enter maths marks:");
         double maths=Myobj.nextDouble();
         System.out.println("Enter biology marks:");
         double biology=Myobj.nextDouble();
         System.out.println("Enter physics marks:");
         double physics=Myobj.nextDouble();
         System.out.println("Enter chemistry marks:");
         double chemistry=Myobj.nextDouble();
         System.out.println(name + "got an average of"+(english + maths + physics + chemistry + biology )/5);
      }

   }