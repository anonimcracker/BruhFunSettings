package t.me.bruhstudio.bruhfunsettings.theme;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.function.Function;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunsettings.config.list.Themes;
import t.me.bruhstudio.bruhfunsettings.model.ThemeSpec;
import t.me.bruhstudio.bruhfunsettings.util.ColorUtil;
import t.me.bruhstudio.bruhfunsettings.util.PlaceholderUtil;
import t.me.bruhstudio.bruhfunsettings.util.TextUtil;
import t.me.bruhstudio.bruhfunsettings.value.ValueStore;

public final class ThemePlaceholders {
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
   private static final Pattern TOKEN_NAME = Pattern.compile(_str_ef34a7(33, 933567156));
   private static final int MAX_DEPTH = 8;
   private final DynamicThemes dynamic;
   private final Themes themes;
   private final ValueStore values;
   private final Logger log;
   private static String[] _c_dc6bb5 = new String[40];
   private static byte[][] _b_10dfa4 = new byte[40][];

   public ThemePlaceholders(Themes var1, ValueStore var2, Logger var3) {
      this.themes = var1;
      this.dynamic = new DynamicThemes(var1);
      this.values = var2;
      this.log = var3;
   }

   @Nullable
   public String resolve(String var1, int var2) {
      return this._native_api_23(var1, var2);
   }

   @Nullable
   public String value(String var1, int var2, List<String> var3) {
      return this._native_api_24(var1, var2, var3);
   }

   public String render(String var1, int var2, @Nullable Function<String, String> var3) {
      return this._native_api_25(var1, var2, var3);
   }

   public List<String> parameters(String var1, int var2) {
      return this._native_api_26(var1, var2);
   }

   @Nullable
   private String argument(String var1, List<String> var2, List<String> var3, String var4) {
      return this._native_api_27(var1, var2, var3, var4);
   }

   @Nullable
   private String resolve(String var1, int var2, int var3) {
      return this._native_api_28(var1, var2, var3);
   }

   private static String hologramHighlight(ThemeSpec var0) {
      return _native_api_29(var0);
   }

   @Nullable
   private String stored(String var1, int var2, int var3) {
      return this._native_api_30(var1, var2, var3);
   }

   private String render(String var1, int var2, @Nullable Function<String, String> var3, int var4) {
      return this._native_api_31(var1, var2, var3, var4);
   }

   @Nullable
   private String token(String var1, int var2, @Nullable Function<String, String> var3, int var4) {
      return this._native_api_32(var1, var2, var3, var4);
   }

   @Nullable
   private String themeToken(String var1, int var2, int var3) {
      return this._native_api_33(var1, var2, var3);
   }

   static {
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _sec_310d45();
   }

