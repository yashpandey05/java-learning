import java.util.Scanner;

public class RectangleArea {
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the length: ");
    double l = sc.nextDouble();
    System.out.print("Enter the width: ");
    double w = sc.nextDouble();
    
    double area = l*w;
    double perimeter = 2*(l+w);

    System.out.println(area);
    System.out.println(perimeter);

    sc.close();
  }
}