import java.util.Scanner;

public class CenterAlignedNumberPyramid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int numCount = 1;
        for (int i = 1; i <= n; i++) {
            for (int space = 1; space <= n - i; space++) {
                System.out.print("  ");
            }
            for (int j = 1; j <= numCount; j++) {
                System.out.print(j + " ");
            }
            numCount += 2;
            System.out.println();
        }
    }
}
