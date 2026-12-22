import java.util.Scanner;

  public class ArrayDisplay {
      public static void main(String[] args) {
          Scanner sc = new Scanner(System.in);
          int[] arr = new int[5];
          System.out.println("Enter 5 numbers:");
          for (int i = 0; i < 5; i++) {
              arr[i] = sc.nextInt();
          }
          System.out.print("Array elements: ");
          for (int num : arr) {
              System.out.print(num + " ");
          }
      }
  }
