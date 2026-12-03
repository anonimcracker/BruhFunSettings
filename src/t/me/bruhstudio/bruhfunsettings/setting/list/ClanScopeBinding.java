package t.me.bruhstudio.bruhfunsettings.setting.list;

import java.nio.charset.StandardCharsets;
import java.util.UUID;
import java.util.function.ObjIntConsumer;
import java.util.function.ToIntFunction;
import org.bukkit.entity.Player;
import t.me.bruhstudio.bruhfunsettings.setting.PermissionWriter;
import t.me.bruhstudio.bruhfunsettings.setting.SettingBinding;

public final class ClanScopeBinding implements SettingBinding {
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
   private static final int NOBODY = 0;
   private static final int CLAN_ONLY = 1;
   private static final int EVERYONE = 2;
   private static final int OFF = 0;
   private static final int ON = 1;
   private static final int PERMISSION_ENABLED = 1;
   private static final int PERMISSION_DISABLED = 2;
   private final ToIntFunction<Player> reader;
   private final ObjIntConsumer<Player> writer;
   private final PermissionBinding permission;
   private static String[] _c_be22d1;
   private static byte[][] _b_d107c7;

   public ClanScopeBinding(PermissionWriter var1, ToIntFunction<Player> var2, ObjIntConsumer<Player> var3, String var4) {
      this.reader = var2;
      this.writer = var3;
      this.permission = new PermissionBinding(var1, var4, false);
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

   private static void _sec_83d0b6() {
   }

   static {
      _native_clinit_13();
   }

   private static String _str_630539(int var0, int var1) {
      String var2 = _c_be22d1[var0];
      switch (var2 != null ? 694332097 : 152231035) {
         case 152231035:
            byte[] var3 = _b_d107c7[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               85,
               -108,
               15,
               -120,
               104,
               -60,
               49,
               -127,
               121,
               113,
               -119,
               -101,
               -112,
               -95,
               8,
               87,
               -121,
               -48,
               -16,
               41,
               -122,
               59,
               -34,
               -12,
               127,
               -96,
               115,
               -45,
               85,
               -45,
               -21,
               50
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -354853051 : 1118777921) {
                  case -354853051:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-987122682) {
                        case -987122682:
                           continue;
                        default:
                           throw null;
                     }
                  case 1118777921:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_be22d1[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 694332097:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_d107c7[0] = new byte[]{102, -96, 39, -40, 24, -27, 18, -35, 5, 30, -84, -54, -7, -124};
      _b_d107c7[1] = new byte[]{33, 86, 3, 74, 4, 2, 105, 67, 13, -90, -108, 87, -8, 107, 4, -123, -67, 21, -23, -21, -16, -19, -44, 58};
      _b_d107c7[2] = new byte[]{122, -69, 95, -12, 4, -7, 119, -1, 11};
      _b_d107c7[3] = new byte[]{-1, -72, -127, 2, -115, -27, -68};
      _b_d107c7[4] = new byte[]{26, 5, -1, -92, 51};
      _b_d107c7[5] = new byte[]{0, -32, 32, -62, 61, -79};
   }

   private int _native_api_10(Player var1) {
      switch ((7466 * 7467 & 1) != 0 ? -1451373684 : 344382353) {
         case -1451373684:
            throw null;
         case 344382353:
            switch (this.reader.applyAsInt(var1) == 0 ? -1610504386 : -1428065031) {
               case -1610504386:
                  return -203230314 + 203230314;
               case -1428065031:
                  return switch (_jvm_bridge_14(this.permission, var1) == -111989457 + 111989458 ? 140589325 : 1009741354) {
                     case 140589325 -> {
                        yield 1529964143 ^ 1529964142;
                        switch (-1126254349) {
                           case -1126254349:
                           default:
                              throw null;
                        }
                     }
                     case 1009741354 -> 870935035 ^ 870935033;
                     default -> throw null;
                  };
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_11(Player var1, int var2) {
      switch ((4176 * 4177 & 1) != 0 ? -1432886338 : 736651051) {
         case -1432886338:
            throw null;
         case 736651051:
            switch (var2 == 0 ? 642987780 : 179174818) {
               case 179174818:
                  this.writer.accept(var1, (145563387 ^ -145563386) + ((145563387 & -145563386) << 1));

                  _jvm_bridge_15(this.permission, var1, switch (var2 == (61648517 ^ -61648516) + ((61648517 & -61648516) << 1) ? -142886553 : 1044793096) {
                     case -142886553 -> {
                        yield -252198374 + 252198375;
                        switch (-1431383818) {
                           case -1431383818:
                           default:
                              throw null;
                        }
                     }
                     case 1044793096 -> (256160871 ^ -256160869) + ((256160871 & -256160869) << 1);
                     default -> throw null;
                  });
                  return;
               case 642987780:
                  this.writer.accept(var1, 697448592 ^ 697448592);
                  switch (-1261884702) {
                     case -1261884702:
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_12(UUID var1) {
      switch ((8103 * 8104 & 1) != 0 ? -1314227602 : -1495410495) {
         case -1495410495:
            _jvm_bridge_16(this.permission, var1);
            return;
         case -1314227602:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_13() {
      _c_be22d1 = new String[6];
      _b_d107c7 = new byte[6][];
      _str_chunk_0();
      _sec_83d0b6();
   }

   private static int _jvm_bridge_14(PermissionBinding var0, Player var1) {
      return var0.read(var1);
   }

   private static void _jvm_bridge_15(PermissionBinding var0, Player var1, int var2) {
      var0.write(var1, var2);
   }

   private static void _jvm_bridge_16(PermissionBinding var0, UUID var1) {
      var0.unload(var1);
   }
}
