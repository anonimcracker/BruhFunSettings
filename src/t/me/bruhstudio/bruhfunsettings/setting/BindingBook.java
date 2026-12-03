package t.me.bruhstudio.bruhfunsettings.setting;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunsettings.setting.list.PermissionBinding;

public final class BindingBook {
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
   private static final String PERMISSION_PREFIX = "perm:";
   private static final String INVERTED_PREFIX = "perm-inv:";
   private final PermissionWriter permissions;
   private final Map<String, SettingBinding> named = new HashMap<>();
   private final Map<String, PermissionBinding> permissionBindings = new ConcurrentHashMap<>();
   private static String[] _c_fbd5c5;
   private static byte[][] _b_d39898;

   public BindingBook(PermissionWriter var1) {
      this.permissions = var1;
   }

   public void register(String var1, SettingBinding var2) {
      this._native_api_13(var1, var2);
   }

   @Nullable
   public SettingBinding find(@Nullable String var1) {
      return this._native_api_14(var1);
   }

   public void unload(UUID var1) {
      this._native_api_15(var1);
   }

   private SettingBinding permission(String var1, boolean var2) {
      return this._native_api_16(var1, var2);
   }

   private static Function _lambda_bridge_6(BindingBook var0, String var1, boolean var2) {
      switch ((8609 * 8610 & 1) != 0 ? 702702189 : 79247584) {
         case 79247584:
            return _jvm_bridge_18(var0, var1, var2);
         case 702702189:
            throw null;
         default:
            throw null;
      }
   }

   private static void _sec_9955eb() {
   }

   static {
      _native_clinit_19();
   }

