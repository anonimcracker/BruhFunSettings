package t.me.bruhstudio.bruhfunsettings.storage;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.regex.Pattern;

public final class SqlDataPaths {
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
   private static final Pattern DATA = Pattern.compile(_str_86457e(0, 1194997791), 2);
   private static String[] _c_ef045f = new String[7];
   private static byte[][] _b_c95d71 = new byte[7][];

   private SqlDataPaths() {
   }

   public static boolean managed(File var0) {
      return _native_api_9(var0);
   }

   static {
      _str_chunk_0();
      _sec_26fadf();
   }

   private static void _sec_26fadf() {
   }

   private static Pattern _f_e7fbe7() {
      return DATA;
   }

   private static String _str_86457e(int var0, int var1) {
      String var2 = _c_ef045f[var0];
      switch (var2 != null ? 1141001814 : 882826065) {
         case 882826065:
            byte[] var3 = _b_c95d71[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -120, -97, 113, -90, 51, 122, 54, -78, 121, 41, 99, -120, 76, 24, -12, -15, -70, 65, -1, -90, 31, -54, 111, 59, 95, 6, -113, 82, 55, 91, 33, -56
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 910110306 : -1334741102) {
                  case -1334741102:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_ef045f[var0] = var7;
                     return var7;
                  case 910110306:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-324123236) {
                        case -324123236:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 1141001814:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_c95d71[0] = new byte[]{-65, -104, 106, -56};
      _b_c95d71[1] = new byte[]{-60, -11, 24, 26, 60, 5, 84, 2, 122, 24, 7, 53, 90, 99};
      _b_c95d71[2] = new byte[]{62, 36, 80, -76, -99, -59, 67, -96, -49, -121, 83, -108, -26, -85, -43, -13, 66, -3, -53, -76, -85, 101, 72, 37};
      _b_c95d71[3] = new byte[]{48, 88, -97, 78, -56, -81, -50, 88, -100};
      _b_c95d71[4] = new byte[]{46, 63, -3, -4, -38, -41, -71};
      _b_c95d71[5] = new byte[]{84, -100, 34, -105, -5};
      _b_c95d71[6] = new byte[]{-54, 17, 115, 60, 113, -11};
   }

   private static boolean _native_api_9(File var0) {
      switch ((1597 * 1598 & 1) != 0 ? 703738104 : 1667647985) {
         case 703738104:
            throw null;
         case 1667647985:
            Path var1 = _jvm_bridge_11(_jvm_bridge_10());
            Path var2 = var0.toPath().toAbsolutePath().normalize();

            return ((switch (var2.startsWith(var1) ? 2018955442 : 2020906097) {
               case 2018955442 -> {
                  switch (_jvm_bridge_12()
                        .matcher(
                           var1.relativize(var2)
                              .toString()
                              .replace((char)(-158335260 + 158335352), (char)((193892624 ^ -193892577) + ((193892624 & -193892577) << 1)))
                        )
                        .matches()
                     ? 856292652
                     : -1097684983) {
                     case -1097684983:
                        break;
                     case 856292652:
                        yield (48099009 ^ -48099008) + ((48099009 & -48099008) << 1);
                        switch (-289733651) {
                           case -289733651:
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
               case 2020906097 -> -181906708 ^ -181906708;
               default -> throw null;
            }) != 0);
         default:
            throw null;
      }
   }

   private static SqlSettings _jvm_bridge_10() {
      return SqlStorage.settings();
   }

   private static Path _jvm_bridge_11(SqlSettings var0) {
      return var0.root();
   }

   private static Pattern _jvm_bridge_12() {
      return _f_e7fbe7();
   }
}
