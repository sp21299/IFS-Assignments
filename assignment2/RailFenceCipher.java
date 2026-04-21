import java.util.Scanner;
public class RailFenceCipher {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter plain text : ");
    String text = sc.nextLine();
    System.out.println("Enter no of rails : ");
    int rails = sc.nextInt();
    String encryptedText = encrypt(text, rails);
    System.out.println("Encrypted Text : " + encryptedText);
    String decryptedText = decrypt(encryptedText, rails);
    System.out.println("Decrypted Text : " + decryptedText);
  }  
  public static String encrypt(String text, int rails)
  {
      if (rails <= 1)
          return text;

      // Create array of StringBuilder for rails
      StringBuilder[] rail = new StringBuilder[rails];

      // Initialize each rail
      for (int i = 0; i < rails; i++) {
          rail[i] = new StringBuilder();
      }

      int row = 0;
      int direction = 1;   // 1 = down, -1 = up

      // Place characters in zig-zag
            //  i = 1 , 1 < 5
      for (int i = 0; i < text.length(); i++) {

          System.out.println("Iteration : "+i);

          rail[row].append(text.charAt(i));

          System.out.println(rail[row]);
          row += direction;

          // Change direction at top or bottom
          if (row == 0 || row == rails - 1) {
              direction *= -1;
          }
          
      }

      // Combine all rails
      StringBuilder result = new StringBuilder();
      for (int i = 0; i < rails; i++) {
          result.append(rail[i]);
      }

      return result.toString();
  }
  public static String decrypt(String cipher, int rails) {

      if (rails <= 1)
          return cipher;

      int length = cipher.length();
      char[][] rail = new char[rails][length];

      // Step 1: Mark zig-zag positions with '*'
      int row = 0;
      int direction = 1;

      //Marking Zig-Zag positions
      for (int i = 0; i < length; i++) {
          rail[row][i] = '*';

          row += direction;

          if (row == 0 || row == rails - 1) {
              direction *= -1;
          }
      }

      // Step 2: Fill marked positions with cipher text
      int index = 0;
            //i = 0 1 2
      for (int i = 0; i < rails; i++) {
                // j = 0 
          for (int j = 0; j < length; j++) {
              if (rail[i][j] == '*' && index < length) {
                  rail[i][j] = cipher.charAt(index++);
              }
          }
      }

      // Step 3: Read in zig-zag order to get original text
      StringBuilder result = new StringBuilder();
      row = 0;
      direction = 1;

      for (int i = 0; i < length; i++) {
          result.append(rail[row][i]);

          row += direction;

          if (row == 0 || row == rails - 1) {
              direction *= -1;
          }
      }

      return result.toString();
  }

}
