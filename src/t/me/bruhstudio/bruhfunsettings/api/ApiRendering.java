package t.me.bruhstudio.bruhfunsettings.api;

import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.bukkit.entity.Player;
import t.me.bruhstudio.bruhfunsettings.hook.list.PlaceholderHook;
import t.me.bruhstudio.bruhfunsettings.storage.PlayerPreferenceStore;
import t.me.bruhstudio.bruhfunsettings.theme.ExplicitParameters;
import t.me.bruhstudio.bruhfunsettings.theme.ThemePlaceholders;

final class ApiRendering {
   private static final Pattern TAG = Pattern.compile(_str_b9a7fa(0, 1725666023));
   private final ThemePlaceholders themes;
   private final PlayerPreferenceStore selections;
   private final PlaceholderHook placeholders;
   private static String[] _c_356e25 = new String[7];
   private static byte[][] _b_9a68d2 = new byte[7][];

   ApiRendering(ThemePlaceholders var1, PlayerPreferenceStore var2, PlaceholderHook var3) {
      this.themes = var1;
      this.selections = var2;
      this.placeholders = var3;
   }

   int number(Player var1) {
      return this._native_api_10(var1);
   }

   String render(Player var1, String var2, Map<String, String> var3) {
      return this._native_api_11(var1, var2, var3);
   }

   static {
      _str_chunk_0();
      _sec_fcaffc();
   }

   private static void _sec_fcaffc() {
   }

   private static Pattern _f_d29744() {
      return TAG;
   }

   private static String _str_b9a7fa(int var0, int var1) {
      String var2 = _c_356e25[var0];
      switch (var2 != null ? -1770342226 : -340931656) {
         case -1770342226:
            return var2;
         case -340931656:
            byte[] var3 = _b_9a68d2[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               119,
               -16,
               -12,
               -108,
               -81,
               -94,
               126,
               115,
               79,
               -57,
               90,
               -98,
               62,
               -54,
               72,
               -128,
               -97,
               -14,
               -99,
               38,
               -12,
               55,
               -80,
               -126,
               -112,
               111,
               -107,
               -85,
               56,
               127,
               41,
               123
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -101010177 : -701663629) {
                  case -701663629:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_356e25[var0] = var7;
                     return var7;
                  case -101010177:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-134522334) {
                        case -134522334:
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
      _b_9a68d2[0] = new byte[]{-84, 74, 116, -109, 101, 74, -8, 78, -55, 120, -5, -56, -12, 97, -52, -69, 83, 73, 120};
      _b_9a68d2[1] = new byte[]{66, -30, 127, 9, -39, -91, -2, -30, 53, -114, -36, 2, 81, -55};
      _b_9a68d2[2] = new byte[]{81, 40, 53, -89, -111, 126, -21, 64, 105, 10, -118, -93, 4, 26, -119, -93, -9, 45, 73, 21, -48, -5, 119, -67};
      _b_9a68d2[3] = new byte[]{64, -100, -5, 93, -37, -36, 103, -72, 37};
      _b_9a68d2[4] = new byte[]{-30, 100, -106, -17, 117, 59, 31};
      _b_9a68d2[5] = new byte[]{-22, 92, 89, -124, 38};
      _b_9a68d2[6] = new byte[]{6, -123, 24, 47, -34, -42};
   }

   private int _native_api_10(Player var1) {
      switch ((9339 * 9340 & 1) != 0 ? -2137236725 : -1059899955) {
         case -2137236725:
            throw null;
         case -1059899955:
            return switch (var1 == null ? 1106659663 : -1571070639) {
               case -1571070639 -> _jvm_bridge_12(this.selections, var1);
               case 1106659663 -> {
                  yield -117830750 + 117830751;
                  switch (186116756) {
                     case 186116756:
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

   private String _native_api_11(Player var1, String var2, Map<String, String> var3) {
      switch ((9195 * 9196 & 1) != 0 ? -187704031 : 1865876359) {
         case -187704031:
            throw null;
         case 1865876359:
            int var4 = _jvm_bridge_13(this, var1);
            String var5 = _jvm_bridge_14(this.themes, var2, var4, new ExplicitParameters(var3));
            Matcher var6 = _jvm_bridge_15().matcher(var5);
            StringBuilder var7 = new StringBuilder(var5.length());

            while (true) {
               switch (var6.find() ? -355927598 : 1357066092) {
                  case -355927598:
                     String var9 = var6.group(-243008884 + 243008885);
                     ThemePlaceholders var10;
                     String var8 = _jvm_bridge_16(
                        var10,
                        new String(
                              new char[]{
                                 (char)('鶢' ^ '鷖'), (char)('ꍛ' ^ 'ꌳ'), (char)('봎' ^ '뵫'), (char)(22669 ^ 22752), (char)(22378 ^ 22287), (char)(27933 ^ 27970)
                              }
                           )
                           + var9,
                        var4
                     );

                     var10 = this.themes;
                     String var10002 = switch (var8 == null ? 682777827 : -1621064671) {
                        case -1621064671 -> var8;
                        case 682777827 -> {
                           yield var6.group();
                           switch (-1069669031) {
                              case -1069669031:
                              default:
                                 throw null;
                           }
                        }
                        default -> throw null;
                     };

                     var6.appendReplacement(var7, Matcher.quoteReplacement(var10002));
                     switch (-1537437046) {
                        case -1537437046:
                           continue;
                        default:
                           throw null;
                     }
                  case 1357066092:
                     var6.appendTail(var7);

                     return switch (var1 == null ? -41249059 : 1508041266) {
                        case -41249059 -> {
                           yield var7.toString();
                           switch (-584635171) {
                              case -584635171:
                              default:
                                 throw null;
                           }
                        }
                        case 1508041266 -> _jvm_bridge_17(this.placeholders, var1, var7.toString());
                        default -> throw null;
                     };
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private static int _jvm_bridge_12(PlayerPreferenceStore var0, Player var1) {
      return var0.theme(var1);
   }

   private static int _jvm_bridge_13(ApiRendering var0, Player var1) {
      return var0.number(var1);
   }

   private static String _jvm_bridge_14(ThemePlaceholders var0, String var1, int var2, Function var3) {
      return var0.render(var1, var2, var3);
   }

   private static Pattern _jvm_bridge_15() {
      return _f_d29744();
   }

   private static String _jvm_bridge_16(ThemePlaceholders var0, String var1, int var2) {
      return var0.resolve(var1, var2);
   }

   private static String _jvm_bridge_17(PlaceholderHook var0, Player var1, String var2) {
      return var0.apply(var1, var2);
   }
}
