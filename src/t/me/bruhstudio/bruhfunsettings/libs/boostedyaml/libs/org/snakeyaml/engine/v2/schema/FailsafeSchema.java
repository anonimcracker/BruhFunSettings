package t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.schema;

import java.util.HashMap;
import java.util.Map;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.api.ConstructNode;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.nodes.Tag;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.resolver.FailsafeScalarResolver;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.resolver.ScalarResolver;

public class FailsafeSchema implements Schema {
   @Override
   public ScalarResolver getScalarResolver() {
      return new FailsafeScalarResolver();
   }

   @Override
   public Map<Tag, ConstructNode> getSchemaTagConstructors() {
      return new HashMap<>();
   }
}
