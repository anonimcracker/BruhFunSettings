package t.me.bruhstudio.bruhfunsettings.travel;

import java.nio.charset.StandardCharsets;
import java.util.List;
import org.bukkit.plugin.Plugin;
import t.me.bruhstudio.bruhfunmenu.loader.MenuConfig;
import t.me.bruhstudio.bruhfunmenu.loader.MenuLoader;
import t.me.bruhstudio.bruhfunsettings.compat.PersistentKeys;

final class TravelMenuConfig extends MenuConfig {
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
   private static String[] _c_17bb41;
   private static byte[][] _b_fbd8be;

   TravelMenuConfig(Plugin var1, MenuLoader var2, String var3, int var4) {
      this.id = PersistentKeys.of(
         var1,
         new String(new char[]{(char)('麑' ^ '黥'), (char)(20583 ^ 20501), (char)('콞' ^ '켿'), (char)(15628 ^ 15738), (char)('잌' ^ '쟩'), (char)(13949 ^ 13841)})
      );
      this.provider = this.id;
      this.size = var4;
      this.title = var3;
      this.items = List.of();
      this.clickCooldown = 0L;
      this.setLoader(var2);
   }

   private static void _sec_e03874() {
   }

   static {
      _native_clinit_5();
   }

   private static String _str_502649(int var0, int var1) {
      String var2 = _c_17bb41[var0];
      switch (var2 != null ? 1810778048 : 1264775446) {
         case 1264775446:
            byte[] var3 = _b_fbd8be[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               55,
               -52,
               -10,
               -65,
               8,
               -114,
               -53,
               -106,
               117,
               49,
               -24,
               -63,
               32,
               -6,
               -47,
               16,
               50,
               -41,
               25,
               -66,
               -32,
               -46,
               -104,
               -82,
               -96,
               -120,
               -109,
               -33,
               -37,
               30,
               -21,
               118
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1641000955 : 798386250) {
                  case -1641000955:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-830539761) {
                        case -830539761:
                           continue;
                        default:
                           throw null;
                     }
                  case 798386250:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_17bb41[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 1810778048:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_fbd8be[0] = new byte[]{-109, -124, 61, -71, -17, -45, 11, -100, -98, 34, 46, -58, -34, -93};
      _b_fbd8be[1] = new byte[]{114, 76, 31, 43, 85, 10, 118, 2, 48, -92, 16, 91, 121, 114, 56, -108, 57, 80, -27, 42, -89, 70, 119, 54};
      _b_fbd8be[2] = new byte[]{-35, 66, 65, -107, -95, 18, 106, -66, -62};
      _b_fbd8be[3] = new byte[]{-77, 3, -100, 99, -61, 76, -94};
      _b_fbd8be[4] = new byte[]{22, 4, -29, -59, 61};
      _b_fbd8be[5] = new byte[]{-22, -27, 61, -93, -43, -90};
   }

   private static void _native_clinit_5() {
      _c_17bb41 = new String[6];
      _b_fbd8be = new byte[6][];
      _str_chunk_0();
      _sec_e03874();
   }
}
