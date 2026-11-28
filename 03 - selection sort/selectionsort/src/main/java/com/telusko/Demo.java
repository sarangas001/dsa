package com.telusko;

public class Demo {
    public static void main(String[] args) {
        int nums[] = {6,5,2,10,8,9,4};
        System.out.println("before Sorting");
        for (int num : nums)
        {
            System.out.print(num + ", ");
        }

        System.out.println();
        //Selection sort
        System.out.print("-----------------");
        nums = selectionSort(nums);
        System.out.println();
        System.out.print("-----------------");

        System.out.println();
        System.out.println("after Sorting");
        for (int num : nums)
        {
            System.out.print(num + ", ");
        }
    }

    public static int[] selectionSort(int[] nums)
    {
        //6,5,2,10,8,9,4
        int size = nums.length,minIndex,temp;
        for (int i = 0; i < size-1; i++) {
            minIndex = i;
            for (int j = i+1; j < size; j++) {
                if (nums[minIndex] > nums[j]) minIndex = j;
            }
            temp = nums[i];
            nums[i] = nums[minIndex];
            nums[minIndex] = temp;

            System.out.println();
            for (int num : nums)
            {
                System.out.print(num + ", ");
            }

        }

        return nums;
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
