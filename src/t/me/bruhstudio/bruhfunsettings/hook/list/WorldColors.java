package t.me.bruhstudio.bruhfunsettings.hook.list;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.regex.Pattern;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.util.Index;
import net.kyori.adventure.util.RGBLike;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunsettings.theme.ThemePlaceholders;
import t.me.bruhstudio.bruhfunsettings.util.ColorUtil;

final class WorldColors {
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
   private static final Pattern RGB = Pattern.compile(_str_a8885c(1, -683900792));
   private static final Pattern GRADIENT = Pattern.compile(_str_a8885c(2, 1969639337));
   private static final Set<String> ROLES = Set.of(
      _str_a8885c(3, -1817311283),
      _str_a8885c(4, 836151912),
      _str_a8885c(5, 1579056673),
      _str_a8885c(6, -62373969),
      _str_a8885c(7, 445620060),
      _str_a8885c(8, -1196328249)
   );
   private final ThemePlaceholders themes;
   private final Cache<WorldColors.Key, String> colors = CacheBuilder.newBuilder().maximumSize(2048L).expireAfterWrite(5L, TimeUnit.SECONDS).build();
   private static String[] _c_86ce21 = new String[15];
   private static byte[][] _b_a6466b = new byte[15][];

   WorldColors(ThemePlaceholders var1) {
      this.themes = var1;
   }

