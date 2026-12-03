package t.me.bruhstudio.bruhfunsettings.travel;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.function.Consumer;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;
import t.me.bruhstudio.bruhfunmenu.loader.MenuLoader;
import t.me.bruhstudio.bruhfunsettings.api.BruhFunSettingsApi;
import t.me.bruhstudio.bruhfunsettings.api.SettingsScope;
import t.me.bruhstudio.bruhfunsettings.util.TextUtil;

public final class TravelMenus implements AutoCloseable {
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
   final JavaPlugin plugin;
   final MenuLoader loader;
   final TravelConfig config;
   final TravelCommands commands;
   private final TravelLayout layout;
   private static String[] _c_53694b;
   private static byte[][] _b_bf1bc;

   public TravelMenus(JavaPlugin var1, BruhFunSettingsApi var2) {
      this.plugin = var1;
      boolean var3 = TravelConfigurationMigration.apply(var1);
      SettingsScope var4 = var2.settings(
         var1,
         new String(
            new char[]{
               (char)('\ue67a' ^ '\ue62e'),
               (char)('觟' ^ '覺'),
               (char)(25729 ^ 25837),
               (char)('\uec91' ^ '\uecf4'),
               (char)(7348 ^ 7364),
               (char)('헔' ^ '햻'),
               (char)('隠' ^ '雒'),
               (char)(24732 ^ 24808),
               (char)(25434 ^ 25385),
               (char)('\udc8b' ^ '\udca5'),
               (char)(21218 ^ 21147),
               (char)('\ue150' ^ '\ue13d'),
               (char)(6946 ^ 6990)
            }
         ),
         new String(
            new char[]{
               (char)('쭴' ^ '쬀'),
               (char)(29202 ^ 29303),
               (char)('끀' ^ '뀬'),
               (char)('\ue1f8' ^ '\ue19d'),
               (char)('\ue627' ^ '\ue657'),
               (char)('辦' ^ '迉'),
               (char)(6630 ^ 6548),
               (char)('鹨' ^ '鸜'),
               (char)('ꐐ' ^ 'ꑏ'),
               (char)(27150 ^ 27235),
               (char)(12561 ^ 12660),
               (char)('춳' ^ '췝'),
               (char)('ꏥ' ^ 'ꎐ'),
               (char)('\ue9b4' ^ '\ue9c7')
            }
         )
      );
      if (var3) {
         var4.reload();
      }

      this.config = new TravelConfig(var4);
      File var5 = new File(var1.getDataFolder(), _str_a72873(0, 1450666021));
      if (!var5.isDirectory() && !var5.mkdirs()) {
         throw new IllegalStateException(_str_a72873(1, -935198051));
      } else {
         this.loader = new MenuLoader(var5, var1);
         this.loader.enable();
         this.commands = new TravelCommands(this);
         this.layout = new TravelLayout(this);
         Bukkit.getPluginManager().registerEvents(this.commands, var1);
      }
   }

   public void open(Player var1, String var2, boolean var3, int var4) {
      this._native_api_11(var1, var2, var3, var4);
   }

   void button(TravelScreen var1, Player var2, int var3, String var4, Map<String, String> var5, Consumer<ClickType> var6) {
      this._native_api_12(var1, var2, var3, var4, var5, var6);
   }

   void sound(Player var1) {
      this._native_api_13(var1);
   }

   @Override
   public void close() {
      this._native_api_14();
   }

   private static void _sec_f9417() {
   }

   static {
      _native_clinit_15();
   }

