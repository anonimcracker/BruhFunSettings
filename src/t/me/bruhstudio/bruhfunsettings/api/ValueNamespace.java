package t.me.bruhstudio.bruhfunsettings.api;

import java.nio.charset.StandardCharsets;
import java.util.Map;
import org.bukkit.entity.Player;

final class ValueNamespace implements ValueScope {
   private final ApiService service;
   private final String prefix;
   private static String[] _c_260064;
   private static byte[][] _b_c8ca03;

   ValueNamespace(ApiService var1, String var2) {
      this.service = var1;
      this.prefix = var2;
   }

   @Override
   public String text(Player var1, String var2, Map<String, String> var3) {
      return this._native_api_11(var1, var2, var3);
   }

   @Override
   public String text(Player var1, String var2) {
      return this._native_api_12(var1, var2);
   }

   @Override
   public String value(Player var1, String var2) {
      return this._native_api_13(var1, var2);
   }

   @Override
   public String fragment(Player var1, String var2, Map<String, String> var3) {
      return this._native_api_14(var1, var2, var3);
   }

   private String key(String var1) {
      return this._native_api_15(var1);
   }

   private static void _sec_8f32fe() {
   }

   static {
      _native_clinit_16();
   }

   private static String _str_37d93f(int var0, int var1) {
      String var2 = _c_260064[var0];
      switch (var2 != null ? -1392764790 : 899552211) {
         case -1392764790:
            return var2;
         case 899552211:
            byte[] var3 = _b_c8ca03[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               116,
               101,
               117,
               -20,
               -58,
               -59,
               -107,
               92,
               -42,
               -40,
               -6,
               49,
               -41,
               -48,
               27,
               -70,
               74,
               -68,
               -68,
               -11,
               -91,
               65,
               127,
               -122,
               -21,
               -89,
               106,
               119,
               -4,
               -106,
               -1,
               1
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -116010528 : 1205516043) {
                  case -116010528:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-987113811) {
                        case -987113811:
                           continue;
                        default:
                           throw null;
                     }
                  case 1205516043:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_260064[var0] = var7;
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
      _b_c8ca03[0] = new byte[]{94, -104, 112, -18, -81, 45, -101, 82, -77, 126, -14, 50, -89, 60};
      _b_c8ca03[1] = new byte[]{27, 111, 86, 124, -79, -53, -30, -52, -71, -57, -56, -81, -92, -46, 56, 58, 107, -79, -118, 101, -56, 95, 90, 26};
      _b_c8ca03[2] = new byte[]{124, 12, 23, -62, -115, -66, -31, 112, -125};
      _b_c8ca03[3] = new byte[]{-2, 53, -39, 52, 3, -104, 58};
      _b_c8ca03[4] = new byte[]{50, -57, -86, -110, -108};
      _b_c8ca03[5] = new byte[]{38, -71, 116, -12, -108, 24};
   }

   private String _native_api_11(Player var1, String var2, Map<String, String> var3) {
      switch ((555 * 556 & 1) != 0 ? -1905379694 : -1119642517) {
         case -1905379694:
            throw null;
         case -1119642517:
            return _jvm_bridge_18(this.service, var1, _jvm_bridge_17(this, var2), var3);
         default:
            throw null;
      }
   }

   private String _native_api_12(Player var1, String var2) {
      switch ((2129 * 2130 & 1) != 0 ? -1362933270 : 1406553008) {
         case -1362933270:
            throw null;
         case 1406553008:
            return _jvm_bridge_19(this, var1, var2, Map.of());
         default:
            throw null;
      }
   }

   private String _native_api_13(Player var1, String var2) {
      switch ((3386 * 3387 & 1) != 0 ? -1074356117 : -1378146095) {
         case -1378146095:
            String var3 = _jvm_bridge_21(this.service, var1, _jvm_bridge_20(this, var2));
            switch (var3 == null ? -1259074283 : 933766530) {
               case -1259074283:
                  String var4 = this.prefix;
                  throw new IllegalArgumentException(
                     new String(
                           new char[]{
                              (char)(19540 ^ 18537),
                              (char)(21528 ^ 20525),
                              (char)(16939 ^ 18025),
                              (char)('똗' ^ '똷'),
                              (char)(20845 ^ 21850),
                              (char)(5390 ^ 4403),
                              (char)(23982 ^ 22942),
                              (char)(5153 ^ 4198),
                              (char)(8914 ^ 9959),
                              (char)('냏' ^ '듲'),
                              (char)(28096 ^ 27128),
                              (char)('띇' ^ '댈'),
                              (char)(6304 ^ 6272)
                           }
                        )
                        + var4
                        + var2
                  );
               case 933766530:
                  return var3;
               default:
                  throw null;
            }
         case -1074356117:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_14(Player var1, String var2, Map<String, String> var3) {
      switch ((2914 * 2915 & 1) != 0 ? -862050765 : 682922322) {
         case -862050765:
            throw null;
         case 682922322:
            return _jvm_bridge_22(this.service, var1, var2, var3);
         default:
            throw null;
      }
   }

   private String _native_api_15(String var1) {
      switch ((8061 * 8062 & 1) != 0 ? 605981762 : -1360354059) {
         case -1360354059:
            String var10000 = this.prefix;
            String var3 = var1.replace(
               (char)((236571694 ^ -236571648) + ((236571694 & -236571648) << 1)), (char)((132548964 ^ -132548869) + ((132548964 & -132548869) << 1))
            );
            String var2 = var10000;
            return var2 + var3;
         case 605981762:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_16() {
      _c_260064 = new String[6];
      _b_c8ca03 = new byte[6][];
      _str_chunk_0();
      _sec_8f32fe();
   }

   private static String _jvm_bridge_17(ValueNamespace var0, String var1) {
      return var0.key(var1);
   }

   private static String _jvm_bridge_18(ApiService var0, Player var1, String var2, Map var3) {
      return var0.text(var1, var2, var3);
   }

   private static String _jvm_bridge_19(ValueNamespace var0, Player var1, String var2, Map var3) {
      return var0.text(var1, var2, var3);
   }

   private static String _jvm_bridge_20(ValueNamespace var0, String var1) {
      return var0.key(var1);
   }

   private static String _jvm_bridge_21(ApiService var0, Player var1, String var2) {
      return var0.value(var1, var2);
   }

   private static String _jvm_bridge_22(ApiService var0, Player var1, String var2, Map var3) {
      return var0.fragment(var1, var2, var3);
   }
}
