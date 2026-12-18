class Stack {
    int arr[] = new int[5];
    int top = -1;

    // 1. Push operation
    void push(int x) {
        if (top == arr.length - 1) {
            System.out.println("Stack Overflow");
        } else {
            top++;
            arr[top] = x;
            System.out.println(x + " Inserted");
        }
    }

    // 2. Pop operation
    void pop() {
        if (top == -1) {
            System.out.println("Stack Underflow");
        } else {
            System.out.println("Deleted: " + arr[top]);
            top--;
        }
    }

    // 3. Peek operation
    void peek() {
        if (top == -1) {
            System.out.println("Stack is Empty");
        } else {
            System.out.println("Top element: " + arr[top]);
        }
    }

    // 4. isEmpty operation
    boolean isEmpty() {
        return top == -1;
    }

    // 5. isFull operation
    boolean isFull() {
        return top == arr.length - 1;
    }

    // 6. Display operation
    void display() {
        if (top == -1) {
            System.out.println("Stack is Empty");
        } else {
            System.out.println("Stack Elements:");
            for (int i = top; i >= 0; i--) {
                System.out.println(arr[i]);
            }
        }
    }

    // 7. Size operation
    int size() {
        return top + 1;
    }
}

// Main class
public class stack {
    public static void main(String[] args) {
        Stack s = new Stack();

        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);
        s.push(50);

        s.display();

        System.out.println("Stack Size: " + s.size());
        System.out.println("Is Stack Full? " + s.isFull());
        System.out.println("Is Stack Empty? " + s.isEmpty());

        s.peek();
        s.pop();
        s.display();
    }
}