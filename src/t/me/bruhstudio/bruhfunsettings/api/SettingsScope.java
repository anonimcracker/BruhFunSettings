package t.me.bruhstudio.bruhfunsettings.api;

import java.util.List;
import java.util.Map;
import java.util.Set;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;

public interface SettingsScope {
   boolean contains(String var1);

   SettingsScope section(String var1);

   Set<String> keys(String var1);

   Object raw(String var1);

   String string(String var1);

   int integer(String var1);

   long longNumber(String var1);

   double decimal(String var1);

   boolean flag(String var1);

   List<String> strings(String var1);

   String text(@Nullable Player var1, String var2, Map<String, String> var3);

   default String text(@Nullable Player var1, String var2) {
      return this.text(var1, var2, Map.of());
   }

   AutoCloseable onReload(Runnable var1);

   void reload();
}
