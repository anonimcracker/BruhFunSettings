package t.me.bruhstudio.bruhfunsettings.api;

import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

public final class ReloadNotifications {
   private static final ThreadLocal<ReloadNotifications.Batch> CURRENT = new ThreadLocal<>();
   private static String[] _c_220255 = new String[6];
   private static byte[][] _b_4a03a = new byte[6][];

   private ReloadNotifications() {
   }

   public static void begin() {
      _native_api_17();
   }

   public static void afterBatch(Object var0, Runnable var1) {
      _native_api_18(var0, var1);
   }

   public static void end() {
      _native_api_19();
   }

   public static void abort() {
      _native_api_20();
   }

   static {
      _str_chunk_0();
      _sec_363a4d();
   }

   private static void _sec_363a4d() {
   }

   private static ThreadLocal _f_dbf4da() {
      return CURRENT;
   }

   private static ThreadLocal _f_70502b() {
      return CURRENT;
   }

   private static ThreadLocal _f_f000c() {
      return CURRENT;
   }

   private static ThreadLocal _f_198aa4() {
      return CURRENT;
   }

   private static ThreadLocal _f_36679() {
      return CURRENT;
   }

   private static ThreadLocal _f_a1941a() {
      return CURRENT;
   }

   private static String _str_74603d(int var0, int var1) {
      String var2 = _c_220255[var0];
      switch (var2 != null ? -1849840498 : -1526017181) {
         case -1849840498:
            return var2;
         case -1526017181:
            byte[] var3 = _b_4a03a[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -78, 51, -68, 43, 20, -48, 4, 0, 5, 36, 49, -96, 75, -40, -98, 40, 42, -8, -29, -127, -34, 51, -95, -26, 46, -73, -45, 7, -111, 44, -8, 119
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 635277624 : 942321657) {
                  case 635277624:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1036115602) {
                        case 1036115602:
                           continue;
                        default:
                           throw null;
                     }
                  case 942321657:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_220255[var0] = var7;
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
      _b_4a03a[0] = new byte[]{114, 100, 89, 7, -105, -110, -22, 32, -118, 40, -39, -115, -47, -98};
      _b_4a03a[1] = new byte[]{-61, -96, 126, -107, 125, 71, -110, -66, 116, -94, -30, 16, 38, 67, 92, -122, 21, 108, 52, 63, -83, -76, 101, 84};
      _b_4a03a[2] = new byte[]{109, 51, 33, 43, -120, -62, -113, 2, -121};
      _b_4a03a[3] = new byte[]{36, 34, -16, -35, -51, -52, 75};
      _b_4a03a[4] = new byte[]{111, 4, -126, 123, -35};
      _b_4a03a[5] = new byte[]{-15, 33, 93, 29, 87, -61};
   }

   private static void _native_api_17() {
      switch ((8081 * 8082 & 1) != 0 ? -278846720 : 1254269994) {
         case -278846720:
            throw null;
         case 1254269994:
            ReloadNotifications.Batch var0 = (ReloadNotifications.Batch)_jvm_bridge_21().get();
            switch (var0 == null ? 644726128 : -543440019) {
               case 644726128:
                  var0 = new ReloadNotifications.Batch();
                  _jvm_bridge_22().set(var0);
               case -543440019:
                  var0.depth += (235646500 ^ -235646499) + ((235646500 & -235646499) << 1);
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static void _native_api_18(Object var0, Runnable var1) {
      switch ((2356 * 2357 & 1) != 0 ? 1435114815 : 165549100) {
         case 165549100:
            Objects.requireNonNull(var0);
            Objects.requireNonNull(var1);
            ReloadNotifications.Batch var2 = (ReloadNotifications.Batch)_jvm_bridge_23().get();
            switch (var2 == null ? 878080898 : -1132206291) {
               case -1132206291:
                  var2.callbacks.put(var0, var1);
                  return;
               case 878080898:
                  var1.run();
                  switch (-63836621) {
                     case -63836621:
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 1435114815:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_19() {
      if ((1615 * 1616 & 1) != 0) {
         throw null;
      } else {
         ReloadNotifications.Batch var0 = (ReloadNotifications.Batch)_jvm_bridge_24().get();
         if (var0 == null) {
            throw new IllegalStateException(
               new String(
                  new char[]{
                     (char)('\ue498' ^ '\ue0a5'),
                     (char)(24631 ^ 25602),
                     (char)('\uddb4' ^ '\udd94'),
                     (char)('꾄' ^ 'ꮹ'),
                     (char)('뉹' ^ '뙉'),
                     (char)(24027 ^ 22940),
                     (char)('달' ^ '뛜'),
                     (char)('鋕' ^ '隗'),
                     (char)(30564 ^ 29524),
                     (char)(13720 ^ 13752),
                     (char)('ꍙ' ^ 'Ꝧ'),
                     (char)(25484 ^ 26553),
                     (char)(20287 ^ 19327),
                     (char)(18157 ^ 17112),
                     (char)(17472 ^ 16503),
                     (char)(23232 ^ 24304),
                     (char)(32284 ^ 31279),
                     (char)(10426 ^ 11514),
                     (char)(17163 ^ 18248),
                     (char)(23886 ^ 22905),
                     (char)(17927 ^ 16957),
                     (char)('붚' ^ '릪'),
                     (char)(8109 ^ 8077),
                     (char)('쳵' ^ '죈'),
                     (char)('뭁' ^ '뽱'),
                     (char)('\ue5cd' ^ '\ue18c'),
                     (char)(14206 ^ 13116),
                     (char)('춧' ^ '짧'),
                     (char)(14299 ^ 13285),
                     (char)(25849 ^ 24780),
                     (char)(17830 ^ 16796)
                  }
               )
            );
         } else {
            if ((var0.depth -= (8877615 ^ -8877614) + ((8877615 & -8877614) << 1)) == 0) {
               _jvm_bridge_25().remove();
               RuntimeException var1 = null;

               for (Runnable var3 : var0.callbacks.values()) {
                  try {
                     var3.run();
                  } catch (RuntimeException var5) {
                     if (var1 == null) {
                        var1 = var5;
                     } else {
                        var1.addSuppressed(var5);
                     }
                  }
               }

               if (var1 != null) {
                  throw var1;
               }
            }
         }
      }
   }

   private static void _native_api_20() {
      switch ((176 * 177 & 1) != 0 ? -1258571434 : -429383582) {
         case -1258571434:
            throw null;
         case -429383582:
            _jvm_bridge_26().remove();
            return;
         default:
            throw null;
      }
   }

   private static ThreadLocal _jvm_bridge_21() {
      return _f_dbf4da();
   }

   private static ThreadLocal _jvm_bridge_22() {
      return _f_70502b();
   }

   private static ThreadLocal _jvm_bridge_23() {
      return _f_f000c();
   }

   private static ThreadLocal _jvm_bridge_24() {
      return _f_198aa4();
   }

   private static ThreadLocal _jvm_bridge_25() {
      return _f_36679();
   }

   private static ThreadLocal _jvm_bridge_26() {
      return _f_a1941a();
   }

   private static final class Batch {
      private final Map<Object, Runnable> callbacks = new LinkedHashMap<>();
      private int depth;
      private static String[] _c_fb5d61;
      private static byte[][] _b_35bb15;

      private static void _sec_49887f() {
      }

      static {
         _native_clinit_5();
      }

      private static String _str_9a298d(int var0, int var1) {
         String var2 = _c_fb5d61[var0];
         switch (var2 != null ? 1259778624 : -1039777348) {
            case -1039777348:
               byte[] var3 = _b_35bb15[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -95,
                  77,
                  -39,
                  -95,
                  -58,
                  -22,
                  40,
                  -36,
                  -37,
                  -53,
                  16,
                  43,
                  108,
                  -37,
                  -102,
                  18,
                  117,
                  -54,
                  -50,
                  -50,
                  -37,
                  -65,
                  -49,
                  97,
                  -3,
                  110,
                  48,
                  -102,
                  5,
                  -64,
                  39,
                  116
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 756906278 : 26844033) {
                     case 26844033:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_fb5d61[var0] = var7;
                        return var7;
                     case 756906278:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-2055783137) {
                           case -2055783137:
                              continue;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
            case 1259778624:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_35bb15[0] = new byte[]{90, -4, 3, -103, 126, 78, -7, -24, 111, 33, -57, 18, -51, 123};
         _b_35bb15[1] = new byte[]{-105, -70, 39, 11, -24, 25, -126, 118, -19, 41, -1, -113, 70, 36, 100, -88, 13, 58, 37, 100, -17, 92, 55, -57};
         _b_35bb15[2] = new byte[]{104, 120, 127, -75, 76, -51, -104, -54, 79};
         _b_35bb15[3] = new byte[]{-125, 19, -95, 67, -85, -71, 83};
         _b_35bb15[4] = new byte[]{47, -13, -37, -27, 92};
         _b_35bb15[5] = new byte[]{-115, 110, 4, -125, -22, -56};
      }

      private static void _native_clinit_5() {
         _c_fb5d61 = new String[6];
         _b_35bb15 = new byte[6][];
         _str_chunk_0();
         _sec_49887f();
      }
   }
}
