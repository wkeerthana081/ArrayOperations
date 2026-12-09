import java.util.Scanner;
public class sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        System.out.println("Enter n:");
        int n = sc.nextInt();
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            int num = sc.nextInt();
            sum = sum + num;
        }
        System.out.println("Sum of array elements is: " + sum);
    }
}
//tc = O(n)
//sc = O(1)