import java.util.Arrays;
public class tableau_inverse {
        public static void main(String[] args) {
            int[] table = {1, 2, 3, 4, 5};
            int n = table.length;

            for (int i = 0; i < n / 2; i++) {
                int temp = table[i];
                table[i] = table[n - 1 - i];
                table[n - 1 - i] = temp;
            }

            System.out.println("Tableau inversé : " + Arrays.toString(table));
        }
    }


