package t.me.bruhstudio.bruhfunsettings.hook;

import java.nio.charset.StandardCharsets;
import java.util.function.Predicate;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import t.me.bruhstudio.bruhfunsettings.hook.helper.ReflectionAccessor;
import t.me.bruhstudio.bruhfunsettings.hook.list.EssentialsHook;
import t.me.bruhstudio.bruhfunsettings.hook.list.EventsHook;
import t.me.bruhstudio.bruhfunsettings.hook.list.PlaceholderHook;
import t.me.bruhstudio.bruhfunsettings.hook.list.ThemeExpansion;
import t.me.bruhstudio.bruhfunsettings.setting.SettingsKeeper;
import t.me.bruhstudio.bruhfunsettings.storage.PlayerPreferenceStore;
import t.me.bruhstudio.bruhfunsettings.theme.ThemePlaceholders;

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
   private final ReflectionAccessor reflection = new ReflectionAccessor();
   private EssentialsHook essentials;
   private EventsHook events;
   private PlaceholderHook placeholders;
   private PlayerPreferenceStore preferences;
   private ThemeExpansion expansion;
   private static String[] _c_7bb74f;
   private static byte[][] _b_6a7581;

   public void load(JavaPlugin var1) {
      this._native_api_17(var1);
   }

   public void loadThemes(JavaPlugin var1, int var2) {
      this._native_api_18(var1, var2);
   }

   public void registerExpansion(JavaPlugin var1, ThemePlaceholders var2, SettingsKeeper var3, PlayerPreferenceStore var4, Predicate<Player> var5) {
      this._native_api_19(var1, var2, var3, var4, var5);
   }

   public void unregisterExpansion() {
      this._native_api_20();
   }

   public ReflectionAccessor reflection() {
      return this._native_api_21();
   }

   public EssentialsHook essentials() {
      return this._native_api_22();
   }

   public EventsHook events() {
      return this._native_api_23();
   }

   public PlaceholderHook placeholders() {
      return this._native_api_24();
   }

   public PlayerPreferenceStore preferences() {
      return this._native_api_25();
   }

   public ThemeExpansion expansion() {
      return this._native_api_26();
   }

   private static void _sec_1c4c86() {
   }

   static {
      _native_clinit_27();
   }

   private static String _str_1b68ad(int var0, int var1) {
      String var2 = _c_7bb74f[var0];
      switch (var2 != null ? -503675175 : -1902233444) {
         case -1902233444:
            byte[] var3 = _b_6a7581[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -109,
               51,
               46,
               -76,
               70,
               14,
               -54,
               -57,
               -117,
               15,
               121,
               -45,
               -25,
               76,
               6,
               -48,
               -84,
               -116,
               69,
               109,
               9,
               -21,
               114,
               102,
               28,
               -111,
               72,
               101,
               58,
               -33,
               -45,
               92
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 687808015 : -848607094) {
                  case -848607094:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_7bb74f[var0] = var7;
                     return var7;
                  case 687808015:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-819203427) {
                        case -819203427:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case -503675175:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_6a7581[0] = new byte[]{
         23,
         -89,
         30,
         50,
         -62,
         -112,
         -6,
         67,
         14,
         -91,
         72,
         107,
         99,
         -39,
         54,
         86,
         40,
         19,
         117,
         -27,
         -116,
         64,
         67,
         -48,
         104,
         -40,
         -38,
         45,
         6,
         -110,
         70,
         15,
         -76,
         125,
         -70,
         -3,
         123,
         75,
         77,
         -119,
         -1,
         -12,
         36,
         62,
         6,
         71,
         54,
         90,
         40,
         23,
         116,
         -48,
         -115,
         117,
         66,
         -24,
         -104,
         2,
         121,
         -39,
         -65,
         118,
         -30,
         -31,
         23,
         -96,
         31,
         9,
         -62,
         -101,
         -6,
         72,
         15,
         -108,
         73,
         83,
         98,
         -20,
         -58,
         61,
         74,
         -121,
         -11,
         60,
         60,
         -93,
         -9,
         51,
         39,
         -42,
         -52,
         61,
         28,
         -75,
         99,
         40,
         -21,
         56,
         31,
         11,
         -62,
         -112,
         -6,
         70,
         14,
         -81,
         -71,
         62,
         1,
         -73,
         88,
         -51,
         40,
         21,
         116,
         -47,
         -115,
         117,
         67,
         -34,
         104,
         106,
         20,
         -120,
         -37,
         36,
         -114,
         -80,
         73,
         56,
         30,
         52,
         -62,
         -112,
         10,
         43,
         95,
         -12,
         41,
         62,
         2,
         -73,
         88,
         60,
         122,
         119,
         21,
         -127,
         -45,
         17,
         16
      };
      _b_6a7581[1] = new byte[]{-52, 39, -96, 114, 90, 15, 79, 13, -101, 64, -6, 20, -30, 73};
      _b_6a7581[2] = new byte[]{-74, -119, -21, -36, 123, -80, 91, -81, -82, -96, -83, -75, -34, -2, -61, -88, -57, 49, -107, 5, 46, 69, -79, 2};
      _b_6a7581[3] = new byte[]{-125, -100, 38, 38, 21, -77, -44, 87, -58};
      _b_6a7581[4] = new byte[]{15, 63, 72, -108, -107, 15, -81};
      _b_6a7581[5] = new byte[]{-11, -123, -122, -1, 52};
      _b_6a7581[6] = new byte[]{-50, -69, -55, 84, 27, -121};
   }

   private void _native_api_17(JavaPlugin var1) {
      switch ((3145 * 3146 & 1) != 0 ? -281773425 : -1254884549) {
         case -1254884549:
            this.essentials = new EssentialsHook(var1.getLogger(), this.reflection);
            this.events = new EventsHook(var1.getLogger(), this.reflection);
            this.placeholders = new PlaceholderHook(var1.getLogger(), this.reflection);
            return;
         case -281773425:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_18(JavaPlugin var1, int var2) {
      switch ((526 * 527 & 1) != 0 ? -1496502865 : -1492187327) {
         case -1496502865:
            throw null;
         case -1492187327:
            this.preferences = new PlayerPreferenceStore(var1, var2);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_19(JavaPlugin var1, ThemePlaceholders var2, SettingsKeeper var3, PlayerPreferenceStore var4, Predicate<Player> var5) {
      switch ((3522 * 3523 & 1) != 0 ? -1913375517 : -1523275168) {
         case -1913375517:
            throw null;
         case -1523275168:
            this.expansion = new ThemeExpansion(var1, var2, var3, var4, var5);
            switch (!_jvm_bridge_28(this.expansion) ? 529169236 : -1947634104) {
               case 529169236:
                  var1.getLogger().severe(_str_1b68ad(0, 1038101332));
               case -1947634104:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_20() {
      switch ((1287 * 1288 & 1) != 0 ? 844292913 : -1155860202) {
         case -1155860202:
            switch (this.expansion != null ? 1198598079 : 887563054) {
               case 1198598079:
                  _jvm_bridge_29(this.expansion);
               case 887563054:
                  return;
               default:
                  throw null;
            }
         case 844292913:
            throw null;
         default:
            throw null;
      }
   }

   private ReflectionAccessor _native_api_21() {
      switch ((3972 * 3973 & 1) != 0 ? -1675056900 : 171996613) {
         case -1675056900:
            throw null;
         case 171996613:
            return this.reflection;
         default:
            throw null;
      }
   }

   private EssentialsHook _native_api_22() {
      switch ((599 * 600 & 1) != 0 ? 1149911556 : -1955186868) {
         case -1955186868:
            return this.essentials;
         case 1149911556:
            throw null;
         default:
            throw null;
      }
   }

   private EventsHook _native_api_23() {
      switch ((7443 * 7444 & 1) != 0 ? 952801735 : -1148390202) {
         case -1148390202:
            return this.events;
         case 952801735:
            throw null;
         default:
            throw null;
      }
   }

   private PlaceholderHook _native_api_24() {
      switch ((3578 * 3579 & 1) != 0 ? 1315170976 : -540277691) {
         case -540277691:
            return this.placeholders;
         case 1315170976:
            throw null;
         default:
            throw null;
      }
   }

   private PlayerPreferenceStore _native_api_25() {
      switch ((3068 * 3069 & 1) != 0 ? 875956350 : -2132685188) {
         case -2132685188:
            return this.preferences;
         case 875956350:
            throw null;
         default:
            throw null;
      }
   }

   private ThemeExpansion _native_api_26() {
      switch ((3783 * 3784 & 1) != 0 ? 1172709107 : -990807403) {
         case -990807403:
            return this.expansion;
         case 1172709107:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_27() {
      _c_7bb74f = new String[7];
      _b_6a7581 = new byte[7][];
      _str_chunk_0();
      _sec_1c4c86();
   }

   private static boolean _jvm_bridge_28(ThemeExpansion var0) {
      return var0.register();
   }

   private static boolean _jvm_bridge_29(ThemeExpansion var0) {
      return var0.unregister();
   }
}
