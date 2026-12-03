package t.me.bruhstudio.bruhfunsettings.hook.list;

import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.Optional;
import java.util.logging.Logger;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunsettings.hook.helper.ReflectionAccessor;

public final class PlaceholderHook {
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
   private static final String SET_PLACEHOLDERS = "setPlaceholders";
   private final Logger log;
   private final ReflectionAccessor reflection;
   private volatile Method setPlaceholders;
   private volatile boolean resolved;
   private static String[] _c_ab020b;
   private static byte[][] _b_2fbf88;

   public PlaceholderHook(Logger var1, ReflectionAccessor var2) {
      this.log = var1;
      this.reflection = var2;
   }

   public String apply(@Nullable Player var1, String var2) {
      return this._native_api_9(var1, var2);
   }

   private boolean ensureApi() {
      return this._native_api_10();
   }

   private static void _sec_8d2349() {
   }

   static {
      _native_clinit_11();
   }

   private static String _str_aae3c6(int var0, int var1) {
      String var2 = _c_ab020b[var0];
      switch (var2 != null ? 899249243 : -1808506562) {
         case -1808506562:
            byte[] var3 = _b_2fbf88[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -17, 39, -120, 107, -89, -95, 14, 62, -88, -115, 84, 47, -59, 76, 48, -93, -71, 78, -2, -125, 50, -39, 1, 13, -109, -52, 10, 33, 97, 59, 102, 39
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -621152586 : -730880174) {
                  case -730880174:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_ab020b[var0] = var7;
                     return var7;
                  case -621152586:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1774805996) {
                        case -1774805996:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 899249243:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_2fbf88[0] = new byte[]{91, 23, -26, 125, 12, -107, 119, 29, 7, -73, 34, 13, 103, 107, 89};
      _b_2fbf88[1] = new byte[]{
         -3,
         13,
         -57,
         -48,
         -96,
         -113,
         79,
         -118,
         -82,
         -82,
         8,
         -106,
         -41,
         99,
         36,
         91,
         -88,
         109,
         -92,
         11,
         60,
         -2,
         76,
         -80,
         -103,
         -27,
         72,
         -99,
         102,
         15,
         59,
         -33,
         93,
         -36,
         118,
         6,
         21,
         83,
         -16,
         88,
         27,
         74,
         -85,
         117,
         118,
         -119,
         -50,
         -60,
         11,
         -67,
         0,
         -26,
         124,
         -65,
         -1,
         106,
         33,
         49,
         -12,
         76,
         -45,
         -60,
         -103,
         126,
         92,
         -28,
         118,
         13,
         21,
         92,
         -16,
         82,
         26,
         126,
         -85,
         119,
         118,
         -127,
         62,
         -85,
         105,
         40,
         1,
         -38,
         -128,
         33,
         -1,
         107,
         33,
         59,
         -11,
         112,
         -45,
         -56,
         -104,
         66,
         93,
         -39,
         119,
         60,
         20,
         98,
         0,
         54,
         119,
         27,
         -49,
         -41,
         118,
         -118,
         -50,
         -53,
         10,
         -119,
         0,
         -31,
         -127,
         31,
         -2,
         94,
         33,
         56,
         -12,
         73,
         -46,
         -13,
         -103,
         125,
         92,
         -32,
         119,
         60
      };
      _b_2fbf88[2] = new byte[]{54, 13, -102, 116, 61, -98, 23, 45, 62, -4, 75, 49, 70, 119};
      _b_2fbf88[3] = new byte[]{-43, 110, 65, -98, -123, -20, -109, -53, -110, -47, -116, -44, -29, 13, -7, 70, -51, 0, 34, 118, 10, -124, -50, -12};
      _b_2fbf88[4] = new byte[]{-33, -89, 61, 32, -44, 51, -83, 119, -59};
      _b_2fbf88[5] = new byte[]{18, -17, -29, 95, 21, 100, 102};
      _b_2fbf88[6] = new byte[]{-51, 41, -68, -7, -111};
      _b_2fbf88[7] = new byte[]{-59, -24, 98, 22, -115, 111};
   }

   private String _native_api_9(Player var1, String var2) {
      switch ((4913 * 4914 & 1) != 0 ? -523668339 : -1592632498) {
         case -1592632498:
            switch (var2.indexOf(-125789615 + 125789652) >= 0 ? 2105547295 : -25639794) {
               case 2105547295:
                  switch (_jvm_bridge_12(this) ? -1036149048 : 1283104459) {
                     case -1036149048:
                        Object var10003;
                        ((Object[])var10003)[-187878396 + 187878396] = var1;
                        ((Object[])var10003)[1940117489 ^ 1940117488] = var2;
                        Object var10000;
                        Object var10001;
                        Object var3 = _jvm_bridge_13((ReflectionAccessor)var10000, (Method)var10001, null, (Object[])var10003);

                        var10003 = new Object[(184585818 ^ -184585816) + ((184585818 & -184585816) << 1)];
                        return switch (var3 instanceof String ? 1508006095 : 2072333571) {
                           case 1508006095 -> {
                              yield (String)var3;
                              switch (955105457) {
                                 case 955105457:
                                 default:
                                    throw null;
                              }
                           }
                           case 2072333571 -> var2;
                           default -> throw null;
                        };
                     case 1283104459:
                        break;
                     default:
                        throw null;
                  }
               case -25639794:
                  return var2;
               default:
                  throw null;
            }
         case -523668339:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_10() {
      if ((3703 * 3704 & 1) != 0) {
         throw null;
      } else if (this.resolved) {
         return ((this.setPlaceholders != null ? -119634922 + 119634923 : 1541673435 ^ 1541673435) != 0);
      } else {
         synchronized (this) {
            if (this.resolved) {
               return ((this.setPlaceholders != null ? -244930018 + 244930019 : -126989316 + 126989316) != 0);
            } else {
               this.resolved = (((90926174 ^ -90926173) + ((90926174 & -90926173) << 1)) != 0);
               Class var2 = (Class)_jvm_bridge_14(
                     this.reflection,
                     new String(
                        new char[]{
                           (char)(30333 ^ 30224),
                           (char)(11931 ^ 12030),
                           (char)(15004 ^ 15026),
                           (char)('諢' ^ '誁'),
                           (char)(27518 ^ 27410),
                           (char)('\udc3d' ^ '\udc54'),
                           (char)('푇' ^ '퐷'),
                           (char)('阇' ^ '阩'),
                           (char)('넇' ^ '녷'),
                           (char)(7777 ^ 7693),
                           (char)('ힼ' ^ 'ퟝ'),
                           (char)('의' ^ '윻'),
                           (char)(29105 ^ 29140),
                           (char)(4906 ^ 4930),
                           (char)('躔' ^ '軻'),
                           (char)('\ue3dc' ^ '\ue3b0'),
                           (char)('ꢒ' ^ 'ꣶ'),
                           (char)(17951 ^ 18042),
                           (char)(17194 ^ 17240),
                           (char)('齷' ^ '鼖'),
                           (char)('驠' ^ '騐'),
                           (char)('룃' ^ '뢪'),
                           (char)(10376 ^ 10406),
                           (char)(12889 ^ 12809),
                           (char)(22904 ^ 22804),
                           (char)('\uef2b' ^ '\uef4a'),
                           (char)('츛' ^ '칸'),
                           (char)(4232 ^ 4333),
                           (char)(30809 ^ 30769),
                           (char)(20475 ^ 20372),
                           (char)('퀬' ^ '큀'),
                           (char)(6137 ^ 6045),
                           (char)('풵' ^ '퓐'),
                           (char)('돧' ^ '뎕'),
                           (char)(15979 ^ 15914),
                           (char)('깯' ^ '긿'),
                           (char)(7442 ^ 7515)
                        }
                     )
                  )
                  .orElse(null);
               if (var2 == null) {
                  return ((-24525916 + 24525916) != 0);
               } else {
                  ReflectionAccessor var10000 = this.reflection;
                  String var10002 = _str_aae3c6(0, 1176131015);
                  Class[] var10003 = new Class[-504252549 ^ -504252551];
                  var10003[1980279553 ^ 1980279553] = OfflinePlayer.class;
                  var10003[(165738192 ^ -165738191) + ((165738192 & -165738191) << 1)] = String.class;
                  Method var3 = (Method)_jvm_bridge_15(var10000, var2, var10002, var10003).orElse(null);
                  if (var3 == null) {
                     this.log.warning(_str_aae3c6(1, -668055966));
                     return (((178269303 ^ -178269303) + ((178269303 & -178269303) << 1)) != 0);
                  } else {
                     this.setPlaceholders = var3;
                     return (((234796363 ^ -234796362) + ((234796363 & -234796362) << 1)) != 0);
                  }
               }
            }
         }
      }
   }

   private static void _native_clinit_11() {
      _c_ab020b = new String[8];
      _b_2fbf88 = new byte[8][];
      _str_chunk_0();
      _sec_8d2349();
   }

   private static boolean _jvm_bridge_12(PlaceholderHook var0) {
      return var0.ensureApi();
   }

   private static Object _jvm_bridge_13(ReflectionAccessor var0, Method var1, Object var2, Object[] var3) {
      return var0.invokeSafe(var1, var2, var3);
   }

   private static Optional _jvm_bridge_14(ReflectionAccessor var0, String var1) {
      return var0.findClass(var1);
   }

   private static Optional _jvm_bridge_15(ReflectionAccessor var0, Class var1, String var2, Class[] var3) {
      return var0.findMethod(var1, var2, var3);
   }
}
