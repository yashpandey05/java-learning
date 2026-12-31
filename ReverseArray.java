import java.util.Scanner;

public class ReverseArray {
  public static void reverse(int[] arr){
    int left = 0;
    int right = arr.length-1;
    while(left<right){
      int temp = arr[left];
      arr[left] = arr[right];
      arr[right]=temp;
      left+=1;
      right-=1;
    }
  }
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter the size of array: ");
    int size = sc.nextInt();

    if (size <= 0) {
        System.out.println("Invalid array size.");
        sc.close();
        return;
    }

    int[] nums = new int[size];

    System.out.print("Enter the elements of the array: ");

    for (int i = 0; i < nums.length; i++) {
        nums[i] = sc.nextInt();
    }


    reverse(nums);

    for (int num : nums) {
        System.out.print(num + " ");
    }
    sc.close();
  }
}