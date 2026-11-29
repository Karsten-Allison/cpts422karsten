package MyPackage;

import com.puppycrawl.tools.checkstyle.api.AbstractCheck;
import com.puppycrawl.tools.checkstyle.api.DetailAST;
import com.puppycrawl.tools.checkstyle.api.TokenTypes;

public class ExpressionCountCheck extends AbstractCheck {
    private int expressions;

    @Override
    public int[] getDefaultTokens() {
        return new int[] {TokenTypes.EXPR};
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
        expressions = 0;
    }

    @Override
    public void visitToken(DetailAST expression) {
        expressions++;
    }

    @Override
    public void finishTree(DetailAST root) {
        log(1, "expression.count", expressions);
    }
}
