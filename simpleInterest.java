import java.util.Scanner;
public class simpleInterest {
   public static void main(String[] args) {
      Scanner Myobj = new Scanner(System.in);
      System.out.println("Enter the principal value:");
      double principal=Myobj.nextDouble();
      System.out.println("Enter the rate of interest:");
      double rate=Myobj.nextDouble();
      System.out.println("enter the time of interest:");
      double time=Myobj.nextDouble();
      System.out.println("Simpleinterest:"+(principal*rate*time)/100);
      Myobj.close();
   }
}