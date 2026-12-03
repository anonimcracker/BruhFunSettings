package t.me.bruhstudio.bruhfunsettings.util;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;
import java.util.function.ToIntFunction;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.kyori.adventure.text.format.TextColor;
import org.bukkit.Color;
import org.jetbrains.annotations.Nullable;

public final class ColorUtil {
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
   private static final Pattern HEX = Pattern.compile(_str_394d4d(1, -570130907));
   private static String[] _c_e8feec = new String[8];
   private static byte[][] _b_70d635 = new byte[8][];

   public static String tag(@Nullable String var0) {
      return _native_api_18(var0);
   }

   public static String bare(@Nullable String var0) {
      return _native_api_19(var0);
   }

   public static String gradient(String... var0) {
      return _native_api_20(var0);
   }

   public static int rgb(@Nullable String var0, int var1) {
      return _native_api_21(var0, var1);
   }

   @Nullable
   public static int[] rgbs(@Nullable List<String> var0) {
      return _native_api_22(var0);
   }

   @Nullable
   public static Color color(@Nullable String var0) {
      return _native_api_23(var0);
   }

   @Nullable
   private static TextColor hex(@Nullable String var0) {
      return _native_api_24(var0);
   }

   private static int channel(String var0) {
      return _native_api_25(var0);
   }

   private ColorUtil() {
      throw new UnsupportedOperationException(_str_394d4d(0, 1077242688));
   }

   static {
      _str_chunk_0();
      _sec_8194ba();
   }

   private static ToIntFunction _lambda_bridge_11() {
      return _jvm_bridge_27();
   }

   private static void _sec_8194ba() {
   }

   private static Pattern _f_ba03f2() {
      return HEX;
   }

