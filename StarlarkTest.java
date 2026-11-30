import static org.junit.Assert.assertEquals;

import java.util.Map;
import net.starlark.java.eval.Mutability;
import net.starlark.java.eval.Starlark;
import net.starlark.java.eval.StarlarkSemantics;
import net.starlark.java.eval.StarlarkThread;
import net.starlark.java.lib.json.Json;
import net.starlark.java.syntax.FileOptions;
import net.starlark.java.syntax.ParserInput;
import org.junit.Test;

public class StarlarkTest {
  @Test
  public void evaluatesAndEncodesJson() throws Exception {
    try (Mutability mu = Mutability.create("test")) {
      StarlarkThread thread = StarlarkThread.createTransient(mu, StarlarkSemantics.DEFAULT);
      Object result = Starlark.execFile(
          ParserInput.fromLines("json.encode({\"answer\": 6 * 7})"),
          FileOptions.DEFAULT,
          Map.of("json", Json.INSTANCE),
          thread);
      assertEquals("{\"answer\":42}", result);
    }
  }
}
