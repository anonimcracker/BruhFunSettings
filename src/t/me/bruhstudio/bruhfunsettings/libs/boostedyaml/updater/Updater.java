package t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.updater;

import java.io.IOException;
import org.jetbrains.annotations.NotNull;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.block.implementation.Section;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.settings.general.GeneralSettings;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.settings.updater.UpdaterSettings;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.updater.operators.Merger;

public class Updater {
   public static void update(
      @NotNull Section document, @NotNull Section defaults, @NotNull UpdaterSettings updaterSettings, @NotNull GeneralSettings generalSettings
   ) throws IOException {
      if (!VersionedOperations.run(document, defaults, updaterSettings, generalSettings.getRouteSeparator())) {
         Merger.merge(document, defaults, updaterSettings);
         if (updaterSettings.getVersioning() != null) {
            updaterSettings.getVersioning().updateVersionID(document, defaults);
         }

         if (updaterSettings.isAutoSave()) {
            document.getRoot().save();
         }
      }
   }
}
