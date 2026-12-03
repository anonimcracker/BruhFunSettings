package t.me.bruhstudio.bruhfunsettings.theme;

import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import org.jetbrains.annotations.Nullable;

public final class ExplicitParameters implements Function<String, String> {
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
   private final Map<String, String> values;
   private static String[] _c_4b4b;
   private static byte[][] _b_50a613;

   public ExplicitParameters(Map<String, String> var1) {
      this.values = Objects.requireNonNull(var1);
   }

   @Nullable
   public String apply(String var1) {
      return this._native_api_8(var1);
   }

   private static void _sec_18167f() {
   }

   static {
      _native_clinit_10();
   }

   private static String _str_3bbb12(int var0, int var1) {
      String var2 = _c_4b4b[var0];
      switch (var2 != null ? -257888610 : 1188289162) {
         case -257888610:
            return var2;
         case 1188289162:
            byte[] var3 = _b_50a613[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -89,
               1,
               33,
               -98,
               -119,
               -30,
               -11,
               -19,
               60,
               11,
               59,
               -40,
               127,
               -80,
               29,
               -62,
               -104,
               91,
               35,
               -69,
               32,
               0,
               78,
               -110,
               75,
               113,
               -53,
               -24,
               -117,
               14,
               120,
               102
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1121326314 : 1342942133) {
                  case -1121326314:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1891263878) {
                        case 1891263878:
                           continue;
                        default:
                           throw null;
                     }
                  case 1342942133:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_4b4b[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_50a613[0] = new byte[]{47, -16, 114, -100, 66, 6, -83, -29, -5, -95, 101, -37, -83, 80};
      _b_50a613[1] = new byte[]{82, 73, 80, 14, 100, -82, -48, 125, -55, 86, 91, 70, -106, -16, 108, 66, 35, 20, 71, 43, -41, 92, 57, 14};
      _b_50a613[2] = new byte[]{121, -21, 14, -80, 20, 26, -52, -63, -65};
      _b_50a613[3] = new byte[]{52, -12, -45, 70, 85, 26, 4};
      _b_50a613[4] = new byte[]{-47, 95, -84, -32, -21};
      _b_50a613[5] = new byte[]{54, 27, 114, -122, 24, -7};
   }

   private String _native_api_8(String var1) {
      switch ((6949 * 6950 & 1) != 0 ? -1277231803 : 770407006) {
         case -1277231803:
            throw null;
         case 770407006:
            return this.values.get(var1);
         default:
            throw null;
      }
   }

   private Object _native_api_9(Object var1) {
      switch ((6075 * 6076 & 1) != 0 ? 1728635077 : 473555259) {
         case 473555259:
            return _jvm_bridge_11(this, (String)var1);
         case 1728635077:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_10() {
      _c_4b4b = new String[6];
      _b_50a613 = new byte[6][];
      _str_chunk_0();
      _sec_18167f();
   }

   private static String _jvm_bridge_11(ExplicitParameters var0, String var1) {
      return var0.apply(var1);
   }
}
