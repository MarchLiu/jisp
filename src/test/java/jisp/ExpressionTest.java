package jisp;

import jaskell.parsec.common.TxtState;
import jisp.ast.*;
import jisp.parsers.Parser;
import org.junit.Assert;
import org.junit.Test;

/**
 * TODO
 *
 * @author mars
 * @version 1.0.0
 * @since 2020/07/23 16:30
 */
public class ExpressionTest {
    private final static Env env = new Env();

    static {
        env.put("+", new Add());
        env.put("-", new Sub());
        env.put("*", new Product());
        env.put("/", new Divide());
    }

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
    public void testAdd() throws Exception {
        var ast = parse("(+ 1 2 3)");
        Object result = ((Element) ast).eval(env);
        var expect = 6d;
        Assert.assertEquals(expect, result);
    }

    @Test
    public void testProduct() throws Exception {
        Object ast = parse("(* 1 2 3)");
        Double result = (Double) ((Element) ast).eval(env);
        Double expect = 6d;
        Assert.assertEquals(expect, result);
    }

    @Test
    public void testPloy() throws Exception {
        Object ast = parse("(* 5 (+ 2 3))");
        Double result = (Double) ((Element) ast).eval(env);
        Double expect = 25d;
        Assert.assertEquals(expect, result);
    }

    @Test
    public void testMorePloy() throws Exception {
        Object ast = parse("(* (* 3 3) (+ 2 3))");
        Double result = (Double) ((Element) ast).eval(env);
        Double expect = 45d;
        Assert.assertEquals(expect, result);
    }
}
