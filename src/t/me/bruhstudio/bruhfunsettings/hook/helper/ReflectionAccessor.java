package t.me.bruhstudio.bruhfunsettings.hook.helper;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import t.me.bruhstudio.bruhfunsettings.util.kolbasa9564382701;

public final class ReflectionAccessor {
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
   private static final Logger LOG = Logger.getLogger(ReflectionAccessor.class.getName());
   private final ConcurrentHashMap<String, Class<?>> classCache = new ConcurrentHashMap<>();
   private final ConcurrentHashMap<String, Method> methodCache = new ConcurrentHashMap<>();
   private final Set<String> missingClasses = ConcurrentHashMap.newKeySet();
   private final Set<String> reported = ConcurrentHashMap.newKeySet();
   private static String[] _c_49aa5f = new String[6];
   private static byte[][] _b_740028 = new byte[6][];

   public Optional<Class<?>> findClass(String var1) {
      return this._native_api_16(var1);
   }

   public Optional<Method> findMethod(Class<?> var1, String var2, Class<?>... var3) {
      return this._native_api_17(var1, var2, var3);
   }

   public Object invokeQuiet(Method var1, Object var2, Object... var3) {
      return this._native_api_18(var1, var2, var3);
   }

   public Object invokeSafe(Method var1, Object var2, Object... var3) {
      return this._native_api_19(var1, var2, var3);
   }

   private void warnOnce(String var1, Throwable var2) {
      this._native_api_20(var1, var2);
   }

   private static String describe(Method var0) {
      return _native_api_21(var0);
   }

   static {
      _str_chunk_0();
      _sec_d2d676();
   }

   private static void _sec_d2d676() {
   }

   private static Logger _f_9db83() {
      return LOG;
   }

   private static Logger _f_623edb() {
      return LOG;
   }

   private static Logger _f_d0df9b() {
      return LOG;
   }

