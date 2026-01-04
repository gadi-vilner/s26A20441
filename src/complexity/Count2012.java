package complexity;

public class Count2012 {
    //POC
    //Proof Of Concept

    public static void main(String[] args) {
        int[] a = {-5, -5, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 67, 67, 99};
        System.out.println(count(a, 1));
        System.out.println(count(a, 99));
        System.out.println(count(a, 8));
    }

    public static int count(int[] a, int x) {
        int xFirstIndex = -1;
        int xLastIndex = -1;
        int low = 0;
        int high = a.length - 1;
        while (xFirstIndex == -1 && low <= high) {
            int mid = (low + high) / 2;
            if (x == a[mid] &&
                    (low == mid || a[mid] > a[mid - 1])) {
                xFirstIndex = mid;
            }
            if (x <= a[mid]) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        if (xFirstIndex == -1){
            return 0;
        }

        low = 0;
        high = a.length - 1;
        while (xLastIndex == -1 && low <= high) {
            int mid = (low + high) / 2;
            if (x == a[mid] &&
                    (high == mid || a[mid] < a[mid + 1])) {
                xLastIndex = mid;
            }
            if (a[mid] > x) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return xLastIndex - xFirstIndex + 1;
    }
}























