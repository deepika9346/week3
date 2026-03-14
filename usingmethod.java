import java.util.*;

class usingmethod {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        num_method ob = new num_method();

        if (ob.palindrome(n)) {
            System.out.println("is a palindrome");
        } 
        else {
            System.out.println("not a palindrome");
        }
    }
}
class num_method {
    boolean palindrome(int n) {
        int original = n;
        int rev = 0;

        while (n > 0) {
            int digit = n % 10;
            rev = rev * 10 + digit;
            n = n / 10;
        }

        return original == rev;
    }
}


  