public class Queue<T> {
    private int front=0;
    private int rear=-1;
    private int size = 0;
    private T[] arr = (T[]) new Object[4];

    public void enqueue(T data) {
        if (!isFull())
        {
            rear= (rear+1) % 4;
            arr[rear] = data;
            size++;
        }
        else
        {
            System.out.println("Queue is full");
        }
    }

    public T dequeue() {
        if (isEmpty())
            throw new RuntimeException("Queue is full");
        T data = arr[front];
        front = (front +1) % 4;
        size--;

        return data;
    }

    public boolean isFull()
    {
        return size==4;
    }

    public T peek()
    {
        if ((isEmpty())) throw new RuntimeException("Queue is Empty");
        T data = arr[front];
        front = (front +1) % 4;

        return data;
    }

    public boolean isEmpty()
    {
        return size==0;
    }

//    public void show()
//    {
//        for (int i = front; i < size; i++) {
//            System.out.print(arr[i] + " ");
//        }
//        System.out.println();
//    }

}
