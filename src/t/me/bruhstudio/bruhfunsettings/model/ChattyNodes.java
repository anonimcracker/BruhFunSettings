package t.me.bruhstudio.bruhfunsettings.model;

import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;

public record ChattyNodes(String colors, String decorations) {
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
   private static String[] _c_5cae93;
   private static byte[][] _b_955e30;

   @Override
   public final String toString() {
      return this._native_api_10();
   }

   @Override
   public final int hashCode() {
      return this._native_api_11();
   }

   @Override
   public final boolean equals(Object var1) {
      return this._native_api_12(var1);
   }

   public String colors() {
      return this._native_api_13();
   }

   public String decorations() {
      return this._native_api_14();
   }

   private static void _sec_1efbe9() {
   }

   static {
      _native_clinit_15();
   }

   private static String _str_2926e7(int var0, int var1) {
      String var2 = _c_5cae93[var0];
      switch (var2 != null ? -783457648 : 217686236) {
         case -783457648:
            return var2;
         case 217686236:
            byte[] var3 = _b_955e30[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -111,
               12,
               31,
               66,
               102,
               100,
               -89,
               -13,
               97,
               -10,
               80,
               82,
               87,
               -77,
               46,
               -83,
               16,
               -57,
               116,
               25,
               55,
               -80,
               11,
               -28,
               115,
               -68,
               -17,
               22,
               -29,
               81,
               -118,
               -108
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1715662065 : 433516532) {
                  case 433516532:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_5cae93[var0] = var7;
                     return var7;
                  case 1715662065:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1779199460) {
                        case -1779199460:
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
      _b_955e30[0] = new byte[]{-110, 51, -113, 31, 38, 78, 60, -94, 45, -110, -51, 14, 14, -99};
      _b_955e30[1] = new byte[]{32, -7, -85, -115, -49, -107, 71, 60, -48, 22, -11, -109, -6, 78, -102, 114, -17, 53, -43, -42, -124, 81, -71, 39};
      _b_955e30[2] = new byte[]{1, -95, -12, 51, -75, -37, 90, -128, -84};
      _b_955e30[3] = new byte[]{-29, 108, 41, -59, 91, 9, -110};
      _b_955e30[4] = new byte[]{-76, -13, 87, 99, 87};
      _b_955e30[5] = new byte[]{24, 70, -119, 5, -17, 47};
   }

   private String _native_api_10() {
      switch ((9476 * 9477 & 1) != 0 ? -1392941243 : 1817183315) {
         case -1392941243:
            throw null;
         case 1817183315:
            return _jvm_bridge_16(this);
         default:
            throw null;
      }
   }

   private int _native_api_11() {
      switch ((4267 * 4268 & 1) != 0 ? -1379966606 : 777359620) {
         case -1379966606:
            throw null;
         case 777359620:
            return _jvm_bridge_17(this);
         default:
            throw null;
      }
   }

   private boolean _native_api_12(Object var1) {
      switch ((4228 * 4229 & 1) != 0 ? 936805569 : 1988323989) {
         case 936805569:
            throw null;
         case 1988323989:
            return _jvm_bridge_18(this, var1);
         default:
            throw null;
      }
   }

   private String _native_api_13() {
      switch ((7492 * 7493 & 1) != 0 ? -736675329 : -1600029611) {
         case -1600029611:
            return this.colors;
         case -736675329:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_14() {
      switch ((5045 * 5046 & 1) != 0 ? -477075544 : -133319369) {
         case -477075544:
            throw null;
         case -133319369:
            return this.decorations;
         default:
            throw null;
      }
   }

   private static void _native_clinit_15() {
      _c_5cae93 = new String[6];
      _b_955e30 = new byte[6][];
      _str_chunk_0();
      _sec_1efbe9();
   }

   private static String _jvm_bridge_16(ChattyNodes var0) {
      return ("ChattyNodes[colors=" + (var0).colors() + ", decorations=" + (var0).decorations() + "]");
   }

   private static int _jvm_bridge_17(ChattyNodes var0) {
      return java.util.Objects.hash((var0).colors(), (var0).decorations());
   }

   private static boolean _jvm_bridge_18(ChattyNodes var0, Object var1) {
      return ((var1) instanceof ChattyNodes _o && java.util.Objects.equals((var0).colors(), _o.colors()) && java.util.Objects.equals((var0).decorations(), _o.decorations()));
   }
}
