import java.util.Scanner;

public class PrimeChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int n = sc.nextInt();

        boolean isPrime = true;

        if (n < 2) {
            isPrime = false;
        } else {
            for (int i = 2; i < n; i++) {
                if (n % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        if (isPrime) {
            System.out.println("Prime number");
        } else {
            System.out.println("Not a prime number");
        }

        sc.close();
    }
}

/*
import java.util.Scanner;

public class PrimeChecker {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter an integer: ");
    int n = sc.nextInt();

    boolean isPrime = true;

    if (n <= 1) {
      isPrime = false;
    } else {
      for (int i = 2; i <= Math.sqrt(n); i++) {   //here only i changed the program in place of n, I am using √n for better time complexity
        if (n % i == 0) {
          isPrime = false;
          break;
        }
      }
    }

    if (isPrime) {
      System.out.println("Prime number");
    } else {
      System.out.println("Not a prime number");
    }

    sc.close();
  }
}

Previous time complexity: O(n)
Optimized time complexity: O(√n)
Auxiliary space complexity: O(1) same in both code
 */