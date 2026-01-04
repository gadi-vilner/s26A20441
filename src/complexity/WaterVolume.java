package complexity;

public class WaterVolume {


    public static void main(String[] args) {
        int[] heights = {2,1,1,4,1,1,2,3};
        System.out.println(waterVolume(heights));
    }

    //POC
    //Proof Of Concept
    public static int waterVolume(int[] heights){
        int low = 1;
        int high = heights.length-2;
        int wallLeft = heights[0];
        int wallRight = heights[heights.length-1];
        int count = 0;
        while (low <= high){
            if (wallLeft < wallRight){
                count += Math.max(wallLeft - heights[low], 0);
                wallLeft = Math.max(wallLeft, heights[low]);
                low++;
            }else{
                count += Math.max(wallRight - heights[high], 0);
                wallRight = Math.max(wallRight, heights[high]);
                high--;

            }
        }

        return count;
    }
}
