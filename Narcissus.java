public class Narcissus {
    public static void main(String[] args) {
        System.out.println("水仙花数有：");
        for (int i = 100; i < 1000; i++) {
            int a = i / 100;
            int b = (i / 10) % 10;
            int c = i % 10;
            if (a*a*a + b*b*b + c*c*c == i) {
                System.out.print(i + " ");
            }
        }
        // 运行结果会是：153 370 371 407
    }
}
