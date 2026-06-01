package datastructure.linkedlist;

public class SinglyLinkedListImpl {
    private class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
            Node next = null;
        }
    }
    private Node head;
    private int size = 0;
    public void insertAtFirst(int data){
        Node node = new Node(data);
        if (head == null) {
            head = node;
        } else {
            node.next = head;
            head = node;
        }
        size++;
    }

    public void insertAtLast(int data){
        Node node = new Node(data);
        if (head == null) {
            head = node;
        } else {
            Node temp = head;
            while(temp.next != null){
                temp = temp.next;
            }
            temp.next = node;
        }
        size++;
    }

    public void insert(int data , int pos){
        if (pos < 1 || pos > size + 1) {
            System.out.println("Invalid Position");
            return;   // stop further execution
        }
        if (pos == 1){
            insertAtFirst(data);
            return;
        }
        if (pos == size + 1){
            insertAtLast(data);
            return;
        }
        Node node = new Node(data);
        Node temp = head;
        for (int i = 1; i < pos - 1; i++) {
            temp = temp.next;
        }
        node.next = temp.next;
        temp.next = node;
        size++;
    }

    public void removeFirstElement(){
        if (head == null) {
            System.out.println("list is empty");
            return;
        }
        Node temp = head;
        head = temp.next;
        temp.next = null;
        size--;
    }

    public void removeLastElement(){
        if (head == null) {
            System.out.println("list is empty");
            return;
        }
        if (head.next == null) {
            head = null;
            size--;
            return;
        }
        Node temp = head;
//        while (temp.next.next != null) {
//            temp = temp.next;
//        }
        for (int i = 1; i < size - 1; i++) {
            temp = temp.next;
        }
        temp.next = null;
        size--;
    }

    public void remove(int pos){
        if (pos < 1 || pos > size){
            System.out.println("Invalid Position");
            return;
        }
        if (pos == 1){
            removeFirstElement();
            return;
        }
        if (pos == size){
            removeLastElement();
            return;
        }
        Node temp = head;
        for (int i = 1; i < pos - 1; i++) {
            temp = temp.next;
        }
        temp.next = temp.next.next;
        size--;
    }

    public void traverse(){
        Node temp = head;
        while (temp != null){
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        SinglyLinkedListImpl list = new SinglyLinkedListImpl();
        list.insertAtFirst(10);
        list.insertAtFirst(22);
        list.insertAtLast(31);
        list.insertAtLast(63);
        list.insert(25,3);
        list.insert(90,1);
        list.insert(15,7);
        list.removeFirstElement();
        list.removeLastElement();
        list.remove(3);
        list.remove(4);
        list.remove(1);
        list.traverse();
    }
}
