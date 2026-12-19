package MyPackage;

import com.puppycrawl.tools.checkstyle.api.DetailAST;
import com.puppycrawl.tools.checkstyle.api.TokenTypes;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class CastCountCheckTest {
    @Test
    public void testGetDefaultTokens() {
        CastCountCheck check = new CastCountCheck();
        int[] expected = new int[] {TokenTypes.TYPECAST};
        assertArrayEquals(expected, check.getDefaultTokens());
    }

    @Test
    public void testGetAcceptableTokens() {
        CastCountCheck check = new CastCountCheck();
        assertArrayEquals(check.getDefaultTokens(), check.getAcceptableTokens());
    }

    @Test
    public void testGetRequiredTokens() {
        CastCountCheck check = new CastCountCheck();
        assertArrayEquals(check.getDefaultTokens(), check.getRequiredTokens());
    }

    @Test
    public void testBeginTree() {
        CastCountCheck check = spy(new CastCountCheck());
        doNothing().when(check).log(anyInt(), anyString(), any());

        DetailAST root = mock(DetailAST.class);
        DetailAST cast = mock(DetailAST.class);

        check.visitToken(cast);
        check.beginTree(root);
        check.finishTree(root);

        verify(check).log(1, "cast.count", 0);
    }

    @Test
    public void testVisitToken() {
        CastCountCheck check = spy(new CastCountCheck());
        doNothing().when(check).log(anyInt(), anyString(), any());

        DetailAST root = mock(DetailAST.class);
        DetailAST cast1 = mock(DetailAST.class);
        when(cast1.getType()).thenReturn(TokenTypes.TYPECAST);
        DetailAST cast2 = mock(DetailAST.class);
        when(cast2.getType()).thenReturn(TokenTypes.TYPECAST);

        check.beginTree(root);
        check.visitToken(cast1);
        check.visitToken(cast2);
        check.finishTree(root);

        verify(check).log(1, "cast.count", 2);
    }

    @Test
    public void testFinishTree() {
        CastCountCheck check = spy(new CastCountCheck());
        doNothing().when(check).log(anyInt(), anyString(), any());

        DetailAST root = mock(DetailAST.class);

        check.beginTree(root);
        check.finishTree(root);

        verify(check).log(1, "cast.count", 0);
    }
}
