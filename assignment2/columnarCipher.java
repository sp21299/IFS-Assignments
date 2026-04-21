import java.util.*;

public class columnarCipher {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter plain text:");
        String text = sc.nextLine().replaceAll("\\s", "").toUpperCase();

        System.out.println("Enter keyword:");
        String key = sc.nextLine().toUpperCase();

        String encrypted = encrypt(text, key);
        System.out.println("Encrypted Text: " + encrypted);

        String decrypted = decrypt(encrypted, key);
        System.out.println("Decrypted Text: " + decrypted);
    }

    public static String encrypt(String text, String key) {

        int cols = key.length();
        int rows = (int) Math.ceil((double) text.length() / cols);

        char[][] matrix = new char[rows][cols];

        int index = 0;

        // Fill row-wise
        //i = 3         3 < 4
        for (int i = 0; i < rows; i++) {
           // j =  2        2 < 3
            for (int j = 0; j < cols; j++) {
                    // 10 < 10
                if (index < text.length())
                    matrix[i][j] = text.charAt(index++);
                else
                    matrix[i][j] = 'X';
            }
        }

        int[] order = getColumnOrder(key);

        StringBuilder result = new StringBuilder();

        // Read columns using key order
                // k = 2  2 < 3
        for (int k = 0; k < cols; k++) {
            int col = order[k];
                    // i = 1   0< 4
            for (int i = 0; i < rows; i++) {
                result.append(matrix[i][col]);
            }
        }

        return result.toString();
    }

    public static String decrypt(String cipher, String key) {

        int cols = key.length();
        int rows = cipher.length() / cols;

        char[][] matrix = new char[rows][cols];

        int[] order = getColumnOrder(key);

        int index = 0;

        // Fill columns according to key order
                // k = 2  2 < 3
        for (int k = 0; k < cols; k++) {
            int col = order[k];
                    // i = 0  0 < 4
            for (int i = 0; i < rows; i++) {
                matrix[i][col] = cipher.charAt(index++);
            } 
        }

        StringBuilder result = new StringBuilder();

        // Read row-wise
                // i = 3  3 < 4
        for (int i = 0; i < rows; i++) {
            //columns
                    // j = 0  0 < 3
            for (int j = 0; j < cols; j++) {
                result.append(matrix[i][j]);
            }
        }

        return result.toString();
    }

    // Function to determine column order from keyword
    public static int[] getColumnOrder(String key) {

        int len = key.length();
        Character[] keyArray = new Character[len];

                //i =0  0 < 3
        for (int i = 0; i < len; i++)
            keyArray[i] = key.charAt(i);

        Character[] sorted = keyArray.clone();
        Arrays.sort(sorted);

        int[] order = new int[len];

        //sorted letter
               //i = 2  2 < 3
        for (int i = 0; i < len; i++) {
            //search its position in original key
                    // j = 0  0 < 3
            for (int j = 0; j < len; j++) {
                if (sorted[i] == keyArray[j]) {
                    order[i] = j;
                    keyArray[j] = null;
                    break;
                }
            }
        }

        return order;
    }
}