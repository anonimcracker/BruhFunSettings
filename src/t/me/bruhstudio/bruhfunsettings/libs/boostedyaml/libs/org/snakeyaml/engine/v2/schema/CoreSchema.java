package t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.schema;

import java.util.HashMap;
import java.util.Map;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.api.ConstructNode;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.constructor.core.ConstructYamlCoreBool;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.constructor.core.ConstructYamlCoreFloat;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.constructor.core.ConstructYamlCoreInt;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.nodes.Tag;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.resolver.CoreScalarResolver;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.resolver.ScalarResolver;

public class CoreSchema extends JsonSchema {
   private final Map<Tag, ConstructNode> tagConstructors = new HashMap<>();

   public CoreSchema() {
      this.tagConstructors.put(Tag.BOOL, new ConstructYamlCoreBool());
      this.tagConstructors.put(Tag.INT, new ConstructYamlCoreInt());
      this.tagConstructors.put(Tag.FLOAT, new ConstructYamlCoreFloat());
   }

   @Override
   public ScalarResolver getScalarResolver() {
      return new CoreScalarResolver();
   }

   @Override
   public Map<Tag, ConstructNode> getSchemaTagConstructors() {
      Map<Tag, ConstructNode> json = super.getSchemaTagConstructors();
      json.putAll(this.tagConstructors);
      return json;
   }
}
