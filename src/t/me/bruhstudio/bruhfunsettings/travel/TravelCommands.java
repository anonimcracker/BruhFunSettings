package t.me.bruhstudio.bruhfunsettings.travel;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Set;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;

final class TravelCommands implements Listener {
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
   private final TravelMenus owner;
   private static String[] _c_443504;
   private static byte[][] _b_e773b3;

   TravelCommands(TravelMenus var1) {
      this.owner = var1;
   }

   @EventHandler(
      priority = EventPriority.HIGH,
      ignoreCancelled = true
   )
   public void command(PlayerCommandPreprocessEvent var1) {
      this._native_api_10(var1);
   }

   void dispatch(Player var1, String var2) {
      this._native_api_11(var1, var2);
   }

   private static void _sec_4e3cdb() {
   }

   static {
      _native_clinit_12();
   }

   private static String _str_1a16de(int var0, int var1) {
      String var2 = _c_443504[var0];
      switch (var2 != null ? 2100484204 : 1935771675) {
         case 1935771675:
            byte[] var3 = _b_e773b3[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               14, 123, 104, 87, 31, 20, 42, -56, -114, -92, -17, 17, 4, -45, -73, -95, 86, -102, -16, -59, -21, 71, 29, 41, -44, 86, 81, 47, 51, 53, 88, 69
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 585828068 : 1686899331) {
                  case 585828068:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1182707839) {
                        case -1182707839:
                           continue;
                        default:
                           throw null;
                     }
                  case 1686899331:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_443504[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 2100484204:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_e773b3[0] = new byte[]{112, 16};
      _b_e773b3[1] = new byte[]{31, 70, 104};
      _b_e773b3[2] = new byte[]{-50, 109, 32, 102, -37};
      _b_e773b3[3] = new byte[]{124, 34, -22};
      _b_e773b3[4] = new byte[]{-60, 4, -112, 55, -34, 108, -56, -84, 77, -37, 94, 96, -37};
      _b_e773b3[5] = new byte[]{0, 108, 88, 88, 26, 4, 0, -61, -119, -77, -106, 15, 31, -42};
      _b_e773b3[6] = new byte[]{-5, -9, 0, -6, -31, -97, 88, 97, 114, 40, -50, -82, -11, 94, -36, 26};
      _b_e773b3[7] = new byte[]{-71, -108, -55, 9};
      _b_e773b3[8] = new byte[]{24, 41, -20, -75};
      _b_e773b3[9] = new byte[]{-113};
      _b_e773b3[10] = new byte[]{
         54,
         65,
         -58,
         -79,
         39,
         33,
         -124,
         46,
         -73,
         -93,
         65,
         -1,
         60,
         -28,
         24,
         125,
         -98,
         -51,
         52,
         70,
         -67,
         16,
         -33,
         -86,
         -116,
         1,
         -110,
         -84,
         111,
         98,
         -106,
         54,
         55,
         126,
         -58,
         -79,
         39,
         40,
         -124,
         46,
         -74,
         -100,
         65,
         -4,
         61,
         -44,
         24,
         112,
         110,
         -83,
         95,
         16,
         -45,
         120,
         -77,
         -62
      };
      _b_e773b3[11] = new byte[]{-30, -105, 58, -125, -80, -19, 115, 16, 45, 19, -80, -60, -78, 46};
      _b_e773b3[12] = new byte[]{-12, 29, -45, 41, -3, 118, -59, -74, 116, -41, 69, 97, -30, -67, 12, -49, -30, -5, 94, -69, 19, 53, -96, 91};
      _b_e773b3[13] = new byte[]{114, 22, -99, 87, 32, 107, -55, -54, -81};
      _b_e773b3[14] = new byte[]{-23, -101, 108, -24, -73, -7, 45};
   }

   private static void _str_chunk_1() {
      _b_e773b3[15] = new byte[]{97, -7, 28, 14, 100};
      _b_e773b3[16] = new byte[]{96, 51, 61, -95, 113, 93};
   }

   private void _native_api_10(PlayerCommandPreprocessEvent var1) {
      switch ((2355 * 2356 & 1) != 0 ? 1371566459 : 1487576080) {
         case 1371566459:
            throw null;
         case 1487576080:
            String var2 = var1.getMessage().substring(-1885324526 ^ -1885324525).strip();
            switch (var2.indexOf((213122932 ^ -213122900) + ((213122932 & -213122900) << 1)) < 0 ? -822190986 : -1612040847) {
               case -1612040847:
                  return;
               case -822190986:
                  String var3 = var2.toLowerCase(Locale.ROOT);
                  switch (Set.of(
                           _str_1a16de(0, 2102926090),
                           _str_1a16de(1, -480162459),
                           _str_1a16de(2, 1094350775),
                           _str_1a16de(3, -1477300992),
                           _str_1a16de(4, 92998831),
                           _str_1a16de(5, 1782801515),
                           _str_1a16de(6, -937689200)
                        )
                        .contains(var3)
                     ? -925445352
                     : 651568898) {
                     case -925445352:
                        String var4 = var3.substring(var3.lastIndexOf(-229792195 + 229792253) + -120608208 + 120608209);
                        Player var5 = var1.getPlayer();
                        switch (!var4.equals(_str_1a16de(3, -1477300992)) ? 1962457317 : 2080401074) {
                           case 1962457317:
                              switch (_jvm_bridge_13(var5, switch (var4.equals(_str_1a16de(2, 1094350775)) ? 1609568161 : 1900752642) {
                                 case 1609568161 -> {
                                    yield _str_1a16de(7, 785616576);
                                    switch (-793497930) {
                                       case -793497930:
                                       default:
                                          throw null;
                                    }
                                 }
                                 case 1900752642 -> var4;
                                 default -> throw null;
                              }) ? -168247344 : 507562846) {
                                 case -168247344:
                                    break;
                                 case 507562846:
                                    return;
                                 default:
                                    throw null;
                              }
                           case 2080401074:
                              var1.setCancelled((((71325591 ^ -71325590) + ((71325591 & -71325590) << 1)) != 0));
                              _jvm_bridge_14(this.owner, var5);

                              _jvm_bridge_15(this.owner, var5, switch (var4.equals(_str_1a16de(2, 1094350775)) ? -1214580707 : 2016257213) {
                                 case -1214580707 -> {
                                    yield _str_1a16de(2, 1094350775);
                                    switch (-1652495762) {
                                       case -1652495762:
                                       default:
                                          throw null;
                                    }
                                 }
                                 case 2016257213 -> {
                                    switch (var4.equals(_str_1a16de(3, -1477300992)) ? -36803267 : 767907960) {
                                       case -36803267:
                                          yield _str_1a16de(3, -1477300992);
                                          switch (-501818582) {
                                             case -501818582:
                                             default:
                                                throw null;
                                          }
                                       case 767907960:
                                          yield _str_1a16de(8, -1930611845);
                                       default:
                                          throw null;
                                    }
                                 }
                                 default -> throw null;
                              }, var4.equals(_str_1a16de(0, 2102926090)), -219353444 + 219353444);
                              return;
                           default:
                              throw null;
                        }
                     case 651568898:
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

   private void _native_api_11(Player var1, String var2) {
      switch ((5196 * 5197 & 1) != 0 ? -762461288 : 305461548) {
         case -762461288:
            throw null;
         case 305461548:
            switch (var2.equals(
                  new String(
                     new char[]{
                        (char)('遶' ^ '逓'),
                        (char)('鲩' ^ '鳚'),
                        (char)('\ud9f9' ^ '\ud98a'),
                        (char)(20865 ^ 20964),
                        (char)(27965 ^ 27987),
                        (char)('\udb26' ^ '\udb52'),
                        (char)('鿐' ^ '龹'),
                        (char)('뵗' ^ '봶'),
                        (char)('艽' ^ '舑'),
                        (char)(14662 ^ 14645),
                        (char)(20136 ^ 20114),
                        (char)('ꨲ' ^ 'ꩅ'),
                        (char)(23479 ^ 23510),
                        (char)('\ueda9' ^ '\ueddb'),
                        (char)(31741 ^ 31629),
                        (char)(20842 ^ 20810),
                        (char)(19479 ^ 19571),
                        (char)('\ue3da' ^ '\ue3bf'),
                        (char)('퉠' ^ '툁'),
                        (char)(12644 ^ 12560),
                        (char)(15839 ^ 15799),
                        (char)(17638 ^ 17543),
                        (char)('쾤' ^ '쿖'),
                        (char)(24966 ^ 25059),
                        (char)('課' ^ '諜'),
                        (char)('雒' ^ '隳')
                     }
                  )
               )
               ? -1523002831
               : 1219055515) {
               case -1523002831:
                  var2 = new String(
                     new char[]{
                        (char)(15649 ^ 15702),
                        (char)(15093 ^ 14996),
                        (char)('뷂' ^ '붰'),
                        (char)(12394 ^ 12314),
                        (char)(15579 ^ 15611),
                        (char)('鮧' ^ '鯃'),
                        (char)(25931 ^ 25902),
                        (char)('\uea78' ^ '\uea19'),
                        (char)(8231 ^ 8275),
                        (char)(19221 ^ 19325),
                        (char)('鎎' ^ '鏯'),
                        (char)('꺭' ^ '껟'),
                        (char)(27683 ^ 27718),
                        (char)(17177 ^ 17271),
                        (char)(31270 ^ 31303)
                     }
                  );
               case 1219055515:
                  switch (var2.indexOf((17109410 ^ -17109400) + ((17109410 & -17109400) << 1)) < 0 ? -1575324809 : 622452442) {
                     case -1575324809:
                        switch (var2.indexOf((47291928 ^ -47291915) + ((47291928 & -47291915) << 1)) < 0 ? -238149336 : 1092187867) {
                           case -238149336:
                              var1.closeInventory();
                              PlayerCommandPreprocessEvent var3 = new PlayerCommandPreprocessEvent(var1, _str_1a16de(9, -224049234) + var2);
                              Bukkit.getPluginManager().callEvent(var3);
                              switch (!var3.isCancelled() ? 643579557 : 343168468) {
                                 case 643579557:
                                    Bukkit.dispatchCommand(var1, var3.getMessage().substring((223186893 ^ -223186892) + ((223186893 & -223186892) << 1)));
                                 case 343168468:
                                    switch (834474487) {
                                       case 834474487:
                                          return;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case 1092187867:
                              break;
                           default:
                              throw null;
                        }
                     case 622452442:
                        throw new IllegalArgumentException(_str_1a16de(10, 1400801256));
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

   private static void _native_clinit_12() {
      _c_443504 = new String[17];
      _b_e773b3 = new byte[17][];
      _str_chunk_0();
      _str_chunk_1();
      _sec_4e3cdb();
   }

   private static boolean _jvm_bridge_13(Player var0, String var1) {
      return TravelTargets.permission(var0, var1);
   }

   private static void _jvm_bridge_14(TravelMenus var0, Player var1) {
      var0.sound(var1);
   }

   private static void _jvm_bridge_15(TravelMenus var0, Player var1, String var2, boolean var3, int var4) {
      var0.open(var1, var2, var3, var4);
   }
}
