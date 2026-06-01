package datastructure.stack;

public class StackImpl {
    static int[] st = new int[40];
    static int top = -1;
    public static void main(String[] args) {
        push(15);
        push(50);
        push(5);
        push(155);
        pop();
        System.out.println(top());
        retrive();
        System.out.println(size());
    }
    public static void retrive(){
        if(top == -1) System.out.println("Stack is empty");
        for (int i = 0; i <= top; i++) {
            System.out.print(st[i]+" ");
        }
        System.out.println();
    }
    public static void push(int value){
        if(top >= st.length - 1){
            throw new StackOverflowError("Stack is full");
        }
        top++;
        st[top] = value;
    }

    public static int top(){
        if (top == -1) {
            System.out.println("Stack is empty");
        }
        return st[top];
    }

    public static void pop(){
        if (top == -1) {
            System.out.println("Stack is empty");
        }
        top--;
    }

    public static int size(){
        return top + 1;
    }
}
