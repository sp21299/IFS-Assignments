import java.util.*;
public class VigenereCipher {
    public static void main(String [] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter plain text : ");
        String text = sc.nextLine();
        System.out.println("Enter keyword : ");
        String keyword = sc.nextLine();
        VigenereCipher vc = new VigenereCipher();
        String encryptedText = vc.encrypt(text,keyword);
        System.out.println("Encrypted Text : " + encryptedText);
        String decryptedText = vc.decrypt(encryptedText,keyword);
        System.out.println("Decrypted Text : " + decryptedText);
        sc.close();
    }
    public String encrypt(String text , String keyword)
    {
        StringBuilder result = new StringBuilder(); 
        text = text.toUpperCase();
        String key = keyword.toUpperCase();
        while (key.length() < text.length()) {
            key += keyword.toUpperCase();
        }
        key = key.substring(0, text.length());
        for(int i=0;i<text.length();i++)
        {
            char textChar = text.charAt(i);
            char keyChar = key.charAt(i);

            int textCharNo = textChar - 'A';
            int keyCharNo = keyChar - 'A';

            int cipherNo = (textCharNo + keyCharNo) % 26;
            result.append((char)(cipherNo + 'A'));
        }
        return result.toString();
    }
    public String decrypt(String text , String keyword)
    {
        StringBuilder result = new StringBuilder();
        text = text.toUpperCase();
        String key = keyword.toUpperCase();
        // Repeat key to match ciphertext length
        while (key.length() < text.length())
        {
            key += keyword.toUpperCase();
        }

        // Trim extra characters
        key = key.substring(0, text.length());

        // Decryption loop
        for (int i = 0; i < text.length(); i++)
        {
            char cipherChar = text.charAt(i);
            char keyChar = key.charAt(i);

            int cipherCharNo = cipherChar - 'A';
            int keyCharNo = keyChar - 'A';

            // Vigenère decryption formula
            int plainNo = (cipherCharNo - keyCharNo + 26) % 26;

            result.append((char)(plainNo + 'A'));
        }

    return result.toString();
    }
}
