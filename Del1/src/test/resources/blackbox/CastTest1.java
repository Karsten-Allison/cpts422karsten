public class CastTest1 {
    void test(Object obj) {
        String fake = "(int) x"; // (String) obj
        int a = (1 + 2);
        double d = (double) a;
        int b = (int) (long) d;
        String s = (String) obj;
    }
}
