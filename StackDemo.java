public class StackDemo {
    public static void main (String[] args){
        java.util.Stack<Integer> st = new java.util.Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
        System.out.println("Removed value;" + st.pop());
        System.out.println(st.peek());
        System.out.println(st.isEmpty());
        System.out.println(st.size());
        System.out.println(st);
        while(!st.isEmpty())
        {
            System.out.println(st.pop());
        }
    }   
}
