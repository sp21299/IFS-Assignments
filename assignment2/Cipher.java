import java.util.*;
public class Cipher {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Plaintext : ");
        String plaintext = sc.nextLine();
        System.out.println("Enter a key : ");
        int key = sc.nextInt();
        String ciphertext="";
        for(int i =0 ;i<plaintext.length();i++)
        {
            char ch = plaintext.charAt(i);
            if(Character.isLetter(ch))
            {
                if(Character.isUpperCase(ch))
                {
                    ch = (char)((ch - 'A' + key) % 26 + 'A');
                }
                else
                {
                    ch = (char)((ch - 'a' + key) %26 + 'a');
                }
            }
            ciphertext += ch;
        }
        System.out.println("Encrypted Text : "+ciphertext);
        sc.close();
    }
}