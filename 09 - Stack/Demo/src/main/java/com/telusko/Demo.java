package com.telusko;

public class Demo
{
    public static void main(String[] args) {
        Stack<Integer> nums = new Stack<>();

        nums.push(10);
        nums.push(30);
        System.out.println(nums.pop());
        nums.push(70);
        nums.push(20);
        nums.push(50);
        System.out.println(nums.peek());
        nums.push(90);

        nums.printStack();

    }
}
