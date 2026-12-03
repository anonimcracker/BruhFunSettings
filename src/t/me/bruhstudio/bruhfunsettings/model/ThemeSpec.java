package t.me.bruhstudio.bruhfunsettings.model;

import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;

public record ThemeSpec(
   String name,
   boolean dynamic,
   String primary,
   String accent,
   String text,
   String success,
   String danger,
   String highlight,
   String muted,
   String border,
   String title,
   String nameDisplay,
   String outerMaterial,
   String innerMaterial,
   String iconMaterial,
   String outerName,
   String innerName,
   String confirmName,
   String eventPrimary,
   String eventAccent,
   String eventHighlight,
   String airdropHeader,
   String altarHeader,
   String altarFooter,
   String beaconHeader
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
   private static String[] _c_1ab22f;
   private static byte[][] _b_db69e5;

   @Override
   public final String toString() {
      return this._native_api_33();
   }

   @Override
   public final int hashCode() {
      return this._native_api_34();
   }

   @Override
   public final boolean equals(Object var1) {
      return this._native_api_35(var1);
   }

   public String name() {
      return this._native_api_36();
   }

   public boolean dynamic() {
      return this._native_api_37();
   }

   public String primary() {
      return this._native_api_38();
   }

   public String accent() {
      return this._native_api_39();
   }

   public String text() {
      return this._native_api_40();
   }

   public String success() {
      return this._native_api_41();
   }

   public String danger() {
      return this._native_api_42();
   }

   public String highlight() {
      return this._native_api_43();
   }

   public String muted() {
      return this._native_api_44();
   }

   public String border() {
      return this._native_api_45();
   }

   public String title() {
      return this._native_api_46();
   }

   public String nameDisplay() {
      return this._native_api_47();
   }

   public String outerMaterial() {
      return this._native_api_48();
   }

   public String innerMaterial() {
      return this._native_api_49();
   }

   public String iconMaterial() {
      return this._native_api_50();
   }

   public String outerName() {
      return this._native_api_51();
   }

   public String innerName() {
      return this._native_api_52();
   }

   public String confirmName() {
      return this._native_api_53();
   }

   public String eventPrimary() {
      return this._native_api_54();
   }

   public String eventAccent() {
      return this._native_api_55();
   }

   public String eventHighlight() {
      return this._native_api_56();
   }

   public String airdropHeader() {
      return this._native_api_57();
   }

   public String altarHeader() {
      return this._native_api_58();
   }

   public String altarFooter() {
      return this._native_api_59();
   }

   public String beaconHeader() {
      return this._native_api_60();
   }

   private static void _sec_bf76a1() {
   }

   static {
      _native_clinit_61();
   }

   private static String _str_d5d9c7(int var0, int var1) {
      String var2 = _c_1ab22f[var0];
      switch (var2 != null ? 844915260 : 1477198742) {
         case 844915260:
            return var2;
         case 1477198742:
            byte[] var3 = _b_db69e5[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               126,
               -124,
               23,
               65,
               106,
               -19,
               -125,
               89,
               -122,
               2,
               114,
               32,
               47,
               -48,
               -107,
               -67,
               -79,
               -27,
               -104,
               -74,
               -63,
               84,
               -26,
               -63,
               -18,
               -15,
               -86,
               -10,
               -127,
               -60,
               -10,
               -59
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1019184628 : -1300542704) {
                  case -1300542704:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_1ab22f[var0] = var7;
                     return var7;
                  case 1019184628:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1995157571) {
                        case 1995157571:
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
      _b_db69e5[0] = new byte[]{13, -119, -116, 96, 90, -11, 19, 116, -70, 84, -28, 0, 6, -52};
      _b_db69e5[1] = new byte[]{54, 19, -81, -14, 58, 126, 111, -22, -50, -128, -37, -99, 123, 79, 45, 30, -73, 117, 53, 5, -117, -41, 88, 126};
      _b_db69e5[2] = new byte[]{56, -100, -16, 76, 111, -25, 114, 86, -99};
      _b_db69e5[3] = new byte[]{112, 38, 46, -70, 43, 66, -71};
      _b_db69e5[4] = new byte[]{-70, 82, 82, 28, -70};
      _b_db69e5[5] = new byte[]{-60, -111, -116, 122, -48, -7};
   }

   private String _native_api_33() {
      switch ((7188 * 7189 & 1) != 0 ? -1215290565 : 1538944960) {
         case -1215290565:
            throw null;
         case 1538944960:
            return _jvm_bridge_62(this);
         default:
            throw null;
      }
   }

   private int _native_api_34() {
      switch ((5766 * 5767 & 1) != 0 ? 374792566 : -1174987759) {
         case -1174987759:
            return _jvm_bridge_63(this);
         case 374792566:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_35(Object var1) {
      switch ((3393 * 3394 & 1) != 0 ? -1924926530 : -349265525) {
         case -1924926530:
            throw null;
         case -349265525:
            return _jvm_bridge_64(this, var1);
         default:
            throw null;
      }
   }

   private String _native_api_36() {
      switch ((9864 * 9865 & 1) != 0 ? 279343231 : -360401983) {
         case -360401983:
            return this.name;
         case 279343231:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_37() {
      switch ((1332 * 1333 & 1) != 0 ? -1591867616 : -2099608749) {
         case -2099608749:
            return this.dynamic;
         case -1591867616:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_38() {
      switch ((6854 * 6855 & 1) != 0 ? 1125108987 : -776443587) {
         case -776443587:
            return this.primary;
         case 1125108987:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_39() {
      switch ((6147 * 6148 & 1) != 0 ? 1219105414 : 1890648760) {
         case 1219105414:
            throw null;
         case 1890648760:
            return this.accent;
         default:
            throw null;
      }
   }

   private String _native_api_40() {
      switch ((5710 * 5711 & 1) != 0 ? -321032967 : -1993472829) {
         case -1993472829:
            return this.text;
         case -321032967:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_41() {
      switch ((7456 * 7457 & 1) != 0 ? -1016187330 : 479616472) {
         case -1016187330:
            throw null;
         case 479616472:
            return this.success;
         default:
            throw null;
      }
   }

   private String _native_api_42() {
      switch ((7441 * 7442 & 1) != 0 ? -1109723355 : 1026603425) {
         case -1109723355:
            throw null;
         case 1026603425:
            return this.danger;
         default:
            throw null;
      }
   }

   private String _native_api_43() {
      switch ((242 * 243 & 1) != 0 ? -1260203379 : 547537395) {
         case -1260203379:
            throw null;
         case 547537395:
            return this.highlight;
         default:
            throw null;
      }
   }

   private String _native_api_44() {
      switch ((5507 * 5508 & 1) != 0 ? -42065502 : -931088606) {
         case -931088606:
            return this.muted;
         case -42065502:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_45() {
      switch ((9775 * 9776 & 1) != 0 ? 271687440 : -1837154742) {
         case -1837154742:
            return this.border;
         case 271687440:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_46() {
      switch ((9278 * 9279 & 1) != 0 ? 2061111601 : -1644818883) {
         case -1644818883:
            return this.title;
         case 2061111601:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_47() {
      switch ((1002 * 1003 & 1) != 0 ? 1981941065 : -440305529) {
         case -440305529:
            return this.nameDisplay;
         case 1981941065:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_48() {
      switch ((3256 * 3257 & 1) != 0 ? -441204251 : 968677421) {
         case -441204251:
            throw null;
         case 968677421:
            return this.outerMaterial;
         default:
            throw null;
      }
   }

   private String _native_api_49() {
      switch ((6762 * 6763 & 1) != 0 ? 805829060 : 1559869105) {
         case 805829060:
            throw null;
         case 1559869105:
            return this.innerMaterial;
         default:
            throw null;
      }
   }

   private String _native_api_50() {
      switch ((9540 * 9541 & 1) != 0 ? -1000376315 : -1497940056) {
         case -1497940056:
            return this.iconMaterial;
         case -1000376315:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_51() {
      switch ((6993 * 6994 & 1) != 0 ? -1261701431 : -1096354000) {
         case -1261701431:
            throw null;
         case -1096354000:
            return this.outerName;
         default:
            throw null;
      }
   }

   private String _native_api_52() {
      switch ((528 * 529 & 1) != 0 ? 810631078 : 1115202952) {
         case 810631078:
            throw null;
         case 1115202952:
            return this.innerName;
         default:
            throw null;
      }
   }

   private String _native_api_53() {
      switch ((5726 * 5727 & 1) != 0 ? -1150051824 : 1323754265) {
         case -1150051824:
            throw null;
         case 1323754265:
            return this.confirmName;
         default:
            throw null;
      }
   }

   private String _native_api_54() {
      switch ((4007 * 4008 & 1) != 0 ? 1030489639 : -1852133968) {
         case -1852133968:
            return this.eventPrimary;
         case 1030489639:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_55() {
      switch ((5616 * 5617 & 1) != 0 ? -847059671 : 338298851) {
         case -847059671:
            throw null;
         case 338298851:
            return this.eventAccent;
         default:
            throw null;
      }
   }

   private String _native_api_56() {
      switch ((2995 * 2996 & 1) != 0 ? 1364514268 : -2005095236) {
         case -2005095236:
            return this.eventHighlight;
         case 1364514268:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_57() {
      switch ((3312 * 3313 & 1) != 0 ? 1215413457 : -1442280896) {
         case -1442280896:
            return this.airdropHeader;
         case 1215413457:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_58() {
      switch ((2647 * 2648 & 1) != 0 ? -414373058 : 1629448591) {
         case -414373058:
            throw null;
         case 1629448591:
            return this.altarHeader;
         default:
            throw null;
      }
   }

   private String _native_api_59() {
      switch ((5546 * 5547 & 1) != 0 ? -122573883 : 797457831) {
         case -122573883:
            throw null;
         case 797457831:
            return this.altarFooter;
         default:
            throw null;
      }
   }

   private String _native_api_60() {
      switch ((7198 * 7199 & 1) != 0 ? -2104073846 : 1233842184) {
         case -2104073846:
            throw null;
         case 1233842184:
            return this.beaconHeader;
         default:
            throw null;
      }
   }

   private static void _native_clinit_61() {
      _c_1ab22f = new String[6];
      _b_db69e5 = new byte[6][];
      _str_chunk_0();
      _sec_bf76a1();
   }

   private static String _jvm_bridge_62(ThemeSpec var0) {
      return ("ThemeSpec[name=" + (var0).name() + ", dynamic=" + (var0).dynamic() + ", primary=" + (var0).primary() + ", accent=" + (var0).accent() + ", text=" + (var0).text() + ", success=" + (var0).success() + ", danger=" + (var0).danger() + ", highlight=" + (var0).highlight() + ", muted=" + (var0).muted() + ", border=" + (var0).border() + ", title=" + (var0).title() + ", nameDisplay=" + (var0).nameDisplay() + ", outerMaterial=" + (var0).outerMaterial() + ", innerMaterial=" + (var0).innerMaterial() + ", iconMaterial=" + (var0).iconMaterial() + ", outerName=" + (var0).outerName() + ", innerName=" + (var0).innerName() + ", confirmName=" + (var0).confirmName() + ", eventPrimary=" + (var0).eventPrimary() + ", eventAccent=" + (var0).eventAccent() + ", eventHighlight=" + (var0).eventHighlight() + ", airdropHeader=" + (var0).airdropHeader() + ", altarHeader=" + (var0).altarHeader() + ", altarFooter=" + (var0).altarFooter() + ", beaconHeader=" + (var0).beaconHeader() + "]");
   }

   private static int _jvm_bridge_63(ThemeSpec var0) {
      return java.util.Objects.hash((var0).name(), (var0).dynamic(), (var0).primary(), (var0).accent(), (var0).text(), (var0).success(), (var0).danger(), (var0).highlight(), (var0).muted(), (var0).border(), (var0).title(), (var0).nameDisplay(), (var0).outerMaterial(), (var0).innerMaterial(), (var0).iconMaterial(), (var0).outerName(), (var0).innerName(), (var0).confirmName(), (var0).eventPrimary(), (var0).eventAccent(), (var0).eventHighlight(), (var0).airdropHeader(), (var0).altarHeader(), (var0).altarFooter(), (var0).beaconHeader());
   }

   private static boolean _jvm_bridge_64(ThemeSpec var0, Object var1) {
      return ((var1) instanceof ThemeSpec _o && java.util.Objects.equals((var0).name(), _o.name()) && java.util.Objects.equals((var0).dynamic(), _o.dynamic()) && java.util.Objects.equals((var0).primary(), _o.primary()) && java.util.Objects.equals((var0).accent(), _o.accent()) && java.util.Objects.equals((var0).text(), _o.text()) && java.util.Objects.equals((var0).success(), _o.success()) && java.util.Objects.equals((var0).danger(), _o.danger()) && java.util.Objects.equals((var0).highlight(), _o.highlight()) && java.util.Objects.equals((var0).muted(), _o.muted()) && java.util.Objects.equals((var0).border(), _o.border()) && java.util.Objects.equals((var0).title(), _o.title()) && java.util.Objects.equals((var0).nameDisplay(), _o.nameDisplay()) && java.util.Objects.equals((var0).outerMaterial(), _o.outerMaterial()) && java.util.Objects.equals((var0).innerMaterial(), _o.innerMaterial()) && java.util.Objects.equals((var0).iconMaterial(), _o.iconMaterial()) && java.util.Objects.equals((var0).outerName(), _o.outerName()) && java.util.Objects.equals((var0).innerName(), _o.innerName()) && java.util.Objects.equals((var0).confirmName(), _o.confirmName()) && java.util.Objects.equals((var0).eventPrimary(), _o.eventPrimary()) && java.util.Objects.equals((var0).eventAccent(), _o.eventAccent()) && java.util.Objects.equals((var0).eventHighlight(), _o.eventHighlight()) && java.util.Objects.equals((var0).airdropHeader(), _o.airdropHeader()) && java.util.Objects.equals((var0).altarHeader(), _o.altarHeader()) && java.util.Objects.equals((var0).altarFooter(), _o.altarFooter()) && java.util.Objects.equals((var0).beaconHeader(), _o.beaconHeader()));
   }
}
