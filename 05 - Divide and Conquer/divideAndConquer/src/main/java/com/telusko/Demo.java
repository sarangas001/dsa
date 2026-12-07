package com.telusko;

public class Demo {
    public static void main(String[] args) {
        // recursion - same method (f1) calling the same method (f1).
        // Then after fulling every method filling the ram is stack overflow
        int result = fact(-5);
        System.out.println(result);

    }

    public static int fact(int i)
    {
        return (i < 0)? 1 : i * fact(i-1);
    }

}
