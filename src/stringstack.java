public class stringstack {

    // ===== Stack Class =====
    static class StringStack {
        private String[] stackArray;
        private int top;
        private int capacity;

        // Constructor
        public StringStack(int size) {
            stackArray = new String[size];
            capacity = size;
            top = -1;
        }

        // Push method – add element
        public void push(String item) {
            if (top == capacity - 1) {
                expand(); // expand when full
            }
            stackArray[++top] = item;
            System.out.println(item + " pushed to stack.");
        }

        // Pop method – remove top element
        public String pop() {
            if (isEmpty()) {
                System.out.println("Stack is an empty. Cannot pop.");
                return null;
            }
            String item = stackArray[top--];
            System.out.println(item + " popped from stack.");
            return item;
        }

        // Peek method – show top element
        public String peek() {
            if (isEmpty()) {
                System.out.println("Stack is empty. No top element.");
                return null;
            }
            return stackArray[top];
        }

        // isEmpty method
        public boolean isEmpty() {
            return top == -1;
        }

        // size method
        public int size() {
            return top + 1;
        }

        // display method
        public void display() {
            if (isEmpty()) {
                System.out.println("Stack is empty.");
                return;
            }
            System.out.println("Stack elements:");
            for (int i = top; i >= 0; i--) {
                System.out.println(stackArray[i]);
            }
        }

        // Automatic expansion method
        private void expand() {
            int newCapacity = capacity * 2;
            String[] newStack = new String[newCapacity];
            for (int i = 0; i < capacity; i++) {
                newStack[i] = stackArray[i];
            }
            stackArray = newStack;
            capacity = newCapacity;
            System.out.println("Stack expanded to size: " + capacity);
        }
    }

    // ===== Main Method (Tester) =====
    public static void main(String[] args) {
        StringStack stack = new StringStack(3);

        stack.push("Apple");
        stack.push("Banana");
        stack.push("Cherry");
        stack.display();

        System.out.println("\nPushing more elements (to test expansion):");
        stack.push("Date");
        stack.push("Elderberry");

        System.out.println("\nTop element (peek): " + stack.peek());

        System.out.println("\nPopping elements:");
        stack.pop();
        stack.pop();

        System.out.println("\nFinal Stack:");
        stack.display();

        System.out.println("\nStack size: " + stack.size());
        System.out.println("Is stack empty? " + stack.isEmpty());
    }
}