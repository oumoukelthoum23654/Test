public class max_table {
    public static void main(String[] args) {
        int[] nbre = {12, 5, 89, 34, 67};
        int max = nbre[0];

        for (int i = 1; i < nbre.length; i++) {
            if (nbre[i] > max) {
                max = nbre[i];
            }
        }

        System.out.println("Le plus grand élément est : " + max);
    }
}
