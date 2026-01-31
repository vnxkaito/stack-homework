package com.ga.stack;
import java.util.Stack;

public class Exercise3 {
    public static void main(String[] args) {
        Stack<Integer> stack1 = new Stack<>();
        Stack<Integer> stack2 = new Stack<>();
        Stack<Integer> reversedStack = new Stack<>();

        stack1.push(1);
        stack2.push(1);

        stack1.push(2);
        stack2.push(2);

        stack1.push(3);
        stack2.push(3);

        stack1.push(4);
        stack2.push(4);

        stack1.push(5);
        stack2.push(5);

        System.out.println("Stack 1 (original), printed from last to first");
        printStackTopToBottom(stack1);

        while(!stack2.empty()){
            reversedStack.push(stack2.pop());
        }

        stack2 = reversedStack;

        System.out.println("Stack 2 (reversed), printed from last to first");
        printStackTopToBottom(stack2);

    }

    public static void printStackTopToBottom(Stack<Integer> stack){
        System.out.print("[");
        while(!stack.empty()){
            System.out.print(stack.pop() + "    ");
        }
        System.out.print("]");
        System.out.println();
    }


}
