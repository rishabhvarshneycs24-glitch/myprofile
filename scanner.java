import java.util.Scanner;

public class scanner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Value: ");
        int a = sc.nextInt();
        System.out.print("Enter B Value: ");
        int b = sc.nextInt();
        System.out.println(a + b);
        sc.close();
    }

}
