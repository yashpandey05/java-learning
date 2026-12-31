import java.util.Scanner;

public class PalindromeChecker {
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);

    System.out.println("Enter the string: ");
    String s = sc.nextLine();
    s = s.toLowerCase();
    s = s.replace(" ", "");

    StringBuilder p = new StringBuilder();
    for (int i=s.length()-1;i >= 0;i--){
      if (s.charAt(i)==' '){
        continue;
      }
      p.append(s.charAt(i));
    }
    if (s.equals(p.toString())) {
      System.out.println("Panlindrome");
    } else{
      System.out.println("Not a Panlindrome");
    }
    sc.close();
  }
}
