package jisp;

import jisp.ast.*;
import org.junit.Assert;
import org.junit.Test;

import java.io.EOFException;

/**
 * TODO
 *
 * @author mars
 * @version 1.0.0
 * @since 2020/07/26 17:29
 */
public class DefTest {
    private final Env env = new Env();

    public DefTest() {
        env.put("def", new Def());
        env.put("+", new Add());
        env.put("-", new Sub());
        env.put("*", new Product());
        env.put("/", new Divide());
    }


    @Test
    public void testBasic() throws Exception {
        parse("(def pi 3.14)");
        Object result = parse("(* pi 2)");
        Assert.assertEquals(6.28d, result);
    }

    public Object parse(String source) throws Exception {
        Object ast = new Jisp().read(source);
        if (ast instanceof Element){
            return ((Element) ast).eval(env);
        } else {
            return ast;
        }
    }
}
