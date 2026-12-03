package t.me.bruhstudio.bruhfunsettings.util;

import java.nio.charset.StandardCharsets;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;
import org.bukkit.Bukkit;

public final class kolbasa9564382701 {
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
   private static final Set<String> kolbasa9058273146 = ConcurrentHashMap.newKeySet();
   private static String[] _c_e2c55f = new String[6];
   private static byte[][] _b_7a9996 = new byte[6][];

   private kolbasa9564382701() {
   }

   public static void kolbasa7820193654(String var0, Throwable var1) {
      switch ((8048 * 8049 & 1) != 0 ? -983259829 : 2100557291) {
         case -983259829:
            throw null;
         case 2100557291:
            switch (_jvm_bridge_9().add(var0) ? 464966114 : 406853472) {
               case 464966114:
                  Logger var10000 = Bukkit.getLogger();
                  String var3 = String.valueOf(var1);
                  var10000.warning(
                     new String(
                           new char[]{
                              (char)('\ue8e9' ^ '\uecf6'),
                              (char)('鋢' ^ '雜'),
                              (char)('퉇' ^ '홳'),
                              (char)(7614 ^ 6542),
                              (char)('鏔' ^ '韦'),
                              (char)('\ua62f' ^ 'ꈔ'),
                              (char)('\ue81b' ^ '\uec2e'),
                              (char)('蝣' ^ '荞'),
                              (char)('贤' ^ '褙'),
                              (char)('\udae5' ^ '\uded5'),
                              (char)(30736 ^ 31839),
                              (char)(32248 ^ 32216),
                              (char)('\ue3e5' ^ '\ue7db'),
                              (char)(10735 ^ 11687),
                              (char)('\ue64c' ^ '\ue274'),
                              (char)(11841 ^ 10864),
                              (char)('쀸' ^ '쐂'),
                              (char)(22242 ^ 21202),
                              (char)(16458 ^ 16490),
                              (char)(27353 ^ 28395),
                              (char)('둟' ^ '둿')
                           }
                        )
                        + var0
                        + new String(new char[]{(char)(23649 ^ 23643), (char)('껻' ^ '껛')})
                        + var3
                  );
               case 406853472:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   static {
      _str_chunk_0();
      _sec_21c2a2();
   }

   private static void _sec_21c2a2() {
   }

   private static Set _f_1094ac() {
      return kolbasa9058273146;
   }

   private static String _str_d0fa4e(int var0, int var1) {
      String var2 = _c_e2c55f[var0];
      switch (var2 != null ? 1079650064 : 283474507) {
         case 283474507:
            byte[] var3 = _b_7a9996[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -84,
               117,
               -124,
               -105,
               24,
               -83,
               111,
               1,
               -68,
               80,
               84,
               42,
               9,
               122,
               -13,
               -116,
               -72,
               -71,
               45,
               -42,
               124,
               -71,
               122,
               35,
               -77,
               -43,
               -116,
               -7,
               63,
               -13,
               -105,
               -56
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -972135704 : 177857039) {
                  case -972135704:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1576699121) {
                        case -1576699121:
                           continue;
                        default:
                           throw null;
                     }
                  case 177857039:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_e2c55f[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 1079650064:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_7a9996[0] = new byte[]{113, 93, -34, -22, -122, -112, 62, 112, 46, 35, 3, 86, -114, 67};
      _b_7a9996[1] = new byte[]{-83, -31, -5, 120, 1, 61, 68, -18, -67, -47, 58, -53, 20, -26, -116, 115, -9, 42, 71, 57, 127, 57, 3, -64};
      _b_7a9996[2] = new byte[]{125, -15, -92, -58, -118, 59, 89, 82, 48};
      _b_7a9996[3] = new byte[]{30, 89, 123, 48, -27, -116, -109};
      _b_7a9996[4] = new byte[]{127, 28, 5, -106, -33};
      _b_7a9996[5] = new byte[]{-68, -46, -39, -16, 8, 11};
   }

   private static Set _jvm_bridge_9() {
      return _f_1094ac();
   }
}
