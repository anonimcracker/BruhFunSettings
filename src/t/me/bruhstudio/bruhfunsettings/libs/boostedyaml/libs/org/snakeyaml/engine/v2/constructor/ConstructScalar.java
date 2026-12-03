package t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.constructor;

import java.util.HashMap;
import java.util.Map;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.api.ConstructNode;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.nodes.Node;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.nodes.ScalarNode;

public abstract class ConstructScalar implements ConstructNode {
   protected static final Map<String, Boolean> BOOL_VALUES = new HashMap<>();

   protected String constructScalar(Node node) {
      return ((ScalarNode)node).getValue();
   }

   static {
      BOOL_VALUES.put("true", Boolean.TRUE);
      BOOL_VALUES.put("false", Boolean.FALSE);
   }
}
