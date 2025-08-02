package Data_Structure;
class SNode {
    int data;
    SNode next;

    public SNode(int data) {
        this.data = data;
    }
}

public class Circular {

    static SNode top;
    static int count = 0; // Start from 0 for empty stack

    
    public static void push(int data) {
        SNode node = new SNode(data);
        node.next = top;
        top = node;
        count++;
        System.out.println("Pushed: " + data);
    }

    
    public static void pop() {
        if (top == null) {
            System.out.println("Stack is empty");
            return;
        }
        System.out.println("Popped: " + top.data);
        top = top.next;
        count--;
    }

    
    public static void peek() {
        if (top == null) {
            System.out.println("Stack is empty");
            return;
        }
        System.out.println("Top element: " + top.data);
    }

    public static int size() {
        return count;
    }

    
    public static void main(String[] args) {
        push(10);
        push(20);
        push(30);

        peek();      
        pop();       
        peek();      
        pop();       
        pop();       
        pop();       
    }
}
