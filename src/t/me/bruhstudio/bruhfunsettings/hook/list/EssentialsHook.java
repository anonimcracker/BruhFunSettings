package t.me.bruhstudio.bruhfunsettings.hook.list;

import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.Optional;
import java.util.logging.Logger;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunsettings.hook.helper.ReflectionAccessor;

public final class EssentialsHook {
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
   private static final String[] GETTERS = new String[]{
      _str_714daf(3, -1117445454), _str_714daf(4, 522170223), _str_714daf(5, 1893183277), _str_714daf(6, -762420968)
   };
   private static final String[] SETTERS = new String[]{
      _str_714daf(7, 877062101), _str_714daf(8, -1770438912), _str_714daf(9, -399400115), _str_714daf(10, 1240007358)
   };
   private static final int IGNORE_MSG = 0;
   private static final int AUTO_TELEPORT = 1;
   private static final int TELEPORT_ENABLED = 2;
   private static final int ACCEPTING_PAY = 3;
   private final Logger log;
   private final ReflectionAccessor reflection;
   private volatile Object essentials;
   private volatile Method getUser;
   private volatile Method[] getters;
   private volatile Method[] setters;
   private volatile boolean resolved;
   private static String[] _c_51bfa4 = new String[17];
   private static byte[][] _b_af52fb = new byte[17][];

   public EssentialsHook(Logger var1, ReflectionAccessor var2) {
      this.log = var1;
      this.reflection = var2;
   }

   public boolean available() {
      return this._native_api_20();
   }

   public boolean ignoreMsg(Player var1) {
      return this._native_api_21(var1);
   }

   public void ignoreMsg(Player var1, boolean var2) {
      this._native_api_22(var1, var2);
   }

   public boolean autoTeleport(Player var1) {
      return this._native_api_23(var1);
   }

   public void autoTeleport(Player var1, boolean var2) {
      this._native_api_24(var1, var2);
   }

   public boolean teleportEnabled(Player var1) {
      return this._native_api_25(var1);
   }

   public void teleportEnabled(Player var1, boolean var2) {
      this._native_api_26(var1, var2);
   }

   public boolean acceptingPay(Player var1) {
      return this._native_api_27(var1);
   }

   public void acceptingPay(Player var1, boolean var2) {
      this._native_api_28(var1, var2);
   }

   private boolean flag(Player var1, int var2) {
      return this._native_api_29(var1, var2);
   }

   private void flag(Player var1, int var2, boolean var3) {
      this._native_api_30(var1, var2, var3);
   }

   @Nullable
   private Object user(Player var1) {
      return this._native_api_31(var1);
   }

   private boolean ensureApi() {
      return this._native_api_32();
   }

   @Nullable
   private Method[] methods(Class<?> var1, String[] var2, boolean var3) {
      return this._native_api_33(var1, var2, var3);
   }

   @Nullable
   private Object plugin(Class<?> var1) {
      return this._native_api_34(var1);
   }

   static {
      _str_chunk_0();
      _str_chunk_1();
      _sec_fbfe2d();
   }

   private static void _sec_fbfe2d() {
   }

   private static String[] _f_e306fd() {
      return GETTERS;
   }

   private static String[] _f_a0b74b() {
      return SETTERS;
   }

