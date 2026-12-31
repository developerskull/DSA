
import java.util.Scanner;



class Solution {
    public int reverse(int x) {

        int rev = 0;

        while (x != 0) {

            int digit = x % 10;

            if (rev > Integer.MAX_VALUE / 10 ||
                (rev == Integer.MAX_VALUE / 10 && digit > 7)) {
                return 0;
            }

            if (rev < Integer.MIN_VALUE / 10 ||
                (rev == Integer.MIN_VALUE / 10 && digit < -8)) {
                return 0;
            }

            rev = rev * 10 + digit;

            x = x / 10;
        }

        return rev;
    }





    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("ENTER THE NO:");
        int x = sc.nextInt();

        Solution obj = new Solution();

        int result = obj.reverse(x);

        System.out.println("REVERSE NO IS: " + result);
    }
}
