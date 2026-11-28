package com.telusko;

public class Demo {
    public static void main(String[] args) {
        int nums[] = {6,5,2,8,9,4};
        System.out.println("before Sorting");
        for (int num : nums)
        {
            System.out.print(num);
        }


        //Bubble sort
        nums = bubbleSort(nums);

        System.out.println();
        System.out.println("after Sorting");
        for (int num : nums)
        {
            System.out.print(num);
        }
    }
    public static int[] bubbleSort(int[] nums)
    {
        int size = nums.length,temp;

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size - 1 - i; j++) {
               if (nums[j] > nums[j+1]) {
                   temp = nums[j];
                   nums[j] = nums[j+1];
                   nums[j+1] = temp;
               }
            }
        }
        return nums;
    }

}
