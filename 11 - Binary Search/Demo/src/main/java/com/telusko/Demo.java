package com.telusko;

public class Demo {
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();

        tree.inset(8);
        tree.inset(7);
        tree.inset(12);
        tree.inset(15);
        tree.inset(2);
        tree.inset(5);

        tree.inOrderPrint();
        System.out.println();
        tree.preOrderPrint();

    }
}
