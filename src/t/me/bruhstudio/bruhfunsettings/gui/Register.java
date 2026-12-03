package t.me.bruhstudio.bruhfunsettings.gui;

import java.nio.charset.StandardCharsets;
import org.bukkit.plugin.java.JavaPlugin;
import t.me.bruhstudio.bruhfunsettings.config.list.Messages;
import t.me.bruhstudio.bruhfunsettings.gui.helper.DefinitionBook;
import t.me.bruhstudio.bruhfunsettings.gui.helper.GuiRegistry;
import t.me.bruhstudio.bruhfunsettings.hook.list.PlaceholderHook;
import t.me.bruhstudio.bruhfunsettings.setting.SettingsKeeper;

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
   private GuiRegistry menus;
   private static String[] _c_5011bb;
   private static byte[][] _b_dce53c;

   public void load(JavaPlugin var1, DefinitionBook var2, SettingsKeeper var3, Messages var4, PlaceholderHook var5) {
      this._native_api_9(var1, var2, var3, var4, var5);
   }

   public GuiRegistry menus() {
      return this._native_api_10();
   }

   private static void _sec_3b3a6e() {
   }

   static {
      _native_clinit_11();
   }

   private static String _str_9fcfb2(int var0, int var1) {
      String var2 = _c_5011bb[var0];
      switch (var2 != null ? -1939661182 : -1964007866) {
         case -1964007866:
            byte[] var3 = _b_dce53c[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               50,
               -86,
               78,
               45,
               -41,
               102,
               99,
               -75,
               -1,
               -101,
               -62,
               69,
               -55,
               18,
               -4,
               -127,
               40,
               -105,
               121,
               -66,
               -76,
               -121,
               30,
               70,
               -9,
               -71,
               81,
               -48,
               117,
               -70,
               26,
               -28
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 2050889293 : 421383765) {
                  case 421383765:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_5011bb[var0] = var7;
                     return var7;
                  case 2050889293:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-605226803) {
                        case -605226803:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case -1939661182:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_dce53c[0] = new byte[]{-55, -96, 59, 9, 111, 121, 29, -99, 75, -54, -70, 96, 104, 9};
      _b_dce53c[1] = new byte[]{-120, -31, 29, -101, 117, 41, 100, 3, 69, -59, -128, -3, 111, 81, -81, 39, -36, -37, 63, 8, 12, -40, 75, -4};
      _b_dce53c[2] = new byte[]{-78, -113, 67, 37, 20, 81, 120, -65, 34};
      _b_dce53c[3] = new byte[]{-54, 80, -110, -45, 96, -111, -68};
      _b_dce53c[4] = new byte[]{86, 116, -31, 117, -89};
      _b_dce53c[5] = new byte[]{-28, -77, 63, 19, 1, 126};
   }

   private void _native_api_9(JavaPlugin var1, DefinitionBook var2, SettingsKeeper var3, Messages var4, PlaceholderHook var5) {
      switch ((9504 * 9505 & 1) != 0 ? 127809183 : -200223857) {
         case -200223857:
            this.menus = new GuiRegistry(var1, var2, var3, var4, var5);
            _jvm_bridge_12(this.menus);
            return;
         case 127809183:
            throw null;
         default:
            throw null;
      }
   }

   private GuiRegistry _native_api_10() {
      switch ((7833 * 7834 & 1) != 0 ? 1294090180 : 1147842664) {
         case 1147842664:
            return this.menus;
         case 1294090180:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_11() {
      _c_5011bb = new String[6];
      _b_dce53c = new byte[6][];
      _str_chunk_0();
      _sec_3b3a6e();
   }

   private static void _jvm_bridge_12(GuiRegistry var0) {
      var0.enable();
   }
}
