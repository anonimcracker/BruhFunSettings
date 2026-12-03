package t.me.bruhstudio.bruhfunsettings.setting.list;

import java.nio.charset.StandardCharsets;
import java.util.function.ObjIntConsumer;
import java.util.function.ToIntFunction;
import org.bukkit.entity.Player;
import t.me.bruhstudio.bruhfunsettings.setting.SettingBinding;

public final class DelegateBinding implements SettingBinding {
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
   private final ToIntFunction<Player> reader;
   private final ObjIntConsumer<Player> writer;
   private static String[] _c_cc0683;
   private static byte[][] _b_d9ad36;

   @Override
   public int read(Player var1) {
      return this._native_api_7(var1);
   }

   @Override
   public void write(Player var1, int var2) {
      this._native_api_8(var1, var2);
   }

   public DelegateBinding(ToIntFunction<Player> var1, ObjIntConsumer<Player> var2) {
      this.reader = var1;
      this.writer = var2;
   }

   private static void _sec_a016d8() {
   }

   static {
      _native_clinit_9();
   }

   private static String _str_85bf1e(int var0, int var1) {
      String var2 = _c_cc0683[var0];
      switch (var2 != null ? -1195492330 : -580393677) {
         case -1195492330:
            return var2;
         case -580393677:
            byte[] var3 = _b_d9ad36[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               15,
               -17,
               43,
               -27,
               -101,
               -16,
               -36,
               -53,
               40,
               -79,
               80,
               -60,
               -102,
               21,
               -22,
               -60,
               -91,
               31,
               114,
               -110,
               -39,
               68,
               -80,
               -24,
               105,
               -47,
               -55,
               70,
               30,
               -7,
               -63,
               122
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1016699020 : 1255651748) {
                  case -1016699020:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (598488512) {
                        case 598488512:
                           continue;
                        default:
                           throw null;
                     }
                  case 1255651748:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_cc0683[var0] = var7;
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
      _b_d9ad36[0] = new byte[]{-67, 94, 81, -90, 106, 84, -83, -124, -43, 91, 39, -122, 114, -75};
      _b_d9ad36[1] = new byte[]{61, 89, 117, 52, -79, 66, -42, 26, 26, 18, 31, 27, -76, -85, -76, 5, -39, -82, 57, 67, -23, -26, -24, 53};
      _b_d9ad36[2] = new byte[]{78, -108, 45, -118, -103, -103, -52, -90, 52};
      _b_d9ad36[3] = new byte[]{33, 71, -12, 124, -6, 85, 0};
      _b_d9ad36[4] = new byte[]{-29, 126, -120, -38, 99};
      _b_d9ad36[5] = new byte[]{-92, 70, 87, -68, 48, 88};
   }

   private int _native_api_7(Player var1) {
      switch ((2513 * 2514 & 1) != 0 ? 1636025315 : -1501012865) {
         case -1501012865:
            return this.reader.applyAsInt(var1);
         case 1636025315:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_8(Player var1, int var2) {
      switch ((1170 * 1171 & 1) != 0 ? -1311663685 : -1337517466) {
         case -1337517466:
            this.writer.accept(var1, var2);
            return;
         case -1311663685:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_9() {
      _c_cc0683 = new String[6];
      _b_d9ad36 = new byte[6][];
      _str_chunk_0();
      _sec_a016d8();
   }
}
