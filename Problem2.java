import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        int k = sc.nextInt();

        int rem = arr[0] % k;
        for (int x : arr) {
            if (x % k != rem) {
                System.out.println(-1);
                return;
            }
        }

        Arrays.sort(arr);

        int median = arr[n / 2], ops = 0;
        for (int x : arr) ops += Math.abs(x - median) / k;

        System.out.println(ops);
    }
}