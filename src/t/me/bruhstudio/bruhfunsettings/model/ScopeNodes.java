package t.me.bruhstudio.bruhfunsettings.model;

import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;

public record ScopeNodes(String msg, String tp, String pay) {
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
   private static String[] _c_4e3f1f;
   private static byte[][] _b_ad3c58;

   @Override
   public final String toString() {
      return this._native_api_11();
   }

   @Override
   public final int hashCode() {
      return this._native_api_12();
   }

   @Override
   public final boolean equals(Object var1) {
      return this._native_api_13(var1);
   }

   public String msg() {
      return this._native_api_14();
   }

   public String tp() {
      return this._native_api_15();
   }

   public String pay() {
      return this._native_api_16();
   }

   private static void _sec_921427() {
   }

   static {
      _native_clinit_17();
   }

   private static String _str_9b0e44(int var0, int var1) {
      String var2 = _c_4e3f1f[var0];
      switch (var2 != null ? -1459521947 : 825838457) {
         case -1459521947:
            return var2;
         case 825838457:
            byte[] var3 = _b_ad3c58[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -6, -56, 117, 122, 109, -65, -76, 41, -43, 90, -89, -100, -12, 95, 19, 81, -74, -57, 113, 9, 5, 0, -112, -75, 20, 13, -8, 123, 48, 78, -76, -71
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -781059383 : 610552166) {
                  case -781059383:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (637531989) {
                        case 637531989:
                           continue;
                        default:
                           throw null;
                     }
                  case 610552166:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_4e3f1f[var0] = var7;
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
      _b_ad3c58[0] = new byte[]{-54, 39, -64, 15, 30, 69, 10, 80, -86, -18, 31, -24, -98, -95};
      _b_ad3c58[1] = new byte[]{-109, -4, -26, -99, 28, -113, 115, -50, -68, 123, 37, 117, -127, 99, -128, -90, -111, -12, -9, -18, 110, 32, 5, 94};
      _b_ad3c58[2] = new byte[]{-90, -18, -72, 35, 114, -117, 111, 114, -44};
      _b_ad3c58[3] = new byte[]{122, 109, 102, -43, -94, 23, -92};
      _b_ad3c58[4] = new byte[]{56, -7, 26, 115, -69};
      _b_ad3c58[5] = new byte[]{-106, 14, -59, 21, 1, 120};
   }

   private String _native_api_11() {
      switch ((5518 * 5519 & 1) != 0 ? 409872977 : -609466627) {
         case -609466627:
            return _jvm_bridge_18(this);
         case 409872977:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_12() {
      switch ((7165 * 7166 & 1) != 0 ? -161140305 : -1509142715) {
         case -1509142715:
            return _jvm_bridge_19(this);
         case -161140305:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_13(Object var1) {
      switch ((5908 * 5909 & 1) != 0 ? 1766707170 : -797111421) {
         case -797111421:
            return _jvm_bridge_20(this, var1);
         case 1766707170:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_14() {
      switch ((2905 * 2906 & 1) != 0 ? 444605291 : -491101827) {
         case -491101827:
            return this.msg;
         case 444605291:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_15() {
      switch ((7393 * 7394 & 1) != 0 ? 2140857986 : -775283626) {
         case -775283626:
            return this.tp;
         case 2140857986:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_16() {
      switch ((8786 * 8787 & 1) != 0 ? 1715200477 : -139653996) {
         case -139653996:
            return this.pay;
         case 1715200477:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_17() {
      _c_4e3f1f = new String[6];
      _b_ad3c58 = new byte[6][];
      _str_chunk_0();
      _sec_921427();
   }

   private static String _jvm_bridge_18(ScopeNodes var0) {
      return ("ScopeNodes[msg=" + (var0).msg() + ", tp=" + (var0).tp() + ", pay=" + (var0).pay() + "]");
   }

   private static int _jvm_bridge_19(ScopeNodes var0) {
      return java.util.Objects.hash((var0).msg(), (var0).tp(), (var0).pay());
   }

   private static boolean _jvm_bridge_20(ScopeNodes var0, Object var1) {
      return ((var1) instanceof ScopeNodes _o && java.util.Objects.equals((var0).msg(), _o.msg()) && java.util.Objects.equals((var0).tp(), _o.tp()) && java.util.Objects.equals((var0).pay(), _o.pay()));
   }
}
