package datastructure.queue;

import java.util.Stack;

public class QueueUsingStack {
    static Stack<Integer> input = new Stack<>();
    static Stack<Integer> output = new Stack<>();
    public static void main(String[] args) {

        push(25);
        push(55);
        System.out.println(top());
        pop();
        System.out.println(top());

        System.out.println(input);
    }
    public static void push(int value){
        while (input.empty() == false){
            output.push(input.peek());
            input.pop();
        }
        input.push(value);
        while (output.empty() == false){
            input.push(output.peek());
            output.pop();
        }
    }

    public static int pop(){
        if (input.empty()) {
            System.out.println("queue is empty");
        }
        int val = input.peek();
        input.pop();
        return val;
    }

    public static int top(){
        if (input.empty()) {
            System.out.println("queue is empty");
        }
        return input.peek();
    }

    public static int size(){
        return input.size();
    }
}
