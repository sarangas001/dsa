package com.telusko;

public class Stack<T>
{

    @SuppressWarnings("unchecked")
    private T[] arr = (T[]) new Object[5];
    private int top;
    private int size;

    public Stack()
    {
        size = arr.length;
        top = -1;
    }

    public void push(T data)
    {
        if (top < size) arr[++top] = data;
        else System.out.println("Stack Overflow");
    }

    public T pop()
    {
        if (top > -1)
            return arr[top--];
        else System.out.println("Stack underflow");
        return null;
    }

    public T peek()
    {
        return arr[top];
    }

    public boolean isEmpty()
    {
        return top < 0;
    }


    public void printStack()
    {
        for (T n : arr)
        {
            System.out.print(n + " ");
        }
        System.out.println();
    }

}
