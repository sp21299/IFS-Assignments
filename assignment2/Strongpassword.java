import java.util.Scanner;

public class Strongpassword {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter password: ");
        String pwd = sc.nextLine();

        int count = 0;
        int upper = 0, lower = 0, digit = 0, special = 0;

        // count characters manually
        for (int i = 0; i < pwd.length(); i++) {
            char c = pwd.charAt(i);
            count++;

            if (c >= 'A' && c <= 'Z') {
                upper++;
            }
            else if (c >= 'a' && c <= 'z') {
                lower++;
            }
            else if (c >= '0' && c <= '9') {
                digit++;
            }
                        // 35          37          38          64
            else if (c == '#' || c == '%' || c == '&' || c == '@') {
                special++;
            }
        }

        if (count >= 8 && upper > 0 && lower > 0 && digit > 0 && special > 0) {
            System.out.println("Strong Password");
        } else {
            System.out.println("Weak Password");
        }

        sc.close();
    }
}
