import java.util.Scanner;

public class MethodCalculator {
  public static double add(double a, double b){
    return a + b;
  }

  public static double subtract(double a, double b){
    return a - b;
  }

  public static double multiply(double a, double b){
    return a * b;
  }

  public static double divide(double a, double b){
    return a / b;
  }

  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter 1st number: ");
    double num1 = sc.nextDouble();

    System.out.print("Enter 2nd number: ");
    double num2 = sc.nextDouble();

    System.out.print("Choose the operation(+ , - , * , /): ");
    char op = sc.next().charAt(0);

    switch(op){
      case '+':
        System.out.println("The addition of given numbers is:"+add(num1, num2));
        break;
      case '-':
        System.out.println("The subtraction of given numbers is:"+subtract(num1, num2));
        break;
      case '*':
        System.out.println("The multiplication of given numbers is:"+multiply(num1, num2));
        break;
      case '/':
        if(num2==0){
          System.out.println("Division not possible(Undefined)");
        } else{
          System.out.println("The divition of given numbers is:"+divide(num1, num2));
        }
        break;
      default:
        System.out.println("Given operater is invalid");
        break;
    }
    sc.close();
  }
}
