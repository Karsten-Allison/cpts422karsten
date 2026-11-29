package MyPackage;

import com.puppycrawl.tools.checkstyle.api.DetailAST;
import com.puppycrawl.tools.checkstyle.api.TokenTypes;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ExpressionCountCheckTest {
    @Test
    public void testGetDefaultTokens() {
        ExpressionCountCheck check = new ExpressionCountCheck();
        int[] expected = new int[] {TokenTypes.EXPR};
        assertArrayEquals(expected, check.getDefaultTokens());
    }

    @Test
    public void testGetAcceptableTokens() {
        ExpressionCountCheck check = new ExpressionCountCheck();
        assertArrayEquals(check.getDefaultTokens(), check.getAcceptableTokens());
    }

    @Test
    public void testGetRequiredTokens() {
        ExpressionCountCheck check = new ExpressionCountCheck();
        assertArrayEquals(check.getDefaultTokens(), check.getRequiredTokens());
    }

    @Test
    public void testBeginTree() {
        ExpressionCountCheck check = spy(new ExpressionCountCheck());
        doNothing().when(check).log(anyInt(), anyString(), any());

        DetailAST root = mock(DetailAST.class);
        DetailAST expr = mock(DetailAST.class);

        check.visitToken(expr);
        check.beginTree(root);
        check.finishTree(root);

        verify(check).log(1, "expression.count", 0);
    }

    @Test
    public void testVisitToken() {
        ExpressionCountCheck check = spy(new ExpressionCountCheck());
        doNothing().when(check).log(anyInt(), anyString(), any());

        DetailAST root = mock(DetailAST.class);
        DetailAST expr1 = mock(DetailAST.class);
        when(expr1.getType()).thenReturn(TokenTypes.EXPR);
        DetailAST expr2 = mock(DetailAST.class);
        when(expr2.getType()).thenReturn(TokenTypes.EXPR);

        check.beginTree(root);
        check.visitToken(expr1);
        check.visitToken(expr2);
        check.finishTree(root);

        verify(check).log(1, "expression.count", 2);
    }

    @Test
    public void testFinishTree() {
        ExpressionCountCheck check = spy(new ExpressionCountCheck());
        doNothing().when(check).log(anyInt(), anyString(), any());

        DetailAST root = mock(DetailAST.class);

        check.beginTree(root);
        check.finishTree(root);

        verify(check).log(1, "expression.count", 0);
    }
}
