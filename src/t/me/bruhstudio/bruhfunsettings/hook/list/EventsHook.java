package t.me.bruhstudio.bruhfunsettings.hook.list;

import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.Optional;
import java.util.UUID;
import java.util.logging.Logger;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunsettings.hook.helper.ReflectionAccessor;

public final class EventsHook {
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
   private static final String PLAYER_SOUNDS = "playerSounds";
   private final Logger log;
   private final ReflectionAccessor reflection;
   private volatile Object sounds;
   private volatile Method mainVolume;
   private volatile Method miniVolume;
   private volatile Method setMainVolume;
   private volatile Method setMiniVolume;
   private volatile Method mainMessage;
   private volatile Method miniMessage;
   private volatile Method setMainMessage;
   private volatile Method setMiniMessage;
   private volatile boolean resolved;
   private static String[] _c_de142e;
   private static byte[][] _b_142b1a;

   public EventsHook(Logger var1, ReflectionAccessor var2) {
      this.log = var1;
      this.reflection = var2;
   }

   public boolean available() {
      return this._native_api_17();
   }

   public int mainVolume(UUID var1) {
      return this._native_api_18(var1);
   }

   public int miniVolume(UUID var1) {
      return this._native_api_19(var1);
   }

   public void mainVolume(UUID var1, int var2) {
      this._native_api_20(var1, var2);
   }

   public void miniVolume(UUID var1, int var2) {
      this._native_api_21(var1, var2);
   }

   public boolean mainMessage(UUID var1) {
      return this._native_api_22(var1);
   }

   public boolean miniMessage(UUID var1) {
      return this._native_api_23(var1);
   }

   public void mainMessage(UUID var1, boolean var2) {
      this._native_api_24(var1, var2);
   }

   public void miniMessage(UUID var1, boolean var2) {
      this._native_api_25(var1, var2);
   }

   private int number(Method var1, UUID var2) {
      return this._native_api_26(var1, var2);
   }

   private boolean flag(Method var1, UUID var2) {
      return this._native_api_27(var1, var2);
   }

   private boolean ensureApi() {
      return this._native_api_28();
   }

   @Nullable
   private Object holder(Class<?> var1) {
      return this._native_api_29(var1);
   }

   private static void _sec_48d475() {
   }

   static {
      _native_clinit_30();
   }

