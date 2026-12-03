package t.me.bruhstudio.bruhfunsettings.api;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Set;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import t.me.bruhstudio.bruhfunsettings.config.helper.Yaml;

public final class BruhFunConfigs {
   private static String[] _c_5c79a5;
   private static byte[][] _b_63a3a6;

   private BruhFunConfigs() {
   }

   public static Set<String> fillMissing(Plugin var0, String var1) {
      return _native_api_11(var0, var1);
   }

   public static ValueScope lazyScope(Plugin var0, String var1, String var2) {
      return _native_api_12(var0, var1, var2);
   }

   public static SettingsScope settings(Plugin var0, String var1, String var2) {
      return _native_api_13(var0, var1, var2);
   }

   public static SettingsScope settings(Plugin var0, String var1, String var2, File var3) {
      return _native_api_14(var0, var1, var2, var3);
   }

   private static BruhFunSettingsApi api() {
      return _native_api_15();
   }

   private static void _sec_c778d2() {
   }

   static {
      _native_clinit_16();
   }

   private static String _str_e7abb4(int var0, int var1) {
      String var2 = _c_5c79a5[var0];
      switch (var2 != null ? 59061397 : -1072283131) {
         case -1072283131:
            byte[] var3 = _b_63a3a6[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               72,
               91,
               125,
               54,
               14,
               60,
               -10,
               65,
               -97,
               -121,
               -65,
               -9,
               -117,
               121,
               118,
               31,
               -10,
               82,
               -16,
               -47,
               -92,
               -118,
               -110,
               -95,
               -15,
               65,
               -127,
               113,
               20,
               -94,
               -54,
               88
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -309847760 : -614077878) {
                  case -614077878:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_5c79a5[var0] = var7;
                     return var7;
                  case -309847760:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-585005652) {
                        case -585005652:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 59061397:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_63a3a6[0] = new byte[]{
         -48,
         45,
         47,
         -68,
         102,
         39,
         -53,
         -81,
         87,
         -100,
         -125,
         25,
         68,
         98,
         76,
         -15,
         60,
         73,
         -62,
         62,
         81,
         -112,
         -101,
         -66,
         105,
         55,
         -45,
         -2,
         -115,
         -24,
         -103,
         -27,
         -47,
         16,
         47,
         -73,
         -106,
         78,
         -92,
         -60,
         7,
         -12,
         29
      };
      _b_63a3a6[1] = new byte[]{94, -27};
      _b_63a3a6[2] = new byte[]{-122, 18, -9, 80, -125, 96, 119, 43, 30, -107, 56, -112, 31, 33};
      _b_63a3a6[3] = new byte[]{20, -19, 45, -70, 74, -114, -14, -51, -61, 36, -2, 117, -53, -57, 38, -125, -28, -29, -75, 93, -6, 40, -60, 33};
      _b_63a3a6[4] = new byte[]{-119, 37, 111, 4, -116, 80, -14, 113, 3};
      _b_63a3a6[5] = new byte[]{103, -89, -114, 123, 110, -51, 6};
      _b_63a3a6[6] = new byte[]{-22, -99, -47, -35, -72};
      _b_63a3a6[7] = new byte[]{95, -57, 15, 50, 25, -95};
   }

   private static Set<String> _native_api_11(Plugin var0, String var1) {
      if ((1574 * 1575 & 1) != 0) {
         throw null;
      } else {
         try {
            Set var3;
            try (InputStream var2 = var0.getResource(var1)) {
               if (var2 == null) {
                  String var10 = var0.getName();
                  throw new IllegalArgumentException(
                     new String(
                           new char[]{
                              (char)(32591 ^ 31503),
                              (char)('ꗑ' ^ 'ꇤ'),
                              (char)(9098 ^ 10187),
                              (char)(6086 ^ 4997),
                              (char)('뻱' ^ '몱'),
                              (char)('\uef10' ^ '\ueb51'),
                              (char)('ꑿ' ^ 'ꑟ')
                           }
                        )
                        + var1
                        + new String(
                           new char[]{
                              (char)('뜊' ^ '뜪'),
                              (char)(24825 ^ 25798),
                              (char)('쬦' ^ '켝'),
                              (char)('\udc86' ^ '\ud8b6'),
                              (char)(6759 ^ 7764),
                              (char)('胷' ^ '蓏'),
                              (char)('\ue2ac' ^ '\ue691'),
                              (char)('ꈡ' ^ 'ꘑ'),
                              (char)(22643 ^ 22611)
                           }
                        )
                        + var10
                        + new String(
                           new char[]{
                              (char)(19115 ^ 19083),
                              (char)('\udab1' ^ '\ude8f'),
                              (char)(9197 ^ 10159),
                              (char)(10336 ^ 11297),
                              (char)('\udb9c' ^ '\udfdf'),
                              (char)('\udeaa' ^ '\udae8'),
                              (char)('Ꝥ' ^ 'ꌥ'),
                              (char)(26595 ^ 25505),
                              (char)(31444 ^ 32486),
                              (char)('髐' ^ '麓'),
                              (char)('镋' ^ '酾'),
                              (char)('꣄' ^ '겆'),
                              (char)('듼' ^ '드'),
                              (char)(30821 ^ 31831),
                              (char)('\uddff' ^ '\udddf'),
                              (char)(31562 ^ 31520),
                              (char)('芸' ^ '苙'),
                              (char)(17845 ^ 17863)
                           }
                        )
                  );
               }

               var3 = _jvm_bridge_18(_jvm_bridge_17(var0, new File(var0.getDataFolder(), var1), var1, var2));
            }

            return var3;
         } catch (IOException var9) {
            String var6 = var9.getMessage();
            throw new IllegalArgumentException(_str_e7abb4(0, 1065536328) + var1 + _str_e7abb4(1, -1581933012) + var6, var9);
         }
      }
   }

   private static ValueScope _native_api_12(Plugin var0, String var1, String var2) {
      switch ((4827 * 4828 & 1) != 0 ? -1167033950 : 635720822) {
         case -1167033950:
            throw null;
         case 635720822:
            return _jvm_bridge_19().scope(var0, var1, var2);
         default:
            throw null;
      }
   }

   private static SettingsScope _native_api_13(Plugin var0, String var1, String var2) {
      switch ((280 * 281 & 1) != 0 ? -1875535363 : 442734485) {
         case -1875535363:
            throw null;
         case 442734485:
            return _jvm_bridge_20().settings(var0, var1, var2);
         default:
            throw null;
      }
   }

   private static SettingsScope _native_api_14(Plugin var0, String var1, String var2, File var3) {
      switch ((4054 * 4055 & 1) != 0 ? -1951366385 : 1161534209) {
         case -1951366385:
            throw null;
         case 1161534209:
            return _jvm_bridge_21().settings(var0, var1, var2, var3);
         default:
            throw null;
      }
   }

   private static BruhFunSettingsApi _native_api_15() {
      switch ((4124 * 4125 & 1) != 0 ? -564153589 : 670917572) {
         case -564153589:
            throw null;
         case 670917572:
            BruhFunSettingsApi var0 = (BruhFunSettingsApi)Bukkit.getServicesManager().load(BruhFunSettingsApi.class);
            switch (var0 == null ? -266526079 : 828538667) {
               case -266526079:
                  throw new IllegalStateException(
                     new String(
                        new char[]{
                           (char)(6400 ^ 6498),
                           (char)('럚' ^ '램'),
                           (char)('\ue40e' ^ '\ue47b'),
                           (char)('쁨' ^ '쀀'),
                           (char)('ꂾ' ^ 'ꃘ'),
                           (char)(26952 ^ 26941),
                           (char)(10537 ^ 10567),
                           (char)('魱' ^ '鬂'),
                           (char)(7729 ^ 7764),
                           (char)('ꇧ' ^ 'ꆓ'),
                           (char)('躎' ^ '軺'),
                           (char)('큜' ^ '퀵'),
                           (char)(15158 ^ 15192),
                           (char)('ꐵ' ^ 'ꑒ'),
                           (char)(11808 ^ 11859),
                           (char)('韕' ^ '韵'),
                           (char)(30759 ^ 31770),
                           (char)(30207 ^ 29130),
                           (char)('雸' ^ '雘'),
                           (char)(16820 ^ 17803),
                           (char)('뵭' ^ '뤭'),
                           (char)(4692 ^ 5729),
                           (char)(25132 ^ 26136),
                           (char)(30545 ^ 29551),
                           (char)(14184 ^ 13097),
                           (char)('蛔' ^ '芖'),
                           (char)(11477 ^ 10469),
                           (char)(16166 ^ 15124),
                           (char)('룥' ^ '볝'),
                           (char)('쌓' ^ '율'),
                           (char)('\udec8' ^ '\udee8'),
                           (char)('鐽' ^ '鑼'),
                           (char)(4540 ^ 4588),
                           (char)(7063 ^ 7134)
                        }
                     )
                  );
               case 828538667:
                  return var0;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static void _native_clinit_16() {
      _c_5c79a5 = new String[8];
      _b_63a3a6 = new byte[8][];
      _str_chunk_0();
      _sec_c778d2();
   }

   private static Yaml.Opened _jvm_bridge_17(Plugin var0, File var1, String var2, InputStream var3) {
      return Yaml.open(var0, var1, var2, var3);
   }

   private static Set _jvm_bridge_18(Yaml.Opened var0) {
      return var0.added();
   }

   private static BruhFunSettingsApi _jvm_bridge_19() {
      return api();
   }

   private static BruhFunSettingsApi _jvm_bridge_20() {
      return api();
   }

   private static BruhFunSettingsApi _jvm_bridge_21() {
      return api();
   }
}
