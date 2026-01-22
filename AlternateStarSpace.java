public class AlternateStarSpace {
    public static void main(String[] args) {
        int n = 10;
        for (int i = 1; i <= n; i++) {
            if (i % 2 != 0)
                System.out.print("*");
            else
                System.out.print(" ");
        }
    }
}
