package jisp;

import jaskell.parsec.common.TxtState;
import jisp.parsers.Parser;
import org.junit.Assert;
import org.junit.Test;

/**
 * TODO
 *
 * @author mars
 * @version 1.0.0
 * @since 2020/07/24 16:51
 */
public class StringTest {
    private static Object parse(String source) throws Exception {
        try {
            var parser = new Parser();
            return parser.exec(new TxtState(source))
                    .getOr(err -> { throw new RuntimeException(err); });
        } catch (Throwable t) {
            throw new RuntimeException(t);
        }
    }

    @Test
    public void testSimple() throws Exception {
        Assert.assertEquals(parse("\"this is a string\""), "this is a string");
    }

    @Test
    public void testEscape() throws Exception {
        Assert.assertEquals(parse("\"this is a string what is \\\"I'm a string\\\"\""), "this is a string what is \"I'm a string\"");
    }
}