   private static Function _lambda_bridge_15(ThemePlaceholders var0, String var1, List var2, List var3) {
      switch ((4792 * 4793 & 1) != 0 ? 202677662 : 283039231) {
         case 202677662:
            throw null;
         case 283039231:
            return _jvm_bridge_36(var0, var1, var2, var3);
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_16(ArrayList var0) {
      return _jvm_bridge_37(var0);
   }

   private static void _sec_310d45() {
   }

   private static Pattern _f_8db651() {
      return TOKEN_NAME;
   }

   private static String _str_ef34a7(int var0, int var1) {
      String var2 = _c_dc6bb5[var0];
      switch (var2 != null ? 429269399 : 1791045713) {
         case 429269399:
            return var2;
         case 1791045713:
            byte[] var3 = _b_10dfa4[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               14, 56, -5, -88, -23, -97, -51, -64, 18, -73, -92, -16, 18, -17, -4, 65, 46, 111, 41, -47, 120, -92, -111, 41, 124, -45, 12, 24, -70, 6, -77, 85
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -320602073 : 1412568321) {
                  case -320602073:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1505706449) {
                        case 1505706449:
                           continue;
                        default:
                           throw null;
                     }
                  case 1412568321:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_dc6bb5[var0] = var7;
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
      _b_10dfa4[0] = new byte[]{-71, -6, 11, -91};
      _b_10dfa4[1] = new byte[]{-101, 4, 63, 5, 71, -83, 30, 98, -84, -77};
      _b_10dfa4[2] = new byte[]{-24, -53, 114, -85, 30, 91, 79, -49, -19, 73};
      _b_10dfa4[3] = new byte[]{-126, -23, -69, 77, 116, 121, -104, 58, -125, 99, -32, 10, -109};
      _b_10dfa4[4] = new byte[]{-42, 59, -63, -17, 32, -85, -13, -119, -35, -71, -107, -82};
      _b_10dfa4[5] = new byte[]{-126, 3, 6, -128, 116, -109, 33, -32, -110, -112};
      _b_10dfa4[6] = new byte[]{87, 24, 81, 34, -95, -120, 111, 72, 91, -106, 13, 126, 90, -43, 108, -46, 102, 95, -110};
      _b_10dfa4[7] = new byte[]{-107, 65, -103, -60, 99, -47, -82, -96, -109, -63, -58, -125};
      _b_10dfa4[8] = new byte[]{85, 24, -92, 102, -93, -120, -124, 22, 94, -100, -5, 32, 78};
      _b_10dfa4[9] = new byte[]{-43, -51, -20, 24, 35, 93, -41, 116, -38, 66, -70, 68, -38, 26, -6};
      _b_10dfa4[10] = new byte[]{87, 34, 54, -71, -95, -78, 13, -45, 83, -86, 107, -2, 94, -16, 11, 85, 106, 122, -23, -63, 60, -79, 81, 33};
      _b_10dfa4[11] = new byte[]{71, -57, 127, 91, -79, 87, 65, 43, 91, 69, 33};
      _b_10dfa4[12] = new byte[]{103, -18, -123, -3, -111, 126, -76, -105, 125, 109, -38, -70};
      _b_10dfa4[13] = new byte[]{-5, 39, -54, -97, 13, -73, -23, -24, -6, -83, -111, -40, -22, -57, -64, 126, -41};
      _b_10dfa4[14] = new byte[]{-26, -112, 20, 48, 16, 0, 38, 86, -19, 18, 64, 113, -47, 71, 19, -52};
   }

   private static void _str_chunk_1() {
      _b_10dfa4[15] = new byte[]{105, -13, 92, -46, -97, 99, 107, -74, 111, 115, 3, -107, 94, 32, 91, 49, 92, -81, -110};
      _b_10dfa4[16] = new byte[]{-29, 45, 107, 116, 21, -67, 76, 20, -13, -66, 14, 45, -18, -11, 104, -109, -50};
      _b_10dfa4[17] = new byte[]{-107, 62, -80, 22, 99, -82, -117, 122, -102, -79, -26, 74, -102, -23, -90, -51, -83, 100, 96, 99, -12, -77};
      _b_10dfa4[18] = new byte[]{-23, -124, -6, -120, 31, 20, -35, -28, -11, 15, -91};
      _b_10dfa4[19] = new byte[]{123, -13, 2, 41, -115, 99, 39, 69, 96, 97, 89, 112, 76, 56, 9, -39, 67, -87};
      _b_10dfa4[20] = new byte[]{-66, 71, 73, -53, 72, -41, 116, -81, -69, -59, 44, -102, -65, -117, 91, 35, -117, 1};
      _b_10dfa4[21] = new byte[]{89, 107, -111, 109, -81, -5, -85, 6, 85, -23, -45};
      _b_10dfa4[22] = new byte[]{-100, -20, -39, 15, 106, 124, -29, 105, -101, 101, -68, 87, -107, 39, -34, -7, -95, -78, 2};
      _b_10dfa4[23] = new byte[]{-30, -91, -25, -95, 20, 53, -37, -47, -2, 39, -81, -53, -25, 123, -15, 64, -60, -13, 49, -39};
      _b_10dfa4[24] = new byte[]{26, 67, 44, 66, -20, -45, 22, 41, 28, -63, 100, 40, 31, -99, 58, -93, 60, 21, -6, 58};
      _b_10dfa4[25] = new byte[]{83, -72, 118, -28, -91, 40, 74, -108, 79, 58, 62, -114, 85, 102, 121, 5};
      _b_10dfa4[26] = new byte[]{-26, -90, -66, -122, 16, 54, -124, -19, -32, 36, -10, -20, -32, 120, -79, 103};
      _b_10dfa4[27] = new byte[]{86, -110, -59, 56, -96, 2, -11, 82, 80, 19, -106, 127, 83, 114, -55, -35, 111, -56};
      _b_10dfa4[28] = new byte[]{117, 12, 10, -39, -125, -100, 60, -86, 120, -123, 68, -77, 124, -38, 26, 57, 83, 92, -51, -110, 31, -99, 100, 81, 22, -3};
      _b_10dfa4[29] = new byte[]{-5, 12, 84, 123, 13, -100, 98, 8, -10, -123, 26, 17, -14, -33, 66, -98, -35, 108, -117, 10, -104, -100, 62, -27};
   }

   private static void _str_chunk_2() {
      _b_10dfa4[30] = new byte[]{67, 97, -99, 29, -75, -15, -85, 110, 78, -24, -45, 119, 74, -78, -117, -8, 101, 1, 76, 102, 46, -31, -9, -125};
      _b_10dfa4[31] = new byte[]{42, -17, -85, -65, -36, 127, -99, -52, 39, 102, -27, -43, 32, 53, -88, 88, 17, -66, 67, -61, 77, 122, -64, 54, 94};
      _b_10dfa4[32] = new byte[]{-110, -115, -30, 80, 100};
      _b_10dfa4[33] = new byte[]{-31, 67, 115, -27, 109, -88, 81, -88, -5, -122};
      _b_10dfa4[34] = new byte[]{-89, 70, 65, -100, 3, -12, 124, -8, -12, -110, 19, -59, -31, -128};
      _b_10dfa4[35] = new byte[]{127, -43, -104, 50, -128, 118, -6, 90, 99, 79, -42, 100, 127, 10, -97, -53, 17, -123, 95, 75, 11, 93, -12, -65};
      _b_10dfa4[36] = new byte[]{47, -51, -39, -80, -117, 120, -7, -38, 110};
      _b_10dfa4[37] = new byte[]{-24, 44, 25, 65, 64, -122, 44};
      _b_10dfa4[38] = new byte[]{-100, -104, 38, -25, 111};
      _b_10dfa4[39] = new byte[]{-38, -101, 126, -120, 61, 61};
   }

   private String _native_api_23(String var1, int var2) {
      switch ((3699 * 3700 & 1) != 0 ? -1115832716 : -1401943259) {
         case -1401943259:
            return _jvm_bridge_38(this, var1, var2, (70573085 ^ -70573085) + ((70573085 & -70573085) << 1));
         case -1115832716:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_24(String var1, int var2, List<String> var3) {
      switch ((958 * 959 & 1) != 0 ? 463180035 : -1400800415) {
         case -1400800415:
            String var4 = _jvm_bridge_39(this.values, var1, var2);
            switch (var4 == null ? -234365569 : -1490938768) {
               case -1490938768:
                  List var5 = _jvm_bridge_40(this, var4, var2);
                  return _jvm_bridge_42(this, var4, var2, _jvm_bridge_41(this, var1, var5, var3));
               case -234365569:
                  return null;
               default:
                  throw null;
            }
         case 463180035:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_25(String var1, int var2, Function<String, String> var3) {
      switch ((5472 * 5473 & 1) != 0 ? -839604165 : 3276536) {
         case -839604165:
            throw null;
         case 3276536:
            return _jvm_bridge_43(this, var1, var2, var3, (201101749 ^ -201101749) + ((201101749 & -201101749) << 1));
         default:
            throw null;
      }
   }

   private List<String> _native_api_26(String var1, int var2) {
      switch ((907 * 908 & 1) != 0 ? 195966820 : -1710917006) {
         case -1710917006:
            ArrayList var3 = new ArrayList();
            _jvm_bridge_45(this, var1, var2, _jvm_bridge_44(var3));
            return var3;
         case 195966820:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_27(String var1, List<String> var2, List<String> var3, String var4) {
      switch ((1396 * 1397 & 1) != 0 ? 76319271 : 322839876) {
         case 76319271:
            throw null;
         case 322839876:
            int var5 = var2.indexOf(var4);
            switch (var5 < 0 ? 1639935678 : 2051473432) {
               case 1639935678:
                  return null;
               case 2051473432:
                  switch (var5 < var3.size() ? -177616208 : 224970453) {
                     case -177616208:
                        return (String)var3.get(var5);
                     case 224970453:
                        throw new IllegalArgumentException(
                           new String(
                                 new char[]{
                                    (char)(16861 ^ 17888),
                                    (char)(23854 ^ 22811),
                                    (char)(24090 ^ 23128),
                                    (char)(8565 ^ 8533),
                                    (char)('錁' ^ '霾'),
                                    (char)(22290 ^ 21282),
                                    (char)(32539 ^ 31579),
                                    (char)('ꝅ' ^ 'ꍵ'),
                                    (char)('龔' ^ '鮨'),
                                    (char)('흱' ^ '퍄'),
                                    (char)(27968 ^ 26882),
                                    (char)(7422 ^ 6334),
                                    (char)('胩' ^ '蓙'),
                                    (char)(27409 ^ 27441),
                                    (char)(17655 ^ 17569),
                                    (char)('틸' ^ '튙'),
                                    (char)('휠' ^ '흌'),
                                    (char)(26501 ^ 26608),
                                    (char)('赱' ^ '贔'),
                                    (char)('ꞙ' ^ '\ua7ea'),
                                    (char)(13715 ^ 13737),
                                    (char)(22532 ^ 22564)
                                 }
                              )
                              + var1
                              + new String(new char[]{(char)(17194 ^ 17158), (char)(31477 ^ 31445)})
                              + var4
                        );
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

   private String _native_api_28(String var1, int var2, int var3) {
      switch ((816 * 817 & 1) != 0 ? 1215324495 : -1932254543) {
         case -1932254543:
            ThemeSpec var4 = _jvm_bridge_46(this.themes, var2);
            String var5 = _jvm_bridge_47(this, var1, var2, var3);
            switch (var5 != null ? 1857738611 : 1361382710) {
               case 1361382710:
                  String var6 = switch (!var1.contains(_str_ef34a7(0, 1384295912)) ? 593098301 : 1745705324) {
                     case 593098301 -> {
                        switch (!var1.contains(_str_ef34a7(1, -860464182)) ? -753260355 : 1278425851) {
                           case -753260355:
                              yield null;
                              switch (-25517744) {
                                 case -25517744:
                                 default:
                                    throw null;
                              }
                           case 1278425851:
                              break;
                           default:
                              throw null;
                        }
                     }
                     case 1745705324 -> _jvm_bridge_48(this.dynamic, var1, var2);
                     default -> throw null;
                  };
                  switch (var6 != null ? 1459382880 : -1838679610) {
                     case -1838679610:
                        int var8;
                        var8 = 486028512 ^ -486028513;
                        label548:
                        switch (var1.hashCode()) {
                           case -1911923291:
                              switch (var1.equals(_str_ef34a7(16, -1309311591)) ? -1325008239 : 292880927) {
                                 case -1325008239:
                                    var8 = -1363548470 ^ -1363548476;
                                    switch (-44963370) {
                                       case -44963370:
                                          break label548;
                                       default:
                                          throw null;
                                    }
                                 case 292880927:
                                    break label548;
                                 default:
                                    throw null;
                              }
                           case -1876464152:
                              switch (var1.equals(_str_ef34a7(13, 1515485057)) ? -1697233400 : 1256800823) {
                                 case -1697233400:
                                    var8 = (86883948 ^ -86883937) + ((86883948 & -86883937) << 1);
                                    switch (820769842) {
                                       case 820769842:
                                          break label548;
                                       default:
                                          throw null;
                                    }
                                 case 1256800823:
                                    break label548;
                                 default:
                                    throw null;
                              }
                           case -1857125491:
                              switch (var1.equals(_str_ef34a7(8, -1556461521)) ? 2047882787 : -664972116) {
                                 case -664972116:
                                    break label548;
                                 case 2047882787:
                                    var8 = -86814686 + 86814692;
                                    switch (-424371622) {
                                       case -424371622:
                                          break label548;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case -1697102281:
                              switch (var1.equals(_str_ef34a7(22, -901268250)) ? 622588086 : -1953344136) {
                                 case -1953344136:
                                    break label548;
                                 case 622588086:
                                    var8 = 2074829294 ^ 2074829306;
                                    switch (-1366747702) {
                                       case -1366747702:
                                          break label548;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case -1450757777:
                              switch (var1.equals(_str_ef34a7(15, 398631699)) ? -1139978184 : 1273708401) {
                                 case -1139978184:
                                    var8 = -132714999 + 132715012;
                                    switch (1721397328) {
                                       case 1721397328:
                                          break label548;
                                       default:
                                          throw null;
                                    }
                                 case 1273708401:
                                    break label548;
                                 default:
                                    throw null;
                              }
                           case -1007495168:
                              switch (var1.equals(_str_ef34a7(4, 710896556)) ? 171640065 : 915110783) {
                                 case 171640065:
                                    var8 = (88378525 ^ -88378523) + ((88378525 & -88378523) << 1);
                                    switch (-111803480) {
                                       case -111803480:
                                          break label548;
                                       default:
                                          throw null;
                                    }
                                 case 915110783:
                                    break label548;
                                 default:
                                    throw null;
                              }
                           case -1003807329:
                              switch (var1.equals(_str_ef34a7(6, -405845971)) ? -1773601175 : -947937148) {
                                 case -1773601175:
                                    var8 = (232102067 ^ -232102063) + ((232102067 & -232102063) << 1);
                                    switch (2085824301) {
                                       case 2085824301:
                                          break label548;
                                       default:
                                          throw null;
                                    }
                                 case -947937148:
                                    break label548;
                                 default:
                                    throw null;
                              }
                           case -967338142:
                              switch (var1.equals(_str_ef34a7(12, 941342237)) ? -1778628586 : 1733092114) {
                                 case -1778628586:
                                    var8 = -372729970 ^ -372729980;
                                    switch (1257787746) {
                                       case 1257787746:
                                          break label548;
                                       default:
                                          throw null;
                                    }
                                 case 1733092114:
                                    break label548;
                                 default:
                                    throw null;
                              }
                           case -923125415:
                              switch (var1.equals(_str_ef34a7(7, 17240559)) ? -595390627 : 358726051) {
                                 case -595390627:
                                    var8 = (169190686 ^ -169190681) + ((169190686 & -169190681) << 1);
                                    switch (1570754515) {
                                       case 1570754515:
                                          break label548;
                                       default:
                                          throw null;
                                    }
                                 case 358726051:
                                    break label548;
                                 default:
                                    throw null;
                              }
                           case -887464543:
                              switch (var1.equals(_str_ef34a7(23, 1685714328)) ? 1814922140 : -1338882861) {
                                 case -1338882861:
                                    break label548;
                                 case 1814922140:
                                    var8 = -96482865 + 96482886;
                                    switch (-1541439292) {
                                       case -1541439292:
                                          break label548;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case -869755354:
                              switch (var1.equals(_str_ef34a7(24, -2018372768)) ? -499054300 : 1454825235) {
                                 case -499054300:
                                    var8 = -601343450 ^ -601343440;
                                    switch (-128434925) {
                                       case -128434925:
                                          break label548;
                                       default:
                                          throw null;
                                    }
                                 case 1454825235:
                                    break label548;
                                 default:
                                    throw null;
                              }
                           case -594607350:
                              switch (var1.equals(_str_ef34a7(26, 1126233756)) ? 927889131 : -1800047276) {
                                 case -1800047276:
                                    break label548;
                                 case 927889131:
                                    var8 = (157881924 ^ -157881900) + ((157881924 & -157881900) << 1);
                                    switch (-890154506) {
                                       case -890154506:
                                          break label548;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case -575367781:
                              switch (var1.equals(_str_ef34a7(30, -670879431)) ? -717793922 : -1622506248) {
                                 case -1622506248:
                                    break label548;
                                 case -717793922:
                                    var8 = -1106280102 ^ -1106280122;
                                    switch (2055813055) {
                                       case 2055813055:
                                          break label548;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case -527777139:
                              switch (var1.equals(_str_ef34a7(29, -1094034303)) ? 696875805 : -919159813) {
                                 case -919159813:
                                    break label548;
                                 case 696875805:
                                    var8 = -1176356256 ^ -1176356229;
                                    switch (580445555) {
                                       case 580445555:
                                          break label548;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case -492052028:
                              switch (var1.equals(_str_ef34a7(20, 248977348)) ? 920901585 : 1626584087) {
                                 case 920901585:
                                    var8 = (27842468 ^ -27842450) + ((27842468 & -27842450) << 1);
                                    switch (-2049277180) {
                                       case -2049277180:
                                          break label548;
                                       default:
                                          throw null;
                                    }
                                 case 1626584087:
                                    break label548;
                                 default:
                                    throw null;
                              }
                           case -304721524:
                              switch (var1.equals(_str_ef34a7(3, -2010793480)) ? -1984409118 : 27552125) {
                                 case -1984409118:
                                    var8 = -131581949 + 131581950;
                                    switch (-1624640291) {
                                       case -1624640291:
                                          break label548;
                                       default:
                                          throw null;
                                    }
                                 case 27552125:
                                    break label548;
                                 default:
                                    throw null;
                              }
                           case -163330340:
                              switch (var1.equals(_str_ef34a7(21, -1475396829)) ? 1422349993 : -2087425087) {
                                 case -2087425087:
                                    break label548;
                                 case 1422349993:
                                    var8 = (46029504 ^ -46029485) + ((46029504 & -46029485) << 1);
                                    switch (1510789337) {
                                       case 1510789337:
                                          break label548;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case -159412363:
                              switch (var1.equals(_str_ef34a7(11, -1629382851)) ? -449664641 : -2059060361) {
                                 case -2059060361:
                                    break label548;
                                 case -449664641:
                                    var8 = -33916358 + 33916367;
                                    switch (2132026650) {
                                       case 2132026650:
                                          break label548;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case -153304990:
                              switch (var1.equals(_str_ef34a7(18, 1298453651)) ? -2075357194 : 1195047242) {
                                 case -2075357194:
                                    var8 = (185776664 ^ -185776648) + ((185776664 & -185776648) << 1);
                                    switch (219968922) {
                                       case 219968922:
                                          break label548;
                                       default:
                                          throw null;
                                    }
                                 case 1195047242:
                                    break label548;
                                 default:
                                    throw null;
                              }
                           case 252479850:
                              switch (var1.equals(_str_ef34a7(17, -751931665)) ? -660060809 : 1213748294) {
                                 case -660060809:
                                    var8 = (40162749 ^ -40162734) + ((40162749 & -40162734) << 1);
                                    switch (863466573) {
                                       case 863466573:
                                          break label548;
                                       default:
                                          throw null;
                                    }
                                 case 1213748294:
                                    break label548;
                                 default:
                                    throw null;
                              }
                           case 325959685:
                              switch (var1.equals(_str_ef34a7(25, 568911913)) ? -705913307 : 662407956) {
                                 case -705913307:
                                    var8 = -256490209 + 256490232;
                                    switch (-1329055541) {
                                       case -1329055541:
                                          break label548;
                                       default:
                                          throw null;
                                    }
                                 case 662407956:
                                    break label548;
                                 default:
                                    throw null;
                              }
                           case 381425086:
                              switch (var1.equals(_str_ef34a7(9, -579691089)) ? -548493735 : -1875496551) {
                                 case -1875496551:
                                    break label548;
                                 case -548493735:
                                    var8 = -173855889 + 173855896;
                                    switch (1145040748) {
                                       case 1145040748:
                                          break label548;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case 512691022:
                              switch (var1.equals(_str_ef34a7(28, 479484943)) ? 367128481 : -1096551186) {
                                 case -1096551186:
                                    break label548;
                                 case 367128481:
                                    var8 = (209407105 ^ -209407079) + ((209407105 & -209407079) << 1);
                                    switch (292191243) {
                                       case 292191243:
                                          break label548;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case 549057345:
                              switch (var1.equals(_str_ef34a7(2, 1861000082)) ? -1771994953 : -196646860) {
                                 case -1771994953:
                                    var8 = (56000091 ^ -56000091) + ((56000091 & -56000091) << 1);
                                    switch (-1696685141) {
                                       case -1696685141:
                                          break label548;
                                       default:
                                          throw null;
                                    }
                                 case -196646860:
                                    break label548;
                                 default:
                                    throw null;
                              }
                           case 549240291:
                              switch (var1.equals(_str_ef34a7(5, 1167610872)) ? -1527144200 : 11435097) {
                                 case -1527144200:
                                    var8 = -1036640145 ^ -1036640148;
                                    switch (-263096779) {
                                       case -263096779:
                                          break label548;
                                       default:
                                          throw null;
                                    }
                                 case 11435097:
                                    break label548;
                                 default:
                                    throw null;
                              }
                           case 726466383:
                              switch (var1.equals(_str_ef34a7(19, -325278975)) ? 1099073758 : 1894265931) {
                                 case 1099073758:
                                    var8 = -202909581 + 202909598;
                                    switch (1120499127) {
                                       case 1120499127:
                                          break label548;
                                       default:
                                          throw null;
                                    }
                                 case 1894265931:
                                    break label548;
                                 default:
                                    throw null;
                              }
                           case 875882336:
                              switch (var1.equals(_str_ef34a7(27, -44318164)) ? -1386459687 : 1014881123) {
                                 case -1386459687:
                                    var8 = -260087941 + 260087966;
                                    switch (555290033) {
                                       case 555290033:
                                          break label548;
                                       default:
                                          throw null;
                                    }
                                 case 1014881123:
                                    break label548;
                                 default:
                                    throw null;
                              }
                           case 1202745997:
                              switch (var1.equals(_str_ef34a7(31, 2050342736)) ? -950242811 : 643224550) {
                                 case -950242811:
                                    var8 = -176603866 + 176603895;
                                 case 643224550:
                                    break label548;
                                 default:
                                    throw null;
                              }
                           case 1398087244:
                              switch (var1.equals(_str_ef34a7(10, 2091414061)) ? -365574281 : 148754260) {
                                 case -365574281:
                                    var8 = 1057582080 ^ 1057582088;
                                    switch (-616692284) {
                                       case -616692284:
                                          break label548;
                                       default:
                                          throw null;
                                    }
                                 case 148754260:
                                    break label548;
                                 default:
                                    throw null;
                              }
                           case 1593023068:
                              switch (var1.equals(_str_ef34a7(14, -175456100)) ? 429110977 : 2107110282) {
                                 case 429110977:
                                    var8 = (82028826 ^ -82028814) + ((82028826 & -82028814) << 1);
                                    switch (-1700758948) {
                                       case -1700758948:
                                          break;
                                       default:
                                          throw null;
                                    }
                                 case 2107110282:
                                    break;
                                 default:
                                    throw null;
                              }
                        }
                        return switch (var8) {
                           case 0 -> {
                              yield _jvm_bridge_49(var4);
                              switch (-1263281211) {
                                 case -1263281211:
                                 default:
                                    throw null;
                              }
                           }
                           case 1 -> {
                              yield _jvm_bridge_50(var4);
                              switch (1301333202) {
                                 case 1301333202:
                                 default:
                                    throw null;
                              }
                           }
                           case 2 -> {
                              yield _jvm_bridge_51(var4);
                              switch (-1577657558) {
                                 case -1577657558:
                                 default:
                                    throw null;
                              }
                           }
                           case 3 -> {
                              yield _jvm_bridge_52(var4);
                              switch (-334322051) {
                                 case -334322051:
                                 default:
                                    throw null;
                              }
                           }
                           case 4 -> {
                              yield _jvm_bridge_53(var4);
                              switch (-64634174) {
                                 case -64634174:
                                 default:
                                    throw null;
                              }
                           }
                           case 5 -> {
                              yield _jvm_bridge_54(var4);
                              switch (1394742193) {
                                 case 1394742193:
                                 default:
                                    throw null;
                              }
                           }
                           case 6 -> {
                              yield _jvm_bridge_55(var4);
                              switch (-2391017) {
                                 case -2391017:
                                 default:
                                    throw null;
                              }
                           }
                           case 7 -> {
                              yield _jvm_bridge_56(var4);
                              switch (1603442921) {
                                 case 1603442921:
                                 default:
                                    throw null;
                              }
                           }
                           case 8 -> {
                              yield _jvm_bridge_57(var4);
                              switch (761365903) {
                                 case 761365903:
                                 default:
                                    throw null;
                              }
                           }
                           case 9 -> {
                              yield _jvm_bridge_58(var4);
                              switch (-1052560217) {
                                 case -1052560217:
                                 default:
                                    throw null;
                              }
                           }
                           case 10 -> {
                              yield _jvm_bridge_59(var4);
                              switch (-1765173816) {
                                 case -1765173816:
                                 default:
                                    throw null;
                              }
                           }
                           case 11 -> {
                              yield _jvm_bridge_61(_jvm_bridge_60(var4));
                              switch (1664561050) {
                                 case 1664561050:
                                 default:
                                    throw null;
                              }
                           }
                           case 12 -> {
                              yield _jvm_bridge_63(_jvm_bridge_62(var4));
                              switch (374014029) {
                                 case 374014029:
                                 default:
                                    throw null;
                              }
                           }
                           case 13 -> {
                              yield _jvm_bridge_65(_jvm_bridge_64(var4));
                              switch (-1803861929) {
                                 case -1803861929:
                                 default:
                                    throw null;
                              }
                           }
                           case 14 -> {
                              yield _jvm_bridge_67(_jvm_bridge_66(var4));
                              switch (2067707389) {
                                 case 2067707389:
                                 default:
                                    throw null;
                              }
                           }
                           case 15 -> {
                              yield _jvm_bridge_69(_jvm_bridge_68(var4));
                              switch (1064160753) {
                                 case 1064160753:
                                 default:
                                    throw null;
                              }
                           }
                           case 16 -> {
                              yield _jvm_bridge_70(var4);
                              switch (-1656475874) {
                                 case -1656475874:
                                 default:
                                    throw null;
                              }
                           }
                           case 17 -> {
                              yield _jvm_bridge_73(_jvm_bridge_71(this.themes), _str_ef34a7(32, -1804739352), _jvm_bridge_72(var4));
                              switch (2051999232) {
                                 case 2051999232:
                                 default:
                                    throw null;
                              }
                           }
                           case 18 -> {
                              yield _jvm_bridge_74(var4);
                              switch (-1445906503) {
                                 case -1445906503:
                                 default:
                                    throw null;
                              }
                           }
                           case 19 -> {
                              yield String.valueOf(var2);
                              switch (-357761962) {
                                 case -357761962:
                                 default:
                                    throw null;
                              }
                           }
                           case 20 -> {
                              yield _jvm_bridge_75(var4);
                              switch (-376810509) {
                                 case -376810509:
                                 default:
                                    throw null;
                              }
                           }
                           case 21 -> {
                              yield _jvm_bridge_76(var4);
                              switch (-1614618998) {
                                 case -1614618998:
                                 default:
                                    throw null;
                              }
                           }
                           case 22 -> {
                              yield _jvm_bridge_77(var4);
                              switch (-950184887) {
                                 case -950184887:
                                 default:
                                    throw null;
                              }
                           }
                           case 23 -> {
                              yield _jvm_bridge_78(var4);
                              switch (-2048960717) {
                                 case -2048960717:
                                 default:
                                    throw null;
                              }
                           }
                           case 24 -> {
                              yield _jvm_bridge_79(var4);
                              switch (-767639058) {
                                 case -767639058:
                                 default:
                                    throw null;
                              }
                           }
                           case 25 -> {
                              yield _jvm_bridge_80(var4);
                              switch (736377528) {
                                 case 736377528:
                                 default:
                                    throw null;
                              }
                           }
                           case 26 -> {
                              yield _jvm_bridge_81(var4);
                              switch (1492928010) {
                                 case 1492928010:
                                 default:
                                    throw null;
                              }
                           }
                           case 27 -> {
                              yield _jvm_bridge_82(var4);
                              switch (-388739134) {
                                 case -388739134:
                                 default:
                                    throw null;
                              }
                           }
                           case 28 -> {
                              yield _jvm_bridge_83(var4);
                              switch (128474129) {
                                 case 128474129:
                                 default:
                                    throw null;
                              }
                           }
                           case 29 -> {
                              yield _jvm_bridge_84(var4);
                              switch (895295676) {
                                 case 895295676:
                                 default:
                                    throw null;
                              }
                           }
                           default -> null;
                        };
                     case 1459382880:
                        return var6;
                     default:
                        throw null;
                  }
               case 1857738611:
                  return var5;
               default:
                  throw null;
            }
         case 1215324495:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_29(ThemeSpec var0) {
      switch ((9899 * 9900 & 1) != 0 ? 1103818314 : -936471417) {
         case -936471417:
            Iterator var1 = List.of(_jvm_bridge_85(var0), _jvm_bridge_86(var0), _jvm_bridge_87(var0)).iterator();

            while (true) {
               switch (var1.hasNext() ? 1196400624 : 1449828533) {
                  case 1196400624:
                     String var2 = (String)var1.next();
                     switch (!var2.equalsIgnoreCase(_jvm_bridge_88(var0)) ? 272875469 : -202559424) {
                        case 272875469:
                           switch (!var2.equalsIgnoreCase(_jvm_bridge_89(var0)) ? -1706336334 : -383873508) {
                              case -1706336334:
                                 return var2;
                              case -383873508:
                                 break;
                              default:
                                 throw null;
                           }
                        case -202559424:
                           switch (-1550609053) {
                              case -1550609053:
                                 continue;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  case 1449828533:
                     return _jvm_bridge_90(var0);
                  default:
                     throw null;
               }
            }
         case 1103818314:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_30(String var1, int var2, int var3) {
      switch ((7613 * 7614 & 1) != 0 ? -803885212 : 1628724481) {
         case -803885212:
            throw null;
         case 1628724481:
            String var4 = _jvm_bridge_91(this.values, var1, var2);

            return switch (var4 == null ? 1544846749 : -1103030918) {
               case -1103030918 -> _jvm_bridge_92(this, var4, var2, null, var3);
               case 1544846749 -> {
                  yield null;
                  switch (784717834) {
                     case 784717834:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
         default:
            throw null;
      }
   }

   private String _native_api_31(String var1, int var2, Function<String, String> var3, int var4) {
      switch ((3230 * 3231 & 1) != 0 ? -966727938 : 1091498147) {
         case -966727938:
            throw null;
         case 1091498147:
            switch (var1.indexOf((19098286 ^ -19098163) + ((19098286 & -19098163) << 1)) < 0 ? -2046452711 : 1318110767) {
               case -2046452711:
                  return var1;
               case 1318110767:
                  StringBuilder var5 = new StringBuilder(var1.length());
                  int var6 = -251890010 + 251890010;

                  while (true) {
                     switch (var6 < var1.length() ? 654637808 : -1252404740) {
                        case 654637808:
                           int var7 = var1.indexOf((239970232 ^ -239970109) + ((239970232 & -239970109) << 1), var6);

                           int var10000 = switch (var7 < 0 ? -1277279049 : -1703467953) {
                              case -1703467953 -> var1.indexOf((71139985 ^ -71139860) + ((71139985 & -71139860) << 1), var7);
                              case -1277279049 -> {
                                 yield 2147139865 ^ -2147139866;
                                 switch (819837169) {
                                    case 819837169:
                                    default:
                                       throw null;
                                 }
                              }
                              default -> throw null;
                           };

                           int var8 = var10000;
                           switch (var8 < 0 ? 1086805959 : 486812032) {
                              case 486812032:
                                 var5.append(var1, var6, var7);
                                 String var9 = var1.substring(var7 + -144111328 + 144111329, var8);
                                 String var10 = _jvm_bridge_93(this, var9, var2, var3, var4);

                                 String var10001 = switch (var10 == null ? -1606853143 : 1836604295) {
                                    case -1606853143 -> {
                                       yield var1.substring(var7, var8 + -42165074 + 42165075);
                                       switch (-1163689820) {
                                          case -1163689820:
                                          default:
                                             throw null;
                                       }
                                    }
                                    case 1836604295 -> var10;
                                    default -> throw null;
                                 };

                                 var5.append(var10001);
                                 var6 = var8 + -55458016 + 55458017;
                                 switch (-115475122) {
                                    case -115475122:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              case 1086805959:
                                 var5.append(var1, var6, var1.length());
                                 switch (1338522666) {
                                    case 1338522666:
                                       return var5.toString();
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        case -1252404740:
                           return var5.toString();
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
   }

   private String _native_api_32(String var1, int var2, Function<String, String> var3, int var4) {
      switch ((7588 * 7589 & 1) != 0 ? 314672466 : 636794226) {
         case 314672466:
            throw null;
         case 636794226:
            switch (var4 >= -18325160 + 18325168 ? 1433314324 : 1606455462) {
               case 1433314324:
                  return null;
               case 1606455462:
                  switch (var3 instanceof ExplicitParameters ? 1112037655 : 52000829) {
                     case 1112037655:
                        String var5 = (String)var3.apply(var1);
                        switch (var5 != null ? -1645439267 : -1744411575) {
                           case -1744411575:
                              break;
                           case -1645439267:
                              return var5;
                           default:
                              throw null;
                        }
                     case 52000829:
                        String var6 = _jvm_bridge_94(this, var1, var2, var4);
                        switch (var6 != null ? -1415652955 : 2116611811) {
                           case -1415652955:
                              return var6;
                           case 2116611811:
                              return switch (var3 == null ? 122571297 : -2010276318) {
                                 case -2010276318 -> (String)var3.apply(var1);
                                 case 122571297 -> {
                                    yield null;
                                    switch (-977584353) {
                                       case -977584353:
                                       default:
                                          throw null;
                                    }
                                 }
                                 default -> throw null;
                              };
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

   private String _native_api_33(String var1, int var2, int var3) {
      switch ((9214 * 9215 & 1) != 0 ? 1794912302 : 2143304537) {
         case 1794912302:
            throw null;
         case 2143304537:
            int var4 = var1.indexOf(1794842168 ^ 1794842180);

            String var5 = (switch (var4 < 0 ? -478008886 : 1964631594) {
               case -478008886 -> {
                  yield var1;
                  switch (-328996477) {
                     case -328996477:
                     default:
                        throw null;
                  }
               }
               case 1964631594 -> var1.substring(-16415388 + 16415388, var4);
               default -> throw null;
            }).toLowerCase(Locale.ROOT);
            switch (!_jvm_bridge_95().matcher(var5).matches() ? -542080196 : -271974948) {
               case -542080196:
                  return null;
               case -271974948:
                  String var10001;
                  label35:
                  switch (var4 < 0 ? 1205003046 : 1677900759) {
                     case 1205003046:
                        var10001 = "";
                        switch (-381593636) {
                           case -381593636:
                              break label35;
                           default:
                              throw null;
                        }
                     case 1677900759:
                        String var7 = var1.substring(var4 + (221150346 ^ -221150345) + ((221150346 & -221150345) << 1)).toLowerCase(Locale.ROOT);
                        var10001 = new String(new char[]{(char)('걧' ^ '갸'), (char)(4585 ^ 4486), (char)('츲' ^ '칀'), (char)(26406 ^ 26489)}) + var7;
                        break;
                     default:
                        throw null;
                  }

                  String var8 = var10001;
                  String var6 = new String(
                        new char[]{(char)('鋭' ^ '銙'), (char)(8892 ^ 8916), (char)(13611 ^ 13646), (char)(5879 ^ 5786), (char)('옭' ^ '왈'), (char)('麟' ^ '黀')}
                     )
                     + var5
                     + var8;
                  return _jvm_bridge_96(this, var6, var2, var3 + -256240753 + 256240754);
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static String _native_api_34(ArrayList var0, String var1) {
      switch ((5630 * 5631 & 1) != 0 ? 487194717 : -656837418) {
         case -656837418:
            switch (!var0.contains(var1) ? 1558406301 : 736490394) {
               case 1558406301:
                  var0.add(var1);
               case 736490394:
                  return "";
               default:
                  throw null;
            }
         case 487194717:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_35(String var1, List var2, List var3, String var4) {
      switch ((5866 * 5867 & 1) != 0 ? -395204363 : -249047651) {
         case -395204363:
            throw null;
         case -249047651:
            return _jvm_bridge_97(this, var1, var2, var3, var4);
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_36(ThemePlaceholders var0, String var1, List var2, List var3) {
      return var4 -> this._native_api_35(var1, var2, var3, var4);
   }

   private static Function _jvm_bridge_37(ArrayList var0) {
      return var1 -> _native_api_34(var0, var1);
   }

   private static String _jvm_bridge_38(ThemePlaceholders var0, String var1, int var2, int var3) {
      return var0.resolve(var1, var2, var3);
   }

   private static String _jvm_bridge_39(ValueStore var0, String var1, int var2) {
      return var0.raw(var1, var2);
   }

   private static List _jvm_bridge_40(ThemePlaceholders var0, String var1, int var2) {
      return var0.parameters(var1, var2);
   }

   private static Function _jvm_bridge_41(ThemePlaceholders var0, String var1, List var2, List var3) {
      return _lambda_bridge_15(var0, var1, var2, var3);
   }

   private static String _jvm_bridge_42(ThemePlaceholders var0, String var1, int var2, Function var3) {
      return var0.render(var1, var2, var3);
   }

   private static String _jvm_bridge_43(ThemePlaceholders var0, String var1, int var2, Function var3, int var4) {
      return var0.render(var1, var2, var3, var4);
   }

   private static Function _jvm_bridge_44(ArrayList var0) {
      return _lambda_bridge_16(var0);
   }

   private static String _jvm_bridge_45(ThemePlaceholders var0, String var1, int var2, Function var3) {
      return var0.render(var1, var2, var3);
   }

   private static ThemeSpec _jvm_bridge_46(Themes var0, int var1) {
      return var0.theme(var1);
   }

   private static String _jvm_bridge_47(ThemePlaceholders var0, String var1, int var2, int var3) {
      return var0.stored(var1, var2, var3);
   }

   private static String _jvm_bridge_48(DynamicThemes var0, String var1, int var2) {
      return var0.resolve(var1, var2);
   }

   private static String _jvm_bridge_49(ThemeSpec var0) {
      return var0.name();
   }

   private static String _jvm_bridge_50(ThemeSpec var0) {
      return var0.primary();
   }

   private static String _jvm_bridge_51(ThemeSpec var0) {
      return var0.accent();
   }

   private static String _jvm_bridge_52(ThemeSpec var0) {
      return var0.text();
   }

   private static String _jvm_bridge_53(ThemeSpec var0) {
      return var0.text();
   }

   private static String _jvm_bridge_54(ThemeSpec var0) {
      return var0.danger();
   }

   private static String _jvm_bridge_55(ThemeSpec var0) {
      return var0.success();
   }

   private static String _jvm_bridge_56(ThemeSpec var0) {
      return var0.highlight();
   }

   private static String _jvm_bridge_57(ThemeSpec var0) {
      return hologramHighlight(var0);
   }

   private static String _jvm_bridge_58(ThemeSpec var0) {
      return var0.muted();
   }

   private static String _jvm_bridge_59(ThemeSpec var0) {
      return var0.border();
   }

   private static String _jvm_bridge_60(ThemeSpec var0) {
      return var0.primary();
   }

   private static String _jvm_bridge_61(String var0) {
      return ColorUtil.bare(var0);
   }

   private static String _jvm_bridge_62(ThemeSpec var0) {
      return var0.accent();
   }

   private static String _jvm_bridge_63(String var0) {
      return ColorUtil.bare(var0);
   }

   private static String _jvm_bridge_64(ThemeSpec var0) {
      return var0.danger();
   }

   private static String _jvm_bridge_65(String var0) {
      return TextUtil.legacyColor(var0);
   }

   private static String _jvm_bridge_66(ThemeSpec var0) {
      return var0.text();
   }

   private static String _jvm_bridge_67(String var0) {
      return TextUtil.legacyColor(var0);
   }

   private static String _jvm_bridge_68(ThemeSpec var0) {
      return var0.highlight();
   }

   private static String _jvm_bridge_69(String var0) {
      return TextUtil.legacyColor(var0);
   }

   private static String _jvm_bridge_70(ThemeSpec var0) {
      return var0.title();
   }

   private static String _jvm_bridge_71(Themes var0) {
      return var0.visualTitle();
   }

   private static String _jvm_bridge_72(ThemeSpec var0) {
      return var0.title();
   }

   private static String _jvm_bridge_73(String var0, String var1, String var2) {
      return PlaceholderUtil.apply(var0, var1, var2);
   }

   private static String _jvm_bridge_74(ThemeSpec var0) {
      return var0.nameDisplay();
   }

   private static String _jvm_bridge_75(ThemeSpec var0) {
      return var0.iconMaterial();
   }

   private static String _jvm_bridge_76(ThemeSpec var0) {
      return var0.outerMaterial();
   }

   private static String _jvm_bridge_77(ThemeSpec var0) {
      return var0.innerMaterial();
   }

   private static String _jvm_bridge_78(ThemeSpec var0) {
      return var0.outerName();
   }

   private static String _jvm_bridge_79(ThemeSpec var0) {
      return var0.innerName();
   }

   private static String _jvm_bridge_80(ThemeSpec var0) {
      return var0.confirmName();
   }

   private static String _jvm_bridge_81(ThemeSpec var0) {
      return var0.airdropHeader();
   }

   private static String _jvm_bridge_82(ThemeSpec var0) {
      return var0.altarHeader();
   }

   private static String _jvm_bridge_83(ThemeSpec var0) {
      return var0.altarFooter();
   }

   private static String _jvm_bridge_84(ThemeSpec var0) {
      return var0.beaconHeader();
   }

   private static String _jvm_bridge_85(ThemeSpec var0) {
      return var0.highlight();
   }

   private static String _jvm_bridge_86(ThemeSpec var0) {
      return var0.border();
   }

   private static String _jvm_bridge_87(ThemeSpec var0) {
      return var0.text();
   }

   private static String _jvm_bridge_88(ThemeSpec var0) {
      return var0.primary();
   }

   private static String _jvm_bridge_89(ThemeSpec var0) {
      return var0.accent();
   }

   private static String _jvm_bridge_90(ThemeSpec var0) {
      return var0.highlight();
   }

   private static String _jvm_bridge_91(ValueStore var0, String var1, int var2) {
      return var0.raw(var1, var2);
   }

   private static String _jvm_bridge_92(ThemePlaceholders var0, String var1, int var2, Function var3, int var4) {
      return var0.render(var1, var2, var3, var4);
   }

   private static String _jvm_bridge_93(ThemePlaceholders var0, String var1, int var2, Function var3, int var4) {
      return var0.token(var1, var2, var3, var4);
   }

   private static String _jvm_bridge_94(ThemePlaceholders var0, String var1, int var2, int var3) {
      return var0.themeToken(var1, var2, var3);
   }

   private static Pattern _jvm_bridge_95() {
      return _f_8db651();
   }

   private static String _jvm_bridge_96(ThemePlaceholders var0, String var1, int var2, int var3) {
      return var0.resolve(var1, var2, var3);
   }

   private static String _jvm_bridge_97(ThemePlaceholders var0, String var1, List var2, List var3, String var4) {
      return var0.argument(var1, var2, var3, var4);
   }
}
