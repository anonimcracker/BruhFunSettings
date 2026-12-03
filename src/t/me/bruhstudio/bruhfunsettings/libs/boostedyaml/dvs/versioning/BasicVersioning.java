package t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.dvs.versioning;

import org.jetbrains.annotations.NotNull;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.dvs.Pattern;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.dvs.segment.Segment;

public class BasicVersioning extends AutomaticVersioning {
   public static final Pattern PATTERN = new Pattern(Segment.range(1, Integer.MAX_VALUE));

   public BasicVersioning(@NotNull String route) {
      super(PATTERN, route);
   }
}
