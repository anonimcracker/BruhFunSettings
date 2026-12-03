package t.me.bruhstudio.bruhfunsettings.listener.list;

import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.UUID;
import java.util.function.Consumer;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import t.me.bruhstudio.bruhfunmenu.menu.AbstractMenu;
import t.me.bruhstudio.bruhfunsettings.gui.helper.GuiRegistry;
import t.me.bruhstudio.bruhfunsettings.setting.BindingBook;
import t.me.bruhstudio.bruhfunsettings.storage.SettingsStore;

public final class SessionListener implements Listener {
   public static final String $_00 = "      ###  #######";
   public static final String $_01 = "        ###############";
   public static final String $_02 = "          ################";
   public static final String $_03 = "          ###################";
   public static final String $_04 = "            ###################         #####";
   public static final String $_05 = "            #####################      ###";
   public static final String $_06 = "           #######################     ####          #";
   public static final String $_07 = "               ##################       #########    ##";
   public static final String $_08 = "                  ##############   ### ################";
   public static final String $_09 = "                  ##############   ###################";
   public static final String $_10 = "                  ##############    ###############";
   public static final String $_11 = "                        ########      ############";
   public static final String $_12 = "                         ########################";
   public static final String $_13 = "                              #################";
   public static final String $_14 = "          ##                #############";
   public static final String $_15 = "     ######              #################";
   public static final String $_16 = "        #              ###################";
   public static final String $_17 = "                      #####  ##############";
   public static final String $_18 = "                     ###   ##################";
   public static final String $_19 = "                    ###   ##########      ############";
   public static final String $_20 = "  #             #######   ############      ##########";
   public static final String $_21 = "  ##            ######   ###################     #";
   public static final String $_22 = "   ###                  ######################";
   public static final String $_23 = "     ####           ##########################";
   public static final String $_24 = "        ###############      #######   #####";
   public static final String $_25 = "                            ######     ####";
   public static final String $_26 = "                            ######   #####";
   public static final String $_27 = "                           ######    ########";
   public static final String $_28 = "                         ########      ########";
   public static final String $_29 = "                    ##########            #####";
   public static final String $_30 = "                    #####";
   public static final String $_31 = "                     ###";
   public static final String $_32 = "                      #####";
   public static final String $_33 = "                       ####";
   private final SettingsStore store;
   private final GuiRegistry menus;
   private final BindingBook bindings;
   private final ThemedChatListener chat;
   private static String[] _c_bf3e56;
   private static byte[][] _b_6df64b;

   public SessionListener(SettingsStore var1, GuiRegistry var2, BindingBook var3, ThemedChatListener var4) {
      this.store = var1;
      this.menus = var2;
      this.bindings = var3;
      this.chat = var4;
   }

   public void load(Player var1) {
      this._native_api_12(var1);
   }

   @EventHandler(
      priority = EventPriority.MONITOR
   )
   public void onJoin(PlayerJoinEvent var1) {
      this._native_api_13(var1);
   }

   @EventHandler(
      priority = EventPriority.MONITOR
   )
   public void onQuit(PlayerQuitEvent var1) {
      this._native_api_14(var1);
   }

   private static Consumer _lambda_bridge_5(UUID var0) {
      return _jvm_bridge_16(var0);
   }

   private static void _sec_8371d8() {
   }

   static {
      _native_clinit_17();
   }

