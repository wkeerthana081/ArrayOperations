import java.util.Scanner;
public class task1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter N:");
        int N = sc.nextInt();
        int[] arr = new int[N];
        System.out.println("Enter array elements:");
        for(int i=0;i<N;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Array elements:");
        for(int i = 0; i < N; i++) {
            System.out.println(arr[i]);
        }
    }
}
//tc = O(n)
//sc = O(n)