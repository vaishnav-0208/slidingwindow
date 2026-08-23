public class SlidingWindowExample {

    public static int maxSumSubarray(int[] arr, int k) {
       int windowsum=0;
       int maxsum=0;

       //first window sum
       for(int i=0;i<k;i++){
        windowsum+=arr[i];
       }

       //sliding window

       for(int i=k;i<arr.length;i++){
        windowsum+=arr[i];
        windowsum-=arr[i-k];
        maxsum=Math.max(maxsum,windowsum);
       }
       return maxsum;
    }

    public static void main(String[] args) {
        int[] arr = {2,1,5,1,3,2};
        int k = 3;

        System.out.println(maxSumSubarray(arr, k));
    }
}