package t.me.bruhstudio.bruhfunsettings.listener;

import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;
import t.me.bruhstudio.bruhfunsettings.config.list.Messages;
import t.me.bruhstudio.bruhfunsettings.config.list.Settings;
import t.me.bruhstudio.bruhfunsettings.gui.helper.GuiRegistry;
import t.me.bruhstudio.bruhfunsettings.hook.list.MuteGuard;
import t.me.bruhstudio.bruhfunsettings.listener.list.SessionListener;
import t.me.bruhstudio.bruhfunsettings.listener.list.ThemedChatListener;
import t.me.bruhstudio.bruhfunsettings.model.ChatSpec;
import t.me.bruhstudio.bruhfunsettings.setting.BindingBook;
import t.me.bruhstudio.bruhfunsettings.setting.PermissionWriter;
import t.me.bruhstudio.bruhfunsettings.storage.SettingsStore;

public final class Register {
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
   private ThemedChatListener chat;
   private SessionListener sessions;
   private static String[] _c_4ac5c4;
   private static byte[][] _b_98675e;

   public void load(JavaPlugin var1, Settings var2, Messages var3, PermissionWriter var4, SettingsStore var5, GuiRegistry var6, BindingBook var7) {
      this._native_api_11(var1, var2, var3, var4, var5, var6, var7);
   }

   private void register(JavaPlugin var1, Listener var2) {
      this._native_api_12(var1, var2);
   }

   public ThemedChatListener chat() {
      return this._native_api_13();
   }

   public SessionListener sessions() {
      return this._native_api_14();
   }

   private static void _sec_7f8fe6() {
   }

   static {
      _native_clinit_15();
   }

   private static String _str_ae19fd(int var0, int var1) {
      String var2 = _c_4ac5c4[var0];
      switch (var2 != null ? -1915198151 : 871669702) {
         case -1915198151:
            return var2;
         case 871669702:
            byte[] var3 = _b_98675e[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               79,
               76,
               -52,
               105,
               -75,
               -15,
               -8,
               0,
               -36,
               -128,
               94,
               -39,
               -83,
               69,
               -72,
               -117,
               81,
               -43,
               36,
               -36,
               -51,
               23,
               104,
               -56,
               -108,
               89,
               -45,
               -88,
               55,
               -87,
               -26,
               -1
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 69852352 : 989026955) {
                  case 69852352:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (784375438) {
                        case 784375438:
                           continue;
                        default:
                           throw null;
                     }
                  case 989026955:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_4ac5c4[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_98675e[0] = new byte[]{-109, -53, 16, 46, 42, 99, 47, 75, 79, 92, -113, -97, 43, -45};
      _b_98675e[1] = new byte[]{-85, 109, 53, -68, 73, -44, 85, -43, 56, -76, -74, 2, 85, 108, 65, 78, -5, -13, -56, 9, 43, 34, -105, 17};
      _b_98675e[2] = new byte[]{-122, 69, 107, 2, 63, -22, 73, 105, 72};
      _b_98675e[3] = new byte[]{-48, 52, -74, -12, 101, -124, -127};
      _b_98675e[4] = new byte[]{-50, -81, -55, 82, 32};
      _b_98675e[5] = new byte[]{-85, 87, 23, 52, 81, -21};
   }

   private void _native_api_11(JavaPlugin var1, Settings var2, Messages var3, PermissionWriter var4, SettingsStore var5, GuiRegistry var6, BindingBook var7) {
      switch ((6280 * 6281 & 1) != 0 ? -1057355540 : -1012535549) {
         case -1057355540:
            throw null;
         case -1012535549:
            this.chat = new ThemedChatListener(var1, var2, var3, var4);
            this.sessions = new SessionListener(var5, var6, var7, this.chat);
            _jvm_bridge_17(this, var1, new MuteGuard(var1, _jvm_bridge_16(var2)));
            _jvm_bridge_18(this, var1, this.chat);
            _jvm_bridge_19(this, var1, this.sessions);
            Iterator var8 = Bukkit.getOnlinePlayers().iterator();

            while (true) {
               switch (var8.hasNext() ? 785575641 : 2053969759) {
                  case 785575641:
                     Player var9 = (Player)var8.next();
                     _jvm_bridge_20(this.sessions, var9);
                     switch (-1388873488) {
                        case -1388873488:
                           continue;
                        default:
                           throw null;
                     }
                  case 2053969759:
                     return;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private void _native_api_12(JavaPlugin var1, Listener var2) {
      switch ((9806 * 9807 & 1) != 0 ? -1262039536 : 44835567) {
         case -1262039536:
            throw null;
         case 44835567:
            Bukkit.getPluginManager().registerEvents(var2, var1);
            return;
         default:
            throw null;
      }
   }

   private ThemedChatListener _native_api_13() {
      switch ((8594 * 8595 & 1) != 0 ? -1597182339 : -445641424) {
         case -1597182339:
            throw null;
         case -445641424:
            return this.chat;
         default:
            throw null;
      }
   }

   private SessionListener _native_api_14() {
      switch ((9318 * 9319 & 1) != 0 ? 1347058696 : 1817106904) {
         case 1347058696:
            throw null;
         case 1817106904:
            return this.sessions;
         default:
            throw null;
      }
   }

   private static void _native_clinit_15() {
      _c_4ac5c4 = new String[6];
      _b_98675e = new byte[6][];
      _str_chunk_0();
      _sec_7f8fe6();
   }

   private static ChatSpec _jvm_bridge_16(Settings var0) {
      return var0.chat();
   }

   private static void _jvm_bridge_17(Register var0, JavaPlugin var1, Listener var2) {
      var0.register(var1, var2);
   }

   private static void _jvm_bridge_18(Register var0, JavaPlugin var1, Listener var2) {
      var0.register(var1, var2);
   }

   private static void _jvm_bridge_19(Register var0, JavaPlugin var1, Listener var2) {
      var0.register(var1, var2);
   }

   private static void _jvm_bridge_20(SessionListener var0, Player var1) {
      var0.load(var1);
   }
}
