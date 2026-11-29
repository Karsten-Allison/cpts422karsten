package MyPackage;

import com.puppycrawl.tools.checkstyle.api.DetailAST;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class HalsteadVolumeCheckTest {
    @Test
    public void testGetDefaultTokens() {
        HalsteadVolumeCheck check = new HalsteadVolumeCheck();
        assertTrue(check.getDefaultTokens().length > 0);
    }

    @Test
    public void testGetAcceptableTokens() {
        HalsteadVolumeCheck check = new HalsteadVolumeCheck();
        assertArrayEquals(check.getDefaultTokens(), check.getAcceptableTokens());
    }

    @Test
    public void testGetRequiredTokens() {
        HalsteadVolumeCheck check = new HalsteadVolumeCheck();
        assertArrayEquals(check.getDefaultTokens(), check.getRequiredTokens());
    }

    @Test
    public void testBeginTree() {
        HalsteadVolumeCheck check = spy(new HalsteadVolumeCheck());
        doNothing().when(check).log(anyInt(), anyString(), any());

        DetailAST root = mock(DetailAST.class);
        DetailAST token = mock(DetailAST.class);
        when(token.getText()).thenReturn("+");

        check.visitToken(token);
        check.beginTree(root);
        check.finishTree(root);

        verify(check).log(1, "halstead.volume", 0.0);
    }

    @Test
    public void testVisitToken() {
        HalsteadVolumeCheck check = spy(new HalsteadVolumeCheck());
        doNothing().when(check).log(anyInt(), anyString(), any());

        DetailAST root = mock(DetailAST.class);

        DetailAST t1 = mock(DetailAST.class);
        when(t1.getText()).thenReturn("+");
        DetailAST t2 = mock(DetailAST.class);
        when(t2.getText()).thenReturn("+");
        DetailAST t3 = mock(DetailAST.class);
        when(t3.getText()).thenReturn(";");
        DetailAST t4 = mock(DetailAST.class);
        when(t4.getText()).thenReturn("x");
        DetailAST t5 = mock(DetailAST.class);
        when(t5.getText()).thenReturn("x");
        DetailAST t6 = mock(DetailAST.class);
        when(t6.getText()).thenReturn("1");

        check.beginTree(root);
        check.visitToken(t1);
        check.visitToken(t2);
        check.visitToken(t3);
        check.visitToken(t4);
        check.visitToken(t5);
        check.visitToken(t6);
        check.finishTree(root);

        verify(check).log(1, "halstead.volume", 12.0);
    }

    @Test
    public void testFinishTree() {
        HalsteadVolumeCheck check = spy(new HalsteadVolumeCheck());
        doNothing().when(check).log(anyInt(), anyString(), any());

        DetailAST root = mock(DetailAST.class);
        DetailAST t1 = mock(DetailAST.class);
        when(t1.getText()).thenReturn("x");
        DetailAST t2 = mock(DetailAST.class);
        when(t2.getText()).thenReturn("=");

        check.beginTree(root);
        check.visitToken(t1);
        check.visitToken(t2);
        check.finishTree(root);

        verify(check).log(1, "halstead.volume", 2.0);
    }

    @Test
    public void testFinishTreeZeroVocabulary() {
        HalsteadVolumeCheck check = spy(new HalsteadVolumeCheck());
        doNothing().when(check).log(anyInt(), anyString(), any());

        DetailAST root = mock(DetailAST.class);

        check.beginTree(root);
        check.finishTree(root);

        verify(check).log(1, "halstead.volume", 0.0);
    }
}
