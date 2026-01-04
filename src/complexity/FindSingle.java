package complexity;

public class FindSingle {

    public static void main(String[] args) {
        int[] a = {6, 6, 18, 18, -4, -4, 12, 9, 9};
        int[] b = {8, 8, -7, -7, 3, 3, 0, 0, 10, 10, 5, 5, 4};
        int[] c = {5};
        System.out.println(findSingle(a));
        System.out.println(findSingle(b));
        System.out.println(findSingle(c));
    }

    public static int findSingle(int[] a) {
        int low = 0;
        int high = a.length - 1;
        while (low < high) {
            int mid = (low + high) / 2;
            if ((mid == low || a[mid] != a[mid - 1]) && (mid == high || a[mid] != a[mid + 1])) {
                return a[mid];
            }
            if (a[mid] == a[mid + 1]) {
                if ((high - mid) % 2 == 0) {
                    low = mid + 2;
                } else {
                    high = mid - 1;
                }
            } else {//a[mid] == a[mid-1]
                if ((high - mid) % 2 == 0) {
                    high = mid - 2;
                } else {
                    low = mid + 1;
                }
            }
        }

        return a[high];
    }
}
