public class countno {

    public static int cnt(int n) {

        if (n / 10 == 0)
            return 1;

        return 1 + cnt(n / 10);
    }

    public static void main(String[] args) {

        System.out.println(cnt(4547));
    }
}