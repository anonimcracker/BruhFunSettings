package t.me.bruhstudio.bruhfunsettings.config.helper;

import java.nio.charset.StandardCharsets;

public final class ConfigException extends RuntimeException {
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
   private static String[] _c_4e11fa;
   private static byte[][] _b_c2f5cb;

   public ConfigException(String var1) {
      super(var1);
   }

   public ConfigException(String var1, Throwable var2) {
      super(var1, var2);
   }

   private static void _sec_70a84e() {
   }

   static {
      _native_clinit_5();
   }

   private static String _str_d2b8ca(int var0, int var1) {
      String var2 = _c_4e11fa[var0];
      switch (var2 != null ? 1764518590 : 12999135) {
         case 12999135:
            byte[] var3 = _b_c2f5cb[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               15,
               117,
               -27,
               120,
               90,
               41,
               91,
               -46,
               65,
               18,
               20,
               -33,
               39,
               46,
               34,
               66,
               -67,
               57,
               63,
               57,
               -75,
               -107,
               -11,
               -50,
               -73,
               68,
               -113,
               -59,
               -115,
               -113,
               -70,
               2
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -593265185 : 2008295945) {
                  case -593265185:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-2039603303) {
                        case -2039603303:
                           continue;
                        default:
                           throw null;
                     }
                  case 2008295945:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_4e11fa[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 1764518590:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_c2f5cb[0] = new byte[]{8, 95, 45, 14, 30, 22, -104, -88, 9, 99, -47, -88, 122, 21};
      _b_c2f5cb[1] = new byte[]{93, -75, 11, -100, 16, -19, -31, 54, 19, -57, -21, 53, 105, -26, -52, -74, -95, -2, -60, -35, -27, 65, 29, 38};
      _b_c2f5cb[2] = new byte[]{34, 90, 87, 34, 52, 20, -1, -118, 49};
      _b_c2f5cb[3] = new byte[]{-15, 89, -120, -44, -21, 8, 53};
      _b_c2f5cb[4] = new byte[]{97, 13, -14, 114, 32};
      _b_c2f5cb[5] = new byte[]{-110, -2, 42, 20, -57, -93};
   }

   private static void _native_clinit_5() {
      _c_4e11fa = new String[6];
      _b_c2f5cb = new byte[6][];
      _str_chunk_0();
      _sec_70a84e();
   }
}
