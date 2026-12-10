public class methods {

    // Declaration/Definition
    static void print2KaTable() {
        for (int i = 1; i <= 10; i++) {
            int ans = 2 * i;
            System.out.println("-> " + ans);
        }
    }

    static void main() {
        System.out.println("hi");

        print2KaTable();

        System.out.println("bye");
    }
}