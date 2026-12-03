package t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.schema;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.api.ConstructNode;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.constructor.ConstructYamlNull;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.constructor.json.ConstructOptionalClass;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.constructor.json.ConstructUuidClass;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.constructor.json.ConstructYamlBinary;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.constructor.json.ConstructYamlJsonBool;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.constructor.json.ConstructYamlJsonFloat;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.constructor.json.ConstructYamlJsonInt;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.nodes.Tag;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.resolver.JsonScalarResolver;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.resolver.ScalarResolver;

public class JsonSchema implements Schema {
   private final Map<Tag, ConstructNode> tagConstructors = new HashMap<>();
   private final ScalarResolver scalarResolver = new JsonScalarResolver();

   public JsonSchema() {
      this.tagConstructors.put(Tag.NULL, new ConstructYamlNull());
      this.tagConstructors.put(Tag.BOOL, new ConstructYamlJsonBool());
      this.tagConstructors.put(Tag.INT, new ConstructYamlJsonInt());
      this.tagConstructors.put(Tag.FLOAT, new ConstructYamlJsonFloat());
      this.tagConstructors.put(Tag.BINARY, new ConstructYamlBinary());
      this.tagConstructors.put(new Tag(UUID.class), new ConstructUuidClass());
      this.tagConstructors.put(new Tag(Optional.class), new ConstructOptionalClass(this.getScalarResolver()));
   }

   @Override
   public ScalarResolver getScalarResolver() {
      return this.scalarResolver;
   }

   @Override
   public Map<Tag, ConstructNode> getSchemaTagConstructors() {
      return this.tagConstructors;
   }
}
