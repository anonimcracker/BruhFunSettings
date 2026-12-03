package t.me.bruhstudio.bruhfunsettings.util;

import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Locale;
import java.util.Map;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jetbrains.annotations.Nullable;

public final class TimeUtil {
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
   public static final long TICKS_PER_SECOND = 20L;
   private static final Pattern SECONDS = Pattern.compile(_str_1d89f2(1, -1142755300));
   private static final Pattern LIST = Pattern.compile(_str_1d89f2(2, 431765697));
   private static final Pattern PART = Pattern.compile(_str_1d89f2(3, -9186081));
   private static final Map<Character, Duration> UNITS = Map.of(
      'd', Duration.ofDays(1L), 'h', Duration.ofHours(1L), 'm', Duration.ofMinutes(1L), 's', Duration.ofSeconds(1L), 't', Duration.ofMillis(50L)
   );
   private static String[] _c_25bf0a = new String[10];
   private static byte[][] _b_acc33f = new byte[10][];

   @Nullable
   public static Duration parse(@Nullable String var0) {
      return _native_api_22(var0);
   }

   public static boolean valid(@Nullable String var0) {
      return _native_api_23(var0);
   }

   public static long seconds(@Nullable String var0) {
      return _native_api_24(var0);
   }

   public static long seconds(@Nullable String var0, @Nullable Logger var1) {
      return _native_api_25(var0, var1);
   }

   public static long millis(@Nullable String var0) {
      return _native_api_26(var0);
   }

   public static long ticks(@Nullable String var0) {
      return _native_api_27(var0);
   }

   public static long ticks(@Nullable String var0, @Nullable Logger var1) {
      return _native_api_28(var0, var1);
   }

   public static long secondsToTicks(long var0) {
      return _native_api_29(var0);
   }

   public static long minutesToTicks(long var0) {
      return _native_api_30(var0);
   }

   public static long minutesToMillis(long var0) {
      return _native_api_31(var0);
   }

   public static String formatSeconds(long var0) {
      return _native_api_32(var0);
   }

   @Nullable
   private static Duration checked(@Nullable String var0, @Nullable Logger var1) {
      return _native_api_33(var0, var1);
   }

   private static long saturated(long var0, long var2, long var4) {
      return _native_api_34(var0, var2, var4);
   }

   private TimeUtil() {
      throw new UnsupportedOperationException(_str_1d89f2(0, 634783541));
   }

   static {
      _str_chunk_0();
      _sec_b188e3();
   }

   private static void _sec_b188e3() {
   }

   private static Pattern _f_774887() {
      return SECONDS;
   }

   private static Pattern _f_ebf783() {
      return LIST;
   }

   private static Pattern _f_4ec9b7() {
      return PART;
   }

   private static Map _f_19701c() {
      return UNITS;
   }