   private static String _str_6c8c37(int var0, int var1) {
      String var2 = _c_49aa5f[var0];
      switch (var2 != null ? 424650087 : -756726657) {
         case -756726657:
            byte[] var3 = _b_740028[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               22, -19, -111, 3, -113, -60, 121, 61, -95, -2, -50, 5, 17, 1, 87, 74, 81, 92, -25, -10, 86, -112, 4, -32, 55, 127, 6, 105, -109, 92, 40, -78
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -237233656 : 1707893192) {
                  case -237233656:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-679533462) {
                        case -679533462:
                           continue;
                        default:
                           throw null;
                     }
                  case 1707893192:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_49aa5f[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 424650087:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_740028[0] = new byte[]{-69, -65, 2, 60, 97, -125, -31, 14, 67, -9, 80, 59, -26, 66};
      _b_740028[1] = new byte[]{54, -35, 33, -82, -73, -16, -99, -112, -127, -37, 111, -90, 45, 57, -25, -9, 63, 107, 66, 91, 116, -76, -78, 65};
      _b_740028[2] = new byte[]{124, -6, 125, 16, -90, -63, -125, 44, -106};
      _b_740028[3] = new byte[]{79, 121, -96, -26, -103, 93, 75};
      _b_740028[4] = new byte[]{94, -98, -35, 64, -45};
      _b_740028[5] = new byte[]{92, -77, 2, 38, -59, -101};
   }

   private Optional<Class<?>> _native_api_16(String var1) {
      if ((9376 * 9377 & 1) != 0) {
         throw null;
      } else {
         Class var2 = this.classCache.get(var1);
         if (var2 != null) {
            return Optional.of(var2);
         } else if (this.missingClasses.contains(var1)) {
            return Optional.empty();
         } else {
            try {
               Class var3 = Class.forName(var1);
               this.classCache.put(var1, var3);
               return Optional.of(var3);
            } catch (Throwable var4) {
               this.missingClasses.add(var1);
               return Optional.empty();
            }
         }
      }
   }

   private Optional<Method> _native_api_17(Class<?> var1, String var2, Class<?>[] var3) {
      if ((8226 * 8227 & 1) != 0) {
         throw null;
      } else if (var1 == null) {
         return Optional.empty();
      } else {
         StringBuilder var4 = new StringBuilder(var1.getName()).append((char)(2055716809 ^ 2055716842)).append(var2).append((char)(-412959326 ^ -412959350));
         Class[] var5 = var3;
         int var6 = var3.length;

         for (int var7 = -193239956 + 193239956; var7 < var6; var7++) {
            Class var8 = var5[var7];
            var4.append(var8.getName()).append((char)(-208621305 + 208621349));
         }

         String var11 = var4.append((char)((185263388 ^ -185263347) + ((185263388 & -185263347) << 1))).toString();
         Method var12 = this.methodCache.get(var11);
         if (var12 != null) {
            return Optional.of(var12);
         } else {
            try {
               Method var13 = var1.getMethod(var2, var3);
               var13.setAccessible(((2049535013 ^ 2049535012) != 0));
               this.methodCache.put(var11, var13);
               return Optional.of(var13);
            } catch (Throwable var10) {
               _jvm_bridge_22(
                  this,
                  new String(
                        new char[]{
                           (char)('\udc19' ^ '\ud825'),
                           (char)('맩' ^ '뷜'),
                           (char)('阙' ^ '鉛'),
                           (char)(26875 ^ 27845),
                           (char)('鹴' ^ '驀'),
                           (char)(14550 ^ 14582),
                           (char)(29588 ^ 30633),
                           (char)(12303 ^ 13370),
                           (char)(5204 ^ 5236),
                           (char)(30010 ^ 28935),
                           (char)(17308 ^ 18348),
                           (char)('\ue947' ^ '\ued7e'),
                           (char)('\ue9a5' ^ '\ued91'),
                           (char)('鴘' ^ '餭'),
                           (char)('쾘' ^ '쮥'),
                           (char)('鮂' ^ '鮸'),
                           (char)(20173 ^ 20205)
                        }
                     )
                     + var11,
                  var10
               );
               return Optional.empty();
            }
         }
      }
   }

   private Object _native_api_18(Method var1, Object var2, Object[] var3) {
      if ((3450 * 3451 & 1) != 0) {
         throw null;
      } else if (var1 == null) {
         return null;
      } else {
         try {
            return var1.invoke(var2, var3);
         } catch (Throwable var5) {
            _jvm_bridge_23(
               new String(
                  new char[]{
                     (char)(11735 ^ 11653),
                     (char)('鳙' ^ '鲼'),
                     (char)('푝' ^ '퐻'),
                     (char)(25060 ^ 24968),
                     (char)(30421 ^ 30384),
                     (char)('ꕔ' ^ 'ꔷ'),
                     (char)('낿' ^ '냋'),
                     (char)('躮' ^ '軇'),
                     (char)(8790 ^ 8761),
                     (char)('냬' ^ '낂'),
                     (char)('캰' ^ '컱'),
                     (char)(26548 ^ 26583),
                     (char)(14587 ^ 14488),
                     (char)(24770 ^ 24743),
                     (char)('\uedbe' ^ '\uedcd'),
                     (char)(5818 ^ 5833),
                     (char)(11291 ^ 11380),
                     (char)(9938 ^ 9888),
                     (char)(10419 ^ 10377),
                     (char)(8282 ^ 8303),
                     (char)('鳈' ^ '鳼')
                  }
               ),
               var5
            );
            return null;
         }
      }
   }

   private Object _native_api_19(Method var1, Object var2, Object[] var3) {
      if ((5102 * 5103 & 1) != 0) {
         throw null;
      } else if (var1 == null) {
         return null;
      } else {
         try {
            return var1.invoke(var2, var3);
         } catch (InvocationTargetException var6) {
            Logger var9 = _jvm_bridge_24();
            Level var10 = Level.WARNING;
            String var8 = _jvm_bridge_25(var1);
            var9.log(
               var10,
               new String(
                     new char[]{
                        (char)(12047 ^ 11057),
                        (char)('顦' ^ '鰮'),
                        (char)(28654 ^ 27606),
                        (char)(22462 ^ 21391),
                        (char)('\ue91d' ^ '\ued27'),
                        (char)('쮛' ^ '쾫'),
                        (char)(17685 ^ 17717),
                        (char)(16546 ^ 17552),
                        (char)('얀' ^ '쇋'),
                        (char)('蒇' ^ '肰'),
                        (char)('벸' ^ '뢆'),
                        (char)(5030 ^ 6036),
                        (char)('飖' ^ '鳦'),
                        (char)('벃' ^ '벣')
                     }
                  )
                  + var8,
               var6.getTargetException()
            );
            return null;
         } catch (Throwable var7) {
            Logger var10000 = _jvm_bridge_26();
            Level var10001 = Level.WARNING;
            String var5 = _jvm_bridge_27(var1);
            var10000.log(
               var10001,
               new String(
                     new char[]{
                        (char)(28553 ^ 27575),
                        (char)(25618 ^ 24666),
                        (char)('퐸' ^ '퀀'),
                        (char)(19679 ^ 18670),
                        (char)('뛤' ^ '닞'),
                        (char)('괝' ^ '꤭'),
                        (char)(27368 ^ 27336),
                        (char)('눟' ^ '똭'),
                        (char)(18018 ^ 16937),
                        (char)(30604 ^ 29627),
                        (char)('세' ^ '씆'),
                        (char)(30386 ^ 29312),
                        (char)(10616 ^ 11592),
                        (char)(23092 ^ 23060)
                     }
                  )
                  + var5,
               var7
            );
            return null;
         }
      }
   }

   private void _native_api_20(String var1, Throwable var2) {
      switch ((5968 * 5969 & 1) != 0 ? -1851745956 : -1892238322) {
         case -1892238322:
            switch (this.reported.add(var1) ? -1615606260 : 491480355) {
               case -1615606260:
                  _jvm_bridge_28().log(Level.WARNING, var1, var2);
               case 491480355:
                  return;
               default:
                  throw null;
            }
         case -1851745956:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_21(Method var0) {
      switch ((1116 * 1117 & 1) != 0 ? 62788398 : 1975303076) {
         case 62788398:
            throw null;
         case 1975303076:
            String var10000 = var0.getDeclaringClass().getName();
            String var2 = var0.getName();
            String var1 = var10000;
            return var1 + new String(new char[]{(char)(23456 ^ 23427)}) + var2;
         default:
            throw null;
      }
   }

   private static void _jvm_bridge_22(ReflectionAccessor var0, String var1, Throwable var2) {
      var0.warnOnce(var1, var2);
   }

   private static void _jvm_bridge_23(String var0, Throwable var1) {
      kolbasa9564382701.kolbasa7820193654(var0, var1);
   }

   private static Logger _jvm_bridge_24() {
      return _f_9db83();
   }

   private static String _jvm_bridge_25(Method var0) {
      return describe(var0);
   }

   private static Logger _jvm_bridge_26() {
      return _f_623edb();
   }

   private static String _jvm_bridge_27(Method var0) {
      return describe(var0);
   }

   private static Logger _jvm_bridge_28() {
      return _f_d0df9b();
   }
}
