package recursion;

public class Factorial {
    //5! = 5*(4*3*2*1) -> 5*4!
    //120! = 120*119!
    //num! -> num*(num-1)!

    //factrial(5) = 5 * factorial(4)

    public static void main(String[] args) {

        int[] arr = {2,3,4,1,6,5,1,6,5};

        System.out.println(sumPrimeIndexes(arr));

        System.out.println(factorial(5));
    }

    public static int sumPrimeIndexes(int[] arr) {
        return sumPrimeIndexes(0, arr, 2);
    }

    private static int sumPrimeIndexes(int sum, int[] arr, int i) {
        if (i < arr.length) {
            if (isPrime(i, 2)) {
                sum += arr[i];
            }
            return sumPrimeIndexes(sum, arr, i + 1);
        }

        return sum;
    }

    private static boolean isPrime(int num, int i) {
        if (i > Math.sqrt(num)){
            return true;
        }
        if (num % i == 0){
            return false;
        }

        return isPrime(num, i+1);
    }

    public static int factorial(int num){
        if (num == 1) return 1;
        return num * factorial(num-1);
    }
}
//10! = 10*9!

//factrial(5) = 5 * 24
//factrial(4) = 4 * 6
//factrial(3) = 3 * 2
//factrial(2) = 2 * 1
//factrial(1) = 1

