package t.me.bruhstudio.bruhfunsettings.model;

import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.util.List;

public record WarmupSpec(boolean enabled, long delayTicks, List<String> protocolLib, List<String> classes) {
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
   private static String[] _c_cc6406;
   private static byte[][] _b_8cbc2f;

   @Override
   public final String toString() {
      return this._native_api_12();
   }

   @Override
   public final int hashCode() {
      return this._native_api_13();
   }

   @Override
   public final boolean equals(Object var1) {
      return this._native_api_14(var1);
   }

   public boolean enabled() {
      return this._native_api_15();
   }

   public long delayTicks() {
      return this._native_api_16();
   }

   public List<String> protocolLib() {
      return this._native_api_17();
   }

   public List<String> classes() {
      return this._native_api_18();
   }

   private static void _sec_9267db() {
   }

   static {
      _native_clinit_19();
   }

   private static String _str_ecc4ee(int var0, int var1) {
      String var2 = _c_cc6406[var0];
      switch (var2 != null ? -1796456796 : -764324421) {
         case -1796456796:
            return var2;
         case -764324421:
            byte[] var3 = _b_8cbc2f[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               109,
               -122,
               15,
               24,
               -104,
               38,
               -20,
               -110,
               -23,
               -22,
               -2,
               96,
               108,
               -7,
               90,
               13,
               -81,
               72,
               -9,
               18,
               -83,
               -40,
               -11,
               -73,
               -97,
               -36,
               -18,
               68,
               -10,
               86,
               -37,
               -117
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -714622795 : -1538879442) {
                  case -1538879442:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_cc6406[var0] = var7;
                     return var7;
                  case -714622795:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (2045091679) {
                        case 2045091679:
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
      _b_8cbc2f[0] = new byte[]{45, 23, 125, 69, -101, -94, -107, -61, -26, 32, -127, 60, 118, 121};
      _b_8cbc2f[1] = new byte[]{-97, -102, 89, -41, 114, 62, -18, 93, 27, -29, -71, -95, -126, -19, 12, -46, 19, 83, -76, -35, 93, -48, -91, 116};
      _b_8cbc2f[2] = new byte[]{-7, -13, 1, 105, 79, 65, -12, -31, 32};
      _b_8cbc2f[3] = new byte[]{-86, -119, -40, -97, 16, 36, 56};
      _b_8cbc2f[4] = new byte[]{77, 89, -92, 57, -84};
      _b_8cbc2f[5] = new byte[]{36, -104, 123, 95, -47, 57};
   }

   private String _native_api_12() {
      switch ((1344 * 1345 & 1) != 0 ? -71661606 : -1540748879) {
         case -1540748879:
            return _jvm_bridge_20(this);
         case -71661606:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_13() {
      switch ((2847 * 2848 & 1) != 0 ? -1675218327 : 662507180) {
         case -1675218327:
            throw null;
         case 662507180:
            return _jvm_bridge_21(this);
         default:
            throw null;
      }
   }

   private boolean _native_api_14(Object var1) {
      switch ((4904 * 4905 & 1) != 0 ? 1191113422 : -1178345085) {
         case -1178345085:
            return _jvm_bridge_22(this, var1);
         case 1191113422:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_15() {
      switch ((8943 * 8944 & 1) != 0 ? 1292219122 : 1126529260) {
         case 1126529260:
            return this.enabled;
         case 1292219122:
            throw null;
         default:
            throw null;
      }
   }

   private long _native_api_16() {
      switch ((1698 * 1699 & 1) != 0 ? -334658965 : -30129502) {
         case -334658965:
            throw null;
         case -30129502:
            return this.delayTicks;
         default:
            throw null;
      }
   }

   private List<String> _native_api_17() {
      switch ((569 * 570 & 1) != 0 ? -1794616993 : -680407764) {
         case -1794616993:
            throw null;
         case -680407764:
            return this.protocolLib;
         default:
            throw null;
      }
   }

   private List<String> _native_api_18() {
      switch ((4173 * 4174 & 1) != 0 ? 320250968 : 264876236) {
         case 264876236:
            return this.classes;
         case 320250968:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_19() {
      _c_cc6406 = new String[6];
      _b_8cbc2f = new byte[6][];
      _str_chunk_0();
      _sec_9267db();
   }

   private static String _jvm_bridge_20(WarmupSpec var0) {
      return ("WarmupSpec[enabled=" + (var0).enabled() + ", delayTicks=" + (var0).delayTicks() + ", protocolLib=" + (var0).protocolLib() + ", classes=" + (var0).classes() + "]");
   }

   private static int _jvm_bridge_21(WarmupSpec var0) {
      return java.util.Objects.hash((var0).enabled(), (var0).delayTicks(), (var0).protocolLib(), (var0).classes());
   }

   private static boolean _jvm_bridge_22(WarmupSpec var0, Object var1) {
      return ((var1) instanceof WarmupSpec _o && java.util.Objects.equals((var0).enabled(), _o.enabled()) && java.util.Objects.equals((var0).delayTicks(), _o.delayTicks()) && java.util.Objects.equals((var0).protocolLib(), _o.protocolLib()) && java.util.Objects.equals((var0).classes(), _o.classes()));
   }
}
