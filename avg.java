import java.util.Scanner;
public class avg {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        System.out.println("ENter n:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter array elements");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            sum = sum + arr[i];
        }
        int average = sum / n;
        System.out.println("Average:" + average);
    }
}
//tc = O(n)
//sc = O(n)