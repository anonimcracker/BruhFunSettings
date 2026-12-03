package t.me.bruhstudio.bruhfunsettings.api;

import java.io.File;
import java.util.Map;
import java.util.Set;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.Nullable;

public interface BruhFunSettingsApi {
   @Nullable
   String value(@Nullable Player var1, String var2);

   String text(@Nullable Player var1, String var2, Map<String, String> var3);

   String fragment(@Nullable Player var1, String var2, Map<String, String> var3);

   ValueScope scope(Plugin var1, String var2, String var3);

   SettingsScope settings(Plugin var1, String var2, String var3);

   SettingsScope settings(Plugin var1, String var2, String var3, File var4);

   Set<String> fillMissing(Plugin var1, String var2);

   void reload();
}
