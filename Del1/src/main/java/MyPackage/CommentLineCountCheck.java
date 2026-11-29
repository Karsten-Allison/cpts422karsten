package MyPackage;

import com.puppycrawl.tools.checkstyle.api.AbstractCheck;
import com.puppycrawl.tools.checkstyle.api.DetailAST;
import com.puppycrawl.tools.checkstyle.api.TokenTypes;
import java.util.HashSet;
import java.util.Set;

public class CommentLineCountCheck extends AbstractCheck {
    private final Set<Integer> commentLines = new HashSet<>();

    @Override
    public int[] getDefaultTokens() {
        return new int[] {
            TokenTypes.SINGLE_LINE_COMMENT,
            TokenTypes.BLOCK_COMMENT_BEGIN
        };
    }

    @Override
    public int[] getAcceptableTokens() {
        return getDefaultTokens();
    }

    @Override
    public int[] getRequiredTokens() {
        return getDefaultTokens();
    }

    @Override
    public boolean isCommentNodesRequired() {
        return true;
    }

    @Override
    public void beginTree(DetailAST root) {
        commentLines.clear();
    }

    @Override
    public void visitToken(DetailAST ast) {
        if (ast.getType() == TokenTypes.SINGLE_LINE_COMMENT) {
            commentLines.add(ast.getLineNo());
        }
        else {
            int endLine = ast.findFirstToken(TokenTypes.BLOCK_COMMENT_END).getLineNo();
            for (int line = ast.getLineNo(); line <= endLine; line++) {
                commentLines.add(line);
            }
        }
    }

    @Override
    public void finishTree(DetailAST root) {
        log(1, "comment.lines", commentLines.size());
    }
}
