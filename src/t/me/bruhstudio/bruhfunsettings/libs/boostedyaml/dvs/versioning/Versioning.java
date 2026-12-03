package t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.dvs.versioning;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.block.implementation.Section;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.dvs.Version;

public interface Versioning {
   @Nullable
   Version getDocumentVersion(@NotNull Section var1, boolean var2);

   @NotNull
   Version getFirstVersion();

   default void updateVersionID(@NotNull Section updated, @NotNull Section def) {
   }
}
