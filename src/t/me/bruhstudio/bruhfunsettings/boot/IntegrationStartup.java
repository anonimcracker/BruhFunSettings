package t.me.bruhstudio.bruhfunsettings.boot;

import java.nio.charset.StandardCharsets;
import java.util.logging.Logger;
import org.bukkit.event.EventHandler;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.event.server.ServerLoadEvent;
import org.bukkit.plugin.java.JavaPlugin;

public final class IntegrationStartup implements Listener {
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
   private final JavaPlugin plugin;
   private final Services services;
   private static String[] _c_898ea5;
   private static byte[][] _b_3e91be;

   public IntegrationStartup(JavaPlugin var1, Services var2) {
      this.plugin = var1;
      this.services = var2;
   }

   @EventHandler
   public void onServerLoad(ServerLoadEvent var1) {
      this._native_api_8(var1);
   }

   private static void _sec_afd603() {
   }

   static {
      _native_clinit_9();
   }

   private static String _str_e0b4b8(int var0, int var1) {
      String var2 = _c_898ea5[var0];
      switch (var2 != null ? -1149274104 : 1070304439) {
         case -1149274104:
            return var2;
         case 1070304439:
            byte[] var3 = _b_3e91be[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -123,
               -113,
               67,
               122,
               -27,
               -62,
               22,
               66,
               32,
               12,
               -48,
               81,
               -97,
               -19,
               -125,
               -48,
               -121,
               -109,
               -105,
               122,
               69,
               -121,
               -15,
               -83,
               -30,
               64,
               121,
               -28,
               60,
               -94,
               -49,
               -10
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -482221896 : 624415147) {
                  case -482221896:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-366659664) {
                        case -366659664:
                           continue;
                        default:
                           throw null;
                     }
                  case 624415147:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_898ea5[var0] = var7;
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
      _b_3e91be[0] = new byte[]{105, -10, -98, 60, 74, -82, -64, 8, -125, 46, 0, 22, 41, -123};
      _b_3e91be[1] = new byte[]{-17, 1, -71, -82, -105, 72, -72, -106, 74, -105, 59, -117, -23, 107, 121, 20, -93, 26, 120, -82, 45, 29, 13, 117};
      _b_3e91be[2] = new byte[]{-77, -69, -26, 16, -112, -28, -91, 42, 75};
      _b_3e91be[3] = new byte[]{23, 65, 7, -26, 56, 1, 81};
      _b_3e91be[4] = new byte[]{101, -118, 68, 64, 17};
      _b_3e91be[5] = new byte[]{-20, 35, -101, 38, -116, 111};
   }

   private void _native_api_8(ServerLoadEvent var1) {
      if ((3696 * 3697 & 1) != 0) {
         throw null;
      } else {
         HandlerList.unregisterAll(this);

         try {
            _jvm_bridge_10(this.services);
         } catch (LinkageError | RuntimeException var4) {
            Logger var10000 = this.plugin.getLogger();
            String var3 = var4.getMessage();
            var10000.severe(
               new String(
                     new char[]{
                        (char)(23468 ^ 24465),
                        (char)(16184 ^ 15117),
                        (char)('\uee48' ^ '\uee68'),
                        (char)(7503 ^ 6520),
                        (char)('鮾' ^ '龎'),
                        (char)('낋' ^ '뒴'),
                        (char)('ꊸ' ^ '\ua6fb'),
                        (char)('\ue2b3' ^ '\ue6fa'),
                        (char)(18878 ^ 19851),
                        (char)('뽫' ^ '뭖'),
                        (char)(9281 ^ 8202),
                        (char)('\ue779' ^ '\ue759'),
                        (char)(23623 ^ 22651),
                        (char)('춳' ^ '즆'),
                        (char)(29588 ^ 30633),
                        (char)(21713 ^ 20639),
                        (char)('ꚢ' ^ 'Ꚃ'),
                        (char)('샯' ^ '쓗'),
                        (char)('襮' ^ '襎'),
                        (char)('됧' ^ '뀟'),
                        (char)('鮒' ^ '龯'),
                        (char)('\ueabd' ^ '\ueeff'),
                        (char)(11855 ^ 10874),
                        (char)(29773 ^ 28798),
                        (char)(29424 ^ 30384),
                        (char)('틐' ^ '훠'),
                        (char)('ꓹ' ^ 'ꂿ'),
                        (char)(13357 ^ 12309),
                        (char)(25565 ^ 26597),
                        (char)(11660 ^ 11692),
                        (char)('輣' ^ '謞'),
                        (char)(7003 ^ 8043),
                        (char)('茭' ^ '蝬'),
                        (char)(8983 ^ 10069),
                        (char)('ꏕ' ^ 'ꞕ'),
                        (char)(7283 ^ 6221),
                        (char)(6368 ^ 7381),
                        (char)(24912 ^ 25962),
                        (char)('黤' ^ '點'),
                        (char)(29446 ^ 29478)
                     }
                  )
                  + var3
            );
            this.plugin.getServer().getPluginManager().disablePlugin(this.plugin);
         }
      }
   }

   private static void _native_clinit_9() {
      _c_898ea5 = new String[6];
      _b_3e91be = new byte[6][];
      _str_chunk_0();
      _sec_afd603();
   }

   private static void _jvm_bridge_10(Services var0) {
      var0.startIntegrations();
   }
}
