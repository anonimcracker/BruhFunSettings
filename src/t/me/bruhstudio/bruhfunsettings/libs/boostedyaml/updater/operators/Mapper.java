package t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.updater.operators;

import java.util.Map;
import org.jetbrains.annotations.NotNull;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.block.implementation.Section;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.route.Route;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.settings.updater.ValueMapper;

public class Mapper {
   public static void apply(@NotNull Section section, @NotNull Map<Route, ValueMapper> mappers) {
      mappers.forEach((route, mapper) -> section.getParent(route).ifPresent(parent -> {
            Route key = Route.fromSingleKey(route.get(route.length() - 1));
            if (parent.getStoredValue().containsKey(key.get(0))) {
               parent.set(key, mapper.map(parent, key));
            }
         }));
   }
}