   private static String _str_1d89f2(int var0, int var1) {
      String var2 = _c_25bf0a[var0];
      switch (var2 != null ? -1181478074 : 65866282) {
         case -1181478074:
            return var2;
         case 65866282:
            byte[] var3 = _b_acc33f[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               2,
               -128,
               19,
               -107,
               19,
               57,
               32,
               -99,
               -21,
               -113,
               -21,
               58,
               -47,
               127,
               -52,
               88,
               -68,
               -81,
               34,
               -60,
               21,
               -84,
               -1,
               17,
               31,
               -115,
               -8,
               88,
               55,
               80,
               -26,
               -26
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -2088425807 : -1772900466) {
                  case -2088425807:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1085015943) {
                        case -1085015943:
                           continue;
                        default:
                           throw null;
                     }
                  case -1772900466:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_25bf0a[var0] = var7;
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
      _b_acc33f[0] = new byte[]{
         99,
         -17,
         -84,
         -61,
         6,
         87,
         -123,
         -104,
         -65,
         -88,
         72,
         107,
         -115,
         20,
         115,
         9,
         -16,
         -120,
         -105,
         -115,
         65,
         -40,
         90,
         20,
         75,
         -28,
         74,
         93,
         97,
         54,
         94,
         -83,
         88,
         -13,
         -27,
         -46,
         67,
         30,
         -97,
         -42,
         -83,
         -4,
         92,
         113,
         -112,
         17,
         123,
         9,
         -20,
         -52
      };
      _b_acc33f[1] = new byte[]{66, 20, -38};
      _b_acc33f[2] = new byte[]{-21, -28, -53, -89, -119, 101, -12, -23, 89, -61, 10, 10, 59};
      _b_acc33f[3] = new byte[]{-11, 8, 4, 65, -27, -59, 8, 6, 92, 54, -21, -79, 83, -126};
      _b_acc33f[4] = new byte[]{96, 126, 124, -83, 50, -46, 68, -87, -58, 42, -119, 3, -23, -112};
      _b_acc33f[5] = new byte[]{105, 99, -89, -50, 96, -34, -64, -58, -128, 121, 78, 111, -90, -108, 120, 19, -103, 75, -125, -97, 124, 91, 77, 70};
      _b_acc33f[6] = new byte[]{105, -74, -5, 112, 59, 29, -34, 122, -35};
      _b_acc33f[7] = new byte[]{79, -5, 37, -122, 17, 79, 21};
      _b_acc33f[8] = new byte[]{78, 126, 31, 32, 75};
      _b_acc33f[9] = new byte[]{108, -49, 65, 87, 125, 119};
   }

   private static Duration _native_api_22(String var0) {
      if ((8418 * 8419 & 1) != 0) {
         throw null;
      } else if (var0 == null) {
         return null;
      } else {
         String var1 = var0.replaceAll(new String(new char[]{(char)(24009 ^ 23957), (char)('ꇃ' ^ 'ꆰ'), (char)('\udcab' ^ '\udc80')}), "")
            .toLowerCase(Locale.ROOT);

         try {
            if (_jvm_bridge_35().matcher(var1).matches()) {
               return Duration.ofSeconds(Long.parseLong(var1));
            } else if (!_jvm_bridge_36().matcher(var1).matches()) {
               return null;
            } else {
               Duration var2 = Duration.ZERO;
               Matcher var3 = _jvm_bridge_37().matcher(var1);

               while (var3.find()) {
                  var2 = var2.plus(
                     ((Duration)_jvm_bridge_38().get(var3.group((84698181 ^ -84698179) + ((84698181 & -84698179) << 1)).charAt(-153659866 ^ -153659866)))
                        .multipliedBy(Long.parseLong(var3.group(1803272269 ^ 1803272268)))
                  );
               }

               return var2;
            }
         } catch (ArithmeticException | NumberFormatException var4) {
            return null;
         }
      }
   }

   private static boolean _native_api_23(String var0) {
      switch ((2389 * 2390 & 1) != 0 ? -1119336181 : -649457624) {
         case -1119336181:
            throw null;
         case -649457624:
            return ((switch (_jvm_bridge_39(var0) != null ? 373058036 : -391604634) {
               case -391604634 -> (181132598 ^ -181132598) + ((181132598 & -181132598) << 1);
               case 373058036 -> {
                  yield -115422536 + 115422537;
                  switch (-265452701) {
                     case -265452701:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }) != 0);
         default:
            throw null;
      }
   }

   private static long _native_api_24(String var0) {
      switch ((3551 * 3552 & 1) != 0 ? 1769758075 : 969887474) {
         case 969887474:
            return _jvm_bridge_40(var0, null);
         case 1769758075:
            throw null;
         default:
            throw null;
      }
   }

   private static long _native_api_25(String var0, Logger var1) {
      switch ((7137 * 7138 & 1) != 0 ? 1102661231 : 969887598) {
         case 969887598:
            Duration var2 = _jvm_bridge_41(var0, var1);

            return switch (var2 == null ? 984204563 : -398661193) {
               case -398661193 -> var2.toSeconds();
               case 984204563 -> {
                  yield 0L;
                  switch (-653919379) {
                     case -653919379:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
         case 1102661231:
            throw null;
         default:
            throw null;
      }
   }

   private static long _native_api_26(String var0) {
      switch ((4860 * 4861 & 1) != 0 ? -584725326 : -398528233) {
         case -584725326:
            throw null;
         case -398528233:
            Duration var1 = _jvm_bridge_42(var0, null);

            return switch (var1 == null ? 1114914752 : 843882996) {
               case 843882996 -> _jvm_bridge_43(var1.toSeconds(), -2857321708836966665L ^ -2857321708836967137L, (long)var1.toMillisPart());
               case 1114914752 -> {
                  yield 0L;
                  switch (-1321089934) {
                     case -1321089934:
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

   private static long _native_api_27(String var0) {
      switch ((2263 * 2264 & 1) != 0 ? 1534210245 : -1217728522) {
         case -1217728522:
            return _jvm_bridge_44(var0, null);
         case 1534210245:
            throw null;
         default:
            throw null;
      }
   }

   private static long _native_api_28(String var0, Logger var1) {
      switch ((6310 * 6311 & 1) != 0 ? -165362390 : -1579571811) {
         case -1579571811:
            Duration var2 = _jvm_bridge_45(var0, var1);

            return switch (var2 == null ? -384289654 : -90099918) {
               case -384289654 -> {
                  yield 0L;
                  switch (529252328) {
                     case 529252328:
                     default:
                        throw null;
                  }
               }
               case -90099918 -> _jvm_bridge_46(
               var2.toSeconds(), 3311756484763070027L ^ 3311756484763070047L, (long)(var2.toMillisPart() / (-85516302 + 85516352))
            );
               default -> throw null;
            };
         case -165362390:
            throw null;
         default:
            throw null;
      }
   }

   private static long _native_api_29(long var0) {
      switch ((3093 * 3094 & 1) != 0 ? 1680087565 : -471252517) {
         case -471252517:
            return _jvm_bridge_47(var0, -8993704520779845609L ^ -8993704520779845629L, 0L);
         case 1680087565:
            throw null;
         default:
            throw null;
      }
   }

   private static long _native_api_30(long var0) {
      switch ((329 * 330 & 1) != 0 ? -142910310 : -33626086) {
         case -142910310:
            throw null;
         case -33626086:
            return _jvm_bridge_48(var0, 254053003605122965L ^ 254053003605121829L, 0L);
         default:
            throw null;
      }
   }

   private static long _native_api_31(long var0) {
      switch ((1781 * 1782 & 1) != 0 ? -601973793 : 1900580791) {
         case -601973793:
            throw null;
         case 1900580791:
            return _jvm_bridge_49(var0, 8584614637185753030L ^ 8584614637185775014L, 0L);
         default:
            throw null;
      }
   }

   private static String _native_api_32(long var0) {
      switch ((944 * 945 & 1) != 0 ? -803848534 : 43326235) {
         case -803848534:
            throw null;
         case 43326235:
            switch (var0 <= 0L ? 1253486967 : -1106262308) {
               case -1106262308:
                  long var2 = var0 / (-2093640291688830190L ^ -2093640291688831742L);
                  long var4 = var0 % (1423171788903774960L ^ 1423171788903773408L) / (2026329888013031544L ^ 2026329888013031492L);
                  long var6 = var0 % (-277760463285415043L ^ -277760463285415103L);
                  StringBuilder var8 = new StringBuilder();
                  switch (var2 > 0L ? -1959940046 : 2145458481) {
                     case -1959940046:
                        var8.append(var2).append(new String(new char[]{(char)('鿴' ^ '鮳'), (char)('ꅞ' ^ 'ꅾ')}));
                     case 2145458481:
                        switch (var4 > 0L ? -396324390 : -933740763) {
                           case -396324390:
                              var8.append(var4).append(new String(new char[]{(char)('콀' ^ '쭼'), (char)(16747 ^ 16715)}));
                           case -933740763:
                              switch (var6 <= 0L ? -1498122460 : 1379181057) {
                                 case -1498122460:
                                    switch (var8.length() == 0 ? 1559229003 : -1778489421) {
                                       case -1778489421:
                                          return var8.toString().trim();
                                       case 1559229003:
                                          break;
                                       default:
                                          throw null;
                                    }
                                 case 1379181057:
                                    var8.append(var6).append(new String(new char[]{(char)(22755 ^ 23714)}));
                                    return var8.toString().trim();
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 1253486967:
                  return new String(new char[]{(char)(15327 ^ 15343), (char)(23614 ^ 22655)});
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static Duration _native_api_33(String var0, Logger var1) {
      switch ((4378 * 4379 & 1) != 0 ? 1378829084 : 40707338) {
         case 40707338:
            switch (var0 != null ? 1702980858 : 1250121448) {
               case 1702980858:
                  switch (!var0.isBlank() ? 1933619399 : 525297367) {
                     case 525297367:
                        break;
                     case 1933619399:
                        Duration var2 = _jvm_bridge_50(var0);
                        switch (var2 == null ? 949670528 : 1530328922) {
                           case 949670528:
                              switch (var1 != null ? -164208194 : 778029026) {
                                 case -164208194:
                                    var1.warning(
                                       new String(
                                             new char[]{
                                                (char)('黣' ^ '髞'),
                                                (char)(10153 ^ 9116),
                                                (char)(27239 ^ 28245),
                                                (char)(29953 ^ 28980),
                                                (char)('ꖨ' ^ 'ꇨ'),
                                                (char)(21683 ^ 20622),
                                                (char)('衯' ^ '豟'),
                                                (char)(13318 ^ 12361),
                                                (char)('賠' ^ '賀'),
                                                (char)('뗬' ^ '뇘'),
                                                (char)(12509 ^ 13542),
                                                (char)('脙' ^ '蔡'),
                                                (char)('봀' ^ '륂'),
                                                (char)('쟲' ^ '쏇'),
                                                (char)('ꢲ' ^ '겉'),
                                                (char)(13163 ^ 14119),
                                                (char)('걲' ^ 'ꡏ'),
                                                (char)(7348 ^ 6282),
                                                (char)(21331 ^ 22290),
                                                (char)('骰' ^ '黲'),
                                                (char)(22931 ^ 24031),
                                                (char)(26716 ^ 26726),
                                                (char)('荟' ^ '荿')
                                             }
                                          )
                                          + var0
                                    );
                                 case 778029026:
                                    break;
                                 default:
                                    throw null;
                              }
                           case 1530328922:
                              return var2;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 1250121448:
                  return null;
               default:
                  throw null;
            }
         case 1378829084:
            throw null;
         default:
            throw null;
      }
   }

   private static long _native_api_34(long var0, long var2, long var4) {
      if ((9468 * 9469 & 1) != 0) {
         throw null;
      } else {
         try {
            return Math.addExact(Math.multiplyExact(var0, var2), var4);
         } catch (ArithmeticException var7) {
            return 2455937179454438556L ^ 6767434857400337251L;
         }
      }
   }

   private static Pattern _jvm_bridge_35() {
      return _f_774887();
   }

   private static Pattern _jvm_bridge_36() {
      return _f_ebf783();
   }

   private static Pattern _jvm_bridge_37() {
      return _f_4ec9b7();
   }

   private static Map _jvm_bridge_38() {
      return _f_19701c();
   }

   private static Duration _jvm_bridge_39(String var0) {
      return parse(var0);
   }

   private static long _jvm_bridge_40(String var0, Logger var1) {
      return seconds(var0, var1);
   }

   private static Duration _jvm_bridge_41(String var0, Logger var1) {
      return checked(var0, var1);
   }

   private static Duration _jvm_bridge_42(String var0, Logger var1) {
      return checked(var0, var1);
   }

   private static long _jvm_bridge_43(long var0, long var2, long var4) {
      return saturated(var0, var2, var4);
   }

   private static long _jvm_bridge_44(String var0, Logger var1) {
      return ticks(var0, var1);
   }

   private static Duration _jvm_bridge_45(String var0, Logger var1) {
      return checked(var0, var1);
   }

   private static long _jvm_bridge_46(long var0, long var2, long var4) {
      return saturated(var0, var2, var4);
   }

   private static long _jvm_bridge_47(long var0, long var2, long var4) {
      return saturated(var0, var2, var4);
   }

   private static long _jvm_bridge_48(long var0, long var2, long var4) {
      return saturated(var0, var2, var4);
   }

   private static long _jvm_bridge_49(long var0, long var2, long var4) {
      return saturated(var0, var2, var4);
   }

   private static Duration _jvm_bridge_50(String var0) {
      return parse(var0);
   }
}
