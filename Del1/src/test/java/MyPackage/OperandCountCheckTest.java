package MyPackage;

import com.puppycrawl.tools.checkstyle.api.DetailAST;
import com.puppycrawl.tools.checkstyle.api.TokenTypes;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class OperandCountCheckTest {
    @Test
    public void testGetDefaultTokens() {
        OperandCountCheck check = new OperandCountCheck();
        assertTrue(check.getDefaultTokens().length > 0);
    }

    @Test
    public void testGetAcceptableTokens() {
        OperandCountCheck check = new OperandCountCheck();
        assertArrayEquals(check.getDefaultTokens(), check.getAcceptableTokens());
    }

    @Test
    public void testGetRequiredTokens() {
        OperandCountCheck check = new OperandCountCheck();
        assertArrayEquals(check.getDefaultTokens(), check.getRequiredTokens());
    }

    @Test
    public void testBeginTree() {
        OperandCountCheck check = spy(new OperandCountCheck());
        doNothing().when(check).log(anyInt(), anyString(), any());

        DetailAST root = mock(DetailAST.class);
        DetailAST token = mock(DetailAST.class);

        check.visitToken(token);
        check.beginTree(root);
        check.finishTree(root);

        verify(check).log(1, "operand.count", 0);
    }

    @Test
    public void testVisitToken() {
        OperandCountCheck check = spy(new OperandCountCheck());
        doNothing().when(check).log(anyInt(), anyString(), any());

        DetailAST root = mock(DetailAST.class);
        DetailAST ident = mock(DetailAST.class);
        when(ident.getType()).thenReturn(TokenTypes.IDENT);
        DetailAST num = mock(DetailAST.class);
        when(num.getType()).thenReturn(TokenTypes.NUM_INT);
        DetailAST str = mock(DetailAST.class);
        when(str.getType()).thenReturn(TokenTypes.STRING_LITERAL);

        check.beginTree(root);
        check.visitToken(ident);
        check.visitToken(num);
        check.visitToken(str);
        check.finishTree(root);

        verify(check).log(1, "operand.count", 3);
    }

    @Test
    public void testFinishTree() {
        OperandCountCheck check = spy(new OperandCountCheck());
        doNothing().when(check).log(anyInt(), anyString(), any());

        DetailAST root = mock(DetailAST.class);

        check.beginTree(root);
        check.finishTree(root);

        verify(check).log(1, "operand.count", 0);
    }
}