   private static String _str_a72873(int var0, int var1) {
      String var2 = _c_53694b[var0];
      switch (var2 != null ? -1313913033 : 1942177137) {
         case -1313913033:
            return var2;
         case 1942177137:
            byte[] var3 = _b_bf1bc[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               106,
               -124,
               -65,
               -79,
               127,
               127,
               84,
               -42,
               -69,
               75,
               70,
               -110,
               -109,
               -29,
               -70,
               60,
               44,
               -98,
               18,
               -16,
               75,
               -14,
               -6,
               -127,
               -61,
               -41,
               -115,
               -110,
               -118,
               69,
               -53,
               88
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1625540422 : 10547870) {
                  case 10547870:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_53694b[var0] = var7;
                     return var7;
                  case 1625540422:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1910849292) {
                        case 1910849292:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_bf1bc[0] = new byte[]{97, -104, -83, -117, 63, 103, 76, -14, -22, 14, 92, -95, -40, -2, -66};
      _b_bf1bc[1] = new byte[]{
         39,
         59,
         45,
         -52,
         -62,
         -84,
         -105,
         -50,
         -104,
         -103,
         -77,
         -118,
         -70,
         49,
         72,
         36,
         12,
         -68,
         -128,
         -126,
         6,
         69,
         105,
         -63,
         126,
         5,
         115,
         -118,
         -94,
         -105,
         52,
         65,
         121,
         -90,
         44,
         -5,
         50,
         -56,
         -58,
         -91,
         -10,
         -4,
         -44,
         -27,
         -34,
         95,
         41,
         116,
         96,
         30,
         -128,
         -120,
         7,
         118,
         104,
         -15,
         -114,
         109
      };
      _b_bf1bc[2] = new byte[]{-74, 18, -35, -66, -93, -82};
      _b_bf1bc[3] = new byte[]{91, -71, 9, 88, 13, 87, -23, 51, -59, 45, -3, 122, -8, -49};
      _b_bf1bc[4] = new byte[]{-92, 32, 96, -10, -87, -33, -33, -111, 117, -6, -120, -37, 65, 79, 101, 107, -84, 61, -40, -73, -121, 66, 35, -54};
      _b_bf1bc[5] = new byte[]{108, 84, -87, -123, 58, -67, 84, -32, -32};
      _b_bf1bc[6] = new byte[]{-68, 87, -31, 55, -26, -95, 9};
      _b_bf1bc[7] = new byte[]{1, -106, 47, -43, 0};
      _b_bf1bc[8] = new byte[]{-3, -76, 5, 126, -24, 78};
   }

   private void _native_api_11(Player var1, String var2, boolean var3, int var4) {
      switch ((4760 * 4761 & 1) != 0 ? -1270567390 : -1651950135) {
         case -1651950135:
            switch (var3 ? -1479080173 : 802962707) {
               case -1479080173:
                  switch (!_jvm_bridge_16(var1, new String(new char[]{(char)(17013 ^ 16897), (char)(28492 ^ 28476)})) ? -523208679 : -2092163933) {
                     case -2092163933:
                        break;
                     case -523208679:
                        var1.sendMessage(
                           _jvm_bridge_18(
                              _jvm_bridge_17(
                                 this.config,
                                 var1,
                                 new String(
                                    new char[]{
                                       (char)('덽' ^ '댐'),
                                       (char)('홠' ^ '혅'),
                                       (char)('\udde9' ^ '\udd9a'),
                                       (char)(22321 ^ 22338),
                                       (char)(32511 ^ 32414),
                                       (char)('딥' ^ '땂'),
                                       (char)(31134 ^ 31227),
                                       (char)(9657 ^ 9674),
                                       (char)('삖' ^ '삸'),
                                       (char)(28707 ^ 28755),
                                       (char)(9195 ^ 9102),
                                       (char)(8542 ^ 8492),
                                       (char)('ꋐ' ^ 'ꊽ'),
                                       (char)(8845 ^ 8932),
                                       (char)('蜺' ^ '蝉'),
                                       (char)('슜' ^ '싯'),
                                       (char)(11062 ^ 11103),
                                       (char)('\uecf7' ^ '\uec98'),
                                       (char)('麒' ^ '黼')
                                    }
                                 )
                              )
                           )
                        );
                        switch (1044217642) {
                           case 1044217642:
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 802962707:
                  String var5 = _jvm_bridge_19(
                     this.config,
                     var1,
                     new String(
                           new char[]{
                              (char)(21269 ^ 21345),
                              (char)('훮' ^ '횇'),
                              (char)(7812 ^ 7920),
                              (char)('쒘' ^ '쓴'),
                              (char)(11169 ^ 11204),
                              (char)(8779 ^ 8760),
                              (char)('銰' ^ '銞'),
                              (char)('\uecfb' ^ '\uec89'),
                              (char)('풂' ^ '퓲'),
                              (char)(24648 ^ 24678)
                           }
                        )
                        + var2
                  );
                  TravelScreen var6 = new TravelScreen(this, var1, var5, this.config.scope.integer(_str_a72873(2, 1780023215) + var2));
                  _jvm_bridge_20(this.layout, var6, var1, var2, var3, var4);
                  _jvm_bridge_21(var6);
                  return;
               default:
                  throw null;
            }
         case -1270567390:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_12(TravelScreen var1, Player var2, int var3, String var4, Map<String, String> var5, Consumer<ClickType> var6) {
      switch ((1063 * 1064 & 1) != 0 ? 89275620 : -1574457887) {
         case -1574457887:
            _jvm_bridge_23(var1, var3, _jvm_bridge_22(this.config, var2, var4, var5), var6);
            return;
         case 89275620:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_13(Player var1) {
      switch ((25 * 26 & 1) != 0 ? 996619366 : 796351703) {
         case 796351703:
            var1.playSound(
               var1.getLocation(),
               Sound.valueOf(
                  this.config
                     .scope
                     .string(
                        new String(
                           new char[]{
                              (char)(8505 ^ 8538),
                              (char)('\ud9d4' ^ '\ud9b8'),
                              (char)(13472 ^ 13513),
                              (char)('쨲' ^ '쩑'),
                              (char)(24243 ^ 24280),
                              (char)(14583 ^ 14554),
                              (char)('\ue54b' ^ '\ue538'),
                              (char)(5342 ^ 5297),
                              (char)(13669 ^ 13584),
                              (char)(20682 ^ 20644),
                              (char)('\udbe1' ^ '\udb85')
                           }
                        )
                     )
               ),
               1.0F,
               1.0F
            );
            return;
         case 996619366:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_14() {
      switch ((3751 * 3752 & 1) != 0 ? 1551755603 : -1969456741) {
         case -1969456741:
            _jvm_bridge_24(this.loader);
            _jvm_bridge_25(this.config);
            return;
         case 1551755603:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_15() {
      _c_53694b = new String[9];
      _b_bf1bc = new byte[9][];
      _str_chunk_0();
      _sec_f9417();
   }

   private static boolean _jvm_bridge_16(Player var0, String var1) {
      return TravelTargets.permission(var0, var1);
   }

   private static String _jvm_bridge_17(TravelConfig var0, Player var1, String var2) {
      return var0.text(var1, var2);
   }

   private static Component _jvm_bridge_18(String var0) {
      return TextUtil.component(var0);
   }

   private static String _jvm_bridge_19(TravelConfig var0, Player var1, String var2) {
      return var0.text(var1, var2);
   }

   private static void _jvm_bridge_20(TravelLayout var0, TravelScreen var1, Player var2, String var3, boolean var4, int var5) {
      var0.draw(var1, var2, var3, var4, var5);
   }

   private static void _jvm_bridge_21(TravelScreen var0) {
      var0.open();
   }

   private static ItemStack _jvm_bridge_22(TravelConfig var0, Player var1, String var2, Map var3) {
      return var0.icon(var1, var2, var3);
   }

   private static void _jvm_bridge_23(TravelScreen var0, int var1, ItemStack var2, Consumer var3) {
      var0.item(var1, var2, var3);
   }

   private static void _jvm_bridge_24(MenuLoader var0) {
      var0.disable();
   }

   private static void _jvm_bridge_25(TravelConfig var0) {
      var0.close();
   }
}
