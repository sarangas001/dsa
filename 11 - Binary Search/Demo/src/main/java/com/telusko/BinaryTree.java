package com.telusko;

class Node {
    int data;
    Node left;
    Node right;

    public Node(int data) {
        this.data = data;
    }
}

public class BinaryTree {

    public Node root;

   public void inset(int data)
   {
       root = insertRec(root, data);
   }

   private Node insertRec(Node root, int data)
   {
       if (root == null) return new Node(data);
       else if (root.data > data) root.left = insertRec(root.left, data);
       else if (root.data < data) root.right = insertRec(root.right, data);
       return root;
   }

   public void inOrderPrint()
   {
       inOrderRec(root);
   }

    private void inOrderRec(Node root)
    {
        if (root != null)
        {
            inOrderRec(root.left);
            System.out.print(root.data + " ");
            inOrderRec(root.right);
        }
    }

    public void preOrderPrint()
    {
        preOrderRec(root);
    }

    private void preOrderRec(Node root)
    {
        if (root != null)
        {
            System.out.print(root.data + " ");
            preOrderRec(root.left);
            preOrderRec(root.right);
        }
    }

}