   private static String _str_5c75fb(int var0, int var1) {
      String var2 = _c_bf3e56[var0];
      switch (var2 != null ? -982746211 : -1836221654) {
         case -1836221654:
            byte[] var3 = _b_6df64b[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               24,
               29,
               126,
               121,
               81,
               51,
               81,
               -106,
               105,
               106,
               -65,
               -54,
               -85,
               -75,
               27,
               -103,
               65,
               80,
               -33,
               -7,
               -48,
               11,
               66,
               19,
               -108,
               -67,
               -53,
               -29,
               51,
               76,
               -1,
               -22
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1055967135 : 1220973710) {
                  case -1055967135:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (284413547) {
                        case 284413547:
                           continue;
                        default:
                           throw null;
                     }
                  case 1220973710:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_bf3e56[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case -982746211:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_6df64b[0] = new byte[]{51, 113, -127, 60, 57, 74, -91, -33, 13, 93, 77, -114, -38, -56};
      _b_6df64b[1] = new byte[]{120, -127, -91, -82, 41, -85, -34, 65, 9, -29, 117, 19, -41, 33, -64, 94, 111, -53, 17, 46, -78, -125, -97, -56};
      _b_6df64b[2] = new byte[]{-15, 126, -5, 16, -5, 66, -62, -3, -35};
      _b_6df64b[3] = new byte[]{79, 55, 37, -26, 73, 20, 9};
      _b_6df64b[4] = new byte[]{8, 109, 91, 64, 85};
      _b_6df64b[5] = new byte[]{22, -36, -121, 38, 95, -13};
   }

   private void _native_api_12(Player var1) {
      switch ((4682 * 4683 & 1) != 0 ? -678100665 : 1528373049) {
         case -678100665:
            throw null;
         case 1528373049:
            UUID var2 = var1.getUniqueId();
            _jvm_bridge_19(this.store, var2, _jvm_bridge_18(var2));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_13(PlayerJoinEvent var1) {
      switch ((1027 * 1028 & 1) != 0 ? 2062703893 : 1039340019) {
         case 1039340019:
            _jvm_bridge_20(this, var1.getPlayer());
            return;
         case 2062703893:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_14(PlayerQuitEvent var1) {
      switch ((5724 * 5725 & 1) != 0 ? 1425424980 : -172382229) {
         case -172382229:
            UUID var2 = var1.getPlayer().getUniqueId();
            _jvm_bridge_21(this.store, var2);
            _jvm_bridge_22(this.bindings, var2);
            _jvm_bridge_23(this.chat, var2);
            _jvm_bridge_24(var2, ((1799850900 ^ 1799850900) != 0));
            return;
         case 1425424980:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_15(UUID var0, Map var1) {
      switch ((4048 * 4049 & 1) != 0 ? 513157879 : -845431196) {
         case -845431196:
            Player var2 = Bukkit.getPlayer(var0);
            switch (var2 != null ? 2068429373 : -1152590204) {
               case 2068429373:
                  int var3 = var1.getOrDefault(
                     new String(
                        new char[]{
                           (char)(5413 ^ 5444),
                           (char)('觛' ^ '覵'),
                           (char)('Ꙁ' ^ '꘩'),
                           (char)('랱' ^ '럜'),
                           (char)('횙' ^ '훸'),
                           (char)('馔' ^ '駠'),
                           (char)(16214 ^ 16191),
                           (char)('\uec78' ^ '\uec17'),
                           (char)(11114 ^ 11012),
                           (char)('킈' ^ '탻')
                        }
                     ),
                     -14057960 + 14057961
                  );

                  _jvm_bridge_25(var0, ((switch (var3 == (264302223 ^ -264302221) + ((264302223 & -264302221) << 1) ? 31219511 : -809327103) {
                     case -809327103 -> -1898811258 ^ -1898811258;
                     case 31219511 -> {
                        yield -528054874 ^ -528054873;
                        switch (1550090046) {
                           case 1550090046:
                           default:
                              throw null;
                        }
                     }
                     default -> throw null;
                  }) != 0));
               case -1152590204:
                  return;
               default:
                  throw null;
            }
         case 513157879:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _jvm_bridge_16(UUID var0) {
      return var1 -> _native_api_15(var0, var1);
   }

   private static void _native_clinit_17() {
      _c_bf3e56 = new String[6];
      _b_6df64b = new byte[6][];
      _str_chunk_0();
      _sec_8371d8();
   }

   private static Consumer _jvm_bridge_18(UUID var0) {
      return _lambda_bridge_5(var0);
   }

   private static void _jvm_bridge_19(SettingsStore var0, UUID var1, Consumer var2) {
      var0.load(var1, var2);
   }

   private static void _jvm_bridge_20(SessionListener var0, Player var1) {
      var0.load(var1);
   }

   private static void _jvm_bridge_21(SettingsStore var0, UUID var1) {
      var0.unload(var1);
   }

   private static void _jvm_bridge_22(BindingBook var0, UUID var1) {
      var0.unload(var1);
   }

   private static void _jvm_bridge_23(ThemedChatListener var0, UUID var1) {
      var0.unload(var1);
   }

   private static void _jvm_bridge_24(UUID var0, boolean var1) {
      AbstractMenu.setAnimationsDisabled(var0, var1);
   }

   private static void _jvm_bridge_25(UUID var0, boolean var1) {
      AbstractMenu.setAnimationsDisabled(var0, var1);
   }
}
