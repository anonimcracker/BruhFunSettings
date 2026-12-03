package t.me.bruhstudio.bruhfunsettings.model;

import java.nio.charset.StandardCharsets;

public enum SettingMode {
   CYCLE,
   SELECTOR;

   private static final SettingMode[] $VALUES = $values();
   private static String[] _c_7bf841 = new String[2];
   private static byte[][] _b_7c88fc = new byte[2][];

   private static SettingMode[] $values() {
      return _native_api_14();
   }

   static {
      _str_chunk_0();
   }

   private static SettingMode[] _f_1b7543() {
      return $VALUES;
   }

   private static SettingMode _f_a6d1a1() {
      return CYCLE;
   }

   private static SettingMode _f_1541d1() {
      return SELECTOR;
   }

   private static String _str_fd0a21(int var0, int var1) {
      String var2 = _c_7bf841[var0];
      switch (var2 != null ? -971852101 : -1566125594) {
         case -1566125594:
            byte[] var3 = _b_7c88fc[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -56,
               77,
               115,
               -23,
               6,
               83,
               109,
               75,
               -86,
               -115,
               24,
               -92,
               -73,
               -109,
               -85,
               44,
               95,
               127,
               -33,
               73,
               60,
               2,
               108,
               116,
               -114,
               105,
               82,
               -34,
               -65,
               38,
               0,
               -43
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1881889660 : 1535584442) {
                  case -1881889660:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1524417701) {
                        case 1524417701:
                           continue;
                        default:
                           throw null;
                     }
                  case 1535584442:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_7bf841[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case -971852101:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_7c88fc[0] = new byte[]{10, -40, -98, -19, -62};
      _b_7c88fc[1] = new byte[]{-96, 118, -91, 122, 126, 121, -72, -49};
   }

   private static SettingMode[] _native_api_12() {
      switch ((6784 * 6785 & 1) != 0 ? 237143752 : 1350859500) {
         case 237143752:
            throw null;
         case 1350859500:
            return (SettingMode[])_jvm_bridge_15().clone();
         default:
            throw null;
      }
   }

   private static SettingMode _native_api_13(String var0) {
      switch ((1798 * 1799 & 1) != 0 ? -939009039 : -363055014) {
         case -939009039:
            throw null;
         case -363055014:
            return Enum.valueOf(SettingMode.class, var0);
         default:
            throw null;
      }
   }

   private static SettingMode[] _native_api_14() {
      switch ((45 * 46 & 1) != 0 ? -218764860 : 214833399) {
         case -218764860:
            throw null;
         case 214833399:
            SettingMode[] var10000 = new SettingMode[-66162516 + 66162518];
            var10000[-12469411 + 12469411] = _jvm_bridge_16();
            var10000[(5186611 ^ -5186610) + ((5186611 & -5186610) << 1)] = _jvm_bridge_17();
            return var10000;
         default:
            throw null;
      }
   }

   private static SettingMode[] _jvm_bridge_15() {
      return _f_1b7543();
   }

   private static SettingMode _jvm_bridge_16() {
      return _f_a6d1a1();
   }

   private static SettingMode _jvm_bridge_17() {
      return _f_1541d1();
   }
}
