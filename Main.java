public class Main {
    public static int linear(int[] a, int key) {
        for (int i = 0; i < a.length; i++) {
            if (a[i] == key) return i;
        }
        return -1;
    }

    // Массив должен быть отсортирован по возрастанию
    public static int binary(int[] a, int key) {
        int left = 0, right = a.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (a[mid] == key) return mid;
            if (a[mid] < key) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] a = {-4, -1, 2, 6, 9};
        for (int key = 2; key <= 3; key++) {
            System.out.println(key + ": " + linear(a, key) + " " + binary(a, key));
        }
        System.out.println("key=-4: " + linear(a, -4) + " " + binary(a, -4));
        System.out.println("key=9: " + linear(a, 9) + " " + binary(a, 9));
        int[] empty = {};
        System.out.println("n=0: " + linear(empty, 5) + " " + binary(empty, 5));
    }
}
