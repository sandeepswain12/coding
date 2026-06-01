package datastructure.stack;

import java.util.LinkedList;
import java.util.Queue;

public class StackUsingQueue {
    static Queue<Integer> q = new LinkedList<>();
    public static void main(String[] args) {
        push(25);
        push(55);
        System.out.println(top());
        pop();
        System.out.println(q);
        System.out.println(top());
    }

    public static void push(int value){
        q.add(value);
        for (int i = 0;i < q.size() - 1;i++){
            q.add(q.remove());
        }
    }

    public static int pop(){
        return q.remove();
    }

    public static int top(){
        return q.peek();
    }

    public static int size(){
        return q.size();
    }

}
