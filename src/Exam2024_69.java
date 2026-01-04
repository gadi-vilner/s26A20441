public class Exam2024_69 {

    public static void main(String[] args) {
        System.out.println(count(10));
    }

    public static int count(int sum){
        return count(sum, 1, 0);
    }

    private static int count(int sum, int currNum, int currentSum) {
        if (currentSum == sum){
            return 1;
        }
        if (currentSum > sum){
            return 0;
        }
        if (currNum > sum){
            return 0;
        }

        int r1 = count(sum, currNum+1, currentSum + currNum);//take
        int r2 = count(sum, currNum+1, currentSum);//no take

        return r1 + r2;
    }
}
