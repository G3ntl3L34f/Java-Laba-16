public class Self {
    public static int countKey(int[] a, int key) {
        int count = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] == key) count++;
        }
        return count;
    }

    public static int firstKey(int[] a, int key) {
        for (int i = 0; i < a.length; i++) {
            if (a[i] == key) return i;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] a = {2, 7, 2, -1, 2};
        int[] keys = {2, 7, 9, -1};
        for (int key : keys) {
            System.out.println("key=" + key + ": count="
                    + countKey(a, key) + "; first=" + firstKey(a, key));
        }
    }
}
