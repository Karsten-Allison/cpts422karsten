package MyPackage;

import com.puppycrawl.tools.checkstyle.api.DetailAST;
import com.puppycrawl.tools.checkstyle.api.TokenTypes;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class HalsteadLengthCheckTest {
    @Test
    public void testGetDefaultTokens() {
        HalsteadLengthCheck check = new HalsteadLengthCheck();
        assertTrue(check.getDefaultTokens().length > 0);
    }

    @Test
    public void testGetAcceptableTokens() {
        HalsteadLengthCheck check = new HalsteadLengthCheck();
        assertArrayEquals(check.getDefaultTokens(), check.getAcceptableTokens());
    }

    @Test
    public void testGetRequiredTokens() {
        HalsteadLengthCheck check = new HalsteadLengthCheck();
        assertArrayEquals(check.getDefaultTokens(), check.getRequiredTokens());
    }

    @Test
    public void testBeginTree() {
        HalsteadLengthCheck check = spy(new HalsteadLengthCheck());
        doNothing().when(check).log(anyInt(), anyString(), any());

        DetailAST root = mock(DetailAST.class);
        DetailAST token = mock(DetailAST.class);

        check.visitToken(token);
        check.beginTree(root);
        check.finishTree(root);

        verify(check).log(1, "halstead.length", 0);
    }

    @Test
    public void testVisitToken() {
        HalsteadLengthCheck check = spy(new HalsteadLengthCheck());
        doNothing().when(check).log(anyInt(), anyString(), any());

        DetailAST root = mock(DetailAST.class);
        DetailAST plus = mock(DetailAST.class);
        when(plus.getType()).thenReturn(TokenTypes.PLUS);
        DetailAST semi = mock(DetailAST.class);
        when(semi.getType()).thenReturn(TokenTypes.SEMI);
        DetailAST ident = mock(DetailAST.class);
        when(ident.getType()).thenReturn(TokenTypes.IDENT);
        DetailAST num = mock(DetailAST.class);
        when(num.getType()).thenReturn(TokenTypes.NUM_INT);

        check.beginTree(root);
        check.visitToken(plus);
        check.visitToken(plus);
        check.visitToken(semi);
        check.visitToken(ident);
        check.visitToken(ident);
        check.visitToken(num);
        check.finishTree(root);

        verify(check).log(1, "halstead.length", 6);
    }

    @Test
    public void testFinishTree() {
        HalsteadLengthCheck check = spy(new HalsteadLengthCheck());
        doNothing().when(check).log(anyInt(), anyString(), any());

        DetailAST root = mock(DetailAST.class);

        check.beginTree(root);
        check.finishTree(root);

        verify(check).log(1, "halstead.length", 0);
    }
}
