package t.me.bruhstudio.bruhfunsettings.model;

import java.nio.charset.StandardCharsets;

public enum ChatChannel {
   AD(_str_6bb9e2(1, -1471882930), true, false),
   BUY(_str_6bb9e2(3, -321530322), true, false),
   SELL(_str_6bb9e2(5, 560420083), true, false),
   ANNOUNCE(_str_6bb9e2(7, 1710798412), true, false),
   DONATE(_str_6bb9e2(9, -1182719704), false, true),
   ACTION(_str_6bb9e2(11, -99463892), false, false);

   private final String key;
   private final boolean publication;
   private final boolean donate;
   private static final ChatChannel[] $VALUES = $values();
   private static String[] _c_f2cd4f = new String[12];
   private static byte[][] _b_8aee0b = new byte[12][];

   public String key() {
      return this._native_api_21();
   }

   public boolean publication() {
      return this._native_api_22();
   }

   public boolean donate() {
      return this._native_api_23();
   }

   private ChatChannel(String var3, boolean var4, boolean var5) {
      this.key = var3;
      this.publication = var4;
      this.donate = var5;
   }

   private static ChatChannel[] $values() {
      return _native_api_24();
   }

   static {
      _str_chunk_0();
   }

   private static ChatChannel[] _f_a43e3() {
      return $VALUES;
   }

   private static ChatChannel _f_af6f6() {
      return AD;
   }

   private static ChatChannel _f_cff82f() {
      return BUY;
   }

   private static ChatChannel _f_901341() {
      return SELL;
   }

   private static ChatChannel _f_f01431() {
      return ANNOUNCE;
   }

   private static ChatChannel _f_9718e5() {
      return DONATE;
   }

   private static ChatChannel _f_74b280() {
      return ACTION;
   }

   private static String _str_6bb9e2(int var0, int var1) {
      String var2 = _c_f2cd4f[var0];
      switch (var2 != null ? 1350238265 : -257647546) {
         case -257647546:
            byte[] var3 = _b_8aee0b[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -124, 116, 4, -70, 23, -2, -122, 100, 36, -96, -74, 52, 104, 80, -35, 89, 125, 115, 97, -124, 63, 12, 41, -120, 7, -7, -21, -3, 1, 41, -61, -113
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -578013555 : -1083152277) {
                  case -1083152277:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_f2cd4f[var0] = var7;
                     return var7;
                  case -578013555:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (2034868730) {
                        case 2034868730:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 1350238265:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_8aee0b[0] = new byte[]{-117, 119};
      _b_8aee0b[1] = new byte[]{-85, -55};
      _b_8aee0b[2] = new byte[]{-28, -98, 64};
      _b_8aee0b[3] = new byte[]{-56, -41, -88};
      _b_8aee0b[4] = new byte[]{-78, -39, -26, -72};
      _b_8aee0b[5] = new byte[]{4, 69, 15, -9};
      _b_8aee0b[6] = new byte[]{75, -115, 117, 118, -52, 7, -6, -94};
      _b_8aee0b[7] = new byte[]{-87, -84, -110, -80, 46, 38, 29, 100};
      _b_8aee0b[8] = new byte[]{-56, 119, -126, 60, 75, -9};
      _b_8aee0b[9] = new byte[]{-56, 58, -21, 98, 75, -70};
      _b_8aee0b[10] = new byte[]{-98, -117, 9, -21, 3, 12};
      _b_8aee0b[11] = new byte[]{-55, 90, 98, 41, 84, -35};
   }

   private static ChatChannel[] _native_api_19() {
      switch ((4805 * 4806 & 1) != 0 ? -1502691658 : -1798895738) {
         case -1798895738:
            return (ChatChannel[])_jvm_bridge_25().clone();
         case -1502691658:
            throw null;
         default:
            throw null;
      }
   }

   private static ChatChannel _native_api_20(String var0) {
      switch ((8751 * 8752 & 1) != 0 ? 1307526046 : -503350543) {
         case -503350543:
            return Enum.valueOf(ChatChannel.class, var0);
         case 1307526046:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_21() {
      switch ((5297 * 5298 & 1) != 0 ? -857504148 : -1688701097) {
         case -1688701097:
            return this.key;
         case -857504148:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_22() {
      switch ((3303 * 3304 & 1) != 0 ? 973674643 : -770311100) {
         case -770311100:
            return this.publication;
         case 973674643:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_23() {
      switch ((7141 * 7142 & 1) != 0 ? -18239094 : 1708834551) {
         case -18239094:
            throw null;
         case 1708834551:
            return this.donate;
         default:
            throw null;
      }
   }

   private static ChatChannel[] _native_api_24() {
      switch ((1734 * 1735 & 1) != 0 ? -475582734 : 1621714646) {
         case -475582734:
            throw null;
         case 1621714646:
            ChatChannel[] var10000 = new ChatChannel[-217263328 + 217263334];
            var10000[-78636408 + 78636408] = _jvm_bridge_26();
            var10000[-120170219 + 120170220] = _jvm_bridge_27();
            var10000[(179035925 ^ -179035923) + ((179035925 & -179035923) << 1)] = _jvm_bridge_28();
            var10000[-196054580 + 196054583] = _jvm_bridge_29();
            var10000[(533313 ^ -533309) + ((533313 & -533309) << 1)] = _jvm_bridge_30();
            var10000[-258956323 + 258956328] = _jvm_bridge_31();
            return var10000;
         default:
            throw null;
      }
   }

   private static ChatChannel[] _jvm_bridge_25() {
      return _f_a43e3();
   }

   private static ChatChannel _jvm_bridge_26() {
      return _f_af6f6();
   }

   private static ChatChannel _jvm_bridge_27() {
      return _f_cff82f();
   }

   private static ChatChannel _jvm_bridge_28() {
      return _f_901341();
   }

   private static ChatChannel _jvm_bridge_29() {
      return _f_f01431();
   }

   private static ChatChannel _jvm_bridge_30() {
      return _f_9718e5();
   }

   private static ChatChannel _jvm_bridge_31() {
      return _f_74b280();
   }
}
