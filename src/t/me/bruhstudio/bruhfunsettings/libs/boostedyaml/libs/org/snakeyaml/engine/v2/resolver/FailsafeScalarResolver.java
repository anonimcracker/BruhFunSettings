package t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.resolver;

import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.nodes.Tag;

public class FailsafeScalarResolver extends BaseScalarResolver {
   @Override
   protected void addImplicitResolvers() {
      this.addImplicitResolver(Tag.NULL, EMPTY, null);
   }
}
