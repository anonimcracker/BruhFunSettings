package t.me.bruhstudio.bruhfunsettings.setting.list;

import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.entity.Player;
import t.me.bruhstudio.bruhfunsettings.setting.PermissionWriter;
import t.me.bruhstudio.bruhfunsettings.setting.SettingBinding;

public final class PermissionBinding implements SettingBinding {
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
   private static final int ENABLED = 1;
   private static final int DISABLED = 2;
   private final PermissionWriter permissions;
   private final String node;
   private final boolean inverted;
   private final Map<UUID, long[]> pending = new ConcurrentHashMap<>();
   private static String[] _c_3239d2;
   private static byte[][] _b_c048c4;

   public PermissionBinding(PermissionWriter var1, String var2, boolean var3) {
      this.permissions = var1;
      this.node = var2;
      this.inverted = var3;
   }

   @Override
   public int read(Player var1) {
      return this._native_api_10(var1);
   }

   @Override
   public void write(Player var1, int var2) {
      this._native_api_11(var1, var2);
   }

   @Override
   public void unload(UUID var1) {
      this._native_api_12(var1);
   }

   private static void _sec_192d66() {
   }

   static {
      _native_clinit_13();
   }

   private static String _str_97e610(int var0, int var1) {
      String var2 = _c_3239d2[var0];
      switch (var2 != null ? -1398594300 : 92956683) {
         case -1398594300:
            return var2;
         case 92956683:
            byte[] var3 = _b_c048c4[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               66,
               124,
               41,
               -128,
               94,
               -29,
               124,
               26,
               59,
               -50,
               33,
               94,
               -91,
               -125,
               -20,
               56,
               65,
               -80,
               -32,
               -17,
               96,
               -124,
               -122,
               -86,
               -103,
               40,
               -21,
               91,
               -53,
               -74,
               45,
               41
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1363996432 : 2106616628) {
                  case 1363996432:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-367958513) {
                        case -367958513:
                           continue;
                        default:
                           throw null;
                     }
                  case 2106616628:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_3239d2[var0] = var7;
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
      _b_c048c4[0] = new byte[]{-116, -46, -28, -14, -45, 88, -70, 100, -70, 59, -31, 45, 49, 60};
      _b_c048c4[1] = new byte[]{-22, -110, -62, 96, -18, 9, -61, -6, -109, 53, -37, -80, 17, 101, 7, -56, -89, 89, 30, 15, -54, 126, 107, 70};
      _b_c048c4[2] = new byte[]{100, 82, -100, -34, 59, -33, -33, 70, 64};
      _b_c048c4[3] = new byte[]{100, 56, 93, 40, 55, -86, 11};
      _b_c048c4[4] = new byte[]{65, -42, 62, -114, 73};
      _b_c048c4[5] = new byte[]{17, 49, -32, -24, 13, -81};
   }

   private int _native_api_10(Player var1) {
      switch ((3331 * 3332 & 1) != 0 ? 2130419005 : -590364375) {
         case -590364375:
            long[] var2 = this.pending.get(var1.getUniqueId());
            switch (var2 != null ? 984886568 : 233231979) {
               case 984886568:
                  switch (System.currentTimeMillis() < var2[-185549339 + 185549340] ? 1948817371 : 1571342026) {
                     case 1571342026:
                        this.pending.remove(var1.getUniqueId());
                        break;
                     case 1948817371:
                        return (int)var2[(237587783 ^ -237587783) + ((237587783 & -237587783) << 1)];
                     default:
                        throw null;
                  }
               case 233231979:
                  boolean var3 = var1.hasPermission(this.node);

                  return switch (this.inverted != var3 ? 570110293 : 1656768452) {
                     case 570110293 -> {
                        yield -1801089948 ^ -1801089947;
                        switch (-1740664278) {
                           case -1740664278:
                           default:
                              throw null;
                        }
                     }
                     case 1656768452 -> 319366775 ^ 319366773;
                     default -> throw null;
                  };
               default:
                  throw null;
            }
         case 2130419005:
            throw null;
         default:
            throw null;
      }
   }

   // $VF: Could not properly define all variable types!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void _native_api_11(Player var1, int var2) {
      switch ((3866 * 3867 & 1) != 0 ? 1283642521 : -90570204) {
         case -90570204:
            int var3 = switch (var2 == (95498904 ^ -95498903) + ((95498904 & -95498903) << 1) ? -757267380 : 1168809943) {
               case -757267380 -> {
                  yield (200699259 ^ -200699258) + ((200699259 & -200699258) << 1);
                  switch (-1912175482) {
                     case -1912175482:
                     default:
                        throw null;
                  }
               }
               case 1168809943 -> 363215285 ^ 363215285;
               default -> throw null;
            };
            Object var10002;
            ((Object[])var10002)[-58483463 + 58483463] = (long)var2;
            ((Object[])var10002)[-156318628 + 156318629] = System.currentTimeMillis() + _jvm_bridge_14(this.permissions);
            <unknown> var4;
            Object var10001;
            var4.put(var10001, var10002);

            var1.getUniqueId();
            var10002 = new long[-109860263 + 109860265];
            _jvm_bridge_15(this.permissions, var1, this.node, ((switch (this.inverted != var3 ? -1407525204 : 201838805) {
               case -1407525204 -> {
                  yield 830419910 ^ 830419911;
                  switch (-1179310281) {
                     case -1179310281:
                     default:
                        throw null;
                  }
               }
               case 201838805 -> -135307491 + 135307491;
               default -> throw null;
            }) != 0));
            return;
         case 1283642521:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_12(UUID var1) {
      switch ((8764 * 8765 & 1) != 0 ? 930942789 : 1334736325) {
         case 930942789:
            throw null;
         case 1334736325:
            this.pending.remove(var1);
            return;
         default:
            throw null;
      }
   }

   private static void _native_clinit_13() {
      _c_3239d2 = new String[6];
      _b_c048c4 = new byte[6][];
      _str_chunk_0();
      _sec_192d66();
   }

   private static long _jvm_bridge_14(PermissionWriter var0) {
      return var0.windowMillis();
   }

   private static void _jvm_bridge_15(PermissionWriter var0, Player var1, String var2, boolean var3) {
      var0.set(var1, var2, var3);
   }
}
