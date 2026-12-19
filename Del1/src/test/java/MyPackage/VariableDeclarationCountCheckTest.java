package MyPackage;

import com.puppycrawl.tools.checkstyle.api.DetailAST;
import com.puppycrawl.tools.checkstyle.api.TokenTypes;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class VariableDeclarationCountCheckTest {
    @Test
    public void testGetDefaultTokens() {
        VariableDeclarationCountCheck check = new VariableDeclarationCountCheck();
        int[] expected = new int[] {TokenTypes.VARIABLE_DEF};
        assertArrayEquals(expected, check.getDefaultTokens());
    }

    @Test
    public void testGetAcceptableTokens() {
        VariableDeclarationCountCheck check = new VariableDeclarationCountCheck();
        assertArrayEquals(check.getDefaultTokens(), check.getAcceptableTokens());
    }

    @Test
    public void testGetRequiredTokens() {
        VariableDeclarationCountCheck check = new VariableDeclarationCountCheck();
        assertArrayEquals(check.getDefaultTokens(), check.getRequiredTokens());
    }

    @Test
    public void testBeginTree() {
        VariableDeclarationCountCheck check = spy(new VariableDeclarationCountCheck());
        doNothing().when(check).log(anyInt(), anyString(), any());

        DetailAST root = mock(DetailAST.class);
        DetailAST varDef = mock(DetailAST.class);

        check.visitToken(varDef);
        check.beginTree(root);
        check.finishTree(root);

        verify(check).log(1, "variable.count", 0);
    }

    @Test
    public void testVisitToken() {
        VariableDeclarationCountCheck check = spy(new VariableDeclarationCountCheck());
        doNothing().when(check).log(anyInt(), anyString(), any());

        DetailAST root = mock(DetailAST.class);
        DetailAST varDef1 = mock(DetailAST.class);
        when(varDef1.getType()).thenReturn(TokenTypes.VARIABLE_DEF);
        DetailAST varDef2 = mock(DetailAST.class);
        when(varDef2.getType()).thenReturn(TokenTypes.VARIABLE_DEF);

        check.beginTree(root);
        check.visitToken(varDef1);
        check.visitToken(varDef2);
        check.finishTree(root);

        verify(check).log(1, "variable.count", 2);
    }

    @Test
    public void testFinishTree() {
        VariableDeclarationCountCheck check = spy(new VariableDeclarationCountCheck());
        doNothing().when(check).log(anyInt(), anyString(), any());

        DetailAST root = mock(DetailAST.class);

        check.beginTree(root);
        check.finishTree(root);

        verify(check).log(1, "variable.count", 0);
    }
}
