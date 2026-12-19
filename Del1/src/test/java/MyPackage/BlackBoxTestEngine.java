package MyPackage;

import com.puppycrawl.tools.checkstyle.DefaultConfiguration;
import com.puppycrawl.tools.checkstyle.JavaParser;
import com.puppycrawl.tools.checkstyle.api.AbstractCheck;
import com.puppycrawl.tools.checkstyle.api.DetailAST;
import com.puppycrawl.tools.checkstyle.api.FileContents;
import com.puppycrawl.tools.checkstyle.api.FileText;
import java.io.File;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BlackBoxTestEngine {
    private static String runCheck(AbstractCheck check, String fileName) throws Exception {
        File file = new File("src/test/resources/blackbox/" + fileName);
        if (!file.exists()) {
            file = new File("Del1/src/test/resources/blackbox/" + fileName);
        }

        FileText fileText = new FileText(file, "UTF-8");
        FileContents contents = new FileContents(fileText);
        DetailAST root = JavaParser.parse(contents);
        if (check.isCommentNodesRequired() && root != null) {
            root = JavaParser.appendHiddenCommentNodes(root);
        }

        Set<Integer> wanted = new HashSet<>();
        for (int token : check.getDefaultTokens()) {
            wanted.add(token);
        }

        check.configure(new DefaultConfiguration("check"));
        check.setFileContents(contents);
        check.clearViolations();
        check.beginTree(root);
        walk(root, check, wanted);
        check.finishTree(root);

        String message = check.getViolations().first().getViolation();
        System.out.println(fileName + ": " + message);
        return message;
    }

    private static void walk(DetailAST node, AbstractCheck check, Set<Integer> wanted) {
        DetailAST current = node;
        while (current != null) {
            if (wanted.contains(current.getType())) {
                check.visitToken(current);
            }
            walk(current.getFirstChild(), check, wanted);
            current = current.getNextSibling();
        }
    }

    //---------------------------------------------------------------------------------------------------
    // initial passing fault model tests

    @Test
    public void testBatch1CommentTest1() throws Exception {
        assertEquals("Number of comments: 3 - KA", runCheck(new CommentCountCheck(), "CommentTest1.java"));
    }

    @Test
    public void testBatch1CommentLineTest1() throws Exception {
        assertEquals("Number of comment lines: 4", runCheck(new CommentLineCountCheck(), "CommentLineTest1.java"));
    }

    @Test
    public void testBatch1LoopTest1() throws Exception {
        assertEquals("Number of looping statements: 4 - KA", runCheck(new LoopCountCheck(), "LoopTest1.java"));
    }

    @Test
    public void testBatch1ExpressionTest1() throws Exception {
        assertEquals("Number of expressions: 2", runCheck(new ExpressionCountCheck(), "ExpressionTest1.java"));
    }

    @Test
    public void testBatch1ExpressionTest2() throws Exception {
        assertEquals("Number of expressions: 3", runCheck(new ExpressionCountCheck(), "ExpressionTest2.java"));
    }

    @Test
    public void testBatch1OperatorTest1() throws Exception {
        assertEquals("Number of operators: 14", runCheck(new OperatorCountCheck(), "OperatorTest1.java"));
    }

    @Test
    public void testBatch1OperandTest1() throws Exception {
        assertEquals("Number of operands: 15", runCheck(new OperandCountCheck(), "OperandTest1.java"));
    }

    @Test
    public void testBatch1HalsteadTest1() throws Exception {
        assertEquals("Halstead length: 15", runCheck(new HalsteadLengthCheck(), "HalsteadTest1.java"));
        assertEquals("Halstead vocabulary: 10", runCheck(new HalsteadVocabularyCheck(), "HalsteadTest1.java"));
        assertEquals("Halstead volume: 49.83", runCheck(new HalsteadVolumeCheck(), "HalsteadTest1.java"));
    }

    @Test
    public void testBatch1VariableTest1() throws Exception {
        assertEquals("Number of variable declarations: 6", runCheck(new VariableDeclarationCountCheck(), "VariableTest1.java"));
    }

    @Test
    public void testBatch1CastTest1() throws Exception {
        assertEquals("Number of casts: 4", runCheck(new CastCountCheck(), "CastTest1.java"));
    }

    //---------------------------------------------------------------------------------------------------
    // test cases that are able to detect bugs that your first batch did not catch

    @Test
    public void testBatch2CommentLineTest2() throws Exception {
        assertEquals("Number of comment lines: 3", runCheck(new CommentLineCountCheck(), "CommentLineTest2.java"));
    }
    // if the file only contains comments, then rootAST is null so no tokens get visited and it returns 0 instead of 3

    @Test
    public void testBatch2OperatorTest2() throws Exception {
        assertEquals("Number of operators: 5", runCheck(new OperatorCountCheck(), "OperatorTest2.java"));
    }
    // a java class with declared int a, b, c; checkstyle repeats the int token for each variable, counting 7 operators instead of 5

    @Test
    public void testBatch2OperandTest2() throws Exception {
        assertEquals("Number of operands: 3", runCheck(new OperandCountCheck(), "OperandTest2.java"));
    }
    // a class with a function that contains Math.abs(1); Math and abs are IDENT tokens so they get counted as operands too (5 instead of 3)
}
