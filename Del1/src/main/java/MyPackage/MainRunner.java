package MyPackage;

import com.puppycrawl.tools.checkstyle.Main;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MainRunner {
    public static void main(String[] args) throws IOException {
        List<String> list = new ArrayList<>();
        list.add("-c");
        list.add("/metrics.xml");
        if (args.length == 0) {
            list.add("HelloWorldDel1.java");
        }
        else {
            for (String file : args) {
                list.add(file);
            }
        }
        Main.main(list.toArray(new String[0]));
    }
}
