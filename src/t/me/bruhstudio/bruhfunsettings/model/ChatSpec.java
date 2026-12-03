package t.me.bruhstudio.bruhfunsettings.model;

import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

public record ChatSpec(
   long publicCooldownSeconds,
   long donateCooldownSeconds,
   String publishPermission,
   String donatePermission,
   String donateReadPermission,
   Map<ChatChannel, List<String>> aliases
) {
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
   private static String[] _c_3d141d;
   private static byte[][] _b_160c47;

   @Override
   public final String toString() {
      return this._native_api_14();
   }

   @Override
   public final int hashCode() {
      return this._native_api_15();
   }

   @Override
   public final boolean equals(Object var1) {
      return this._native_api_16(var1);
   }

   public long publicCooldownSeconds() {
      return this._native_api_17();
   }

   public long donateCooldownSeconds() {
      return this._native_api_18();
   }

   public String publishPermission() {
      return this._native_api_19();
   }

   public String donatePermission() {
      return this._native_api_20();
   }

   public String donateReadPermission() {
      return this._native_api_21();
   }

   public Map<ChatChannel, List<String>> aliases() {
      return this._native_api_22();
   }

   private static void _sec_44bf9b() {
   }

   static {
      _native_clinit_23();
   }

   private static String _str_bcaa7f(int var0, int var1) {
      String var2 = _c_3d141d[var0];
      switch (var2 != null ? 901215676 : -1670640111) {
         case -1670640111:
            byte[] var3 = _b_160c47[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -98,
               -122,
               -105,
               37,
               118,
               120,
               -29,
               103,
               -16,
               -93,
               -91,
               50,
               90,
               97,
               -90,
               116,
               -95,
               -50,
               102,
               -115,
               -6,
               3,
               -15,
               -124,
               -101,
               -33,
               -88,
               88,
               123,
               5,
               -119,
               80
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1043599149 : -1977616558) {
                  case -1977616558:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_3d141d[var0] = var7;
                     return var7;
                  case -1043599149:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1365719663) {
                        case 1365719663:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 901215676:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_160c47[0] = new byte[]{-16, -87, 71, 111, 91, 66, 56, 33, -47, -41, 120, 121, 110, 95};
      _b_160c47[1] = new byte[]{0, 121, 97, -3, -16, -125, 65, -65, 110, 73, 66, -28, -40, -106, 80, -68, 113, 54, -123, 85, 102, -24, 1, 80};
      _b_160c47[2] = new byte[]{33, 92, 61, 67, -118, -80, 95, 3, 18};
      _b_160c47[3] = new byte[]{92, -2, -30, -75, -5, 13, -107};
      _b_160c47[4] = new byte[]{62, -119, -97, 19, -62};
      _b_160c47[5] = new byte[]{-108, -51, 71, 117, 124, 50};
   }

   private String _native_api_14() {
      switch ((8878 * 8879 & 1) != 0 ? 505846813 : 1295887582) {
         case 505846813:
            throw null;
         case 1295887582:
            return _jvm_bridge_24(this);
         default:
            throw null;
      }
   }

   private int _native_api_15() {
      switch ((9841 * 9842 & 1) != 0 ? 1896390191 : -2006824203) {
         case -2006824203:
            return _jvm_bridge_25(this);
         case 1896390191:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_16(Object var1) {
      switch ((8362 * 8363 & 1) != 0 ? -1380239506 : 1674076189) {
         case -1380239506:
            throw null;
         case 1674076189:
            return _jvm_bridge_26(this, var1);
         default:
            throw null;
      }
   }

   private long _native_api_17() {
      switch ((1830 * 1831 & 1) != 0 ? -1320829257 : 1938429191) {
         case -1320829257:
            throw null;
         case 1938429191:
            return this.publicCooldownSeconds;
         default:
            throw null;
      }
   }

   private long _native_api_18() {
      switch ((6894 * 6895 & 1) != 0 ? 1743539797 : 2068717496) {
         case 1743539797:
            throw null;
         case 2068717496:
            return this.donateCooldownSeconds;
         default:
            throw null;
      }
   }

   private String _native_api_19() {
      switch ((4954 * 4955 & 1) != 0 ? 1043613862 : -1503842467) {
         case -1503842467:
            return this.publishPermission;
         case 1043613862:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_20() {
      switch ((3136 * 3137 & 1) != 0 ? -1325992310 : 713542511) {
         case -1325992310:
            throw null;
         case 713542511:
            return this.donatePermission;
         default:
            throw null;
      }
   }

   private String _native_api_21() {
      switch ((8439 * 8440 & 1) != 0 ? -213155026 : -1916855638) {
         case -1916855638:
            return this.donateReadPermission;
         case -213155026:
            throw null;
         default:
            throw null;
      }
   }

   private Map<ChatChannel, List<String>> _native_api_22() {
      switch ((1501 * 1502 & 1) != 0 ? -78377573 : -1025217358) {
         case -1025217358:
            return this.aliases;
         case -78377573:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_23() {
      _c_3d141d = new String[6];
      _b_160c47 = new byte[6][];
      _str_chunk_0();
      _sec_44bf9b();
   }

   private static String _jvm_bridge_24(ChatSpec var0) {
      return ("ChatSpec[publicCooldownSeconds=" + (var0).publicCooldownSeconds() + ", donateCooldownSeconds=" + (var0).donateCooldownSeconds() + ", publishPermission=" + (var0).publishPermission() + ", donatePermission=" + (var0).donatePermission() + ", donateReadPermission=" + (var0).donateReadPermission() + ", aliases=" + (var0).aliases() + "]");
   }

   private static int _jvm_bridge_25(ChatSpec var0) {
      return java.util.Objects.hash((var0).publicCooldownSeconds(), (var0).donateCooldownSeconds(), (var0).publishPermission(), (var0).donatePermission(), (var0).donateReadPermission(), (var0).aliases());
   }

   private static boolean _jvm_bridge_26(ChatSpec var0, Object var1) {
      return ((var1) instanceof ChatSpec _o && java.util.Objects.equals((var0).publicCooldownSeconds(), _o.publicCooldownSeconds()) && java.util.Objects.equals((var0).donateCooldownSeconds(), _o.donateCooldownSeconds()) && java.util.Objects.equals((var0).publishPermission(), _o.publishPermission()) && java.util.Objects.equals((var0).donatePermission(), _o.donatePermission()) && java.util.Objects.equals((var0).donateReadPermission(), _o.donateReadPermission()) && java.util.Objects.equals((var0).aliases(), _o.aliases()));
   }
}
