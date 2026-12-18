import java.util.Stack;

public class stack {
    public static void main(String[] args) {

        Stack<Integer> st = new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);

        System.out.println(st);
        // Peek - Top element
        System.out.println(st.peek()); 
        // 30
        // Pop - Remove top element
        st.pop();
        System.out.println(st); 
        // [10, 20]
        // Check size
        System.out.println(st.size()); 
        // 2
        // Check empty
        System.out.println(st.isEmpty()); 
        // false
    }
}
