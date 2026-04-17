class ReverseInteger {
    public static void main(String[] args) {
        int n = 12345;
        int rev = 0;

        while (n != 0) {
            int digit = n % 10;

            // Check overflow
            if (rev > Integer.MAX_VALUE / 10 || rev < Integer.MIN_VALUE / 10) {
                System.out.println(0);
                return;
            }

            rev = rev * 10 + digit;
            n = n / 10;
        }

        System.out.println(rev);
    }
}