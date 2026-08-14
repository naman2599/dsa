package dataStructures.slidingWindow;

public class MaximumAverageSubarrayI {

//    You are given an integer array nums consisting of n elements, and an integer k.
//    Find a contiguous subarray whose length is equal to k that has the maximum average value and return this value.
//    Any answer with a calculation error less than 10-5 will be accepted.
//
//   Example 1:
//    Input: nums = [1,12,-5,-6,50,3], k = 4
//    Output: 12.75000
//    Explanation: Maximum average is (12 - 5 - 6 + 50) / 4 = 51 / 4 = 12.75
//    Example 2:
//
//    Input: nums = [5], k = 1
//    Output: 5.00000

    //recognize pattern
    //contiguous subarray  &  whose length is equal to k

    public double findMaxAverage(int[] nums, int k) {
        int l=0;
        double sum = 0, avg =Integer.MIN_VALUE;
        for(int r=0;r<nums.length;r++){
            sum+=nums[r];
            if(r-l+1==k){
                avg = Math.max(avg,  sum/k);
                sum-=nums[l];
                l++;
            }
        }
        return avg;
    }
}
