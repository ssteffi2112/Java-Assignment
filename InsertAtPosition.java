public class InsertAtPosition {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40};
        int position = 2;
        int newElement = 25;
        int[] newArr = new int[arr.length + 1];
        for (int i = 0; i < position; i++) {
            newArr[i] = arr[i];
        }
        newArr[position] = newElement;
        for (int i = position; i < arr.length; i++) {
            newArr[i + 1] = arr[i];
        }
        System.out.print("Updated array: ");
        for (int i = 0; i < newArr.length; i++) {
            System.out.print(newArr[i] + " ");
        }
    }
}