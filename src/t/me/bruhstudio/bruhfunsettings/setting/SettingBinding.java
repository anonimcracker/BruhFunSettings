package t.me.bruhstudio.bruhfunsettings.setting;

import java.util.UUID;
import org.bukkit.entity.Player;

public interface SettingBinding {
   int read(Player var1);

   void write(Player var1, int var2);

   default void unload(UUID var1) {
   }
}
