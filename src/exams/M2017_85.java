package exams;

public class M2017_85 {

    public static void main(String[] args) {
        System.out.println(oneFiveSeven(10));
        System.out.println(oneFiveSeven(5));
        System.out.println(oneFiveSeven(6));
    }


    public static int oneFiveSeven(int n){
        return oneFiveSeven(n, 0);
//        if (n < 0){
//            return Integer.MAX_VALUE;//to be ignored
//        }
//        if (n == 0){
//            return 0;
//        }
//        int r1 = oneFiveSeven(n-1);//subtracing/ adding 1
//        int r5 = oneFiveSeven(n-5);
//        int r7 = oneFiveSeven(n-7);
//
//        return min(min(r1, r5), r7) + 1;
    }

    private static int oneFiveSeven(int n, int count) {
        if (n == 0){
            return count;
        }
        if (n < 0){
            return Integer.MAX_VALUE;
        }

            int r1 = oneFiveSeven(n-1, count+1);
            int r5 = oneFiveSeven(n-5, count+1);
            int r7 = oneFiveSeven(n-7, count+1);

        return min(min(r1, r5), r7);

    }

    private static int min(int a, int b) {
        return a < b ? a : b;
    }
}
