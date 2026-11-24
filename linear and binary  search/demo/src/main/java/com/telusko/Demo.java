package com.telusko;

class Demo {
    public static void main(String[] args) {

        int nums[] = {5,7,9,11,13};
        int target = 11;

        int result1 = linearSearch(nums, target);
        int result2 = binarySearch(nums, target);

        System.out.println("Element found at Index (Linear 1) : " + result1);
        System.out.println("Element found at Index (Linear 2) : " + result2);
    }

    public static int  linearSearch(int[] nums, int target)
    {
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target) return i;
        }
        return -1;
    }

    public static int binarySearch(int[] nums, int target)
    {
        int left = 0;
        int right = nums.length-1;

        while(left < right)
        {
            int middle = (left + right)/2;
            if (nums[middle] == target) return middle;
            if (nums[middle] < target) left = middle+1;
            else right = middle-1;
        }
        return -1;
    }

}
