public class Main {
  
    public static int maxSubarraySum(int[] arr) {
        int maxFar = arr[0];
        int currMax = arr[0];

        for (int i = 1; i < arr.length; i++) {
           
            currMax = Math.max(arr[i], currMax + arr[i]);
          
            maxFar = Math.max(maxFar, currMax);
        }

        return maxFar;
    }

    
    public static void main(String[] args) {
      
        int[] arr1 = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println("Maximum Subarray Sum (Test 1): " + maxSubarraySum(arr1));
       

       
        int[] arr2 = {-5, -1, -8, -3, -2};
        System.out.println("Maximum Subarray Sum (Test 2): " + maxSubarraySum(arr2));
      
    }
}
