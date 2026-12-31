import java.util.Scanner;

public class ReverseString {
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);

    System.out.println("Enter the string: ");
    String s = sc.nextLine();
    StringBuilder reversed = new StringBuilder();
    for (int i=s.length()-1;i >= 0;i--){
      reversed.append(s.charAt(i));
    }
    System.out.println("reversed String: "+reversed);
    sc.close();
  }
}
