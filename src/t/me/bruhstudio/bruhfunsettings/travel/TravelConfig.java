package t.me.bruhstudio.bruhfunsettings.travel;

import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.IntPredicate;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import t.me.bruhstudio.bruhfunsettings.api.SettingsScope;

final class TravelConfig implements AutoCloseable {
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
   final SettingsScope scope;
   private final AutoCloseable subscription;
   private static String[] _c_dc9c0b;
   private static byte[][] _b_9c81a6;

   TravelConfig(SettingsScope var1) {
      this.scope = var1;
      this.validate();
      this.subscription = var1.onReload(_lambda_bridge_6(this));
   }

   private void validate() {
      this._native_api_16();
   }

   String text(Player var1, String var2) {
      return this._native_api_17(var1, var2);
   }

   String text(Player var1, String var2, String var3) {
      return this._native_api_18(var1, var2, var3);
   }

   ItemStack icon(Player var1, String var2, Map<String, String> var3) {
      return this._native_api_19(var1, var2, var3);
   }

   @Override
   public void close() {
      this._native_api_20();
   }

   private static Runnable _lambda_bridge_6(TravelConfig var0) {
      return _jvm_bridge_21(var0);
   }

   private static IntPredicate _lambda_bridge_7() {
      return _jvm_bridge_22();
   }

   private static void _sec_aa15b3() {
   }

   static {
      _native_clinit_23();
   }

