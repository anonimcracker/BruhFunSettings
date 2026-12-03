package t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.dvs.versioning;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.block.implementation.Section;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.dvs.Pattern;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.dvs.Version;

public class ManualVersioning implements Versioning {
   private final Version documentVersion;
   private final Version defaultsVersion;

   public ManualVersioning(@NotNull Pattern pattern, @Nullable String documentVersionId, @NotNull String defaultsVersionId) {
      this.documentVersion = documentVersionId == null ? null : pattern.getVersion(documentVersionId);
      this.defaultsVersion = pattern.getVersion(defaultsVersionId);
   }

   @Nullable
   @Override
   public Version getDocumentVersion(@NotNull Section document, boolean defaults) {
      return defaults ? this.defaultsVersion : this.documentVersion;
   }

   @NotNull
   @Override
   public Version getFirstVersion() {
      return this.defaultsVersion.getPattern().getFirstVersion();
   }

   @Override
   public String toString() {
      return "ManualVersioning{documentVersion=" + this.documentVersion + ", defaultsVersion=" + this.defaultsVersion + '}';
   }
}
