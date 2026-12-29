import java.util.Scanner;

public class GradeCalculator {
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter Student Name: ");
    String name = sc.nextLine();

    System.out.print("Enter marks in maths(0-100): ");
    double m = sc.nextDouble();
    System.out.print("Enter marks in english(0-100): ");
    double e = sc.nextDouble();
    System.out.print("Enter marks in science(0-100): ");
    double s = sc.nextDouble();

    System.out.println("Name: "+name);

    if(m>=0 && m<=100 && e>=0 && e<=100 &&  s>=0 && s<=100 ){
      double result = m+e+s;
      System.out.println("Total marks in all the 3 subjects combined is: "+(result));

      double result_percentage = ((result)/300) * 100;
      System.out.println("Overall percentage in all the 3 subjects combined is: "+(result_percentage)+"%");
      
      if(result_percentage>=90){
        System.out.println("Grade A+");
      } else if(result_percentage>=80 ){
        System.out.println("Grade A");
      } else if(result_percentage>=70 ){
        System.out.println("Grade B");
      } else if(result_percentage>=60 ){
        System.out.println("Grade C");
      } else if(result_percentage>=40 ){
        System.out.println("Grade D");
      } else{
        System.out.println("Grade F");
      }
    } else{
      System.out.println("Enter marks between 0-100");
    }
    sc.close();
  }
}