   private static String _str_a898a0(int var0, int var1) {
      String var2 = _c_dc9c0b[var0];
      switch (var2 != null ? -776859315 : 251629955) {
         case -776859315:
            return var2;
         case 251629955:
            byte[] var3 = _b_9c81a6[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -51,
               -80,
               -78,
               62,
               -30,
               105,
               -37,
               103,
               118,
               76,
               54,
               -7,
               -77,
               35,
               -76,
               -38,
               112,
               87,
               116,
               103,
               125,
               67,
               -116,
               120,
               -100,
               82,
               7,
               -45,
               -4,
               104,
               110,
               95
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1865999020 : 1372725833) {
                  case -1865999020:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-592473830) {
                        case -592473830:
                           continue;
                        default:
                           throw null;
                     }
                  case 1372725833:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_dc9c0b[var0] = var7;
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
      _b_9c81a6[0] = new byte[]{48, -89, 18, 54, 23, 63, 97, 99, -99, 89, -101};
      _b_9c81a6[1] = new byte[]{-59, -17, -62, -83, -24, 122, -74, -2, 106, 23, 90};
      _b_9c81a6[2] = new byte[]{-55, -121, 125, 7};
      _b_9c81a6[3] = new byte[]{106, 46, -82, -1, 65};
      _b_9c81a6[4] = new byte[]{-48, 113, -41};
      _b_9c81a6[5] = new byte[]{-21, -128, 1, 39, -33};
      _b_9c81a6[6] = new byte[]{100, -19, 86, -114};
      _b_9c81a6[7] = new byte[]{-13, -83, -109, 111, -40, 107};
      _b_9c81a6[8] = new byte[]{-89, 125, -96, -35, -99, -70, -37};
      _b_9c81a6[9] = new byte[]{-89, 103, -13, -65, -120, -7};
      _b_9c81a6[10] = new byte[]{
         -98,
         91,
         -128,
         -50,
         -79,
         -115,
         -23,
         -105,
         36,
         -102,
         4,
         1,
         -31,
         -2,
         -122,
         38,
         -45,
         -48,
         22,
         -14,
         78,
         -59,
         -39,
         -19,
         -93,
         -44,
         80,
         71,
         -1,
         30,
         92,
         -90,
         -98,
         83,
         -128,
         -58,
         -80,
         -79,
         25
      };
      _b_9c81a6[11] = new byte[]{48, -103, 109, -11, 14, 90, 94, -78, -113, 34};
      _b_9c81a6[12] = new byte[]{-61, -110, -112, 75, -16, 11, -6, 10, 114, 119};
      _b_9c81a6[13] = new byte[]{-76, -128, -49, 56, -104, 22};
      _b_9c81a6[14] = new byte[]{-58, 80, 19, -111, -84, -58, 104, -57, 60, -70};
   }

   private static void _str_chunk_1() {
      _b_9c81a6[15] = new byte[]{
         24,
         -82,
         -21,
         -91,
         55,
         120,
         -126,
         -4,
         -94,
         111,
         111,
         106,
         103,
         11,
         -19,
         77,
         85,
         37,
         124,
         -103,
         -61,
         48,
         -69,
         -121,
         27,
         -47,
         94,
         79,
         41,
         117,
         55,
         -58,
         24,
         -95,
         -22,
         -112,
         55,
         122,
         -125,
         -53,
         -93,
         95,
         -97
      };
      _b_9c81a6[16] = new byte[]{123, 58, 97, -39, 14, -29};
      _b_9c81a6[17] = new byte[]{34};
      _b_9c81a6[18] = new byte[]{
         -52,
         -121,
         76,
         -1,
         -29,
         81,
         37,
         -90,
         118,
         70,
         -56,
         48,
         -77,
         34,
         74,
         23,
         -127,
         12,
         -37,
         -61,
         23,
         25,
         28,
         -35,
         -49,
         -8,
         -8,
         38,
         -3,
         93,
         -112,
         -109,
         -51,
         -69,
         76,
         -16,
         -29,
         83,
         -43
      };
      _b_9c81a6[19] = new byte[]{27, -62, 13, -124, 109, 69, 105, -33, -2, 57, -104};
      _b_9c81a6[20] = new byte[]{-91, 83, 66, 121, -48, -106, 107, 57, 83, -91, -59};
      _b_9c81a6[21] = new byte[]{-68, 67, -123, -36, -97, -104, -6, -123, 68, -86, 23, 26, -62, -36, -125, 56, 5, -82, 94};
      _b_9c81a6[22] = new byte[]{88, 109, -37, -93, 119, -21, -76, -5, -17, -114, 91, 100, 35};
      _b_9c81a6[23] = new byte[]{96, 127, -18, 13, 85};
      _b_9c81a6[24] = new byte[]{-66, -71, 33, -18, -117, 45};
      _b_9c81a6[25] = new byte[]{32, -85, 96, 11, 76, 97, 13, 26, -57, 76, -11, -115};
      _b_9c81a6[26] = new byte[]{-82, 38, -71, 41, -54};
      _b_9c81a6[27] = new byte[]{125, 57, -52, -120, 25};
      _b_9c81a6[28] = new byte[]{-124};
      _b_9c81a6[29] = new byte[]{-70, 59, 81, -42, -43};
   }

   private static void _str_chunk_2() {
      _b_9c81a6[30] = new byte[]{58, 24, -101, -83, 92, -48, -25};
      _b_9c81a6[31] = new byte[]{
         99,
         2,
         -30,
         -56,
         76,
         -44,
         -117,
         -111,
         -39,
         -61,
         102,
         7,
         29,
         -110,
         -28,
         44,
         46,
         -120,
         76,
         -12,
         -65,
         -99,
         -125,
         27,
         50,
         -17,
         87,
         32,
         83,
         -25,
         62,
         -93,
         99,
         15,
         18
      };
      _b_9c81a6[32] = new byte[]{-26, 49, -6, -2, -118, -22, -110, -82};
      _b_9c81a6[33] = new byte[]{
         -52,
         -126,
         -115,
         -77,
         -30,
         101,
         -28,
         -21,
         119,
         113,
         9,
         120,
         66,
         126,
         -32,
         4,
         31,
         10,
         38,
         -71,
         28,
         30,
         -33,
         -90,
         -7,
         15,
         89,
         -3,
         -3,
         87,
         80,
         -31,
         -51,
         -67,
         -116,
         -113,
         -29,
         84,
         21
      };
      _b_9c81a6[34] = new byte[]{-113, 47, -11, -29, -96, -7, -100, -70, 53, -18, 113, 44, -16, -118, -13, 11, -62, -92, 98, -33, 84, -79, -91, -63, -116, 80};
      _b_9c81a6[35] = new byte[]{
         -38,
         73,
         63,
         65,
         -11,
         -97,
         86,
         24,
         96,
         -120,
         -69,
         -114,
         -91,
         -20,
         57,
         -87,
         -105,
         -62,
         -88,
         125,
         1,
         -41,
         111,
         99,
         -39,
         54,
         -118,
         -90,
         -22,
         -81,
         -30,
         20,
         -37,
         118,
         63,
         74,
         -11,
         -98,
         86,
         19,
         -111,
         -39,
         -22,
         -29,
         -53,
         -73,
         81,
         -63,
         54,
         -61,
         -109,
         125,
         10,
         39,
         0,
         48,
         -117,
         -93,
         -118,
         -94,
         -21,
         -103,
         -29,
         42,
         -38,
         74,
         62,
         116,
         -12,
         -81,
         86,
         29,
         96,
         -114,
         -69,
         -117,
         -92,
         -34
      };
      _b_9c81a6[36] = new byte[]{
         -93,
         121,
         100,
         -33,
         -116,
         -81,
         13,
         -122,
         25,
         -72,
         -32,
         16,
         -35,
         -25,
         99,
         1,
         -18,
         -13,
         -50,
         -29,
         125,
         -25,
         62,
         -4,
         -105,
         -10,
         -70,
         86,
         -50,
         60,
         -71,
         -119,
         -93,
         113,
         100,
         -47,
         -116,
         -88,
         13,
         -116,
         24,
         -122,
         -31,
         45,
         -36,
         -43,
         98,
         62,
         31,
         -91,
         -94,
         -117,
         19,
         -119,
         90,
         -111,
         -14,
         -101,
         -47,
         57,
         -110,
         -81,
         -72,
         -75,
         83,
         20,
         8,
         -70,
         -23,
         -51,
         96,
         -30,
         70
      };
      _b_9c81a6[37] = new byte[]{2, -106, 24, -18, 110, 90, 122, -69, -10, 49, -111, 40, 38, 20};
   }

   private static void _str_chunk_3() {
      _b_9c81a6[38] = new byte[]{-17, -42, 51, 64, -40, 11, 14, 25, 84, 63, -90, -119, -115, 77, 53, -76, 28, 54, -32, 25, 93, 49, 11, 10};
      _b_9c81a6[39] = new byte[]{103, -73, 123, 58, 11, 124, 4, 97, -127};
      _b_9c81a6[40] = new byte[]{9, 77, -78, -120, 105, -103, -40};
      _b_9c81a6[41] = new byte[]{122, 73, -5, 98, 65};
      _b_9c81a6[42] = new byte[]{53, -82, 23, -56, 26, 118};
   }

   private void _native_api_16() {
      switch ((8142 * 8143 & 1) != 0 ? -469651212 : 1451270940) {
         case -469651212:
            throw null;
         case 1451270940:
            Sound.valueOf(this.scope.string(_str_a898a0(0, 1808366494)));
            double var1 = this.scope.decimal(_str_a898a0(1, -167756168));
            switch (Double.isFinite(var1) ? -1618881392 : 1953784794) {
               case -1618881392:
                  switch (!(var1 < 0.0) ? 643067725 : -1882714072) {
                     case -1882714072:
                        break;
                     case 643067725:
                        Iterator var3 = List.of(
                              _str_a898a0(2, 1470518889),
                              _str_a898a0(3, -1318125616),
                              _str_a898a0(4, 320189807),
                              _str_a898a0(5, 2094948174),
                              _str_a898a0(6, -561696310),
                              _str_a898a0(7, 944599391),
                              _str_a898a0(8, -1703698150)
                           )
                           .iterator();

                        while (true) {
                           switch (var3.hasNext() ? -1589390530 : 1751960395) {
                              case -1589390530:
                                 String var20 = (String)var3.next();
                                 int var22 = this.scope.integer(_str_a898a0(9, -465846759) + var20);
                                 switch (var22 >= (-1943239350 ^ -1943239314) ? -236654581 : 1782522881) {
                                    case -236654581:
                                       switch (var22 <= -141789076 + 141789130 ? -996521723 : -813916117) {
                                          case -996521723:
                                             switch (var22 % (732164075 ^ 732164066) != 0 ? -237705478 : 56448278) {
                                                case -237705478:
                                                   break;
                                                case 56448278:
                                                   this.scope.string(_str_a898a0(11, -1481949047) + var20);
                                                   switch (-1160864785) {
                                                      case -1160864785:
                                                         continue;
                                                      default:
                                                         throw null;
                                                   }
                                                default:
                                                   throw null;
                                             }
                                          case -813916117:
                                             break;
                                          default:
                                             throw null;
                                       }
                                    case 1782522881:
                                       throw new IllegalArgumentException(_str_a898a0(10, 1172461187) + var20);
                                    default:
                                       throw null;
                                 }
                              case 1751960395:
                                 switch (this.scope.integer(_str_a898a0(12, 22171499)) >= 0 ? 583201292 : 290972992) {
                                    case 583201292:
                                       switch (this.scope.integer(_str_a898a0(12, 22171499)) < (238868168 ^ -238868132) + ((238868168 & -238868132) << 1)
                                          ? -1965993395
                                          : 1201115803) {
                                          case -1965993395:
                                             var3 = List.of(
                                                   _str_a898a0(5, 2094948174),
                                                   _str_a898a0(6, -561696310),
                                                   _str_a898a0(7, 944599391),
                                                   _str_a898a0(8, -1703698150)
                                                )
                                                .iterator();

                                             label308:
                                             while (true) {
                                                switch (var3.hasNext() ? -945883921 : -1335540572) {
                                                   case -1335540572:
                                                      this.scope.string(_str_a898a0(21, -1857776100));
                                                      this.scope.string(_str_a898a0(22, -217272332));
                                                      var3 = this.scope.keys(_str_a898a0(23, 1563667652)).iterator();

                                                      while (true) {
                                                         switch (var3.hasNext() ? -93946549 : 1574741459) {
                                                            case -93946549:
                                                               String var19 = (String)var3.next();
                                                               Material.valueOf(
                                                                  this.scope.string(_str_a898a0(24, -1090754022) + var19 + _str_a898a0(25, 413297091))
                                                               );
                                                               this.scope.string(_str_a898a0(24, -1090754022) + var19 + _str_a898a0(26, 2053830733));
                                                               this.scope.strings(_str_a898a0(24, -1090754022) + var19 + _str_a898a0(27, -1005460066));
                                                               switch (-1341952139) {
                                                                  case -1341952139:
                                                                     continue;
                                                                  default:
                                                                     throw null;
                                                               }
                                                            case 1574741459:
                                                               var3 = List.of(
                                                                     _str_a898a0(2, 1470518889), _str_a898a0(3, -1318125616), _str_a898a0(4, 320189807)
                                                                  )
                                                                  .iterator();

                                                               label281:
                                                               while (true) {
                                                                  switch (var3.hasNext() ? 870631209 : -937760428) {
                                                                     case -937760428:
                                                                        switch (1801132098) {
                                                                           case 1801132098:
                                                                              return;
                                                                           default:
                                                                              throw null;
                                                                        }
                                                                     case 870631209:
                                                                        String var18 = (String)var3.next();
                                                                        Iterator var21 = this.scope.keys(var18).iterator();

                                                                        label279:
                                                                        while (true) {
                                                                           switch (var21.hasNext() ? -848175839 : -1274917459) {
                                                                              case -1274917459:
                                                                                 switch (453441178) {
                                                                                    case 453441178:
                                                                                       continue label281;
                                                                                    default:
                                                                                       throw null;
                                                                                 }
                                                                              case -848175839:
                                                                                 String var23 = (String)var21.next();
                                                                                 String var24 = var18 + _str_a898a0(28, 635027559) + var23;
                                                                                 switch (!var18.equals(_str_a898a0(2, 1470518889)) ? -1047395326 : -1875357689) {
                                                                                    case -1047395326:
                                                                                       this.scope.string(var24 + _str_a898a0(26, 2053830733));
                                                                                    case -1875357689:
                                                                                       switch (var18.equals(_str_a898a0(3, -1318125616))
                                                                                          ? -1857852465
                                                                                          : -1977575751) {
                                                                                          case -1857852465:
                                                                                             SettingsScope var10000 = this.scope;
                                                                                             String var13 = this.scope
                                                                                                .string(var24 + _str_a898a0(29, -2021596583));
                                                                                             var10000.string(
                                                                                                _str_a898a0(24, -1090754022)
                                                                                                   + var13
                                                                                                   + _str_a898a0(26, 2053830733)
                                                                                             );
                                                                                          case -1977575751:
                                                                                             switch (var18.equals(_str_a898a0(4, 320189807))
                                                                                                ? -1268413885
                                                                                                : 2088119007) {
                                                                                                case -1268413885:
                                                                                                   SettingsScope var30 = this.scope;
                                                                                                   String var29 = this.scope
                                                                                                      .string(var24 + _str_a898a0(29, -2021596583));
                                                                                                   var30.string(
                                                                                                      _str_a898a0(24, -1090754022)
                                                                                                         + var29
                                                                                                         + _str_a898a0(26, 2053830733)
                                                                                                   );
                                                                                                case 2088119007:
                                                                                                   switch (var18.equals(_str_a898a0(3, -1318125616))
                                                                                                      ? 1120591165
                                                                                                      : -2036924588) {
                                                                                                      case 1120591165:
                                                                                                         switch (this.scope
                                                                                                               .string(var24 + _str_a898a0(30, -515318567))
                                                                                                               .chars()
                                                                                                               .anyMatch(_jvm_bridge_24())
                                                                                                            ? 61660863
                                                                                                            : -1394991271) {
                                                                                                            case -1394991271:
                                                                                                               break;
                                                                                                            case 61660863:
                                                                                                               throw new IllegalArgumentException(
                                                                                                                  _str_a898a0(31, 1132466046) + var23
                                                                                                               );
                                                                                                            default:
                                                                                                               throw null;
                                                                                                         }
                                                                                                      case -2036924588:
                                                                                                         switch (var18.equals(_str_a898a0(3, -1318125616))
                                                                                                            ? 506608043
                                                                                                            : -2041864434) {
                                                                                                            case 506608043:
                                                                                                               label214:
                                                                                                               switch (this.scope
                                                                                                                     .contains(
                                                                                                                        var24 + _str_a898a0(32, -1389895163)
                                                                                                                     )
                                                                                                                  ? 938073729
                                                                                                                  : 920687727) {
                                                                                                                  case 920687727:
                                                                                                                     break;
                                                                                                                  case 938073729:
                                                                                                                     switch (this.scope
                                                                                                                           .string(
                                                                                                                              var24
                                                                                                                                 + _str_a898a0(32, -1389895163)
                                                                                                                           )
                                                                                                                           .isBlank()
                                                                                                                        ? -2137017014
                                                                                                                        : -684251181) {
                                                                                                                        case -2137017014:
                                                                                                                           throw new IllegalArgumentException(
                                                                                                                              _str_a898a0(33, 250514897)
                                                                                                                                 + var23
                                                                                                                           );
                                                                                                                        case -684251181:
                                                                                                                           break label214;
                                                                                                                        default:
                                                                                                                           throw null;
                                                                                                                     }
                                                                                                                  default:
                                                                                                                     throw null;
                                                                                                               }
                                                                                                            case -2041864434:
                                                                                                               String[] var25 = this.scope
                                                                                                                  .string(var24 + _str_a898a0(16, -2000684648))
                                                                                                                  .split(_str_a898a0(17, -362244925));
                                                                                                               int var26 = var25.length;
                                                                                                               int var27 = 1479126017 ^ 1479126017;

                                                                                                               while (true) {
                                                                                                                  switch (var27 < var26
                                                                                                                     ? 1381907341
                                                                                                                     : -1242712577) {
                                                                                                                     case -1242712577:
                                                                                                                        switch (-101438993) {
                                                                                                                           case -101438993:
                                                                                                                              continue label279;
                                                                                                                           default:
                                                                                                                              throw null;
                                                                                                                        }
                                                                                                                     case 1381907341:
                                                                                                                        String var28 = var25[var27];
                                                                                                                        int var12 = Integer.parseInt(
                                                                                                                           var28.strip()
                                                                                                                        );
                                                                                                                        switch (var12 >= 0
                                                                                                                           ? 1811755721
                                                                                                                           : -2017154773) {
                                                                                                                           case 1811755721:
                                                                                                                              switch (var12
                                                                                                                                    >= this.scope
                                                                                                                                       .integer(
                                                                                                                                          _str_a898a0(
                                                                                                                                                9, -465846759
                                                                                                                                             )
                                                                                                                                             + var18
                                                                                                                                       )
                                                                                                                                 ? 1689240495
                                                                                                                                 : -1180170312) {
                                                                                                                                 case -1180170312:
                                                                                                                                    var27++;
                                                                                                                                    switch (1455700305) {
                                                                                                                                       case 1455700305:
                                                                                                                                          continue;
                                                                                                                                       default:
                                                                                                                                          throw null;
                                                                                                                                    }
                                                                                                                                 case 1689240495:
                                                                                                                                    break;
                                                                                                                                 default:
                                                                                                                                    throw null;
                                                                                                                              }
                                                                                                                           case -2017154773:
                                                                                                                              throw new IllegalArgumentException(
                                                                                                                                 _str_a898a0(34, 1754735250)
                                                                                                                                    + var24
                                                                                                                              );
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
                                                                                                      default:
                                                                                                         throw null;
                                                                                                   }
                                                                                                default:
                                                                                                   throw null;
                                                                                             }
                                                                                          default:
                                                                                             throw null;
                                                                                       }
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
                                                            default:
                                                               throw null;
                                                         }
                                                      }
                                                   case -945883921:
                                                      String var4 = (String)var3.next();
                                                      String var5 = _str_a898a0(13, 1662669065) + var4;
                                                      int var6 = this.scope.integer(var5 + _str_a898a0(14, -859799003));
                                                      switch (var6 >= 0 ? 2132570580 : 574847270) {
                                                         case 2132570580:
                                                            switch (var6 >= this.scope.integer(_str_a898a0(9, -465846759) + var4) ? 1767142346 : 1353032637) {
                                                               case 1353032637:
                                                                  String[] var7 = this.scope
                                                                     .string(var5 + _str_a898a0(16, -2000684648))
                                                                     .split(_str_a898a0(17, -362244925));
                                                                  int var8 = var7.length;
                                                                  int var9 = 1112628890 ^ 1112628890;

                                                                  while (true) {
                                                                     switch (var9 < var8 ? -855463338 : 1262201111) {
                                                                        case -855463338:
                                                                           String var10 = var7[var9];
                                                                           int var11 = Integer.parseInt(var10.strip());
                                                                           switch (var11 >= 0 ? 1632062890 : 1507509946) {
                                                                              case 1632062890:
                                                                                 switch (var11 < this.scope.integer(_str_a898a0(9, -465846759) + var4)
                                                                                    ? 435148008
                                                                                    : -1143306160) {
                                                                                    case -1143306160:
                                                                                       break;
                                                                                    case 435148008:
                                                                                       switch (var11 == var6 ? -1602980522 : -310908489) {
                                                                                          case -1602980522:
                                                                                             throw new IllegalArgumentException(
                                                                                                _str_a898a0(18, 1949207249) + var4
                                                                                             );
                                                                                          case -310908489:
                                                                                             var9++;
                                                                                             switch (-1496003077) {
                                                                                                case -1496003077:
                                                                                                   continue;
                                                                                                default:
                                                                                                   throw null;
                                                                                             }
                                                                                          default:
                                                                                             throw null;
                                                                                       }
                                                                                    default:
                                                                                       throw null;
                                                                                 }
                                                                              case 1507509946:
                                                                                 throw new IllegalArgumentException(_str_a898a0(18, 1949207249) + var4);
                                                                              default:
                                                                                 throw null;
                                                                           }
                                                                        case 1262201111:
                                                                           switch (this.scope.flag(var5 + _str_a898a0(19, -707329544))
                                                                              ? -1067008766
                                                                              : 1935346300) {
                                                                              case -1067008766:
                                                                                 this.scope.string(var5 + _str_a898a0(20, 933070406));
                                                                              case 1935346300:
                                                                                 switch (-1627146767) {
                                                                                    case -1627146767:
                                                                                       continue label308;
                                                                                    default:
                                                                                       throw null;
                                                                                 }
                                                                              default:
                                                                                 throw null;
                                                                           }
                                                                        default:
                                                                           throw null;
                                                                     }
                                                                  }
                                                               case 1767142346:
                                                                  break;
                                                               default:
                                                                  throw null;
                                                            }
                                                         case 574847270:
                                                            throw new IllegalArgumentException(_str_a898a0(15, 780772101) + var4);
                                                         default:
                                                            throw null;
                                                      }
                                                   default:
                                                      throw null;
                                                }
                                             }
                                          case 1201115803:
                                             break;
                                          default:
                                             throw null;
                                       }
                                    case 290972992:
                                       throw new IllegalArgumentException(_str_a898a0(35, -899857209));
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
               case 1953784794:
                  throw new IllegalArgumentException(_str_a898a0(36, 1409709246));
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private String _native_api_17(Player var1, String var2) {
      switch ((2842 * 2843 & 1) != 0 ? 2113833939 : 187309417) {
         case 187309417:
            return this.scope.text(var1, var2);
         case 2113833939:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_18(Player var1, String var2, String var3) {
      switch ((52 * 53 & 1) != 0 ? 2067897270 : 68772823) {
         case 68772823:
            return this.scope
               .text(
                  var1, var2, Map.of(new String(new char[]{(char)(30038 ^ 30008), (char)('\udaea' ^ '\uda8b'), (char)(8102 ^ 8139), (char)('틃' ^ '튦')}), var3)
               );
         case 2067897270:
            throw null;
         default:
            throw null;
      }
   }

   private ItemStack _native_api_19(Player var1, String var2, Map<String, String> var3) {
      switch ((7450 * 7451 & 1) != 0 ? -262831130 : -1756924844) {
         case -1756924844:
            return _jvm_bridge_25(this.scope, var1, var2, var3);
         case -262831130:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_20() {
      if ((3979 * 3980 & 1) != 0) {
         throw null;
      } else {
         try {
            this.subscription.close();
         } catch (Exception var2) {
            throw new IllegalStateException(
               new String(
                  new char[]{
                     (char)(16364 ^ 15313),
                     (char)('솆' ^ '얳'),
                     (char)(18113 ^ 18145),
                     (char)(9934 ^ 8953),
                     (char)(18979 ^ 19987),
                     (char)(15672 ^ 14594),
                     (char)('諈' ^ '躈'),
                     (char)('\uece3' ^ '\ue8a8'),
                     (char)('쬂' ^ '콀'),
                     (char)(20369 ^ 19361),
                     (char)(6708 ^ 6676),
                     (char)('鵾' ^ '饁'),
                     (char)('锥' ^ '鄛'),
                     (char)('駚' ^ '鷮'),
                     (char)(27879 ^ 26840),
                     (char)('햱' ^ '톉'),
                     (char)('\udfd3' ^ '\udb92'),
                     (char)(21403 ^ 22433),
                     (char)('顲' ^ '鱂'),
                     (char)(16547 ^ 16515),
                     (char)(14416 ^ 15468),
                     (char)('뽋' ^ '뭾'),
                     (char)(21210 ^ 22247),
                     (char)(23968 ^ 23022),
                     (char)('션' ^ '셸'),
                     (char)(19475 ^ 18513),
                     (char)(32299 ^ 31262),
                     (char)('띜' ^ '덧'),
                     (char)(9757 ^ 8744),
                     (char)(4190 ^ 5217),
                     (char)('ꗇ' ^ 'ꇹ'),
                     (char)('ꗬ' ^ 'ꆬ'),
                     (char)('덧' ^ '뜥'),
                     (char)('컜' ^ '쫬'),
                     (char)(30292 ^ 29202),
                     (char)('눣' ^ '똛'),
                     (char)(17042 ^ 18090)
                  }
               ),
               var2
            );
         }
      }
   }

   private static Runnable _jvm_bridge_21(TravelConfig var0) {
      return var0::validate;
   }

   private static IntPredicate _jvm_bridge_22() {
      return Character::isWhitespace;
   }

   private static void _native_clinit_23() {
      _c_dc9c0b = new String[43];
      _b_9c81a6 = new byte[43][];
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _str_chunk_3();
      _sec_aa15b3();
   }

   private static IntPredicate _jvm_bridge_24() {
      return _lambda_bridge_7();
   }

   private static ItemStack _jvm_bridge_25(SettingsScope var0, Player var1, String var2, Map var3) {
      return TravelIcons.create(var0, var1, var2, var3);
   }
}
