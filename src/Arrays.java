public class Arrays {
    public static void main(String[] args) {
        //int, short, long
        //double, float
        //boolean
        //char
        //String

//        int[] arr = {-24, -165, -310, -34, -15, -156, -3};
//        arr[10] -> ? run time exception
//        System.out.println(max(arr));
        foo();
    }

    //500,000
    //250,000
    //125,000
    //62,500
    //31,250
    //16,000
//    8,000
//    4,000
//    2,000
//    1000
//    500
//    250
//    125
//    62
//    93
    //109
    //101
    //97
    //99
    //100
    private static void foo() {
        Cat[] cats = new Cat[10];
        Cat cat1 = new Cat();
        Cat cat2 = new Cat();
        cat2 = cat1;
        cats[0] = cat1;
        cats[0] = new Cat();
        cats[0] = new Cat("Junga", 2, "Bamba");

    }

    private static int sum(int[] arr) {
//        Integer.MIN_VALUE
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }

        return sum;
    }

    private static int max(int[] arr) {
        int max = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            max = Math.max(arr[i], max);
        }

        return max;
    }
}