   private static String _str_2a8720(int var0, int var1) {
      String var2 = _c_fbd5c5[var0];
      switch (var2 != null ? -177423897 : -579026717) {
         case -579026717:
            byte[] var3 = _b_d39898[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -15,
               84,
               -7,
               -23,
               -102,
               -83,
               -37,
               -13,
               80,
               -3,
               -39,
               121,
               -94,
               -84,
               44,
               -9,
               -49,
               -36,
               -21,
               -124,
               44,
               -98,
               -65,
               127,
               60,
               -44,
               116,
               -119,
               111,
               -64,
               119,
               13
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1076854377 : -1079646607) {
                  case -1079646607:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_fbd5c5[var0] = var7;
                     return var7;
                  case 1076854377:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1577552635) {
                        case 1577552635:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case -177423897:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_d39898[0] = new byte[]{-47, 53, 98, -36, -7, -39, 75, -54, 63, -57, 79, 77, -40, -36};
      _b_d39898[1] = new byte[]{-4, 107, 64, 78, -113, -106, 54, 84, 93, -41, 113, -48, -77, -101, -107, 64, -116, -28, 71, 35, 35, -75, 0, -44};
      _b_d39898[2] = new byte[]{-42, -32, 30, -16, -2, 11, 42, -24, 42};
      _b_d39898[3] = new byte[]{116, 90, -61, 6, 80, -82, -30};
      _b_d39898[4] = new byte[]{9, -74, -68, -96, 118};
      _b_d39898[5] = new byte[]{95, -58, 99, -58, 52, 62};
   }

   private void _native_api_13(String var1, SettingBinding var2) {
      switch ((407 * 408 & 1) != 0 ? 1888876505 : 721615686) {
         case 721615686:
            this.named.put(var1.toLowerCase(Locale.ROOT), var2);
            return;
         case 1888876505:
            throw null;
         default:
            throw null;
      }
   }

   private SettingBinding _native_api_14(String var1) {
      switch ((6589 * 6590 & 1) != 0 ? 1205596677 : 2128925621) {
         case 1205596677:
            throw null;
         case 2128925621:
            switch (var1 == null ? -1212274466 : -2028173902) {
               case -2028173902:
                  String var2 = var1.toLowerCase(Locale.ROOT);
                  switch (var2.startsWith(
                        new String(
                           new char[]{
                              (char)('\ueff5' ^ '\uef85'),
                              (char)(16923 ^ 17022),
                              (char)('\ue0b5' ^ '\ue0c7'),
                              (char)(29842 ^ 29951),
                              (char)(23344 ^ 23325),
                              (char)('驷' ^ '騞'),
                              (char)(15867 ^ 15765),
                              (char)('ꂕ' ^ 'ꃣ'),
                              (char)('臣' ^ '臙')
                           }
                        )
                     )
                     ? 1284631903
                     : 1076181098) {
                     case 1076181098:
                        return switch (var2.startsWith(
                              new String(new char[]{(char)('꾁' ^ '꿱'), (char)(8941 ^ 8840), (char)('蔇' ^ '蕵'), (char)('ꨐ' ^ 'ꩽ'), (char)('ꄾ' ^ 'ꄄ')})
                           )
                           ? -1759429596
                           : 675231217) {
                           case -1759429596 -> {
                              yield _jvm_bridge_21(
                                 this,
                                 var1.substring(
                                    new String(
                                          new char[]{
                                             (char)('鵥' ^ '鴕'), (char)('왒' ^ '옷'), (char)(4277 ^ 4295), (char)(19320 ^ 19221), (char)('\udfa5' ^ '\udf9f')
                                          }
                                       )
                                       .length()
                                 ),
                                 ((-269125072 ^ -269125072) != 0)
                              );
                              switch (-498008747) {
                                 case -498008747:
                                 default:
                                    throw null;
                              }
                           }
                           case 675231217 -> (SettingBinding)this.named.get(var2);
                           default -> throw null;
                        };
                     case 1284631903:
                        return _jvm_bridge_20(
                           this,
                           var1.substring(
                              new String(
                                    new char[]{
                                       (char)('铣' ^ '钓'),
                                       (char)('薯' ^ '藊'),
                                       (char)(8633 ^ 8651),
                                       (char)(5271 ^ 5370),
                                       (char)('\ue4da' ^ '\ue4f7'),
                                       (char)(11215 ^ 11174),
                                       (char)('\ua7ee' ^ 'Ꞁ'),
                                       (char)(24797 ^ 24747),
                                       (char)(20503 ^ 20525)
                                    }
                                 )
                                 .length()
                           ),
                           (((190680466 ^ -190680465) + ((190680466 & -190680465) << 1)) != 0)
                        );
                     default:
                        throw null;
                  }
               case -1212274466:
                  return null;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_15(UUID var1) {
      switch ((3287 * 3288 & 1) != 0 ? 125465522 : 1824901428) {
         case 125465522:
            throw null;
         case 1824901428:
            Iterator var2 = this.permissionBindings.values().iterator();

            while (true) {
               switch (var2.hasNext() ? -1552382169 : -373791698) {
                  case -1552382169:
                     PermissionBinding var5 = (PermissionBinding)var2.next();
                     _jvm_bridge_22(var5, var1);
                     switch (2022560328) {
                        case 2022560328:
                           continue;
                        default:
                           throw null;
                     }
                  case -373791698:
                     var2 = this.named.values().iterator();

                     while (true) {
                        switch (var2.hasNext() ? -1912841848 : -46624294) {
                           case -1912841848:
                              SettingBinding var3 = (SettingBinding)var2.next();
                              var3.unload(var1);
                              switch (-69493745) {
                                 case -69493745:
                                    continue;
                                 default:
                                    throw null;
                              }
                           case -46624294:
                              return;
                           default:
                              throw null;
                        }
                     }
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private SettingBinding _native_api_16(String var1, boolean var2) {
      switch ((3393 * 3394 & 1) != 0 ? -1705961243 : -1084932404) {
         case -1705961243:
            throw null;
         case -1084932404:
            String var10000 = switch (var2 ? 1471172884 : 2077420157) {
               case 1471172884 -> {
                  yield new String(new char[]{(char)(30897 ^ 30864)});
                  switch (-1683732528) {
                     case -1683732528:
                     default:
                        throw null;
                  }
               }
               case 2077420157 -> "";
               default -> throw null;
            };
            String var5 = var1.trim().toLowerCase(Locale.ROOT);
            String var4 = var10000;
            String var3 = var4 + var5;
            return this.permissionBindings.computeIfAbsent(var3, _jvm_bridge_23(this, var1, var2));
         default:
            throw null;
      }
   }

   private PermissionBinding _native_api_17(String var1, boolean var2, String var3) {
      switch ((4138 * 4139 & 1) != 0 ? 1226937214 : -526594253) {
         case -526594253:
            return new PermissionBinding(this.permissions, var1.trim(), var2);
         case 1226937214:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_18(BindingBook var0, String var1, boolean var2) {
      return var3 -> this._native_api_17(var1, var2, var3);
   }

   private static void _native_clinit_19() {
      _c_fbd5c5 = new String[6];
      _b_d39898 = new byte[6][];
      _str_chunk_0();
      _sec_9955eb();
   }

   private static SettingBinding _jvm_bridge_20(BindingBook var0, String var1, boolean var2) {
      return var0.permission(var1, var2);
   }

   private static SettingBinding _jvm_bridge_21(BindingBook var0, String var1, boolean var2) {
      return var0.permission(var1, var2);
   }

   private static void _jvm_bridge_22(PermissionBinding var0, UUID var1) {
      var0.unload(var1);
   }

   private static Function _jvm_bridge_23(BindingBook var0, String var1, boolean var2) {
      return _lambda_bridge_6(var0, var1, var2);
   }
}
