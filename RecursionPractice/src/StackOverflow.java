public class StackOverflow {

    void fun(double n) {
        System.out.println(n);
        fun(n - 1);
    }

    public static void main(String[] args) {
        StackOverflow obj = new StackOverflow();

        obj.fun(10);
    }
}