   private static String _str_714daf(int var0, int var1) {
      String var2 = _c_51bfa4[var0];
      switch (var2 != null ? -1551128377 : -1557963349) {
         case -1557963349:
            byte[] var3 = _b_af52fb[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -62,
               -38,
               31,
               33,
               -63,
               -18,
               -96,
               -23,
               -120,
               -86,
               -104,
               126,
               -16,
               -50,
               30,
               107,
               -23,
               74,
               -105,
               33,
               -74,
               85,
               -103,
               21,
               -104,
               29,
               -41,
               43,
               -82,
               6,
               -110,
               -31
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 273538423 : 726149171) {
                  case 273538423:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (287518967) {
                        case 287518967:
                           continue;
                        default:
                           throw null;
                     }
                  case 726149171:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_51bfa4[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case -1551128377:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_af52fb[0] = new byte[]{109, 9, -79, 104, 104, 51, 17, -6, 44, 36, 54, 124, 18, 23, -82, 127, 64, -104, 32, 47, 27, -123, 41, 92, 1, -46, 113, 62};
      _b_af52fb[1] = new byte[]{1, 51, -99, -115, 22, 7, 36};
      _b_af52fb[2] = new byte[]{
         -80,
         -121,
         -63,
         31,
         -72,
         -76,
         100,
         -45,
         -13,
         -9,
         15,
         5,
         -122,
         -112,
         -38,
         16,
         46,
         -39,
         -22,
         -49,
         113,
         -49,
         -28,
         -16,
         94,
         -78,
         -85,
         -14,
         104,
         -85,
         -17,
         5,
         5,
         65,
         98,
         -57,
         -6,
         -32,
         -35,
         15,
         79,
         52,
         -28,
         -92,
         54,
         98,
         98,
         -80,
         46,
         -38,
         -22,
         -61,
         113,
         -63,
         -28,
         -10,
         -81,
         94,
         9,
         23,
         -106,
         92,
         79,
         -37,
         -6,
         -124,
         -45,
         3,
         -10,
         16,
         -80,
         98,
         42,
         84,
         -127,
         -11,
         89,
         49,
         50,
         -31,
         124,
         -75,
         -71,
         -86,
         30,
         -85,
         -119,
         -97,
         4
      };
      _b_af52fb[3] = new byte[]{25, -117, 51, -5, 29, -93, -73, 49, 119, -5, -102};
      _b_af52fb[4] = new byte[]{-60, 6, 65, 75, -38, 46, -21, -109, -117, 96, -9, 14, -19, 21, 68, 26, -25, -121, -28, 91, -67};
      _b_af52fb[5] = new byte[]{-122, 6, -100, 52, -128, 36, 7, -10, -41, 113, 10, 96, -68, 3, -91, 126, -96};
      _b_af52fb[6] = new byte[]{-77, -56, -48, -112, -70, -22, 94, 79, -7, -91, 113, -4, -119, -42};
      _b_af52fb[7] = new byte[]{100, 88, 45, 92, 115, 103, -119, -81, 56, 0, -83, 45};
      _b_af52fb[8] = new byte[]{-79, -128, 18, -10, -76, -91, -74, 43, -19, -7, -124, -104, -97, -125, 19, -72, -121, 20, -116, -37, -45, 14};
      _b_af52fb[9] = new byte[]{-4, 28, 90, -99, -23, 33, -12, 113, -86, 123, -35, -45, -45, 12, 77, -17, -63, -115};
      _b_af52fb[10] = new byte[]{15, -67, -126, 41, 28, -113, 44, -48, 66, -63, 31, 80, 30, -83, -114};
      _b_af52fb[11] = new byte[]{-111, -32, -39, -17, -47, -63, 109, 43, -108, -53, 83, -79, -7, -27};
      _b_af52fb[12] = new byte[]{126, 55, 48, 69, 101, 7, -37, -115, 52, 82, -90, 20, 80, 43, 49, 31, 27, -96, -83, 69, 8, -84, -80, 125};
   }

   private static void _str_chunk_1() {
      _b_af52fb[13] = new byte[]{-19, 105, 121, 59, -83, 79, -48, -15, -6};
      _b_af52fb[14] = new byte[]{-5, 76, -79, -124, -73, 117, 13};
      _b_af52fb[15] = new byte[]{103, -56, -1, 98, 112};
      _b_af52fb[16] = new byte[]{-59, -122, -35, -51, -58, -77};
   }

   private boolean _native_api_20() {
      switch ((7977 * 7978 & 1) != 0 ? 1719908163 : 1635288401) {
         case 1635288401:
            return _jvm_bridge_35(this);
         case 1719908163:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_21(Player var1) {
      switch ((5608 * 5609 & 1) != 0 ? 411163297 : 1669412084) {
         case 411163297:
            throw null;
         case 1669412084:
            return _jvm_bridge_36(this, var1, -236728171 + 236728171);
         default:
            throw null;
      }
   }

   private void _native_api_22(Player var1, boolean var2) {
      switch ((2119 * 2120 & 1) != 0 ? -193052384 : -43929162) {
         case -193052384:
            throw null;
         case -43929162:
            _jvm_bridge_37(this, var1, -1374873263 ^ -1374873263, var2);
            return;
         default:
            throw null;
      }
   }

   private boolean _native_api_23(Player var1) {
      switch ((7709 * 7710 & 1) != 0 ? -2118185933 : 2064801068) {
         case -2118185933:
            throw null;
         case 2064801068:
            return _jvm_bridge_38(this, var1, -142863347 + 142863348);
         default:
            throw null;
      }
   }

   private void _native_api_24(Player var1, boolean var2) {
      switch ((2804 * 2805 & 1) != 0 ? -525990418 : 1892651637) {
         case -525990418:
            throw null;
         case 1892651637:
            _jvm_bridge_39(this, var1, 1349136108 ^ 1349136109, var2);
            return;
         default:
            throw null;
      }
   }

   private boolean _native_api_25(Player var1) {
      switch ((8375 * 8376 & 1) != 0 ? -1824634098 : -1381298346) {
         case -1824634098:
            throw null;
         case -1381298346:
            return _jvm_bridge_40(this, var1, -78313674 + 78313676);
         default:
            throw null;
      }
   }

   private void _native_api_26(Player var1, boolean var2) {
      switch ((9169 * 9170 & 1) != 0 ? -205985958 : 304429801) {
         case -205985958:
            throw null;
         case 304429801:
            _jvm_bridge_41(this, var1, -50372611 + 50372613, var2);
            return;
         default:
            throw null;
      }
   }

   private boolean _native_api_27(Player var1) {
      switch ((9532 * 9533 & 1) != 0 ? 1856287174 : -785624161) {
         case -785624161:
            return _jvm_bridge_42(this, var1, -1456743936 ^ -1456743933);
         case 1856287174:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_28(Player var1, boolean var2) {
      switch ((5383 * 5384 & 1) != 0 ? -1828933364 : 481450329) {
         case -1828933364:
            throw null;
         case 481450329:
            _jvm_bridge_43(this, var1, -202300396 + 202300399, var2);
            return;
         default:
            throw null;
      }
   }

   private boolean _native_api_29(Player var1, int var2) {
      switch ((6660 * 6661 & 1) != 0 ? 1825996109 : 424364606) {
         case 424364606:
            Object var3 = _jvm_bridge_44(this, var1);
            switch (var3 != null ? -1387426637 : -377044511) {
               case -1387426637:
                  Object var4 = _jvm_bridge_45(this.reflection, this.getters[var2], var3, new Object[742246089 ^ 742246089]);
                  switch (var4 instanceof Boolean ? 935299602 : 1352809637) {
                     case 935299602:
                        switch ((Boolean)var4 ? -1214985427 : -1923150322) {
                           case -1923150322:
                              break;
                           case -1214985427:
                              return ((384907168 ^ 384907169) != 0);
                           default:
                              throw null;
                        }
                     case 1352809637:
                        break;
                     default:
                        throw null;
                  }
               case -377044511:
                  return ((-858214687 ^ -858214687) != 0);
               default:
                  throw null;
            }
         case 1825996109:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_30(Player var1, int var2, boolean var3) {
      switch ((4165 * 4166 & 1) != 0 ? -61517388 : 1689430152) {
         case -61517388:
            throw null;
         case 1689430152:
            Object var4 = _jvm_bridge_46(this, var1);
            switch (var4 != null ? 1354418954 : 1273664885) {
               case 1354418954:
                  ReflectionAccessor var10000 = this.reflection;
                  Method var10001 = this.setters[var2];
                  Object[] var10003 = new Object[-152749184 + 152749185];
                  var10003[-2520064 + 2520064] = var3;
                  _jvm_bridge_47(var10000, var10001, var4, var10003);
               case 1273664885:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private Object _native_api_31(Player var1) {
      switch ((4924 * 4925 & 1) != 0 ? 1273057925 : -673533486) {
         case -673533486:
            return switch (_jvm_bridge_48(this) ? -2125898869 : 519763921) {
               case -2125898869 -> {
                  ReflectionAccessor var2 = this.reflection;
                  Method var10001 = this.getUser;
                  Object var10002 = this.essentials;
                  Object[] var10003 = new Object[1500413358 ^ 1500413359];
                  var10003[-633090422 ^ -633090422] = var1;
                  yield _jvm_bridge_49(var2, var10001, var10002, var10003);
                  switch (-193893836) {
                     case -193893836:
                     default:
                        throw null;
                  }
               }
               case 519763921 -> null;
               default -> throw null;
            };
         case 1273057925:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_32() {
      if ((9487 * 9488 & 1) != 0) {
         throw null;
      } else if (this.resolved) {
         return ((this.essentials != null ? -196238052 + 196238053 : (32588625 ^ -32588625) + ((32588625 & -32588625) << 1)) != 0);
      } else {
         synchronized (this) {
            if (this.resolved) {
               return ((this.essentials != null ? 1984366015 ^ 1984366014 : (235948574 ^ -235948574) + ((235948574 & -235948574) << 1)) != 0);
            } else {
               this.resolved = (((107317979 ^ -107317978) + ((107317979 & -107317978) << 1)) != 0);
               Class var2 = (Class)_jvm_bridge_50(
                     this.reflection,
                     new String(
                        new char[]{
                           (char)(8398 ^ 8365),
                           (char)('힏' ^ 'ퟠ'),
                           (char)('\uee53' ^ '\uee3e'),
                           (char)(20415 ^ 20369),
                           (char)('쓓' ^ '쒶'),
                           (char)(26943 ^ 26974),
                           (char)('ꩻ' ^ 'ꨉ'),
                           (char)(11600 ^ 11556),
                           (char)('\ud9f4' ^ '\ud99c'),
                           (char)('\uede1' ^ '\uedd3'),
                           (char)(32190 ^ 32211),
                           (char)(29252 ^ 29217),
                           (char)('軷' ^ '軙'),
                           (char)('윛' ^ '읾'),
                           (char)(22703 ^ 22748),
                           (char)(4898 ^ 4945),
                           (char)('ꋷ' ^ 'ꊒ'),
                           (char)(19059 ^ 18973),
                           (char)('젵' ^ '졁'),
                           (char)(17392 ^ 17305),
                           (char)(10513 ^ 10608),
                           (char)(14612 ^ 14712),
                           (char)(7489 ^ 7474),
                           (char)(20351 ^ 20305),
                           (char)(19472 ^ 19545),
                           (char)(17638 ^ 17571),
                           (char)(14791 ^ 14772),
                           (char)('\ueecf' ^ '\ueebc'),
                           (char)('\ue4c7' ^ '\ue4a2'),
                           (char)('즵' ^ '짛'),
                           (char)(9428 ^ 9376),
                           (char)('\uaad5' ^ 'ꪼ'),
                           (char)(13169 ^ 13072),
                           (char)('鲕' ^ '鳹'),
                           (char)(18290 ^ 18177)
                        }
                     )
                  )
                  .orElse(null);
               Class var3 = (Class)_jvm_bridge_51(this.reflection, _str_714daf(0, 1740881100)).orElse(null);
               if (var2 != null && var3 != null) {
                  Object var4 = _jvm_bridge_52(this, var2);
                  ReflectionAccessor var10000 = this.reflection;
                  String var10002 = _str_714daf(1, -101282652);
                  Class[] var10003 = new Class[(188717727 ^ -188717726) + ((188717727 & -188717726) << 1)];
                  var10003[-204724074 + 204724074] = Player.class;
                  Method var5 = (Method)_jvm_bridge_53(var10000, var2, var10002, var10003).orElse(null);
                  Method[] var6 = _jvm_bridge_55(this, var3, _jvm_bridge_54(), ((-95087540 + 95087540) != 0));
                  Method[] var7 = _jvm_bridge_57(this, var3, _jvm_bridge_56(), ((-847236393 ^ -847236394) != 0));
                  if (var4 != null && var5 != null && var6 != null && var7 != null) {
                     this.getUser = var5;
                     this.getters = var6;
                     this.setters = var7;
                     this.essentials = var4;
                     return (((215012332 ^ -215012331) + ((215012332 & -215012331) << 1)) != 0);
                  } else {
                     this.log.warning(_str_714daf(2, 1538076183));
                     return ((578089957 ^ 578089957) != 0);
                  }
               } else {
                  return ((1774908946 ^ 1774908946) != 0);
               }
            }
         }
      }
   }

   private Method[] _native_api_33(Class<?> var1, String[] var2, boolean var3) {
      switch ((7173 * 7174 & 1) != 0 ? 167342594 : 458894293) {
         case 167342594:
            throw null;
         case 458894293:
            Method[] var4 = new Method[var2.length];
            int var5 = (95591131 ^ -95591131) + ((95591131 & -95591131) << 1);

            while (true) {
               switch (var5 < var2.length ? -1600794027 : -458843797) {
                  case -1600794027:
                     Optional var6 = switch (var3 ? 1761050347 : -981371701) {
                        case -981371701 -> _jvm_bridge_59(this.reflection, var1, var2[var5], new Class[(55976940 ^ -55976940) + ((55976940 & -55976940) << 1)]);
                        case 1761050347 -> {
                           ReflectionAccessor var10002 = this.reflection;
                           String var10004 = var2[var5];
                           Class[] var10005 = new Class[(142626093 ^ -142626092) + ((142626093 & -142626092) << 1)];
                           var10005[(207458215 ^ -207458215) + ((207458215 & -207458215) << 1)] = boolean.class;
                           yield _jvm_bridge_58(var10002, var1, var10004, var10005);
                           switch (-352592489) {
                              case -352592489:
                              default:
                                 throw null;
                           }
                        }
                        default -> throw null;
                     };

                     var4[var5] = (Method)var6.orElse(null);
                     switch (var4[var5] == null ? -800967339 : -70555949) {
                        case -800967339:
                           return null;
                        case -70555949:
                           var5++;
                           switch (-1482809938) {
                              case -1482809938:
                                 continue;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  case -458843797:
                     return var4;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private Object _native_api_34(Class<?> var1) {
      if ((7937 * 7938 & 1) != 0) {
         throw null;
      } else {
         try {
            JavaPlugin var2 = JavaPlugin.getProvidingPlugin(var1);
            return var2.isEnabled() && var1.isInstance(var2) ? var2 : null;
         } catch (RuntimeException var4) {
            Logger var10000 = this.log;
            String var3 = var4.getMessage();
            var10000.warning(
               new String(
                     new char[]{
                        (char)(22463 ^ 22490),
                        (char)('격' ^ '곚'),
                        (char)('蒸' ^ '蓋'),
                        (char)('컅' ^ '캠'),
                        (char)('뼰' ^ '뽞'),
                        (char)(13630 ^ 13642),
                        (char)(8893 ^ 8916),
                        (char)('\ue9d6' ^ '\ue9b7'),
                        (char)(20926 ^ 20946),
                        (char)(6987 ^ 6968),
                        (char)('ꇉ' ^ 'ꇳ'),
                        (char)(4813 ^ 4845),
                        (char)('逥' ^ '鐚'),
                        (char)(13327 ^ 12340),
                        (char)(5247 ^ 4175),
                        (char)('챭' ^ '졞'),
                        (char)(27643 ^ 28611),
                        (char)(9875 ^ 8878),
                        (char)(15943 ^ 15975),
                        (char)(27763 ^ 26702),
                        (char)(13384 ^ 12413),
                        (char)('藵' ^ '藕'),
                        (char)(31227 ^ 32198),
                        (char)('鬞' ^ '鼮'),
                        (char)(19495 ^ 18462),
                        (char)(14545 ^ 15589),
                        (char)('캆' ^ '쪳'),
                        (char)(30738 ^ 31791),
                        (char)('후' ^ '훾'),
                        (char)('ꪏ' ^ 'ꪯ')
                     }
                  )
                  + var3
            );
            return null;
         }
      }
   }

   private static boolean _jvm_bridge_35(EssentialsHook var0) {
      return var0.ensureApi();
   }

   private static boolean _jvm_bridge_36(EssentialsHook var0, Player var1, int var2) {
      return var0.flag(var1, var2);
   }

   private static void _jvm_bridge_37(EssentialsHook var0, Player var1, int var2, boolean var3) {
      var0.flag(var1, var2, var3);
   }

   private static boolean _jvm_bridge_38(EssentialsHook var0, Player var1, int var2) {
      return var0.flag(var1, var2);
   }

   private static void _jvm_bridge_39(EssentialsHook var0, Player var1, int var2, boolean var3) {
      var0.flag(var1, var2, var3);
   }

   private static boolean _jvm_bridge_40(EssentialsHook var0, Player var1, int var2) {
      return var0.flag(var1, var2);
   }

   private static void _jvm_bridge_41(EssentialsHook var0, Player var1, int var2, boolean var3) {
      var0.flag(var1, var2, var3);
   }

   private static boolean _jvm_bridge_42(EssentialsHook var0, Player var1, int var2) {
      return var0.flag(var1, var2);
   }

   private static void _jvm_bridge_43(EssentialsHook var0, Player var1, int var2, boolean var3) {
      var0.flag(var1, var2, var3);
   }

   private static Object _jvm_bridge_44(EssentialsHook var0, Player var1) {
      return var0.user(var1);
   }

   private static Object _jvm_bridge_45(ReflectionAccessor var0, Method var1, Object var2, Object[] var3) {
      return var0.invokeSafe(var1, var2, var3);
   }

   private static Object _jvm_bridge_46(EssentialsHook var0, Player var1) {
      return var0.user(var1);
   }

   private static Object _jvm_bridge_47(ReflectionAccessor var0, Method var1, Object var2, Object[] var3) {
      return var0.invokeSafe(var1, var2, var3);
   }

   private static boolean _jvm_bridge_48(EssentialsHook var0) {
      return var0.ensureApi();
   }

   private static Object _jvm_bridge_49(ReflectionAccessor var0, Method var1, Object var2, Object[] var3) {
      return var0.invokeSafe(var1, var2, var3);
   }

   private static Optional _jvm_bridge_50(ReflectionAccessor var0, String var1) {
      return var0.findClass(var1);
   }

   private static Optional _jvm_bridge_51(ReflectionAccessor var0, String var1) {
      return var0.findClass(var1);
   }

   private static Object _jvm_bridge_52(EssentialsHook var0, Class var1) {
      return var0.plugin(var1);
   }

   private static Optional _jvm_bridge_53(ReflectionAccessor var0, Class var1, String var2, Class[] var3) {
      return var0.findMethod(var1, var2, var3);
   }

   private static String[] _jvm_bridge_54() {
      return _f_e306fd();
   }

   private static Method[] _jvm_bridge_55(EssentialsHook var0, Class var1, String[] var2, boolean var3) {
      return var0.methods(var1, var2, var3);
   }

   private static String[] _jvm_bridge_56() {
      return _f_a0b74b();
   }

   private static Method[] _jvm_bridge_57(EssentialsHook var0, Class var1, String[] var2, boolean var3) {
      return var0.methods(var1, var2, var3);
   }

   private static Optional _jvm_bridge_58(ReflectionAccessor var0, Class var1, String var2, Class[] var3) {
      return var0.findMethod(var1, var2, var3);
   }

   private static Optional _jvm_bridge_59(ReflectionAccessor var0, Class var1, String var2, Class[] var3) {
      return var0.findMethod(var1, var2, var3);
   }
}
