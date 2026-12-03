package t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.constructor.core;

import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.constructor.ConstructScalar;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.nodes.Node;

public class ConstructYamlCoreBool extends ConstructScalar {
   @Override
   public Object construct(Node node) {
      String val = this.constructScalar(node);
      return BOOL_VALUES.get(val.toLowerCase());
   }
}
