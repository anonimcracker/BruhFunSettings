package t.me.bruhstudio.bruhfunsettings.storage;

import java.nio.charset.StandardCharsets;

public final class SqlStorageException extends IllegalStateException {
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
   private static String[] _c_379301;
   private static byte[][] _b_c1c805;

   public SqlStorageException(String var1, Throwable var2) {
      super(var1, var2);
   }

   public SqlStorageException(String var1) {
      super(var1);
   }

   private static void _sec_8657fb() {
   }

   static {
      _native_clinit_5();
   }

   private static String _str_46007c(int var0, int var1) {
      String var2 = _c_379301[var0];
      switch (var2 != null ? 3759747 : 1128739157) {
         case 3759747:
            return var2;
         case 1128739157:
            byte[] var3 = _b_c1c805[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               32,
               119,
               67,
               35,
               103,
               -116,
               47,
               -55,
               94,
               -97,
               -62,
               1,
               52,
               120,
               -50,
               -12,
               -89,
               72,
               -54,
               79,
               109,
               127,
               -125,
               -55,
               -37,
               39,
               -88,
               -56,
               -14,
               -119,
               98,
               -47
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 20429958 : 520111) {
                  case 520111:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_379301[var0] = var7;
                     return var7;
                  case 20429958:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (657938798) {
                        case 657938798:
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
      _b_c1c805[0] = new byte[]{66, 18, -65, 19, 70, -4, -40, -11, 115, -95, 51, 48, 12, 12};
      _b_c1c805[1] = new byte[]{-10, 17, -103, -127, -87, -18, -95, 107, -120, -20, 9, -83, -2, 22, 20, 70, 63, 41, 5, -19, -71, 13, 95, 103};
      _b_c1c805[2] = new byte[]{26, -44, -59, 63, 30, 61, -65, -41, 57};
      _b_c1c805[3] = new byte[]{88, -84, 27, -55, 80, 90, 116};
      _b_c1c805[4] = new byte[]{68, 51, 104, 111, 23};
      _b_c1c805[5] = new byte[]{26, 95, -72, 9, 93, -91};
   }

   private static void _native_clinit_5() {
      _c_379301 = new String[6];
      _b_c1c805 = new byte[6][];
      _str_chunk_0();
      _sec_8657fb();
   }
}