   @Nullable
   String kolbasa2857694103(String var1, int var2) {
      switch ((4173 * 4174 & 1) != 0 ? -2142934748 : -1275853556) {
         case -2142934748:
            throw null;
         case -1275853556:
            int var3 = var1.lastIndexOf((146059722 ^ -146059627) + ((146059722 & -146059627) << 1));
            switch (var3 < (219085917 ^ -219085916) + ((219085917 & -219085916) << 1) ? -133127361 : -540532956) {
               case -540532956:
                  String var4 = var1.substring(var3 + -240730575 + 240730576);
                  switch (!_jvm_bridge_16().matcher(var4).matches() ? 1372722069 : -670690346) {
                     case 1372722069:
                        switch (!var4.equals(new String(new char[]{(char)('븮' ^ '빛')})) ? 288623490 : 1981998836) {
                           case 288623490:
                              return null;
                           case 1981998836:
                              break;
                           default:
                              throw null;
                        }
                     case -670690346:
                        switch (var2 == (43130081 ^ -43130080) + ((43130081 & -43130080) << 1) ? 44328898 : -1097721534) {
                           case -1097721534:
                              WorldColors.Key var5 = new WorldColors.Key(var1, var2);
                              return (String)this.colors.asMap().computeIfAbsent(var5, _jvm_bridge_17(this, var1, var3, var2));
                           case 44328898:
                              return switch (var4.equals(new String(new char[]{(char)('蟬' ^ '螙')})) ? 1886827377 : 2028437094) {
                                 case 1886827377 -> {
                                    yield new String(new char[]{(char)(20127 ^ 20153), (char)('풥' ^ '퓐')});
                                    switch (583137580) {
                                       case 583137580:
                                       default:
                                          throw null;
                                    }
                                 }
                                 case 2028437094 -> new String(new char[]{(char)('ꐁ' ^ 'ꐧ'), (char)('ꬖ' ^ 'ꬵ')}) + var4;
                                 default -> throw null;
                              };
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case -133127361:
                  return null;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   @Nullable
   private String kolbasa1790526348(String var1, int var2) {
      switch ((8680 * 8681 & 1) != 0 ? 127412632 : 159110166) {
         case 127412632:
            throw null;
         case 159110166:
            switch (_jvm_bridge_18().contains(var1) ? 1322851347 : 42522161) {
               case 42522161:
                  switch (!_jvm_bridge_20().matcher(var1).matches() ? -522349104 : 1435306216) {
                     case -522349104:
                        return null;
                     case 1435306216:
                        float var3 = (float)Integer.parseInt(var1.substring(2073948652 ^ 2073948653)) / 100.0F;
                        TextColor var4 = _jvm_bridge_21(
                           this,
                           new String(
                              new char[]{
                                 (char)('\ud8db' ^ '\ud8ab'),
                                 (char)('鉄' ^ '鈶'),
                                 (char)(5308 ^ 5333),
                                 (char)(27856 ^ 27837),
                                 (char)('ꖥ' ^ 'ꗄ'),
                                 (char)('\ud99b' ^ '\ud9e9'),
                                 (char)('鄘' ^ '酡')
                              }
                           ),
                           var2
                        );
                        TextColor var5 = _jvm_bridge_22(
                           this,
                           new String(
                              new char[]{
                                 (char)('麱' ^ '黐'),
                                 (char)('ꄴ' ^ 'ꅗ'),
                                 (char)(5042 ^ 5073),
                                 (char)('\ueb92' ^ '\uebf7'),
                                 (char)(13682 ^ 13596),
                                 (char)('땥' ^ '딑')
                              }
                           ),
                           var2
                        );
                        TextColor var6 = _jvm_bridge_23(
                           this,
                           new String(
                              new char[]{
                                 (char)('鵿' ^ '鴗'),
                                 (char)('\udad5' ^ '\udaba'),
                                 (char)('꺮' ^ '껂'),
                                 (char)('\udf62' ^ '\udf0d'),
                                 (char)(29004 ^ 28971),
                                 (char)(6781 ^ 6671),
                                 (char)(30785 ^ 30752),
                                 (char)('ꌦ' ^ 'ꍋ'),
                                 (char)('ꔲ' ^ 'ꕭ'),
                                 (char)(6756 ^ 6668),
                                 (char)(26248 ^ 26337),
                                 (char)(17811 ^ 17908),
                                 (char)('鞖' ^ '韾'),
                                 (char)(21613 ^ 21505),
                                 (char)('輪' ^ '轃'),
                                 (char)('\uab6d' ^ 'ꬊ'),
                                 (char)(29779 ^ 29755),
                                 (char)('솫' ^ '쇟')
                              }
                           ),
                           var2
                        );

                        TextColor var7 = switch (var3 <= 0.5F ? -160924101 : -502986278) {
                           case -502986278 -> _jvm_bridge_25(var3 * 2.0F - 1.0F, var5, var6);
                           case -160924101 -> {
                              yield _jvm_bridge_24(var3 * 2.0F, var4, var5);
                              switch (-1936687392) {
                                 case -1936687392:
                                 default:
                                    throw null;
                              }
                           }
                           default -> throw null;
                        };
                        String var9 = var7.asHexString();
                        return _str_a8885c(0, 1225485693) + var9;
                     default:
                        throw null;
                  }
               case 1322851347:
                  String var8 = _jvm_bridge_19(this, var1, var2).asHexString();
                  return new String(new char[]{(char)('ꬍ' ^ 'ꬫ')}) + var8;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private TextColor color(String var1, int var2) {
      return this._native_api_15(var1, var2);
   }

   private String kolbasa4536971028(String var1, int var2, int var3, WorldColors.Key var4) {
      switch ((7135 * 7136 & 1) != 0 ? 70381342 : -511959409) {
         case -511959409:
            return _jvm_bridge_26(this, var1.substring(-1635923103 ^ -1635923103, var2), var3);
         case 70381342:
            throw null;
         default:
            throw null;
      }
   }

   static {
      _str_chunk_0();
      _sec_ccae3f();
   }

   private static Function _lambda_bridge_6(WorldColors var0, String var1, int var2, int var3) {
      switch ((2007 * 2008 & 1) != 0 ? 2007989468 : 1729738334) {
         case 1729738334:
            return _jvm_bridge_27(var0, var1, var2, var3);
         case 2007989468:
            throw null;
         default:
            throw null;
      }
   }

   private static void _sec_ccae3f() {
   }

   private static Pattern _f_c29001() {
      return RGB;
   }

   private static Set _f_7cd1de() {
      return ROLES;
   }

   private static Pattern _f_b8fdcd() {
      return GRADIENT;
   }

   private static String _str_a8885c(int var0, int var1) {
      String var2 = _c_86ce21[var0];
      switch (var2 != null ? 27741952 : 869834202) {
         case 27741952:
            return var2;
         case 869834202:
            byte[] var3 = _b_a6466b[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               120,
               -59,
               -87,
               -95,
               -86,
               -126,
               -60,
               68,
               85,
               -55,
               56,
               56,
               -27,
               40,
               -98,
               68,
               33,
               64,
               73,
               -34,
               -90,
               44,
               68,
               -36,
               -90,
               31,
               79,
               -121,
               -120,
               8,
               9,
               -103
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -860331831 : 331910096) {
                  case -860331831:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1085777713) {
                        case -1085777713:
                           continue;
                        default:
                           throw null;
                     }
                  case 331910096:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_86ce21[var0] = var7;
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
      _b_a6466b[0] = new byte[]{35};
      _b_a6466b[1] = new byte[]{-85, 117, -72, 79, 67, 47, -98, -50, -90, 127, 121};
      _b_a6466b[2] = new byte[]{-74, -94, -16, -18, 50, -3, -110, 77, -89, -74, 115, 116, 17, 28, -55, 29, -70, 114, 6};
      _b_a6466b[3] = new byte[]{-59, -80, 110, 95, 6, -9, 19};
      _b_a6466b[4] = new byte[]{113, 12, 28, -11, -84, 92};
      _b_a6466b[5] = new byte[]{49, -46, -48, -105, -25, -107, -67, 114, 0};
      _b_a6466b[6] = new byte[]{-93, -97, -103, 41};
      _b_a6466b[7] = new byte[]{87, 47, 69, -40, -109, 110, 56};
      _b_a6466b[8] = new byte[]{-46, -54, 108, 124, 9};
      _b_a6466b[9] = new byte[]{40, -22, 54, 2, -71, -72, 80, -21, 74, -67, -86, -102, -17, 22};
      _b_a6466b[10] = new byte[]{78, 87, -4, -81, -124, 20, -59, 74, 99, 78, 124, 56, -49, -78, -53, 90, 89, -43, 9, -48, -110, -86, 23, -34};
      _b_a6466b[11] = new byte[]{110, -66, -79, 81, -1, -21, -54, -74, 30};
      _b_a6466b[12] = new byte[]{103, -26, 94, -25, -6, -84, 48};
      _b_a6466b[13] = new byte[]{115, -11, 17, -127, -75};
      _b_a6466b[14] = new byte[]{67, -70, -39, 39, -111, -4};
   }

   private TextColor _native_api_15(String var1, int var2) {
      switch ((2481 * 2482 & 1) != 0 ? 180716652 : -1452605789) {
         case -1452605789:
            String var3 = _jvm_bridge_29(
               _jvm_bridge_28(
                  this.themes,
                  new String(
                        new char[]{
                           (char)('\uee39' ^ '\uee4d'),
                           (char)(8923 ^ 8883),
                           (char)('ꯂ' ^ 'ꮧ'),
                           (char)('땘' ^ '딵'),
                           (char)(31999 ^ 31898),
                           (char)('\udfd4' ^ '\udf8b')
                        }
                     )
                     + var1,
                  var2
               )
            );
            TextColor var4 = _jvm_bridge_30(var3);
            switch (var4 != null ? -820727921 : -1676959667) {
               case -1676959667:
                  NamedTextColor var5 = (NamedTextColor)_jvm_bridge_31(NamedTextColor.NAMES, var3);

                  return switch (var5 == null ? 322484014 : 1334645470) {
                     case 322484014 -> {
                        yield NamedTextColor.WHITE;
                        switch (1649988537) {
                           case 1649988537:
                           default:
                              throw null;
                        }
                     }
                     case 1334645470 -> var5;
                     default -> throw null;
                  };
               case -820727921:
                  return var4;
               default:
                  throw null;
            }
         case 180716652:
            throw null;
         default:
            throw null;
      }
   }

   private static Pattern _jvm_bridge_16() {
      return _f_c29001();
   }

   private static Function _jvm_bridge_17(WorldColors var0, String var1, int var2, int var3) {
      return _lambda_bridge_6(var0, var1, var2, var3);
   }

   private static Set _jvm_bridge_18() {
      return _f_7cd1de();
   }

   private static TextColor _jvm_bridge_19(WorldColors var0, String var1, int var2) {
      return var0.color(var1, var2);
   }

   private static Pattern _jvm_bridge_20() {
      return _f_b8fdcd();
   }

   private static TextColor _jvm_bridge_21(WorldColors var0, String var1, int var2) {
      return var0.color(var1, var2);
   }

   private static TextColor _jvm_bridge_22(WorldColors var0, String var1, int var2) {
      return var0.color(var1, var2);
   }

   private static TextColor _jvm_bridge_23(WorldColors var0, String var1, int var2) {
      return var0.color(var1, var2);
   }

   private static TextColor _jvm_bridge_24(float var0, RGBLike var1, RGBLike var2) {
      return TextColor.lerp(var0, var1, var2);
   }

   private static TextColor _jvm_bridge_25(float var0, RGBLike var1, RGBLike var2) {
      return TextColor.lerp(var0, var1, var2);
   }

   private static String _jvm_bridge_26(WorldColors var0, String var1, int var2) {
      return var0.kolbasa1790526348(var1, var2);
   }

   private static Function _jvm_bridge_27(WorldColors var0, String var1, int var2, int var3) {
      return var0::kolbasa4536971028;
   }

   private static String _jvm_bridge_28(ThemePlaceholders var0, String var1, int var2) {
      return var0.resolve(var1, var2);
   }

   private static String _jvm_bridge_29(String var0) {
      return ColorUtil.bare(var0);
   }

   private static TextColor _jvm_bridge_30(String var0) {
      return TextColor.fromHexString(var0);
   }

   private static Object _jvm_bridge_31(Index var0, Object var1) {
      return var0.value(var1);
   }

   private static record Key(String spec, int theme) {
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
      private static String[] _c_10efce;
      private static byte[][] _b_fff156;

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

      public String spec() {
         return this._native_api_13();
      }

      public int theme() {
         return this._native_api_14();
      }

      private static void _sec_ec93b8() {
      }

      static {
         _native_clinit_15();
      }

      private static String _str_f96421(int var0, int var1) {
         String var2 = _c_10efce[var0];
         switch (var2 != null ? -450449760 : 2046006693) {
            case -450449760:
               return var2;
            case 2046006693:
               byte[] var3 = _b_fff156[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -50,
                  -95,
                  17,
                  -128,
                  31,
                  118,
                  -15,
                  -114,
                  -58,
                  -107,
                  46,
                  -113,
                  125,
                  119,
                  -46,
                  -84,
                  68,
                  -39,
                  -57,
                  -14,
                  58,
                  125,
                  -123,
                  63,
                  -103,
                  -49,
                  -45,
                  78,
                  79,
                  72,
                  -84,
                  73
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -958234285 : -2088974778) {
                     case -2088974778:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_10efce[var0] = var7;
                        return var7;
                     case -958234285:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-1183434226) {
                           case -1183434226:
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
         _b_fff156[0] = new byte[]{47, 3, 37, -61, -67, -63, -50, -63, 104, 108, 23, -51, -58, -60};
         _b_fff156[1] = new byte[]{-30, 125, 0, 81, 43, -82, -76, 95, -22, 92, 46, 80, 77, -93, -61, 109, 38, 2, -61, 35, 20, -75, -110, -30};
         _b_fff156[2] = new byte[]{-112, -127, 94, -17, 2, 68, -88, -29, -59};
         _b_fff156[3] = new byte[]{-29, -30, -125, 25, 125, 56, 96};
         _b_fff156[4] = new byte[]{70, -2, -3, -65, -125};
         _b_fff156[5] = new byte[]{13, -59, 34, -39, -36, 19};
      }

      private String _native_api_10() {
         switch ((5765 * 5766 & 1) != 0 ? 608424651 : 269212415) {
            case 269212415:
               return _jvm_bridge_16(this);
            case 608424651:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_11() {
         switch ((8269 * 8270 & 1) != 0 ? 831190878 : 2142258495) {
            case 831190878:
               throw null;
            case 2142258495:
               return _jvm_bridge_17(this);
            default:
               throw null;
         }
      }

      private boolean _native_api_12(Object var1) {
         switch ((6462 * 6463 & 1) != 0 ? -1330897488 : -741422990) {
            case -1330897488:
               throw null;
            case -741422990:
               return _jvm_bridge_18(this, var1);
            default:
               throw null;
         }
      }

      private String _native_api_13() {
         switch ((2297 * 2298 & 1) != 0 ? -1454491469 : 1334494772) {
            case -1454491469:
               throw null;
            case 1334494772:
               return this.spec;
            default:
               throw null;
         }
      }

      private int _native_api_14() {
         switch ((6273 * 6274 & 1) != 0 ? 73619774 : 463649644) {
            case 73619774:
               throw null;
            case 463649644:
               return this.theme;
            default:
               throw null;
         }
      }

      private static void _native_clinit_15() {
         _c_10efce = new String[6];
         _b_fff156 = new byte[6][];
         _str_chunk_0();
         _sec_ec93b8();
      }

      private static String _jvm_bridge_16(WorldColors.Key var0) {
         return ("WorldColors.Key[spec=" + (var0).spec() + ", theme=" + (var0).theme() + "]");
      }

      private static int _jvm_bridge_17(WorldColors.Key var0) {
         return java.util.Objects.hash((var0).spec(), (var0).theme());
      }

      private static boolean _jvm_bridge_18(WorldColors.Key var0, Object var1) {
         return ((var1) instanceof WorldColors.Key _o && java.util.Objects.equals((var0).spec(), _o.spec()) && java.util.Objects.equals((var0).theme(), _o.theme()));
      }
   }
}