   private static String _str_de759f(int var0, int var1) {
      String var2 = _c_de142e[var0];
      switch (var2 != null ? -184152814 : 136732983) {
         case -184152814:
            return var2;
         case 136732983:
            byte[] var3 = _b_142b1a[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               43, -123, 7, -13, 44, -23, -72, -63, 2, 53, 60, 69, 81, 87, -119, -84, -126, 30, 28, 30, 58, -46, 31, 126, -4, 7, -114, -10, 65, -3, -67, -37
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1867475784 : 859999858) {
                  case -1867475784:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1514097764) {
                        case 1514097764:
                           continue;
                        default:
                           throw null;
                     }
                  case 859999858:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_de142e[var0] = var7;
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
      _b_142b1a[0] = new byte[]{
         124,
         113,
         -69,
         -4,
         33,
         81,
         27,
         -34,
         73,
         -100,
         -103,
         90,
         22,
         -28,
         55,
         -24,
         -61,
         -74,
         -72,
         28,
         127,
         125,
         -96,
         113,
         -87,
         -72,
         49,
         -24,
         17,
         9,
         13,
         -63,
         97,
         113,
         -108,
         -21,
         122,
         91,
         47,
         -34,
         79,
         -86,
         -101,
         74,
         28,
         -7,
         43,
         -121,
         -47,
         -83
      };
      _b_142b1a[1] = new byte[]{-69, -92, -119, 105, -121, -58, 51, 64, -110, 16};
      _b_142b1a[2] = new byte[]{-128, 97, -87, -52, -68, 11, 20, -30, -87, -35};
      _b_142b1a[3] = new byte[]{-10, -127, 4, 14, -29, -31, -95, 39, -61, 56, 62, -104, -102};
      _b_142b1a[4] = new byte[]{-20, -54, 126, -84, -15, -83, -36, -123, -39, 115, 68, 58, -128};
      _b_142b1a[5] = new byte[]{-44, 31, -84, -7, -19, 122, 21, -46, -35, -73, -103, 79, -77, -24, 62, -74};
      _b_142b1a[6] = new byte[]{122, 5, -10, 91, 67, 104, 72, 119, 115, -83, -61, -19, 29, -14, 100, 20};
      _b_142b1a[7] = new byte[]{65, -56, 37, -103, 93, -82, -103, -75, 122, 116, 4, 47, 56, 30, -88, -5, -42, 69, 45};
      _b_142b1a[8] = new byte[]{48, 122, 24, 59, 44, 28, -92, 23, 3, -63, 62, -115, 73, -84, -107, 89, -89, -9, 16};
      _b_142b1a[9] = new byte[]{
         -28,
         -27,
         81,
         126,
         -25,
         -114,
         -11,
         65,
         -39,
         66,
         113,
         -44,
         -113,
         127,
         -118,
         -103,
         -109,
         -36,
         -118,
         42,
         21,
         16,
         -126,
         75,
         -27,
         -60,
         38,
         51,
         -100,
         -125,
         -1,
         71,
         -29,
         -27,
         119,
         121,
         -12,
         -107,
         -1,
         87,
         -113,
         -9,
         -94,
         112,
         73,
         -107,
         30,
         -103,
         -111,
         -35,
         -66,
         42,
         21,
         17,
         -65,
         75,
         -18,
         -59,
         16,
         -62,
         103,
         -61,
         -66,
         -18,
         59,
         71,
         -108,
         -57,
         0,
         42,
         25,
         -11,
         47,
         -9,
         -95,
         112,
         69,
         -107,
         16,
         -103,
         -105,
         44,
         -17,
         76,
         71,
         114,
         -19,
         24,
         -127,
         -81,
         125,
         -83,
         60,
         93,
         -66,
         -18,
         62,
         71,
         -106,
         -58,
         52,
         43,
         38,
         -11,
         45,
         -9,
         -95,
         112,
         78,
         101,
         122,
         -12,
         -1,
         -71,
         -17,
         79,
         71,
         126,
         -19,
         26,
         -128,
         -105,
         124,
         -112,
         60,
         80,
         78,
         -125,
         87,
         28
      };
   }

   private static void _str_chunk_1() {
      _b_142b1a[10] = new byte[]{-48, 110, -100, -46, -108, 23, 40, -20, -74, -123, -86, 101, -16, -83};
      _b_142b1a[11] = new byte[]{-109, 42, -64, 60, -116, 66, 43, 14, -70, -113, -22, -124, -11, -16, 78, 115, 116, -74, -50, -47, -128, 105, -34, -67};
      _b_142b1a[12] = new byte[]{-75, -122, 60, -122, -15, -8, -107, -74, -63};
      _b_142b1a[13] = new byte[]{-53, -46, 99, -12, -125, -77, -33};
      _b_142b1a[14] = new byte[]{-115, -114, -66, 95, -98};
      _b_142b1a[15] = new byte[]{111, -3, -30, -76, 104, -112};
   }

   private boolean _native_api_17() {
      switch ((4119 * 4120 & 1) != 0 ? 1606305076 : 697293743) {
         case 697293743:
            return _jvm_bridge_31(this);
         case 1606305076:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_18(UUID var1) {
      switch ((4655 * 4656 & 1) != 0 ? -154087410 : -757729859) {
         case -757729859:
            return switch (_jvm_bridge_32(this) ? 405942663 : 1296961818) {
               case 405942663 -> {
                  yield _jvm_bridge_33(this, this.mainVolume, var1);
                  switch (336059132) {
                     case 336059132:
                     default:
                        throw null;
                  }
               }
               case 1296961818 -> -204429373 + 204429448;
               default -> throw null;
            };
         case -154087410:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_19(UUID var1) {
      switch ((6258 * 6259 & 1) != 0 ? -888325308 : 1078711923) {
         case -888325308:
            throw null;
         case 1078711923:
            return switch (_jvm_bridge_34(this) ? -1791691809 : -1905915281) {
               case -1905915281 -> 1999642898 ^ 1999642969;
               case -1791691809 -> {
                  yield _jvm_bridge_35(this, this.miniVolume, var1);
                  switch (-1448722534) {
                     case -1448722534:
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

   private void _native_api_20(UUID var1, int var2) {
      switch ((6228 * 6229 & 1) != 0 ? -1788335127 : 539320713) {
         case -1788335127:
            throw null;
         case 539320713:
            switch (_jvm_bridge_36(this) ? 583315351 : 2105634220) {
               case 583315351:
                  ReflectionAccessor var10000 = this.reflection;
                  Method var10001 = this.setMainVolume;
                  Object var10002 = this.sounds;
                  Object[] var10003 = new Object[(199930617 ^ -199930615) + ((199930617 & -199930615) << 1)];
                  var10003[1552200723 ^ 1552200723] = var1;
                  var10003[(130532749 ^ -130532748) + ((130532749 & -130532748) << 1)] = var2;
                  _jvm_bridge_37(var10000, var10001, var10002, var10003);
               case 2105634220:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_21(UUID var1, int var2) {
      switch ((6086 * 6087 & 1) != 0 ? -614658132 : -707052854) {
         case -707052854:
            switch (_jvm_bridge_38(this) ? 383543961 : 1893662485) {
               case 383543961:
                  ReflectionAccessor var10000 = this.reflection;
                  Method var10001 = this.setMiniVolume;
                  Object var10002 = this.sounds;
                  Object[] var10003 = new Object[-208409201 + 208409203];
                  var10003[-136265724 + 136265724] = var1;
                  var10003[-146751086 ^ -146751085] = var2;
                  _jvm_bridge_39(var10000, var10001, var10002, var10003);
               case 1893662485:
                  return;
               default:
                  throw null;
            }
         case -614658132:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_22(UUID var1) {
      switch ((4377 * 4378 & 1) != 0 ? 1714148550 : 1173968087) {
         case 1173968087:
            return ((switch (_jvm_bridge_40(this) ? 29212387 : -1252556697) {
               case 29212387 -> {
                  switch (_jvm_bridge_41(this, this.mainMessage, var1) ? -611592579 : 794603046) {
                     case -611592579:
                        yield (246649342 ^ -246649341) + ((246649342 & -246649341) << 1);
                        switch (928192485) {
                           case 928192485:
                           default:
                              throw null;
                        }
                     case 794603046:
                        break;
                     default:
                        throw null;
                  }
               }
               case -1252556697 -> (224638288 ^ -224638288) + ((224638288 & -224638288) << 1);
               default -> throw null;
            }) != 0);
         case 1714148550:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_23(UUID var1) {
      switch ((8040 * 8041 & 1) != 0 ? 42610292 : -725263351) {
         case -725263351:
            return ((switch (_jvm_bridge_42(this) ? 821452225 : 1847114917) {
               case 821452225 -> {
                  switch (_jvm_bridge_43(this, this.miniMessage, var1) ? -1819441570 : 1775498665) {
                     case -1819441570:
                        yield (215254299 ^ -215254298) + ((215254299 & -215254298) << 1);
                        switch (1335309553) {
                           case 1335309553:
                           default:
                              throw null;
                        }
                     case 1775498665:
                        break;
                     default:
                        throw null;
                  }
               }
               case 1847114917 -> -1347962097 ^ -1347962097;
               default -> throw null;
            }) != 0);
         case 42610292:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_24(UUID var1, boolean var2) {
      switch ((9364 * 9365 & 1) != 0 ? -1046935833 : 153467997) {
         case -1046935833:
            throw null;
         case 153467997:
            switch (_jvm_bridge_44(this) ? -894915887 : -732769986) {
               case -894915887:
                  ReflectionAccessor var10000 = this.reflection;
                  Method var10001 = this.setMainMessage;
                  Object var10002 = this.sounds;
                  Object[] var10003 = new Object[-84837161 + 84837163];
                  var10003[(101959463 ^ -101959463) + ((101959463 & -101959463) << 1)] = var1;
                  var10003[-62516146 + 62516147] = var2;
                  _jvm_bridge_45(var10000, var10001, var10002, var10003);
               case -732769986:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_25(UUID var1, boolean var2) {
      switch ((3459 * 3460 & 1) != 0 ? -1284213667 : 695962377) {
         case -1284213667:
            throw null;
         case 695962377:
            switch (_jvm_bridge_46(this) ? 1732412556 : 579343339) {
               case 1732412556:
                  ReflectionAccessor var10000 = this.reflection;
                  Method var10001 = this.setMiniMessage;
                  Object var10002 = this.sounds;
                  Object[] var10003 = new Object[-575189892 ^ -575189890];
                  var10003[(195131045 ^ -195131045) + ((195131045 & -195131045) << 1)] = var1;
                  var10003[-8444939 + 8444940] = var2;
                  _jvm_bridge_47(var10000, var10001, var10002, var10003);
               case 579343339:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private int _native_api_26(Method var1, UUID var2) {
      switch ((6017 * 6018 & 1) != 0 ? -1030933825 : -1642615656) {
         case -1642615656:
            Object var10003;
            ((Object[])var10003)[1978461435 ^ 1978461435] = var2;
            Object var10000;
            Object var10002;
            Object var3 = _jvm_bridge_48((ReflectionAccessor)var10000, var1, var10002, (Object[])var10003);

            var10003 = new Object[(160484202 ^ -160484201) + ((160484202 & -160484201) << 1)];
            return switch (var3 instanceof Integer ? 631588607 : 1773357573) {
               case 631588607 -> {
                  yield (Integer)var3;
                  switch (-1304024371) {
                     case -1304024371:
                     default:
                        throw null;
                  }
               }
               case 1773357573 -> (242371475 ^ -242371400) + ((242371475 & -242371400) << 1);
               default -> throw null;
            };
         case -1030933825:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_27(Method var1, UUID var2) {
      switch ((684 * 685 & 1) != 0 ? -1462588258 : 1954615589) {
         case -1462588258:
            throw null;
         case 1954615589:
            Object var10003;
            ((Object[])var10003)[-978122628 ^ -978122628] = var2;
            Object var10000;
            Object var10002;
            Object var3 = _jvm_bridge_49((ReflectionAccessor)var10000, var1, var10002, (Object[])var10003);

            var10003 = new Object[1449728764 ^ 1449728765];
            return ((switch (var3 instanceof Boolean ? -2057159876 : -1934696893) {
               case -2057159876 -> {
                  switch ((Boolean)var3 ? -726261321 : -105881237) {
                     case -726261321:
                        yield -235682105 + 235682106;
                        switch (1179109231) {
                           case 1179109231:
                           default:
                              throw null;
                        }
                     case -105881237:
                        break;
                     default:
                        throw null;
                  }
               }
               case -1934696893 -> -166516626 + 166516626;
               default -> throw null;
            }) != 0);
         default:
            throw null;
      }
   }

   private boolean _native_api_28() {
      if ((8581 * 8582 & 1) != 0) {
         throw null;
      } else if (this.sounds != null) {
         return (((166471561 ^ -166471560) + ((166471561 & -166471560) << 1)) != 0);
      } else {
         synchronized (this) {
            if (this.sounds != null) {
               return (((166374786 ^ -166374785) + ((166374786 & -166374785) << 1)) != 0);
            } else if (this.resolved) {
               return (((66762615 ^ -66762615) + ((66762615 & -66762615) << 1)) != 0);
            } else {
               Class var2 = (Class)_jvm_bridge_50(this.reflection, _str_de759f(0, 1792137763)).orElse(null);
               if (var2 == null) {
                  this.resolved = ((-133968959 + 133968960) != 0);
                  return ((-864804453 ^ -864804453) != 0);
               } else {
                  Object var3 = _jvm_bridge_51(this, var2);
                  if (var3 == null) {
                     return (((54498479 ^ -54498479) + ((54498479 & -54498479) << 1)) != 0);
                  } else {
                     Class var4 = var3.getClass();
                     Method[] var10000 = new Method[1621059593 ^ 1621059585];
                     int var10002 = -159624253 + 159624253;
                     ReflectionAccessor var10003 = this.reflection;
                     String var10005 = _str_de759f(1, -186171139);
                     Class[] var10006 = new Class[-97604712 + 97604713];
                     var10006[-110808361 ^ -110808361] = UUID.class;
                     var10000[var10002] = (Method)_jvm_bridge_52(var10003, var4, var10005, var10006).orElse(null);
                     var10002 = -176073698 + 176073699;
                     var10003 = this.reflection;
                     var10005 = _str_de759f(2, 1455459782);
                     var10006 = new Class[-211729389 + 211729390];
                     var10006[-188500400 + 188500400] = UUID.class;
                     var10000[var10002] = (Method)_jvm_bridge_53(var10003, var4, var10005, var10006).orElse(null);
                     var10002 = -193231065 + 193231067;
                     var10003 = this.reflection;
                     var10005 = _str_de759f(3, -1334353490);
                     var10006 = new Class[87581191 ^ 87581189];
                     var10006[-169799171 + 169799171] = UUID.class;
                     var10006[1118941764 ^ 1118941765] = int.class;
                     var10000[var10002] = (Method)_jvm_bridge_54(var10003, var4, var10005, var10006).orElse(null);
                     var10002 = (58129444 ^ -58129441) + ((58129444 & -58129441) << 1);
                     var10003 = this.reflection;
                     var10005 = _str_de759f(4, 302852788);
                     var10006 = new Class[156229297 ^ 156229299];
                     var10006[(50826343 ^ -50826343) + ((50826343 & -50826343) << 1)] = UUID.class;
                     var10006[695772493 ^ 695772492] = int.class;
                     var10000[var10002] = (Method)_jvm_bridge_55(var10003, var4, var10005, var10006).orElse(null);
                     var10002 = 1420899386 ^ 1420899390;
                     var10003 = this.reflection;
                     var10005 = _str_de759f(5, 2110059148);
                     var10006 = new Class[-1000083458 ^ -1000083457];
                     var10006[(9339747 ^ -9339747) + ((9339747 & -9339747) << 1)] = UUID.class;
                     var10000[var10002] = (Method)_jvm_bridge_56(var10003, var4, var10005, var10006).orElse(null);
                     var10002 = -128219729 + 128219734;
                     var10003 = this.reflection;
                     var10005 = _str_de759f(6, -543234014);
                     var10006 = new Class[-16882118 + 16882119];
                     var10006[-64215111 + 64215111] = UUID.class;
                     var10000[var10002] = (Method)_jvm_bridge_57(var10003, var4, var10005, var10006).orElse(null);
                     var10002 = -205044981 + 205044987;
                     var10003 = this.reflection;
                     var10005 = _str_de759f(7, 961947673);
                     var10006 = new Class[-1632286188 ^ -1632286186];
                     var10006[1311027133 ^ 1311027133] = UUID.class;
                     var10006[-253741103 + 253741104] = boolean.class;
                     var10000[var10002] = (Method)_jvm_bridge_58(var10003, var4, var10005, var10006).orElse(null);
                     var10002 = (174256410 ^ -174256403) + ((174256410 & -174256403) << 1);
                     var10003 = this.reflection;
                     var10005 = _str_de759f(8, -1687446936);
                     var10006 = new Class[-105136809 + 105136811];
                     var10006[-23363596 + 23363596] = UUID.class;
                     var10006[-111283587 + 111283588] = boolean.class;
                     var10000[var10002] = (Method)_jvm_bridge_59(var10003, var4, var10005, var10006).orElse(null);
                     Method[] var5 = var10000;
                     Method[] var6 = var5;
                     int var7 = var5.length;

                     for (int var8 = (254629048 ^ -254629048) + ((254629048 & -254629048) << 1); var8 < var7; var8++) {
                        Method var9 = var6[var8];
                        if (var9 == null) {
                           this.resolved = ((-668579410 ^ -668579409) != 0);
                           this.log.warning(_str_de759f(9, -450686291));
                           return ((133633873 ^ 133633873) != 0);
                        }
                     }

                     this.mainVolume = var5[-1183313772 ^ -1183313772];
                     this.miniVolume = var5[(164209543 ^ -164209542) + ((164209543 & -164209542) << 1)];
                     this.setMainVolume = var5[(209997947 ^ -209997945) + ((209997947 & -209997945) << 1)];
                     this.setMiniVolume = var5[-110455123 + 110455126];
                     this.mainMessage = var5[-159336548 + 159336552];
                     this.miniMessage = var5[-1692166579 ^ -1692166584];
                     this.setMainMessage = var5[1688021939 ^ 1688021941];
                     this.setMiniMessage = var5[-770710720 ^ -770710713];
                     this.sounds = var3;
                     this.resolved = ((-7929233 + 7929234) != 0);
                     return (((30536008 ^ -30536007) + ((30536008 & -30536007) << 1)) != 0);
                  }
               }
            }
         }
      }
   }

   private Object _native_api_29(Class<?> var1) {
      switch ((463 * 464 & 1) != 0 ? 1377700598 : -1768191736) {
         case -1768191736:
            Method var2 = (Method)_jvm_bridge_60(
                  this.reflection,
                  var1,
                  new String(new char[]{(char)(7565 ^ 7658), (char)('\uefad' ^ '\uefc8'), (char)(14315 ^ 14239)}),
                  new Class[-208922956 + 208922956]
               )
               .orElse(null);
            Method var3 = (Method)_jvm_bridge_61(
                  this.reflection,
                  var1,
                  new String(
                     new char[]{
                        (char)('뙅' ^ '똵'),
                        (char)('튱' ^ '틝'),
                        (char)('\udfa8' ^ '\udfc9'),
                        (char)('ꪛ' ^ 'ꫢ'),
                        (char)('큢' ^ '퀇'),
                        (char)(27719 ^ 27701),
                        (char)(18992 ^ 19043),
                        (char)(8633 ^ 8662),
                        (char)('\ud806' ^ '\ud873'),
                        (char)(24467 ^ 24573),
                        (char)('陹' ^ '阝'),
                        (char)('鮁' ^ '鯲')
                     }
                  ),
                  new Class[(154961725 ^ -154961725) + ((154961725 & -154961725) << 1)]
               )
               .orElse(null);
            switch (var2 != null ? -19590890 : -382512234) {
               case -19590890:
                  switch (var3 != null ? 498936780 : -1883512254) {
                     case -1883512254:
                        break;
                     case 498936780:
                        Object var4 = _jvm_bridge_62(this.reflection, var2, null, new Object[-19206787 + 19206787]);

                        return switch (var4 == null ? -1924348101 : -552193541) {
                           case -1924348101 -> {
                              yield null;
                              switch (1847703324) {
                                 case 1847703324:
                                 default:
                                    throw null;
                              }
                           }
                           case -552193541 -> _jvm_bridge_63(this.reflection, var3, var4, new Object[-1118337 + 1118337]);
                           default -> throw null;
                        };
                     default:
                        throw null;
                  }
               case -382512234:
                  return null;
               default:
                  throw null;
            }
         case 1377700598:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_30() {
      _c_de142e = new String[16];
      _b_142b1a = new byte[16][];
      _str_chunk_0();
      _str_chunk_1();
      _sec_48d475();
   }

   private static boolean _jvm_bridge_31(EventsHook var0) {
      return var0.ensureApi();
   }

   private static boolean _jvm_bridge_32(EventsHook var0) {
      return var0.ensureApi();
   }

   private static int _jvm_bridge_33(EventsHook var0, Method var1, UUID var2) {
      return var0.number(var1, var2);
   }

   private static boolean _jvm_bridge_34(EventsHook var0) {
      return var0.ensureApi();
   }

   private static int _jvm_bridge_35(EventsHook var0, Method var1, UUID var2) {
      return var0.number(var1, var2);
   }

   private static boolean _jvm_bridge_36(EventsHook var0) {
      return var0.ensureApi();
   }

   private static Object _jvm_bridge_37(ReflectionAccessor var0, Method var1, Object var2, Object[] var3) {
      return var0.invokeSafe(var1, var2, var3);
   }

   private static boolean _jvm_bridge_38(EventsHook var0) {
      return var0.ensureApi();
   }

   private static Object _jvm_bridge_39(ReflectionAccessor var0, Method var1, Object var2, Object[] var3) {
      return var0.invokeSafe(var1, var2, var3);
   }

   private static boolean _jvm_bridge_40(EventsHook var0) {
      return var0.ensureApi();
   }

   private static boolean _jvm_bridge_41(EventsHook var0, Method var1, UUID var2) {
      return var0.flag(var1, var2);
   }

   private static boolean _jvm_bridge_42(EventsHook var0) {
      return var0.ensureApi();
   }

   private static boolean _jvm_bridge_43(EventsHook var0, Method var1, UUID var2) {
      return var0.flag(var1, var2);
   }

   private static boolean _jvm_bridge_44(EventsHook var0) {
      return var0.ensureApi();
   }

   private static Object _jvm_bridge_45(ReflectionAccessor var0, Method var1, Object var2, Object[] var3) {
      return var0.invokeSafe(var1, var2, var3);
   }

   private static boolean _jvm_bridge_46(EventsHook var0) {
      return var0.ensureApi();
   }

   private static Object _jvm_bridge_47(ReflectionAccessor var0, Method var1, Object var2, Object[] var3) {
      return var0.invokeSafe(var1, var2, var3);
   }

   private static Object _jvm_bridge_48(ReflectionAccessor var0, Method var1, Object var2, Object[] var3) {
      return var0.invokeSafe(var1, var2, var3);
   }

   private static Object _jvm_bridge_49(ReflectionAccessor var0, Method var1, Object var2, Object[] var3) {
      return var0.invokeSafe(var1, var2, var3);
   }

   private static Optional _jvm_bridge_50(ReflectionAccessor var0, String var1) {
      return var0.findClass(var1);
   }

   private static Object _jvm_bridge_51(EventsHook var0, Class var1) {
      return var0.holder(var1);
   }

   private static Optional _jvm_bridge_52(ReflectionAccessor var0, Class var1, String var2, Class[] var3) {
      return var0.findMethod(var1, var2, var3);
   }

   private static Optional _jvm_bridge_53(ReflectionAccessor var0, Class var1, String var2, Class[] var3) {
      return var0.findMethod(var1, var2, var3);
   }

   private static Optional _jvm_bridge_54(ReflectionAccessor var0, Class var1, String var2, Class[] var3) {
      return var0.findMethod(var1, var2, var3);
   }

   private static Optional _jvm_bridge_55(ReflectionAccessor var0, Class var1, String var2, Class[] var3) {
      return var0.findMethod(var1, var2, var3);
   }

   private static Optional _jvm_bridge_56(ReflectionAccessor var0, Class var1, String var2, Class[] var3) {
      return var0.findMethod(var1, var2, var3);
   }

   private static Optional _jvm_bridge_57(ReflectionAccessor var0, Class var1, String var2, Class[] var3) {
      return var0.findMethod(var1, var2, var3);
   }

   private static Optional _jvm_bridge_58(ReflectionAccessor var0, Class var1, String var2, Class[] var3) {
      return var0.findMethod(var1, var2, var3);
   }

   private static Optional _jvm_bridge_59(ReflectionAccessor var0, Class var1, String var2, Class[] var3) {
      return var0.findMethod(var1, var2, var3);
   }

   private static Optional _jvm_bridge_60(ReflectionAccessor var0, Class var1, String var2, Class[] var3) {
      return var0.findMethod(var1, var2, var3);
   }

   private static Optional _jvm_bridge_61(ReflectionAccessor var0, Class var1, String var2, Class[] var3) {
      return var0.findMethod(var1, var2, var3);
   }

   private static Object _jvm_bridge_62(ReflectionAccessor var0, Method var1, Object var2, Object[] var3) {
      return var0.invokeSafe(var1, var2, var3);
   }

   private static Object _jvm_bridge_63(ReflectionAccessor var0, Method var1, Object var2, Object[] var3) {
      return var0.invokeSafe(var1, var2, var3);
   }
}
