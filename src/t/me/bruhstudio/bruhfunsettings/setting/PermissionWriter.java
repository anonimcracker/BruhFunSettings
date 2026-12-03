package t.me.bruhstudio.bruhfunsettings.setting;

import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import t.me.bruhstudio.bruhfunsettings.config.list.Settings;

public final class PermissionWriter {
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
   private final Logger log;
   private final Settings settings;
   private static String[] _c_8d463b;
   private static byte[][] _b_56c194;

   public PermissionWriter(Logger var1, Settings var2) {
      this.log = var1;
      this.settings = var2;
   }

   public void set(Player var1, String var2, boolean var3) {
      this._native_api_9(var1, var2, var3);
   }

   public long windowMillis() {
      return this._native_api_10();
   }

   private static void _sec_5d3bbb() {
   }

   static {
      _native_clinit_11();
   }

   private static String _str_4788d(int var0, int var1) {
      String var2 = _c_8d463b[var0];
      switch (var2 != null ? -728189117 : 164880954) {
         case -728189117:
            return var2;
         case 164880954:
            byte[] var3 = _b_56c194[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               59,
               118,
               19,
               -97,
               56,
               -103,
               -36,
               124,
               -125,
               -23,
               -13,
               71,
               27,
               -12,
               -9,
               -64,
               89,
               -103,
               56,
               -26,
               70,
               107,
               -105,
               -64,
               -91,
               -122,
               114,
               80,
               -124,
               -3,
               -78,
               66
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1895609612 : -2062566516) {
                  case -2062566516:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_8d463b[var0] = var7;
                     return var7;
                  case 1895609612:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (81536306) {
                        case 81536306:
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
      _b_56c194[0] = new byte[]{1, 88, -72, 54, -105, 71, 26, -67, 73, -96, 53, -126, -47, -65, 49, 4, -109, -46, -2, 34, -116, 43};
      _b_56c194[1] = new byte[]{-4, 12, 86, 29, -68, -10, -110, -14, 11, -56, -69, -60, -122, -97};
      _b_56c194[2] = new byte[]{-73, 59, 30, -77, -84, -48, -123, 80, 15, -79, -17, 101, -117, -79, -6, -4, -101, -45, 32, -54, -56, 50, -100, -32};
      _b_56c194[3] = new byte[]{-99, 79, -48, 73, -35, -78, 9, -88, 120};
      _b_56c194[4] = new byte[]{97, 30, -69, -5, 45, -4, 119};
      _b_56c194[5] = new byte[]{59, -73, 115, -112, 44};
      _b_56c194[6] = new byte[]{-35, -34, 61, 59, -34, 48};
   }

   private void _native_api_9(Player var1, String var2, boolean var3) {
      switch ((5068 * 5069 & 1) != 0 ? -1884419152 : -320494183) {
         case -1884419152:
            throw null;
         case -320494183:
            String var4 = _jvm_bridge_12(this.settings, var1.getName(), var2, var3);
            switch (!Bukkit.dispatchCommand(Bukkit.getConsoleSender(), var4) ? 1316355937 : 1700532324) {
               case 1316355937:
                  Logger var10000 = this.log;
                  String var7 = var1.getName();
                  var10000.warning(
                     new String(
                           new char[]{
                              (char)(27404 ^ 28470),
                              (char)(17887 ^ 16865),
                              (char)('뾆' ^ '뮺'),
                              (char)(30618 ^ 29610),
                              (char)('靹' ^ '鍄'),
                              (char)('\ue291' ^ '\ue6a5'),
                              (char)(9324 ^ 8284),
                              (char)('苎' ^ '苮'),
                              (char)(29950 ^ 29913)
                           }
                        )
                        + var4
                        + new String(
                           new char[]{
                              (char)('鯎' ^ '鯩'),
                              (char)(27287 ^ 27319),
                              (char)(29294 ^ 30291),
                              (char)(21058 ^ 22135),
                              (char)(5626 ^ 5594),
                              (char)(14772 ^ 15750),
                              (char)(22993 ^ 23962),
                              (char)(26016 ^ 24991),
                              (char)(19268 ^ 20346),
                              (char)('엢' ^ '쇙'),
                              (char)('\ue4e7' ^ '\ue0da'),
                              (char)('슷' ^ '욏'),
                              (char)('뾹' ^ '뮂'),
                              (char)(22458 ^ 21386),
                              (char)('賁' ^ '袀'),
                              (char)('艽' ^ '蘱'),
                              (char)('츲' ^ '츞'),
                              (char)(28882 ^ 28914),
                              (char)(8299 ^ 9300),
                              (char)(15743 ^ 14655),
                              (char)(27503 ^ 28511),
                              (char)('鬔' ^ '鼦'),
                              (char)(19709 ^ 18627),
                              (char)(12639 ^ 12671)
                           }
                        )
                        + var2
                        + new String(
                           new char[]{
                              (char)(24250 ^ 24218),
                              (char)(12672 ^ 13752),
                              (char)('찦' ^ '정'),
                              (char)('ꄹ' ^ 'ꕹ'),
                              (char)(17874 ^ 16876),
                              (char)(20634 ^ 21664),
                              (char)('롴' ^ '뱄'),
                              (char)(19584 ^ 19616)
                           }
                        )
                        + var7
                        + _str_4788d(0, 2031549978)
                  );
               case 1700532324:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private long _native_api_10() {
      switch ((5507 * 5508 & 1) != 0 ? -1161270077 : -1883117006) {
         case -1883117006:
            return TimeUnit.SECONDS.toMillis(_jvm_bridge_13(this.settings));
         case -1161270077:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_11() {
      _c_8d463b = new String[7];
      _b_56c194 = new byte[7][];
      _str_chunk_0();
      _sec_5d3bbb();
   }

   private static String _jvm_bridge_12(Settings var0, String var1, String var2, boolean var3) {
      return var0.permissionCommand(var1, var2, var3);
   }

   private static long _jvm_bridge_13(Settings var0) {
      return var0.permissionWindowSeconds();
   }
}
