package MyPackage;

import com.puppycrawl.tools.checkstyle.api.DetailAST;
import com.puppycrawl.tools.checkstyle.api.FileContents;
import com.puppycrawl.tools.checkstyle.api.TextBlock;
import com.puppycrawl.tools.checkstyle.api.TokenTypes;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class CommentCountCheckTest {
    @Test
    public void testGetDefaultTokens() {
        CommentCountCheck check = new CommentCountCheck();
        int[] expected = new int[] {
            TokenTypes.SINGLE_LINE_COMMENT,
            TokenTypes.BLOCK_COMMENT_BEGIN
        };
        assertArrayEquals(expected, check.getDefaultTokens());
    }

    @Test
    public void testGetAcceptableTokens() {
        CommentCountCheck check = new CommentCountCheck();
        assertArrayEquals(check.getDefaultTokens(), check.getAcceptableTokens());
    }

    @Test
    public void testGetRequiredTokens() {
        CommentCountCheck check = new CommentCountCheck();
        assertArrayEquals(check.getDefaultTokens(), check.getRequiredTokens());
    }

    @Test
    public void testIsCommentNodesRequired() {
        CommentCountCheck check = new CommentCountCheck();
        assertTrue(check.isCommentNodesRequired());
    }

    @Test
    public void testBeginTree() {
        CommentCountCheck check = spy(new CommentCountCheck());
        doNothing().when(check).log(anyInt(), anyString(), any());

        DetailAST root = mock(DetailAST.class);
        DetailAST comment = mock(DetailAST.class);

        check.visitToken(comment);
        check.beginTree(root);
        check.finishTree(root);

        verify(check).log(1, "comment.count", 0);
    }

    @Test
    public void testVisitToken() {
        CommentCountCheck check = spy(new CommentCountCheck());
        doNothing().when(check).log(anyInt(), anyString(), any());

        DetailAST root = mock(DetailAST.class);
        DetailAST singleLine = mock(DetailAST.class);
        when(singleLine.getType()).thenReturn(TokenTypes.SINGLE_LINE_COMMENT);
        DetailAST blockComment = mock(DetailAST.class);
        when(blockComment.getType()).thenReturn(TokenTypes.BLOCK_COMMENT_BEGIN);

        check.beginTree(root);
        check.visitToken(singleLine);
        check.visitToken(blockComment);
        check.finishTree(root);

        verify(check).log(1, "comment.count", 2);
    }

    @Test
    public void testFinishTree() {
        CommentCountCheck check = spy(new CommentCountCheck());
        doNothing().when(check).log(anyInt(), anyString(), any());

        DetailAST root = mock(DetailAST.class);

        check.beginTree(root);
        check.finishTree(root);

        verify(check).log(1, "comment.count", 0);
    }

    @Test
    @SuppressWarnings("deprecation")
    public void testFinishTreeNullRoot() {
        CommentCountCheck check = spy(new CommentCountCheck());
        doNothing().when(check).log(anyInt(), anyString(), any());

        Map<Integer, TextBlock> singleComments = new HashMap<>();
        singleComments.put(1, mock(TextBlock.class));

        List<TextBlock> blockList = new ArrayList<>();
        blockList.add(mock(TextBlock.class));
        blockList.add(mock(TextBlock.class));

        Map<Integer, List<TextBlock>> blockComments = new HashMap<>();
        blockComments.put(2, blockList);

        FileContents contents = mock(FileContents.class);
        when(contents.getSingleLineComments()).thenReturn(singleComments);
        when(contents.getBlockComments()).thenReturn(blockComments);

        check.setFileContents(contents);
        check.beginTree(null);
        check.finishTree(null);

        verify(check).log(1, "comment.count", 3);
    }
}
