import java.util.*;

class VernamCipher
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter plain text : ");
        String text = sc.nextLine();

        System.out.println("Enter keyword (same length as text) : ");
        String keyword = sc.nextLine();

        if (text.length() != keyword.length())
        {
            System.out.println("Error: Key length must be equal to plain text length.");
            sc.close();
            return;
        }

        VernamCipher vc = new VernamCipher();

        int[] encrypted = vc.encrypt(text, keyword);

        System.out.print("Encrypted Text (ASCII values): ");
        for (int i = 0; i < encrypted.length; i++)
        {
            System.out.print(encrypted[i] + " ");
        }
        System.out.println();

        String decryptedText = vc.decrypt(encrypted, keyword);
        System.out.println("Decrypted Text : " + decryptedText);

        sc.close();
    }

    public int[] encrypt(String text, String keyword)
    {
        int cipher[] = new int[text.length()];

        for (int i = 0; i < text.length(); i++)
        {
            cipher[i] = text.charAt(i) ^ keyword.charAt(i);
        }
        return cipher;
    }

    public String decrypt(int[] cipher, String keyword)
    {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < cipher.length; i++)
        {
            char c = (char) (cipher[i] ^ keyword.charAt(i));
            result.append(c);
        }
        return result.toString();
    }
}