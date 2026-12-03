package t.me.bruhstudio.bruhfunsettings.model;

import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import net.kyori.adventure.title.Title.Times;

public record TitleTimes(long fadeInTicks, long stayTicks, long fadeOutTicks) {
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
   private static final long MILLIS_PER_TICK = 50L;
   private static String[] _c_bff8e5;
   private static byte[][] _b_720115;

   public Times toTimes() {
      return this._native_api_15();
   }

   private static Duration millis(long var0) {
      return _native_api_16(var0);
   }

   @Override
   public final String toString() {
      return this._native_api_17();
   }

   @Override
   public final int hashCode() {
      return this._native_api_18();
   }

   @Override
   public final boolean equals(Object var1) {
      return this._native_api_19(var1);
   }

   public long fadeInTicks() {
      return this._native_api_20();
   }

   public long stayTicks() {
      return this._native_api_21();
   }

   public long fadeOutTicks() {
      return this._native_api_22();
   }

   private static void _sec_e6dc3e() {
   }

   static {
      _native_clinit_23();
   }

   private static String _str_745c72(int var0, int var1) {
      String var2 = _c_bff8e5[var0];
      switch (var2 != null ? -939524504 : 1023822303) {
         case -939524504:
            return var2;
         case 1023822303:
            byte[] var3 = _b_720115[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -124, 48, 74, 123, -1, -87, 126, 97, -8, 35, -16, 1, 93, 33, -85, -31, 114, 69, 17, -44, -117, 25, 16, 126, 10, -25, 71, 69, 52, 76, -23, 46
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1617454068 : 1458622581) {
                  case -1617454068:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1967404030) {
                        case -1967404030:
                           continue;
                        default:
                           throw null;
                     }
                  case 1458622581:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_bff8e5[var0] = var7;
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
      _b_720115[0] = new byte[]{115, -48, -118, 66, 75, 92, -75, 84, 64, -104, 61, 57, -16, -48};
      _b_720115[1] = new byte[]{75, -111, -82, -48, 40, 12, -50, -54, 55, -105, 5, -92, -114, -120, 79, 90, -13, -29, -32, 127, 70, -84, -14, -39};
      _b_720115[2] = new byte[]{-108, -79, -15, 110, -84, 58, -45, 118, -75};
      _b_720115[3] = new byte[]{-49, 72, 44, -104, -5, -36, 27};
      _b_720115[4] = new byte[]{-66, 86, 82, 62, -47};
      _b_720115[5] = new byte[]{75, -112, -116, 88, 48, 8};
   }

   private Times _native_api_15() {
      switch ((7920 * 7921 & 1) != 0 ? -799188173 : 328851805) {
         case -799188173:
            throw null;
         case 328851805:
            return _jvm_bridge_27(_jvm_bridge_24(this.fadeInTicks), _jvm_bridge_25(this.stayTicks), _jvm_bridge_26(this.fadeOutTicks));
         default:
            throw null;
      }
   }

   private static Duration _native_api_16(long var0) {
      switch ((7471 * 7472 & 1) != 0 ? -763956911 : -2044408387) {
         case -2044408387:
            return Duration.ofMillis(Math.max(0L, var0 * (2716753079467098098L ^ 2716753079467098048L)));
         case -763956911:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_17() {
      switch ((881 * 882 & 1) != 0 ? -1328293337 : 1339221816) {
         case -1328293337:
            throw null;
         case 1339221816:
            return _jvm_bridge_28(this);
         default:
            throw null;
      }
   }

   private int _native_api_18() {
      switch ((9765 * 9766 & 1) != 0 ? 1790803246 : -635076558) {
         case -635076558:
            return _jvm_bridge_29(this);
         case 1790803246:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_19(Object var1) {
      switch ((4177 * 4178 & 1) != 0 ? -1909527631 : 1658758368) {
         case -1909527631:
            throw null;
         case 1658758368:
            return _jvm_bridge_30(this, var1);
         default:
            throw null;
      }
   }

   private long _native_api_20() {
      switch ((5892 * 5893 & 1) != 0 ? -1052727560 : -961033139) {
         case -1052727560:
            throw null;
         case -961033139:
            return this.fadeInTicks;
         default:
            throw null;
      }
   }

   private long _native_api_21() {
      switch ((9116 * 9117 & 1) != 0 ? -1514099102 : -173324264) {
         case -1514099102:
            throw null;
         case -173324264:
            return this.stayTicks;
         default:
            throw null;
      }
   }

   private long _native_api_22() {
      switch ((1805 * 1806 & 1) != 0 ? -145364193 : -1457157866) {
         case -1457157866:
            return this.fadeOutTicks;
         case -145364193:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_23() {
      _c_bff8e5 = new String[6];
      _b_720115 = new byte[6][];
      _str_chunk_0();
      _sec_e6dc3e();
   }

   private static Duration _jvm_bridge_24(long var0) {
      return millis(var0);
   }

   private static Duration _jvm_bridge_25(long var0) {
      return millis(var0);
   }

   private static Duration _jvm_bridge_26(long var0) {
      return millis(var0);
   }

   private static Times _jvm_bridge_27(Duration var0, Duration var1, Duration var2) {
      return Times.times(var0, var1, var2);
   }

   private static String _jvm_bridge_28(TitleTimes var0) {
      return ("TitleTimes[fadeInTicks=" + (var0).fadeInTicks() + ", stayTicks=" + (var0).stayTicks() + ", fadeOutTicks=" + (var0).fadeOutTicks() + "]");
   }

   private static int _jvm_bridge_29(TitleTimes var0) {
      return java.util.Objects.hash((var0).fadeInTicks(), (var0).stayTicks(), (var0).fadeOutTicks());
   }

   private static boolean _jvm_bridge_30(TitleTimes var0, Object var1) {
      return ((var1) instanceof TitleTimes _o && java.util.Objects.equals((var0).fadeInTicks(), _o.fadeInTicks()) && java.util.Objects.equals((var0).stayTicks(), _o.stayTicks()) && java.util.Objects.equals((var0).fadeOutTicks(), _o.fadeOutTicks()));
   }
}
