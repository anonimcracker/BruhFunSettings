package t.me.bruhstudio.bruhfunsettings.cmd;

import java.nio.charset.StandardCharsets;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;
import t.me.bruhstudio.bruhfunsettings.cmd.list.SettingsCmd;
import t.me.bruhstudio.bruhfunsettings.config.list.Messages;
import t.me.bruhstudio.bruhfunsettings.config.list.Settings;
import t.me.bruhstudio.bruhfunsettings.config.list.Themes;
import t.me.bruhstudio.bruhfunsettings.gui.helper.GuiRegistry;
import t.me.bruhstudio.bruhfunsettings.storage.PlayerPreferenceStore;

public final class Register {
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
   private static final String SETTINGS_COMMAND = "settings";
   private static String[] _c_18fd86;
   private static byte[][] _b_da0dbd;

   public void load(JavaPlugin var1, Settings var2, Messages var3, Themes var4, GuiRegistry var5, PlayerPreferenceStore var6, Runnable var7) {
      this._native_api_6(var1, var2, var3, var4, var5, var6, var7);
   }

   private static void _sec_14a8d4() {
   }

   static {
      _native_clinit_7();
   }

   private static String _str_6fe54(int var0, int var1) {
      String var2 = _c_18fd86[var0];
      switch (var2 != null ? -366041397 : -357564081) {
         case -366041397:
            return var2;
         case -357564081:
            byte[] var3 = _b_da0dbd[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               48,
               -86,
               37,
               53,
               -128,
               48,
               3,
               32,
               -18,
               18,
               24,
               -90,
               67,
               102,
               -32,
               -80,
               -28,
               101,
               68,
               2,
               57,
               -66,
               127,
               -104,
               103,
               -44,
               -3,
               -124,
               61,
               -49,
               -56,
               -29
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 480508958 : 497870347) {
                  case 480508958:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (183735006) {
                        case 183735006:
                           continue;
                        default:
                           throw null;
                     }
                  case 497870347:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_18fd86[var0] = var7;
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
      _b_da0dbd[0] = new byte[]{54, -71, -82, 18, -59, 54, -125, 11, -89, 90, -98, -128, 31, 100};
      _b_da0dbd[1] = new byte[]{-120, -103, -116, -128, 32, 7, -2, -107, 86, 52, -96, 29, -25, 93, 73, 21, 18, 81, -8, -73, -125, -103, -48, 33};
      _b_da0dbd[2] = new byte[]{-27, -9, -47, 62, 22, 127, -31, 41, 102};
      _b_da0dbd[3] = new byte[]{-71, 48, 12, -56, 70, -89, 41};
      _b_da0dbd[4] = new byte[]{-43, 80, 112, 110, 113};
      _b_da0dbd[5] = new byte[]{49, 27, -82, 8, -127, -128};
   }

   private void _native_api_6(JavaPlugin var1, Settings var2, Messages var3, Themes var4, GuiRegistry var5, PlayerPreferenceStore var6, Runnable var7) {
      switch ((3883 * 3884 & 1) != 0 ? 1314877105 : -114103870) {
         case -114103870:
            PluginCommand var8 = var1.getCommand(
               new String(
                  new char[]{
                     (char)(8454 ^ 8565),
                     (char)('쇏' ^ '솪'),
                     (char)('윰' ^ '을'),
                     (char)(19025 ^ 18981),
                     (char)(15810 ^ 15787),
                     (char)(17136 ^ 17054),
                     (char)('餠' ^ '饇'),
                     (char)('蟓' ^ '螠')
                  }
               )
            );
            switch (var8 == null ? -1875319368 : -1239298175) {
               case -1875319368:
                  var1.getLogger()
                     .severe(
                        new String(
                           new char[]{
                              (char)('齳' ^ '魉'),
                              (char)(24633 ^ 25607),
                              (char)('迗' ^ '诫'),
                              (char)(10255 ^ 11327),
                              (char)('膵' ^ '薈'),
                              (char)('\ue5dd' ^ '\ue1e9'),
                              (char)(9383 ^ 8343),
                              (char)(9459 ^ 9427),
                              (char)('阔' ^ '陧'),
                              (char)(11267 ^ 11366),
                              (char)(10094 ^ 10010),
                              (char)('뀏' ^ '끻'),
                              (char)('텾' ^ '턗'),
                              (char)(19715 ^ 19821),
                              (char)(30611 ^ 30708),
                              (char)('\ued6c' ^ '\ued1f'),
                              (char)(20135 ^ 20103),
                              (char)('총' ^ '줠'),
                              (char)('驐' ^ '鹥'),
                              (char)('\ud9fc' ^ '\ud9dc'),
                              (char)(23935 ^ 22849),
                              (char)(28449 ^ 27408),
                              (char)('쾬' ^ '쯦'),
                              (char)('ꋬ' ^ 'ꚣ'),
                              (char)(31956 ^ 30950),
                              (char)(14117 ^ 13086),
                              (char)('엷' ^ '쇂'),
                              (char)('촪' ^ '줗'),
                              (char)('쿜' ^ '쯬'),
                              (char)('쟙' ^ '쟹'),
                              (char)(27393 ^ 28467),
                              (char)('\ud886' ^ '\ud8a6'),
                              (char)('\ue23e' ^ '\ue24e'),
                              (char)('苫' ^ '芇'),
                              (char)('\ue958' ^ '\ue92d'),
                              (char)('죻' ^ '좜'),
                              (char)(11591 ^ 11566),
                              (char)('퉮' ^ '툀'),
                              (char)('鎓' ^ '鎽'),
                              (char)('숚' ^ '쉣'),
                              (char)('鮶' ^ '鯛'),
                              (char)('Ꙡ' ^ 'ꘌ')
                           }
                        )
                     );
                  switch (-1498609791) {
                     case -1498609791:
                        return;
                     default:
                        throw null;
                  }
               case -1239298175:
                  SettingsCmd var9 = new SettingsCmd(var2, var3, var4, var5, var6, var7);
                  var8.setExecutor(var9);
                  var8.setTabCompleter(var9);
                  return;
               default:
                  throw null;
            }
         case 1314877105:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_7() {
      _c_18fd86 = new String[6];
      _b_da0dbd = new byte[6][];
      _str_chunk_0();
      _sec_14a8d4();
   }
}
