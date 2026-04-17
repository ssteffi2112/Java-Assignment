class SubarraySum {
    public static void main(String[] args) {
        int[] arr = {1, 4, 20, 3, 10, 5};
        int target = 33;

        int sum = 0, start = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

            while (sum > target && start <= i) {
                sum -= arr[start++];
            }

            if (sum == target) {
                System.out.println("Yes");
                return;
            }
        }

        System.out.println("No");
    }
}