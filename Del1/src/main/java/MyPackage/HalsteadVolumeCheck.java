package MyPackage;

import com.puppycrawl.tools.checkstyle.api.AbstractCheck;
import com.puppycrawl.tools.checkstyle.api.DetailAST;
import static com.puppycrawl.tools.checkstyle.api.TokenTypes.*;
import java.util.HashSet;
import java.util.Set;

public class HalsteadVolumeCheck extends AbstractCheck {
    private static final int[] TOKENS = {
        IDENT, NUM_INT, NUM_FLOAT, NUM_LONG, NUM_DOUBLE,
        CHAR_LITERAL, STRING_LITERAL,
        LITERAL_TRUE, LITERAL_FALSE, LITERAL_NULL, LITERAL_THIS, LITERAL_SUPER,
        ASSIGN, PLUS_ASSIGN, MINUS_ASSIGN, STAR_ASSIGN, DIV_ASSIGN, MOD_ASSIGN,
        SL_ASSIGN, SR_ASSIGN, BSR_ASSIGN, BAND_ASSIGN, BOR_ASSIGN, BXOR_ASSIGN,
        PLUS, MINUS, UNARY_PLUS, UNARY_MINUS, STAR, DIV, MOD, INC, DEC, POST_INC, POST_DEC,
        SL, SR, BSR, BAND, BOR, BXOR, BNOT, LAND, LOR, LNOT,
        EQUAL, NOT_EQUAL, LT, LE, GT, GE, QUESTION, DOT, METHOD_REF, LAMBDA, TYPECAST,
        LITERAL_INSTANCEOF, LITERAL_NEW, LITERAL_IF, LITERAL_ELSE,
        LITERAL_FOR, LITERAL_WHILE, LITERAL_DO, LITERAL_SWITCH, LITERAL_CASE, LITERAL_DEFAULT,
        LITERAL_RETURN, LITERAL_BREAK, LITERAL_CONTINUE, LITERAL_THROW,
        LITERAL_TRY, LITERAL_CATCH, LITERAL_FINALLY, LITERAL_ASSERT, LITERAL_SYNCHRONIZED,
        LITERAL_VOID, LITERAL_BOOLEAN, LITERAL_BYTE, LITERAL_CHAR, LITERAL_SHORT,
        LITERAL_INT, LITERAL_LONG, LITERAL_FLOAT, LITERAL_DOUBLE,
        RPAREN, RCURLY, RBRACK, SEMI, EMPTY_STAT, COMMA
    };

    private int length;
    private final Set<String> uniqueTokens = new HashSet<>();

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
        length = 0;
        uniqueTokens.clear();
    }

    @Override
    public void visitToken(DetailAST ast) {
        length++;
        uniqueTokens.add(ast.getText());
    }

    @Override
    public void finishTree(DetailAST root) {
        int vocabulary = uniqueTokens.size();
        double volume = vocabulary == 0 ? 0.0 : length * (Math.log(vocabulary) / Math.log(2));
        log(1, "halstead.volume", volume);
        //V = Size * (log2 vocabulary) = N * log2(n)
    }
}
