package com.telusko;

public class Demo {
    public static void main(String[] args) {
        int nums[] = new int[16];
        int target = 900;

        int result1 = linearSearch(nums, target);
        int result2 = binarySearch(nums, target);

        System.out.println("Element found at Index (Linear 1) : " + result1);
        System.out.println("Element found at Index (Binary) : " + result2);
    }

    public static int  linearSearch(int[] nums, int target)
    {
        int steps = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target) {
                System.out.println("Steps taken by Linear : " + steps);
                return i;
            };
            steps++;
        }
        System.out.println("Steps taken by Linear : " + steps);
        return -1;
    }

    public static int binarySearch(int[] nums, int target)
    {
        int left = 0;
        int right = nums.length-1;
        int steps = 0;

        while(left <= right)
        {
            steps++;
            int middle = (left + right)/2;

            if (nums[middle] == target) {
                System.out.println("Steps taken by Binary : " + steps);
                return middle;
            }
            else if (nums[middle] < target) left = middle+1;
            else right = middle-1;
        }
        System.out.println("Steps taken by Binary : " + steps);
        return -1;
    }
}
