public class Question8 {

    static int x = 10;

    static void change(int x) {
        x += 99;
    }

    static void change() {
        x += 50;
    }

    public static void main(String[] args) {
        change(x);
        System.out.println(x);

        change();
        System.out.println(x);
    }
}
