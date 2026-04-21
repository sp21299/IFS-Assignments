import java.util.*;
public class CaesarCipher {

    public static void main(String[] args) {
        String text = "";
        int key;
        Scanner sc = new Scanner(System.in);
        CaesarCipher cc = new CaesarCipher();
        System.out.println("Enter text : ");
        text = sc.nextLine();
        System.out.println("Enter key(0-25) :");
        key = sc.nextInt();
        System.out.println("Encrypted text is : " + cc.encryption(text,key));
        System.out.println("Decrypted text is : " + cc.decryption(cc.encryption(text, key),key));
        sc.close();
    }
    public String encryption(String text, int key)
    {
        StringBuilder EncryptedText= new StringBuilder();
        for(int i =0 ;i<text.length();i++)
        {
            char ch = text.charAt(i);
            if(Character.isUpperCase(ch))
            {
                ch = (char) ((ch-'A'+key)%26+'A');
                EncryptedText.append(ch);
            }
            else if(Character.isLowerCase(ch))
            {
                ch = (char) ((ch-'a'+key)%26+'a');
                EncryptedText.append(ch);
            }
            else
            {
                EncryptedText.append(ch);
            }
        }
        return EncryptedText.toString();
    }
    public String decryption(String text,int key)
    {
        StringBuilder DecryptedText= new StringBuilder();
        for(int i =0;i<text.length();i++)
        {
            char ch = text.charAt(i);
             if (Character.isUpperCase(ch))
            {
                int temp = ch - 'A' - key;
                if (temp < 0)
                {
                    temp = temp + 26;
                }
                ch = (char)(temp + 'A');
                DecryptedText.append(ch);
            }
            else if (Character.isLowerCase(ch))
            {
                int temp = ch - 'a' - key;
                if (temp < 0)
                {
                    temp = temp + 26;
                }
                ch = (char)(temp + 'a');
                DecryptedText.append(ch);
            }
            else
            {
                DecryptedText.append(ch);
            }
        }
        return DecryptedText.toString();
    }
}