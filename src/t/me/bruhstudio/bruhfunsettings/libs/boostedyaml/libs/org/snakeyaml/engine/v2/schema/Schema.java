package t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.schema;

import java.util.Map;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.api.ConstructNode;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.nodes.Tag;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.resolver.ScalarResolver;

public interface Schema {
   ScalarResolver getScalarResolver();

   Map<Tag, ConstructNode> getSchemaTagConstructors();
}
