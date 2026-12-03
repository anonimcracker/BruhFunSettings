package t.me.bruhstudio.bruhfunsettings.api;

import java.util.Map;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;

public interface ValueScope {
   String text(@Nullable Player var1, String var2, Map<String, String> var3);

   String text(@Nullable Player var1, String var2);

   String value(@Nullable Player var1, String var2);

   String fragment(@Nullable Player var1, String var2, Map<String, String> var3);
}
