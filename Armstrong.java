class Armstrong {
    public static void main(String[] args) {
        int n = 153;
        int temp = n, count = 0;

        // Count digits
        while (temp != 0) {
            count++;
            temp /= 10;
        }

        temp = n;
        int sum = 0;

        while (temp != 0) {
            int digit = temp % 10;
            int power = 1;

            for (int i = 0; i < count; i++) {
                power *= digit;
            }

            sum += power;
            temp /= 10;
        }

        System.out.println(sum == n ? "Armstrong" : "Not Armstrong");
    }
}