package MyPackage;

import com.puppycrawl.tools.checkstyle.api.DetailAST;
import com.puppycrawl.tools.checkstyle.api.TokenTypes;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class CommentLineCountCheckTest {
    @Test
    public void testGetDefaultTokens() {
        CommentLineCountCheck check = new CommentLineCountCheck();
        int[] expected = new int[] {
            TokenTypes.SINGLE_LINE_COMMENT,
            TokenTypes.BLOCK_COMMENT_BEGIN
        };
        assertArrayEquals(expected, check.getDefaultTokens());
    }

    @Test
    public void testGetAcceptableTokens() {
        CommentLineCountCheck check = new CommentLineCountCheck();
        assertArrayEquals(check.getDefaultTokens(), check.getAcceptableTokens());
    }

    @Test
    public void testGetRequiredTokens() {
        CommentLineCountCheck check = new CommentLineCountCheck();
        assertArrayEquals(check.getDefaultTokens(), check.getRequiredTokens());
    }

    @Test
    public void testIsCommentNodesRequired() {
        CommentLineCountCheck check = new CommentLineCountCheck();
        assertTrue(check.isCommentNodesRequired());
    }

    @Test
    public void testBeginTree() {
        CommentLineCountCheck check = spy(new CommentLineCountCheck());
        doNothing().when(check).log(anyInt(), anyString(), any());

        DetailAST root = mock(DetailAST.class);
        DetailAST single = mock(DetailAST.class);
        when(single.getType()).thenReturn(TokenTypes.SINGLE_LINE_COMMENT);
        when(single.getLineNo()).thenReturn(3);

        check.visitToken(single);
        check.beginTree(root);
        check.finishTree(root);

        verify(check).log(1, "comment.lines", 0);
    }

    @Test
    public void testVisitTokenSingleLine() {
        CommentLineCountCheck check = spy(new CommentLineCountCheck());
        doNothing().when(check).log(anyInt(), anyString(), any());

        DetailAST root = mock(DetailAST.class);
        DetailAST first = mock(DetailAST.class);
        when(first.getType()).thenReturn(TokenTypes.SINGLE_LINE_COMMENT);
        when(first.getLineNo()).thenReturn(4);

        DetailAST secondSameLine = mock(DetailAST.class);
        when(secondSameLine.getType()).thenReturn(TokenTypes.SINGLE_LINE_COMMENT);
        when(secondSameLine.getLineNo()).thenReturn(4);

        check.beginTree(root);
        check.visitToken(first);
        check.visitToken(secondSameLine);
        check.finishTree(root);

        verify(check).log(1, "comment.lines", 1);
    }

    @Test
    public void testVisitTokenBlockComment() {
        CommentLineCountCheck check = spy(new CommentLineCountCheck());
        doNothing().when(check).log(anyInt(), anyString(), any());

        DetailAST root = mock(DetailAST.class);
        DetailAST blockEnd = mock(DetailAST.class);
        when(blockEnd.getLineNo()).thenReturn(7);

        DetailAST blockBegin = mock(DetailAST.class);
        when(blockBegin.getType()).thenReturn(TokenTypes.BLOCK_COMMENT_BEGIN);
        when(blockBegin.getLineNo()).thenReturn(5);
        when(blockBegin.findFirstToken(TokenTypes.BLOCK_COMMENT_END)).thenReturn(blockEnd);

        check.beginTree(root);
        check.visitToken(blockBegin);
        check.finishTree(root);

        verify(check).log(1, "comment.lines", 3);
    }

    @Test
    public void testFinishTree() {
        CommentLineCountCheck check = spy(new CommentLineCountCheck());
        doNothing().when(check).log(anyInt(), anyString(), any());

        DetailAST root = mock(DetailAST.class);

        check.beginTree(root);
        check.finishTree(root);

        verify(check).log(1, "comment.lines", 0);
    }
}
