import java.util.Scanner;

public class Calculator {
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter 1st number: ");
    double n1 = sc.nextDouble();
    System.out.print("Enter 2nd number: ");
    double n2 = sc.nextDouble();

    System.out.print("Choose your operation(+,-,*,/): ");
    char op = sc.next().charAt(0);

    switch(op){
      case '+':
        System.out.println("The addition of " + n1 + " and " + n2 + " is " + (n1 + n2));
        break;
      case '-':
        System.out.println("The subtraction of " + n1 + " and " + n2 + " is " + (n1 - n2));
        break;
      case '*':
        System.out.println("The multiplication of " + n1 + " and " + n2 + " is " + (n1 * n2));
        break;
      case '/':
        if(n2==0){
          System.out.println("Division not possible(Undefined)");
        } else{
          System.out.println("The division of " + n1 + " and " + n2 + " is " + (n1 / n2));
        }
        break;
      default:
        System.out.println("Please enter a valid operation!");
        break;
    }

    sc.close();
  }
}
