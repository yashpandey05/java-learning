import java.util.Scanner;

public class StringAnalyzer {
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter a String: ");
    String s = sc.nextLine();

    System.out.println("Total number of characters: " + s.length());

    int count = 0; 
    int space_count = 0;

    for (int i = 0; i<s.length(); i++){
      char ch = Character.toLowerCase(s.charAt(i));
      if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ){
        count++;
      }
      if (s.charAt(i) == ' '){
        space_count++;
      }
    }
    System.out.println("Number of vowels: " + count);
    
    System.out.println("Number of spaces: " + space_count);

    if (s.contains("Java")) {
      System.out.println("Java found");
    } else {
        System.out.println("Java not found");
    }

    sc.close();
  }
}