public class LoopTest1 {
    void go(int[] a) {
        String s = "for while do"; // for (;;) while (true)
        for (int x : a) {
            while (x > 0) {
                x--;
            }
        }
        for (int i = 0; i < 3; i++) {
            do {
                i++;
            } while (i < 2);
        }
    }
}
