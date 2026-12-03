package t.me.bruhstudio.bruhfunsettings.boot;

import java.nio.charset.StandardCharsets;
import org.bukkit.Bukkit;
import org.bukkit.permissions.Permission;
import org.bukkit.permissions.PermissionDefault;
import org.bukkit.plugin.PluginManager;

final class Permissions {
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
   private static String[] _c_330537;
   private static byte[][] _b_a8214e;

   private Permissions() {
   }

   static void register() {
      _native_api_8();
   }

   private static void register(String var0, PermissionDefault var1) {
      _native_api_9(var0, var1);
   }

   private static void _sec_38e2b6() {
   }

   static {
      _native_clinit_10();
   }

   private static String _str_7fda5d(int var0, int var1) {
      String var2 = _c_330537[var0];
      switch (var2 != null ? 2059196350 : -1165723510) {
         case -1165723510:
            byte[] var3 = _b_a8214e[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -116, -51, -120, 96, 33, -41, -39, -29, -33, -40, 49, -76, 15, 113, -77, 73, 9, -16, -2, -10, -42, 34, 0, 74, -23, 28, -60, 99, -77, 7, 37, 33
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1345374220 : -1957428745) {
                  case -1957428745:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_330537[var0] = var7;
                     return var7;
                  case 1345374220:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1411956835) {
                        case -1411956835:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 2059196350:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_a8214e[0] = new byte[]{-99, -75, 73, 86, 52, -88, 3, -50, -55, -90, -15, -125, 18, 28, 116, 57, 27, -98, 39, -63, -53};
      _b_a8214e[1] = new byte[]{-75, 77, 107, -59, 91, 66, 49, 74, -87, 3, -33, 16, 108, -32};
      _b_a8214e[2] = new byte[]{-68, 102, 34, 107, 9, 120, 39, -24, -17, 102, -118, -79, 35, -46, 25, 82, 119, 92, 65, -3, -28, -99, -84, 77};
      _b_a8214e[3] = new byte[]{-67, -72, -20, -111, 83, -80, -85, 16, -77};
      _b_a8214e[4] = new byte[]{22, 126, -126, 35, -12, 105, -48};
      _b_a8214e[5] = new byte[]{-52, -34, 77, 72, 117};
      _b_a8214e[6] = new byte[]{104, -128, -4, -28, -59, -101};
   }

   private static void _native_api_8() {
      switch ((6409 * 6410 & 1) != 0 ? -28152666 : 1123871363) {
         case -28152666:
            throw null;
         case 1123871363:
            _jvm_bridge_11(
               new String(
                  new char[]{
                     (char)(25489 ^ 25586),
                     (char)(7032 ^ 6928),
                     (char)(10221 ^ 10124),
                     (char)(10048 ^ 10036),
                     (char)(22267 ^ 22229),
                     (char)(26960 ^ 26932),
                     (char)('탺' ^ '킕'),
                     (char)('홂' ^ '혬'),
                     (char)(22901 ^ 22804),
                     (char)('趈' ^ '跼'),
                     (char)('띔' ^ '뜱'),
                     (char)(26941 ^ 26899),
                     (char)('첺' ^ '쳈'),
                     (char)(32619 ^ 32526),
                     (char)('衙' ^ '蠸'),
                     (char)('耑' ^ '聵')
                  }
               ),
               PermissionDefault.TRUE
            );
            _jvm_bridge_12(
               new String(
                  new char[]{
                     (char)('얥' ^ '없'),
                     (char)('\ued46' ^ '\ued2e'),
                     (char)('잭' ^ '쟌'),
                     (char)('닻' ^ '늏'),
                     (char)(20792 ^ 20812),
                     (char)(14617 ^ 14688),
                     (char)(10230 ^ 10200),
                     (char)('蓀' ^ '蒮'),
                     (char)('옕' ^ '왺'),
                     (char)('\udfd2' ^ '\udfa6'),
                     (char)('ꢌ' ^ '꣥'),
                     (char)(7568 ^ 7670),
                     (char)('뢃' ^ '룪'),
                     (char)(23776 ^ 23683),
                     (char)('슾' ^ '싟'),
                     (char)(23031 ^ 22915),
                     (char)(19340 ^ 19429),
                     (char)(5628 ^ 5523),
                     (char)('钏' ^ '铡'),
                     (char)('\uef62' ^ '\uef4c'),
                     (char)('\uef58' ^ '\uef3b'),
                     (char)(5232 ^ 5144),
                     (char)('툠' ^ '퉁'),
                     (char)(24036 ^ 23952),
                     (char)('\uda59' ^ '\uda77'),
                     (char)('芺' ^ '苞'),
                     (char)(7083 ^ 7118),
                     (char)(5346 ^ 5252),
                     (char)('\udbd0' ^ '\udbb1'),
                     (char)('\uea1c' ^ '\uea69'),
                     (char)(9547 ^ 9511),
                     (char)(16390 ^ 16498)
                  }
               ),
               PermissionDefault.TRUE
            );
            _jvm_bridge_13(_str_7fda5d(0, 1588857459), PermissionDefault.OP);
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_9(String var0, PermissionDefault var1) {
      switch ((3058 * 3059 & 1) != 0 ? 1779991318 : -1191331206) {
         case -1191331206:
            PluginManager var2 = Bukkit.getPluginManager();
            switch (var2.getPermission(var0) == null ? 67489959 : -1715641884) {
               case 67489959:
                  var2.addPermission(new Permission(var0, var1));
               case -1715641884:
                  return;
               default:
                  throw null;
            }
         case 1779991318:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_10() {
      _c_330537 = new String[7];
      _b_a8214e = new byte[7][];
      _str_chunk_0();
      _sec_38e2b6();
   }

   private static void _jvm_bridge_11(String var0, PermissionDefault var1) {
      register(var0, var1);
   }

   private static void _jvm_bridge_12(String var0, PermissionDefault var1) {
      register(var0, var1);
   }

   private static void _jvm_bridge_13(String var0, PermissionDefault var1) {
      register(var0, var1);
   }
}
