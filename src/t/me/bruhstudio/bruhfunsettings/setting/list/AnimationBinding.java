package t.me.bruhstudio.bruhfunsettings.setting.list;

import java.nio.charset.StandardCharsets;
import java.util.UUID;
import org.bukkit.entity.Player;
import t.me.bruhstudio.bruhfunmenu.menu.AbstractMenu;
import t.me.bruhstudio.bruhfunsettings.setting.SettingBinding;
import t.me.bruhstudio.bruhfunsettings.storage.SettingsStore;

public final class AnimationBinding implements SettingBinding {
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
   public static final String KEY = "animations";
   public static final int ENABLED = 1;
   public static final int DISABLED = 2;
   private final SettingsStore store;
   private static String[] _c_a063e3;
   private static byte[][] _b_57baa5;

   public AnimationBinding(SettingsStore var1) {
      this.store = var1;
   }

   @Override
   public int read(Player var1) {
      return this._native_api_9(var1);
   }

   @Override
   public void write(Player var1, int var2) {
      this._native_api_10(var1, var2);
   }

   private static void _sec_bab36f() {
   }

   static {
      _native_clinit_11();
   }

   private static String _str_951815(int var0, int var1) {
      String var2 = _c_a063e3[var0];
      switch (var2 != null ? 228975256 : -293627103) {
         case -293627103:
            byte[] var3 = _b_57baa5[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               5, 22, -9, 55, 37, -39, -95, 71, 99, -106, 41, -76, -120, 115, -113, 2, -97, -87, 82, -38, -13, 57, -73, 119, -42, 116, 6, -3, -63, 127, 43, 55
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -2079415112 : -2072379099) {
                  case -2079415112:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1966325765) {
                        case 1966325765:
                           continue;
                        default:
                           throw null;
                     }
                  case -2072379099:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_a063e3[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 228975256:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_57baa5[0] = new byte[]{85, -62, 57, 21, 54, 24, 100, 105, 124, 25, -22, -105, -126, -74};
      _b_57baa5[1] = new byte[]{47, -26, 35, -121, 23, 45, 33, -9, 73, 115, -20, 10, -66, -117, 91, -94, -5, 94, -109, 106, -37, -35, 101, -53};
      _b_57baa5[2] = new byte[]{117, -18, 67, 57, 22, 51, 3, 75, 78};
      _b_57baa5[3] = new byte[]{81, 33, -100, -49, 62, -29, -55};
      _b_57baa5[4] = new byte[]{17, 15, -31, 105, 37};
      _b_57baa5[5] = new byte[]{25, -42, 62, 15, 57, 24};
   }

   private int _native_api_9(Player var1) {
      switch ((2229 * 2230 & 1) != 0 ? 1991673563 : -1002278554) {
         case -1002278554:
            Integer var2 = _jvm_bridge_12(
               this.store,
               var1.getUniqueId(),
               new String(
                  new char[]{
                     (char)(13978 ^ 14075),
                     (char)('끥' ^ '뀋'),
                     (char)('ꄢ' ^ 'ꅋ'),
                     (char)(18738 ^ 18783),
                     (char)('멧' ^ '먆'),
                     (char)('읗' ^ '윣'),
                     (char)(4869 ^ 4972),
                     (char)(14871 ^ 14968),
                     (char)('빹' ^ '븗'),
                     (char)('ꚞ' ^ 'ꛭ')
                  }
               )
            );

            return switch (var2 == null ? -1755933722 : -84384815) {
               case -1755933722 -> {
                  yield -2084969604 ^ -2084969603;
                  switch (1755380778) {
                     case 1755380778:
                     default:
                        throw null;
                  }
               }
               case -84384815 -> var2;
               default -> throw null;
            };
         case 1991673563:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_10(Player var1, int var2) {
      switch ((4198 * 4199 & 1) != 0 ? -491552396 : -1582726190) {
         case -1582726190:
            _jvm_bridge_13(
               this.store,
               var1.getUniqueId(),
               new String(
                  new char[]{
                     (char)('苊' ^ '芫'),
                     (char)('麬' ^ '黂'),
                     (char)(21171 ^ 21210),
                     (char)(31119 ^ 31202),
                     (char)(21837 ^ 21804),
                     (char)(22690 ^ 22742),
                     (char)(5838 ^ 5799),
                     (char)('쒧' ^ '쓈'),
                     (char)('켓' ^ '콽'),
                     (char)(24396 ^ 24383)
                  }
               ),
               var2
            );

            _jvm_bridge_14(var1.getUniqueId(), ((switch (var2 == -160036519 + 160036521 ? 1006084328 : -61623468) {
               case -61623468 -> 1611182904 ^ 1611182904;
               case 1006084328 -> {
                  yield (186899389 ^ -186899388) + ((186899389 & -186899388) << 1);
                  switch (391159135) {
                     case 391159135:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }) != 0));
            return;
         case -491552396:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_11() {
      _c_a063e3 = new String[6];
      _b_57baa5 = new byte[6][];
      _str_chunk_0();
      _sec_bab36f();
   }

   private static Integer _jvm_bridge_12(SettingsStore var0, UUID var1, String var2) {
      return var0.value(var1, var2);
   }

   private static void _jvm_bridge_13(SettingsStore var0, UUID var1, String var2, int var3) {
      var0.set(var1, var2, var3);
   }

   private static void _jvm_bridge_14(UUID var0, boolean var1) {
      AbstractMenu.setAnimationsDisabled(var0, var1);
   }
}
