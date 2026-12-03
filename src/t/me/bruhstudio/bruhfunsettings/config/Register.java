package t.me.bruhstudio.bruhfunsettings.config;

import java.nio.charset.StandardCharsets;
import org.bukkit.plugin.java.JavaPlugin;
import t.me.bruhstudio.bruhfunsettings.config.list.Messages;
import t.me.bruhstudio.bruhfunsettings.config.list.Settings;
import t.me.bruhstudio.bruhfunsettings.config.list.Themes;
import t.me.bruhstudio.bruhfunsettings.hook.list.PlaceholderHook;
import t.me.bruhstudio.bruhfunsettings.util.TextUtil;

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
   private final Settings settings = new Settings();
   private final Messages messages = new Messages();
   private final Themes themes = new Themes();
   private static String[] _c_b35b44;
   private static byte[][] _b_b6f6d2;

   public void load(JavaPlugin var1, PlaceholderHook var2) {
      this._native_api_11(var1, var2);
   }

   public Settings settings() {
      return this._native_api_12();
   }

   public Messages messages() {
      return this._native_api_13();
   }

   public Themes themes() {
      return this._native_api_14();
   }

   private static void _sec_113341() {
   }

   static {
      _native_clinit_15();
   }

   private static String _str_258641(int var0, int var1) {
      String var2 = _c_b35b44[var0];
      switch (var2 != null ? -2098720907 : -2103251680) {
         case -2103251680:
            byte[] var3 = _b_b6f6d2[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -61,
               30,
               -57,
               101,
               39,
               -109,
               34,
               -28,
               37,
               -96,
               -46,
               10,
               51,
               81,
               127,
               60,
               -41,
               105,
               36,
               -31,
               -125,
               -84,
               -75,
               -45,
               -73,
               -9,
               -63,
               -48,
               -81,
               76,
               -17,
               -66
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1612953273 : -818674874) {
                  case -1612953273:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (94555980) {
                        case 94555980:
                           continue;
                        default:
                           throw null;
                     }
                  case -818674874:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_b35b44[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case -2098720907:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_b6f6d2[0] = new byte[]{-95, 15, -12, 91, 6, -105, 26, -42, 8, -22, -20, 53, 11, 81};
      _b_b6f6d2[1] = new byte[]{-103, 35, -48, -55, 101, -86, 97, 72, 127, -120, -44, -88, 117, 100, 104, -128, -61, 83, 38, 77, -37, -123, -92, 115};
      _b_b6f6d2[2] = new byte[]{-60, 94, -114, 119, 99, -63, 125, -12, 127};
      _b_b6f6d2[3] = new byte[]{84, 12, 81, -127, -1, -116, -73};
      _b_b6f6d2[4] = new byte[]{40, -51, 45, 39, -40};
      _b_b6f6d2[5] = new byte[]{29, -12, -14, 65, -7, 120};
   }

   private void _native_api_11(JavaPlugin var1, PlaceholderHook var2) {
      switch ((6711 * 6712 & 1) != 0 ? -974466499 : 66620309) {
         case -974466499:
            throw null;
         case 66620309:
            _jvm_bridge_16();
            _jvm_bridge_17(this.settings, var1);
            _jvm_bridge_18(this.messages, var1, var2);
            _jvm_bridge_19(this.themes, var1);
            return;
         default:
            throw null;
      }
   }

   private Settings _native_api_12() {
      switch ((5834 * 5835 & 1) != 0 ? 670685938 : -792479070) {
         case -792479070:
            return this.settings;
         case 670685938:
            throw null;
         default:
            throw null;
      }
   }

   private Messages _native_api_13() {
      switch ((6507 * 6508 & 1) != 0 ? -1642056828 : 1485352500) {
         case -1642056828:
            throw null;
         case 1485352500:
            return this.messages;
         default:
            throw null;
      }
   }

   private Themes _native_api_14() {
      switch ((6788 * 6789 & 1) != 0 ? 2019298549 : 246275824) {
         case 246275824:
            return this.themes;
         case 2019298549:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_15() {
      _c_b35b44 = new String[6];
      _b_b6f6d2 = new byte[6][];
      _str_chunk_0();
      _sec_113341();
   }

   private static void _jvm_bridge_16() {
      TextUtil.clearCache();
   }

   private static void _jvm_bridge_17(Settings var0, JavaPlugin var1) {
      var0.load(var1);
   }

   private static void _jvm_bridge_18(Messages var0, JavaPlugin var1, PlaceholderHook var2) {
      var0.load(var1, var2);
   }

   private static void _jvm_bridge_19(Themes var0, JavaPlugin var1) {
      var0.load(var1);
   }
}