   private static String _str_394d4d(int var0, int var1) {
      String var2 = _c_e8feec[var0];
      switch (var2 != null ? -2031891971 : 2137459326) {
         case -2031891971:
            return var2;
         case 2137459326:
            byte[] var3 = _b_70d635[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               65, 83, -9, -8, -3, 90, 39, -67, 34, 124, 2, -17, 76, 60, 8, 113, 56, -88, -52, -66, 23, -123, 38, -11, -49, 37, 56, 40, -58, 112, -28, 15
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -2005940900 : 256662599) {
                  case -2005940900:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-914129566) {
                        case -914129566:
                           continue;
                        default:
                           throw null;
                     }
                  case 256662599:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_e8feec[var0] = var7;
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
      _b_70d635[0] = new byte[]{
         85,
         80,
         -85,
         -53,
         -99,
         88,
         97,
         -35,
         3,
         55,
         66,
         -37,
         101,
         59,
         84,
         69,
         1,
         -29,
         -102,
         -110,
         54,
         -99,
         96,
         -107,
         -18,
         32,
         105,
         72,
         -27,
         122,
         -65,
         33,
         110,
         76,
         -30,
         -38,
         -40,
         17,
         123,
         -109,
         17,
         99,
         86,
         -63,
         120,
         62,
         92,
         69,
         29,
         -89
      };
      _b_70d635[1] = new byte[]{71, 18, -37, 125, -24, 9, 26, 2, 42, 100, 71, 28, 47, 31, 119, -103, 96, -1};
      _b_70d635[2] = new byte[]{-64, -97, -54, -31, 63, -125, 17, -88, -20, -21, 50, -9, -105, -31};
      _b_70d635[3] = new byte[]{-33, 72, 16, 11, 123, 69, -108, 78, -68, 114, -12, 18, -50, 47, -17, -110, -24, -76, 62, 77, -117, -118, -57, 10};
      _b_70d635[4] = new byte[]{-71, 62, 111, -75, 70, 37, -87, -14, -121};
      _b_70d635[5] = new byte[]{1, 121, -79, -54, -14, 125, 98};
      _b_70d635[6] = new byte[]{82, -8, -20, 108, -6};
      _b_70d635[7] = new byte[]{85, -49, 50, -125, -23, -57};
   }

   private static String _native_api_18(String var0) {
      switch ((9630 * 9631 & 1) != 0 ? -1854685707 : -67860976) {
         case -1854685707:
            throw null;
         case -67860976:
            switch (var0 != null ? 931241080 : -171455121) {
               case 931241080:
                  switch (!var0.isBlank() ? 615760142 : 1474338224) {
                     case 615760142:
                        String var1 = var0.trim();
                        switch (var1.startsWith(new String(new char[]{(char)('ꋑ' ^ 'ꋭ')})) ? -958128174 : -1108017028) {
                           case -1108017028:
                              Matcher var2 = _jvm_bridge_28().matcher(var1);

                              return switch (var2.matches() ? 237800369 : -121418442) {
                                 case -121418442 -> new String(new char[]{(char)(8834 ^ 8894)}) + var1 + new String(new char[]{(char)('ퟜ' ^ 'ퟢ')});
                                 case 237800369 -> {
                                    String var3 = var2.group(-59963557 + 59963558).toUpperCase(Locale.ROOT);
                                    yield new String(new char[]{(char)(21265 ^ 21293), (char)('閎' ^ '閭')}) + var3 + new String(new char[]{(char)('뭠' ^ '뭞')});
                                    switch (-902690008) {
                                       case -902690008:
                                       default:
                                          throw null;
                                    }
                                 }
                                 default -> throw null;
                              };
                           case -958128174:
                              return var1;
                           default:
                              throw null;
                        }
                     case 1474338224:
                        break;
                     default:
                        throw null;
                  }
               case -171455121:
                  return "";
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static String _native_api_19(String var0) {
      switch ((7960 * 7961 & 1) != 0 ? -1587126594 : 422303811) {
         case -1587126594:
            throw null;
         case 422303811:
            String var1 = _jvm_bridge_29(var0);

            return switch (var1.isEmpty() ? -442087234 : -443265805) {
               case -443265805 -> var1.substring(-161697436 + 161697437, var1.length() - (-173445300 + 173445301));
               case -442087234 -> {
                  yield "";
                  switch (-1650392789) {
                     case -1650392789:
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

   private static String _native_api_20(String[] var0) {
      switch ((8717 * 8718 & 1) != 0 ? 589237012 : 1887626164) {
         case 589237012:
            throw null;
         case 1887626164:
            StringBuilder var1 = new StringBuilder(
               new String(
                  new char[]{
                     (char)('ꨳ' ^ 'ꨏ'),
                     (char)(5845 ^ 5810),
                     (char)('즧' ^ '징'),
                     (char)('뗊' ^ '떫'),
                     (char)('ꬑ' ^ 'ꭵ'),
                     (char)(26438 ^ 26415),
                     (char)(22097 ^ 22068),
                     (char)('袙' ^ '裷'),
                     (char)('\ue6f8' ^ '\ue68c')
                  }
               )
            );
            String[] var2 = var0;
            int var3 = var0.length;
            int var4 = (56600659 ^ -56600659) + ((56600659 & -56600659) << 1);

            while (true) {
               switch (var4 < var3 ? 402490783 : -78145458) {
                  case -78145458:
                     return var1.append((char)((133927857 ^ -133927795) + ((133927857 & -133927795) << 1))).toString();
                  case 402490783:
                     String var5 = var2[var4];
                     var1.append((char)((158853291 ^ -158853233) + ((158853291 & -158853233) << 1))).append(_jvm_bridge_30(var5));
                     var4++;
                     switch (1944435737) {
                        case 1944435737:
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

   private static int _native_api_21(String var0, int var1) {
      switch ((4671 * 4672 & 1) != 0 ? -372259993 : 1034731808) {
         case -372259993:
            throw null;
         case 1034731808:
            TextColor var2 = _jvm_bridge_31(var0);

            return switch (var2 == null ? -1175951664 : 2058166279) {
               case -1175951664 -> {
                  yield var1;
                  switch (1098152784) {
                     case 1098152784:
                     default:
                        throw null;
                  }
               }
               case 2058166279 -> var2.value();
               default -> throw null;
            };
         default:
            throw null;
      }
   }

   private static int[] _native_api_22(List<String> var0) {
      switch ((9486 * 9487 & 1) != 0 ? 484268852 : -1382615640) {
         case -1382615640:
            return switch (var0 != null ? 1535381621 : 2116405920) {
               case 1535381621 -> {
                  switch (!var0.isEmpty() ? 928583778 : -141172598) {
                     case -141172598:
                        break;
                     case 928583778:
                        yield var0.stream().mapToInt(_jvm_bridge_32()).toArray();
                        switch (429812715) {
                           case 429812715:
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
               case 2116405920 -> null;
               default -> throw null;
            };
         case 484268852:
            throw null;
         default:
            throw null;
      }
   }

   private static Color _native_api_23(String var0) {
      if ((3875 * 3876 & 1) != 0) {
         throw null;
      } else if (var0 != null && !var0.isBlank()) {
         String var1 = var0.trim();
         if (var1.indexOf((265649898 ^ -265649854) + ((265649898 & -265649854) << 1)) < 0) {
            TextColor var5 = _jvm_bridge_33(var1);
            return var5 == null ? null : Color.fromRGB(var5.value());
         } else {
            String[] var2 = var1.split(new String(new char[]{(char)('밣' ^ '및')}));
            if (var2.length != (84939625 ^ -84939622) + ((84939625 & -84939622) << 1)) {
               return null;
            } else {
               try {
                  return Color.fromRGB(
                     _jvm_bridge_34(var2[(72516048 ^ -72516048) + ((72516048 & -72516048) << 1)]),
                     _jvm_bridge_35(var2[776037785 ^ 776037784]),
                     _jvm_bridge_36(var2[-246989758 + 246989760])
                  );
               } catch (NumberFormatException var4) {
                  return null;
               }
            }
         }
      } else {
         return null;
      }
   }

   private static TextColor _native_api_24(String var0) {
      switch ((9457 * 9458 & 1) != 0 ? -867702645 : 411640486) {
         case -867702645:
            throw null;
         case 411640486:
            switch (var0 != null ? -774640870 : -2103334901) {
               case -774640870:
                  switch (!var0.isBlank() ? 1722396834 : -1829836384) {
                     case -1829836384:
                        break;
                     case 1722396834:
                        label99: {
                           String var1 = var0.trim();

                           var1 = switch (!var1.startsWith(new String(new char[]{(char)('봬' ^ '봜'), (char)(16328 ^ 16304)})) ? -1209465932 : 573312877) {
                              case -1209465932 -> {
                                 switch (var1.startsWith(new String(new char[]{(char)('\udacb' ^ '\udafb'), (char)(10785 ^ 10873)})) ? 107719064 : -413391133) {
                                    case -413391133:
                                       switch (var1.startsWith(new String(new char[]{(char)('\ue832' ^ '\ue811')})) ? -1528493914 : -1332896635) {
                                          case -1528493914:
                                             var1 = var1.substring(1630203322 ^ 1630203323);
                                          case -1332896635:
                                             return switch (var1.length() == (-352061124 ^ -352061126) ? -946195947 : 1708678218) {
                                                case -946195947 -> {
                                                   yield _jvm_bridge_37(new String(new char[]{(char)('녟' ^ '논')}) + var1);
                                                   switch (-203768625) {
                                                      case -203768625:
                                                      default:
                                                         throw null;
                                                   }
                                                }
                                                case 1708678218 -> null;
                                                default -> throw null;
                                             };
                                          default:
                                             throw null;
                                       }
                                    case 107719064:
                                       break;
                                    default:
                                       throw null;
                                 }
                              }
                              case 573312877 -> var1.substring(-95269056 + 95269058);
                              default -> throw null;
                           };
                        }
                     default:
                        throw null;
                  }
               case -2103334901:
                  return null;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static int _native_api_25(String var0) {
      switch ((9669 * 9670 & 1) != 0 ? -1846553739 : -1385529119) {
         case -1846553739:
            throw null;
         case -1385529119:
            return Math.max(
               (157376330 ^ -157376330) + ((157376330 & -157376330) << 1),
               Math.min((84824044 ^ -84823789) + ((84824044 & -84823789) << 1), Integer.parseInt(var0.trim()))
            );
         default:
            throw null;
      }
   }

   private static int _native_api_26(String var0) {
      switch ((5804 * 5805 & 1) != 0 ? 1731840176 : 250164254) {
         case 250164254:
            return _jvm_bridge_38(var0, -6549104 + 6549103);
         case 1731840176:
            throw null;
         default:
            throw null;
      }
   }

   private static ToIntFunction _jvm_bridge_27() {
      return var0 -> _native_api_26(var0);
   }

   private static Pattern _jvm_bridge_28() {
      return _f_ba03f2();
   }

   private static String _jvm_bridge_29(String var0) {
      return tag(var0);
   }

   private static String _jvm_bridge_30(String var0) {
      return bare(var0);
   }

   private static TextColor _jvm_bridge_31(String var0) {
      return hex(var0);
   }

   private static ToIntFunction _jvm_bridge_32() {
      return _lambda_bridge_11();
   }

   private static TextColor _jvm_bridge_33(String var0) {
      return hex(var0);
   }

   private static int _jvm_bridge_34(String var0) {
      return channel(var0);
   }

   private static int _jvm_bridge_35(String var0) {
      return channel(var0);
   }

   private static int _jvm_bridge_36(String var0) {
      return channel(var0);
   }

   private static TextColor _jvm_bridge_37(String var0) {
      return TextColor.fromHexString(var0);
   }

   private static int _jvm_bridge_38(String var0, int var1) {
      return rgb(var0, var1);
   }
}
