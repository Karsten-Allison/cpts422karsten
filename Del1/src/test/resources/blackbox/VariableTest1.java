public class VariableTest1 {
    int field = 1;
    void test() {
        String fake = "int x = 0;"; // int y = 0;
        int a = 2;
        int b, c = 3;
        a = 10;
        for (int i = 0; i < 2; i++) {
            b = i;
        }
    }
}
