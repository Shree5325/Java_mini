import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("String 1:");
        String s1 = sc.nextLine();

        System.out.println("String 2:");
        String s2 = sc.nextLine();

        System.out.println(s1 + s2);
        sc.close();
    }
}
