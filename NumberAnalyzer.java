import java.util.Scanner;

public class NumberAnalyzer {
  public static int sumOfDigits(int n){
    int sum = 0;

    while (n > 0) {
        sum += n % 10;
        n = n / 10;
    }
    return sum;
  }

  public static long reverseNumber(int n){
    long rev = 0;
    while(n>0){
      rev = (rev*10)+(n%10);
      n /= 10;
    }
    return rev;
  }

  public static boolean isPrime(int n){
    boolean isPrime = true;

    if (n < 2) {
        isPrime = false;
    } else {
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                isPrime = false;
                break;
            }
        }
    }

    return isPrime;
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter a positive integer: ");
    int n = sc.nextInt();

    System.out.println("Sum of digits: " + sumOfDigits(n));

    System.out.println("Reversed number: " + reverseNumber(n));
    
    System.out.println("Prime number: " + (isPrime(n) ? "Yes" : "No"));

    sc.close();
  }
}
