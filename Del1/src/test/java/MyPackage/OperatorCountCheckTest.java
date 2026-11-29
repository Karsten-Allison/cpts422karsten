package MyPackage;

import com.puppycrawl.tools.checkstyle.api.DetailAST;
import com.puppycrawl.tools.checkstyle.api.TokenTypes;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class OperatorCountCheckTest {
    @Test
    public void testGetDefaultTokens() {
        OperatorCountCheck check = new OperatorCountCheck();
        assertTrue(check.getDefaultTokens().length > 0);
    }

    @Test
    public void testGetAcceptableTokens() {
        OperatorCountCheck check = new OperatorCountCheck();
        assertArrayEquals(check.getDefaultTokens(), check.getAcceptableTokens());
    }

    @Test
    public void testGetRequiredTokens() {
        OperatorCountCheck check = new OperatorCountCheck();
        assertArrayEquals(check.getDefaultTokens(), check.getRequiredTokens());
    }

    @Test
    public void testBeginTree() {
        OperatorCountCheck check = spy(new OperatorCountCheck());
        doNothing().when(check).log(anyInt(), anyString(), any());

        DetailAST root = mock(DetailAST.class);
        DetailAST token = mock(DetailAST.class);

        check.visitToken(token);
        check.beginTree(root);
        check.finishTree(root);

        verify(check).log(1, "operator.count", 0);
    }

    @Test
    public void testVisitToken() {
        OperatorCountCheck check = spy(new OperatorCountCheck());
        doNothing().when(check).log(anyInt(), anyString(), any());

        DetailAST root = mock(DetailAST.class);
        DetailAST plus = mock(DetailAST.class);
        when(plus.getType()).thenReturn(TokenTypes.PLUS);
        DetailAST assign = mock(DetailAST.class);
        when(assign.getType()).thenReturn(TokenTypes.ASSIGN);
        DetailAST semi = mock(DetailAST.class);
        when(semi.getType()).thenReturn(TokenTypes.SEMI);

        check.beginTree(root);
        check.visitToken(plus);
        check.visitToken(assign);
        check.visitToken(semi);
        check.finishTree(root);

        verify(check).log(1, "operator.count", 3);
    }

    @Test
    public void testFinishTree() {
        OperatorCountCheck check = spy(new OperatorCountCheck());
        doNothing().when(check).log(anyInt(), anyString(), any());

        DetailAST root = mock(DetailAST.class);

        check.beginTree(root);
        check.finishTree(root);

        verify(check).log(1, "operator.count", 0);
    }
}
