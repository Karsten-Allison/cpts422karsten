package MyPackage;

import com.puppycrawl.tools.checkstyle.api.DetailAST;
import com.puppycrawl.tools.checkstyle.api.TokenTypes;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class LoopCountCheckTest {
    @Test
    public void testGetDefaultTokens() {
        LoopCountCheck check = new LoopCountCheck();
        int[] expected = new int[] {
            TokenTypes.LITERAL_FOR,
            TokenTypes.LITERAL_WHILE,
            TokenTypes.LITERAL_DO
        };
        assertArrayEquals(expected, check.getDefaultTokens());
    }

    @Test
    public void testGetAcceptableTokens() {
        LoopCountCheck check = new LoopCountCheck();
        assertArrayEquals(check.getDefaultTokens(), check.getAcceptableTokens());
    }

    @Test
    public void testGetRequiredTokens() {
        LoopCountCheck check = new LoopCountCheck();
        assertArrayEquals(check.getDefaultTokens(), check.getRequiredTokens());
    }

    @Test
    public void testBeginTree() {
        LoopCountCheck check = spy(new LoopCountCheck());
        doNothing().when(check).log(anyInt(), anyString(), any());

        DetailAST root = mock(DetailAST.class);
        DetailAST loop = mock(DetailAST.class);

        check.visitToken(loop);
        check.beginTree(root);
        check.finishTree(root);

        verify(check).log(1, "loop.count", 0);
    }

    @Test
    public void testVisitToken() {
        LoopCountCheck check = spy(new LoopCountCheck());
        doNothing().when(check).log(anyInt(), anyString(), any());

        DetailAST root = mock(DetailAST.class);
        DetailAST forAst = mock(DetailAST.class);
        when(forAst.getType()).thenReturn(TokenTypes.LITERAL_FOR);
        DetailAST whileAst = mock(DetailAST.class);
        when(whileAst.getType()).thenReturn(TokenTypes.LITERAL_WHILE);
        DetailAST doAst = mock(DetailAST.class);
        when(doAst.getType()).thenReturn(TokenTypes.LITERAL_DO);

        check.beginTree(root);
        check.visitToken(forAst);
        check.visitToken(whileAst);
        check.visitToken(doAst);
        check.finishTree(root);

        verify(check).log(1, "loop.count", 3);
    }

    @Test
    public void testFinishTree() {
        LoopCountCheck check = spy(new LoopCountCheck());
        doNothing().when(check).log(anyInt(), anyString(), any());

        DetailAST root = mock(DetailAST.class);

        check.beginTree(root);
        check.finishTree(root);

        verify(check).log(1, "loop.count", 0);
    }
}
