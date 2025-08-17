import java.util.Scanner;

public class table_de_multiplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Donnez un nombre S.V.P  : ");
        int Z = sc.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.println(Z + " x " + i + " = " + (Z * i));
        }
    }
}
