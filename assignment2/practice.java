import java.util.*;
public class practice {

    public static void main(String[] args) {
        String pass;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter password : ");
        pass = sc.nextLine();
        boolean isUpper = false;
        boolean isLower = false; 
        boolean isSpecial = false;
        boolean isdigit =false;
        int count=0;
        char arr[] = pass.toCharArray();
        for(int i=0;i<arr.length;i++)
        {
            count++;
            if(arr[i]>= 'A' && arr[i]<='Z')
            {
                isUpper=true;
            }
            else if(arr[i]>= 'a' && arr[i]<= 'z')
            {
                isLower=true;
            }
            else if(arr[i]>='0' && arr[i]<= '9')
            {
                isdigit=true;
            }
            else
            {
                isSpecial =true;
            }
        }
        if(count>=8 && isUpper && isLower &&isSpecial && isdigit)
        {
            System.out.println("Strong password");
        }
        else
        {
            System.out.println("Weak password");
        }
        sc.close();
    }
}