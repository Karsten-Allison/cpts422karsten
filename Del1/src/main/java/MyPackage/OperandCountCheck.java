package MyPackage;

import com.puppycrawl.tools.checkstyle.api.AbstractCheck;
import com.puppycrawl.tools.checkstyle.api.DetailAST;
import static com.puppycrawl.tools.checkstyle.api.TokenTypes.*;

public class OperandCountCheck extends AbstractCheck {
    private static final int[] TOKENS = {
        IDENT, NUM_INT, NUM_FLOAT, NUM_LONG, NUM_DOUBLE,
        CHAR_LITERAL, STRING_LITERAL,
        LITERAL_TRUE, LITERAL_FALSE, LITERAL_NULL, LITERAL_THIS, LITERAL_SUPER
    };

    private int count;

    @Override
    public int[] getDefaultTokens() {
        return TOKENS.clone();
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
    public void beginTree(DetailAST root) {
        count = 0;
    }

    @Override
    public void visitToken(DetailAST ast) {
        count++;
    }

    @Override
    public void finishTree(DetailAST root) {
        log(1, "operand.count", count);
    }
}
