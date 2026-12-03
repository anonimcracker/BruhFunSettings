package t.me.bruhstudio.bruhfunsettings.travel;

import com.earth2me.essentials.Essentials;
import com.earth2me.essentials.User;
import java.io.File;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntPredicate;
import java.util.function.Predicate;
import me.arial.api.player.ClanPlayer;
import me.arial.api.player.ClanPlayerManager;
import org.bukkit.Bukkit;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import t.me.bruhstudio.bruhfunclan.ClansPlugin;
import t.me.bruhstudio.bruhfunsettings.storage.SqlYamlConfiguration;

final class TravelTargets {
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
   private static String[] _c_1830a8;
   private static byte[][] _b_297101;

   private TravelTargets() {
   }

   static Essentials essentials() {
      return _native_api_22();
   }

   static boolean permission(Player var0, String var1) {
      return _native_api_23(var0, var1);
   }

   static List<TravelTargets.Target> list(Player var0, String var1) {
      return _native_api_24(var0, var1);
   }

   static boolean sameClan(Player var0, Player var1) {
      return _native_api_25(var0, var1);
   }

   static List<TravelTargets.Target> rtp(TravelConfig var0) {
      return _native_api_26(var0);
   }

   private static boolean safe(String var0) {
      return _native_api_27(var0);
   }

   private static Predicate _lambda_bridge_9() {
      return _jvm_bridge_30();
   }

   private static Consumer _lambda_bridge_10(ArrayList var0) {
      return _jvm_bridge_31(var0);
   }

   private static Predicate _lambda_bridge_11() {
      return _jvm_bridge_32();
   }

   private static Consumer _lambda_bridge_12(ArrayList var0) {
      return _jvm_bridge_33(var0);
   }

   private static Function _lambda_bridge_13() {
      return _jvm_bridge_34();
   }

   private static IntPredicate _lambda_bridge_14() {
      return _jvm_bridge_35();
   }

   private static void _sec_e225cf() {
   }

   static {
      _native_clinit_36();
   }

   private static String _str_1096c8(int var0, int var1) {
      String var2 = _c_1830a8[var0];
      switch (var2 != null ? 294561172 : 1919106794) {
         case 294561172:
            return var2;
         case 1919106794:
            byte[] var3 = _b_297101[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -40,
               24,
               48,
               -57,
               94,
               -89,
               -67,
               26,
               -10,
               39,
               56,
               -27,
               -91,
               -37,
               -117,
               -103,
               81,
               -40,
               84,
               -56,
               -69,
               -92,
               -98,
               -111,
               -51,
               58,
               -93,
               4,
               -66,
               -103,
               -87,
               61
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 397629817 : -1330209709) {
                  case -1330209709:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_1830a8[var0] = var7;
                     return var7;
                  case 397629817:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (305303087) {
                        case 305303087:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_297101[0] = new byte[]{39, -127, -103, -45, -91, 33};
      _b_297101[1] = new byte[]{-48, 64, -94, 93, 67, -31, 61};
      _b_297101[2] = new byte[]{39, -104, -18, -18, -91, 32, 120, 24, 39, -76, -3};
      _b_297101[3] = new byte[]{
         -91,
         -85,
         -124,
         -43,
         35,
         17,
         9,
         10,
         -117,
         -101,
         -116,
         -9,
         -39,
         84,
         62,
         -68,
         44,
         107,
         -31,
         -28,
         -58,
         19,
         -38,
         -25,
         -31,
         -28,
         120,
         115,
         -85,
         70,
         76,
         74,
         -53,
         -58,
         -18,
         64,
         34,
         43,
         9,
         8,
         -117,
         -110,
         -116,
         -9,
         -40,
         106,
         63,
         -128,
         45,
         86,
         -31,
         -19,
         -58,
         26,
         43,
         -80,
         -80,
         -116,
         23,
         27,
         51
      };
      _b_297101[4] = new byte[]{-49, -126, 93, -86, 77, 58, -53, 77, -9, -97};
      _b_297101[5] = new byte[]{-116, -13, -107, -39, 48, 71, 11, 3, -33, -48, -124, -29};
      _b_297101[6] = new byte[]{101, 115, -43, 106, -25, -58, 70, -90, 76};
      _b_297101[7] = new byte[]{
         8,
         108,
         -95,
         92,
         126,
         -66,
         65,
         -28,
         70,
         62,
         -64,
         27,
         17,
         -62,
         127,
         103,
         -20,
         -63,
         -91,
         -58,
         107,
         -39,
         15,
         10,
         29,
         74,
         51,
         -85,
         111,
         -46,
         56,
         -95,
         9,
         82,
         -96,
         103,
         -113,
         -25,
         44,
         -124,
         39,
         97,
         89,
         26,
         39,
         -62,
         122,
         103,
         -32,
         -63,
         -82,
         54,
         3,
         -68,
         89,
         111,
         125,
         -45,
         -80,
         126,
         -18
      };
      _b_297101[8] = new byte[]{-21, -60, 62};
      _b_297101[9] = new byte[]{-1, -92, 116, 92, 52, 14};
      _b_297101[10] = new byte[]{
         84, 56, 15, 33, -46, -120, -126, -4, 123, 58, 7, 11, 41, -10, -75, 69, 45, -108, 61, 75, 82, -23, -52, 18, 33, -121, 30, 3, -78, 36
      };
      _b_297101[11] = new byte[]{89, -105, -25, 88};
      _b_297101[12] = new byte[]{-112, -21, 13, -67, 93};
      _b_297101[13] = new byte[]{-114, 83, 11, -126, 75};
      _b_297101[14] = new byte[]{-111, -98, -83, 61, -107, -56, -96, 117, 61, 65, 37, -127, 111, -120, -105, -63, -101, -119, 73, -83, 112, -61, -125, -10};
   }

   private static void _str_chunk_1() {
      _b_297101[15] = new byte[]{-119, 22, -47, -102, 76, -68, 87, 75, -24, 114, -44, -71, -82, -60};
      _b_297101[16] = new byte[]{7, -4, -10, 48, -103, 71, 47, -19, 41, -42, -17, 28, 102, 55, 77, 126, -64, 59, -121, 63, 102, 84, 94, 106};
      _b_297101[17] = new byte[]{-43, 122, 41, 78, 16, -41, -78, -111, -90};
      _b_297101[18] = new byte[]{-56, -93, 119, -64, 1, 17, -7};
      _b_297101[19] = new byte[]{-63, -73, -113, 101, 83};
      _b_297101[20] = new byte[]{-62, 23, -44, -114, 68, -87};
   }

   private static Essentials _native_api_22() {
      switch ((8219 * 8220 & 1) != 0 ? -86880082 : -1276670071) {
         case -1276670071:
            Plugin var0 = Bukkit.getPluginManager()
               .getPlugin(
                  new String(
                     new char[]{
                        (char)(6856 ^ 6797),
                        (char)('넫' ^ '녘'),
                        (char)(7752 ^ 7739),
                        (char)(7181 ^ 7272),
                        (char)('츉' ^ '칧'),
                        (char)('퀈' ^ '큼'),
                        (char)(10953 ^ 10912),
                        (char)('苛' ^ '芺'),
                        (char)(15162 ^ 15190),
                        (char)('\ue2c6' ^ '\ue2b5')
                     }
                  )
               );
            switch (var0 instanceof Essentials ? -1242787405 : 1407499535) {
               case -1242787405:
                  Essentials var1 = (Essentials)var0;
                  switch (var0.isEnabled() ? -1611040029 : 825583130) {
                     case -1611040029:
                        return var1;
                     case 825583130:
                        break;
                     default:
                        throw null;
                  }
               case 1407499535:
                  throw new IllegalStateException(
                     new String(
                        new char[]{
                           (char)(22145 ^ 22212),
                           (char)('鮥' ^ '鯖'),
                           (char)('鬗' ^ '魤'),
                           (char)('\ue6a2' ^ '\ue6c7'),
                           (char)(26714 ^ 26676),
                           (char)(10055 ^ 10035),
                           (char)(27805 ^ 27892),
                           (char)('莛' ^ '菺'),
                           (char)(29259 ^ 29223),
                           (char)('\uded9' ^ '\udeaa'),
                           (char)('軓' ^ '軳'),
                           (char)(26678 ^ 27659),
                           (char)('\ue4f5' ^ '\ue0c0'),
                           (char)(31061 ^ 32097),
                           (char)('샭' ^ '쓓'),
                           (char)('藰' ^ '膱'),
                           (char)('뿯' ^ '뮭'),
                           (char)(31357 ^ 32318),
                           (char)('豼' ^ '衃'),
                           (char)('톱' ^ '햄'),
                           (char)('颅' ^ '鲸')
                        }
                     )
                  );
               default:
                  throw null;
            }
         case -86880082:
            throw null;
         default:
            throw null;
      }
   }

   private static boolean _native_api_23(Player var0, String var1) {
      switch ((4465 * 4466 & 1) != 0 ? 60733816 : 593263693) {
         case 60733816:
            throw null;
         case 593263693:
            return _jvm_bridge_39(
               _jvm_bridge_38(_jvm_bridge_37(), var0),
               new String(
                     new char[]{
                        (char)(5801 ^ 5836),
                        (char)(28402 ^ 28289),
                        (char)('랃' ^ '런'),
                        (char)('흥' ^ '휀'),
                        (char)('\ua87c' ^ 'ꠒ'),
                        (char)(10480 ^ 10372),
                        (char)(4914 ^ 4955),
                        (char)('\ue4dd' ^ '\ue4bc'),
                        (char)(28356 ^ 28328),
                        (char)(15257 ^ 15338),
                        (char)(20563 ^ 20605)
                     }
                  )
                  + var1
            );
         default:
            throw null;
      }
   }

   private static List<TravelTargets.Target> _native_api_24(Player var0, String var1) {
      switch ((3935 * 3936 & 1) != 0 ? -554544588 : 325744961) {
         case -554544588:
            throw null;
         case 325744961:
            ArrayList var2;
            int var4;
            var2 = new ArrayList();
            var4 = (172138060 ^ -172138061) + ((172138060 & -172138061) << 1);
            label147:
            switch (var1.hashCode()) {
               case -1414877802:
                  switch (var1.equals(_str_1096c8(0, 2110125470)) ? -267637706 : 1431249129) {
                     case -267637706:
                        var4 = -64587379 + 64587381;
                        switch (1963641185) {
                           case 1963641185:
                              break label147;
                           default:
                              throw null;
                        }
                     case 1431249129:
                        break label147;
                     default:
                        throw null;
                  }
               case -493567566:
                  switch (var1.equals(_str_1096c8(1, -470600584)) ? -428646585 : -1675187416) {
                     case -1675187416:
                        break label147;
                     case -428646585:
                        var4 = -261341673 + 261341676;
                        break label147;
                     default:
                        throw null;
                  }
               case 3056214:
                  switch (var1.equals(new String(new char[]{(char)('켒' ^ '콱'), (char)('\ue6f0' ^ '\ue69c'), (char)(14675 ^ 14642), (char)('쏂' ^ '쎬')}))
                     ? 688085179
                     : -1885751192) {
                     case -1885751192:
                        break label147;
                     case 688085179:
                        var4 = -64320124 + 64320125;
                        switch (-1425834378) {
                           case -1425834378:
                              break label147;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 99460980:
                  switch (var1.equals(new String(new char[]{(char)(23923 ^ 23835), (char)('뭷' ^ '묘'), (char)('뱢' ^ '및'), (char)('ꯩ' ^ 'ꮌ'), (char)('踢' ^ '蹑')}))
                     ? -1748598347
                     : -408956433) {
                     case -1748598347:
                        var4 = -1624334873 ^ -1624334873;
                        switch (2042264360) {
                           case 2042264360:
                              break;
                           default:
                              throw null;
                        }
                     case -408956433:
                        break;
                     default:
                        throw null;
                  }
            }

            label186:
            switch (var4) {
               case 0:
                  _jvm_bridge_42(_jvm_bridge_41(_jvm_bridge_40(), var0)).stream().filter(_jvm_bridge_43()).forEach(_jvm_bridge_44(var2));
                  switch (-1241290313) {
                     case -1241290313:
                        break label186;
                     default:
                        throw null;
                  }
               case 1:
                  Plugin var5 = Bukkit.getPluginManager().getPlugin(_str_1096c8(2, 1101787837));
                  switch (var5 instanceof ClansPlugin ? 25498117 : 130753085) {
                     case 25498117:
                        ClansPlugin var9 = (ClansPlugin)var5;
                        switch (var5.isEnabled() ? -1475175775 : 2016418394) {
                           case -1475175775:
                              ClanPlayer var10 = _jvm_bridge_45(var9).getPlayer(var0);
                              switch (var10 != null ? -1426211444 : -1067852144) {
                                 case -1426211444:
                                    switch (var10.hasClan() ? -1686954717 : 1140139764) {
                                       case -1686954717:
                                          var10.getClan().getAvailableClanHomeNames().stream().filter(_jvm_bridge_46()).forEach(_jvm_bridge_47(var2));
                                       case 1140139764:
                                          break;
                                       default:
                                          throw null;
                                    }
                                 case -1067852144:
                                    break;
                                 default:
                                    throw null;
                              }
                           case 2016418394:
                              break;
                           default:
                              throw null;
                        }
                     case 130753085:
                        switch (1655383392) {
                           case 1655383392:
                              break label186;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 2:
               case 3:
                  Iterator var6 = Bukkit.getOnlinePlayers().iterator();

                  while (true) {
                     switch (var6.hasNext() ? 1337026655 : 1143929516) {
                        case 1143929516:
                           switch (578823513) {
                              case 578823513:
                                 break label186;
                              default:
                                 throw null;
                           }
                        case 1337026655:
                           Player var7 = (Player)var6.next();
                           switch (!var0.equals(var7) ? -361572900 : -158108053) {
                              case -361572900:
                                 label165:
                                 switch (var0.canSee(var7) ? 1133542095 : 718887272) {
                                    case 718887272:
                                       break;
                                    case 1133542095:
                                       switch (var1.equals(_str_1096c8(0, 2110125470)) ? 147487820 : -856731826) {
                                          case 147487820:
                                             switch (_jvm_bridge_48(var0, var7) ? 1742730578 : -1968954254) {
                                                case -1968954254:
                                                   break label165;
                                                case 1742730578:
                                                   break;
                                                default:
                                                   throw null;
                                             }
                                          case -856731826:
                                             var2.add(new TravelTargets.Target(var7.getName(), var7.getName(), ""));
                                             break label165;
                                          default:
                                             throw null;
                                       }
                                    default:
                                       throw null;
                                 }
                              case -158108053:
                                 break;
                              default:
                                 throw null;
                           }

                           switch (-1315615076) {
                              case -1315615076:
                                 continue;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  }
               default:
                  throw new IllegalArgumentException(_str_1096c8(3, -1486614867) + var1);
            }

            var2.sort(Comparator.comparing(_jvm_bridge_49(), String.CASE_INSENSITIVE_ORDER));
            return var2;
         default:
            throw null;
      }
   }

   private static boolean _native_api_25(Player var0, Player var1) {
      switch ((4303 * 4304 & 1) != 0 ? 1011542549 : -1484788145) {
         case -1484788145:
            Plugin var2 = Bukkit.getPluginManager()
               .getPlugin(
                  new String(
                     new char[]{
                        (char)(7873 ^ 7811),
                        (char)('\ude2f' ^ '\ude5d'),
                        (char)(5269 ^ 5344),
                        (char)(11624 ^ 11520),
                        (char)('ꌹ' ^ 'ꍿ'),
                        (char)(17936 ^ 18021),
                        (char)(14665 ^ 14631),
                        (char)('ꯧ' ^ 'ꮤ'),
                        (char)('쐵' ^ '쑙'),
                        (char)('鞹' ^ '韘'),
                        (char)('쌉' ^ '썧')
                     }
                  )
               );
            switch (var2 instanceof ClansPlugin ? 869174177 : 2062469454) {
               case 869174177:
                  ClansPlugin var3 = (ClansPlugin)var2;
                  switch (var2.isEnabled() ? -1622771632 : -853262080) {
                     case -1622771632:
                        ClanPlayer var4 = _jvm_bridge_50(var3).getPlayer(var0);
                        ClanPlayer var5 = _jvm_bridge_51(var3).getPlayer(var1);

                        return ((switch (var4 != null ? -2134698117 : -974652469) {
                           case -2134698117 -> {
                              label79:
                              switch (var5 != null ? 28871225 : -1661561407) {
                                 case -1661561407:
                                    break;
                                 case 28871225:
                                    switch (var4.hasClan() ? -944552737 : -295665011) {
                                       case -944552737:
                                          switch (var5.hasClan() ? 1085745694 : -662898351) {
                                             case -662898351:
                                                break label79;
                                             case 1085745694:
                                                switch (var4.getClanId().equals(var5.getClanId()) ? -1872661412 : 2131471332) {
                                                   case -1872661412:
                                                      yield 473927526 ^ 473927527;
                                                      switch (-338621532) {
                                                         case -338621532:
                                                         default:
                                                            throw null;
                                                      }
                                                   case 2131471332:
                                                      break label79;
                                                   default:
                                                      throw null;
                                                }
                                             default:
                                                throw null;
                                          }
                                       case -295665011:
                                          break label79;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           }
                           case -974652469 -> -105696490 + 105696490;
                           default -> throw null;
                        }) != 0);
                     case -853262080:
                        break;
                     default:
                        throw null;
                  }
               case 2062469454:
                  return ((1162850169 ^ 1162850169) != 0);
               default:
                  throw null;
            }
         case 1011542549:
            throw null;
         default:
            throw null;
      }
   }

   private static List<TravelTargets.Target> _native_api_26(TravelConfig var0) {
      switch ((8252 * 8253 & 1) != 0 ? -1832727756 : 243112458) {
         case -1832727756:
            throw null;
         case 243112458:
            Plugin var1 = Bukkit.getPluginManager().getPlugin(_str_1096c8(4, 85518421));
            switch (var1 != null ? 1176268611 : 2025710496) {
               case 1176268611:
                  switch (var1.isEnabled() ? -985343920 : -64150851) {
                     case -985343920:
                        YamlConfiguration var2 = _jvm_bridge_52(new File(var1.getDataFolder(), _str_1096c8(5, 1792118279)));
                        ConfigurationSection var3 = var2.getConfigurationSection(_str_1096c8(6, -930541879));
                        switch (var3 == null ? 1678650691 : -587950843) {
                           case -587950843:
                              ArrayList var4 = new ArrayList();
                              Iterator var5 = var0.scope.keys(_str_1096c8(8, -1937856447)).iterator();

                              while (true) {
                                 switch (var5.hasNext() ? 344779489 : 818692101) {
                                    case 344779489:
                                       String var6 = (String)var5.next();
                                       switch (var3.isConfigurationSection(var6) ? 111732752 : -736020966) {
                                          case 111732752:
                                             Object var8 = var3.get(var6 + _str_1096c8(9, -231289847));
                                             label59:
                                             switch (var8 instanceof Number ? -148638777 : -1198641802) {
                                                case -1198641802:
                                                   throw new IllegalStateException(_str_1096c8(10, 1408212316) + var6);
                                                case -148638777:
                                                   Number var7 = (Number)var8;
                                                   switch (-436656661) {
                                                      case -436656661:
                                                         String var10003 = var0.scope.string(_str_1096c8(11, -1314391053) + var6 + _str_1096c8(12, 391945574));
                                                         Locale var10005 = Locale.US;
                                                         String var10006 = _str_1096c8(13, 1964337011);
                                                         Object[] var10007 = new Object[(37762313 ^ -37762312) + ((37762313 & -37762312) << 1)];
                                                         var10007[-605210665 ^ -605210665] = var7.doubleValue();
                                                         var4.add(new TravelTargets.Target(var10003, var6, String.format(var10005, var10006, var10007)));
                                                         break label59;
                                                      default:
                                                         throw null;
                                                   }
                                                default:
                                                   throw null;
                                             }
                                          case -736020966:
                                             switch (-295375097) {
                                                case -295375097:
                                                   continue;
                                                default:
                                                   throw null;
                                             }
                                          default:
                                             throw null;
                                       }
                                    case 818692101:
                                       return var4;
                                    default:
                                       throw null;
                                 }
                              }
                           case 1678650691:
                              throw new IllegalStateException(_str_1096c8(7, 776063232));
                           default:
                              throw null;
                        }
                     case -64150851:
                        break;
                     default:
                        throw null;
                  }
               case 2025710496:
                  throw new IllegalStateException(_str_1096c8(14, -624045541));
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static boolean _native_api_27(String var0) {
      switch ((4734 * 4735 & 1) != 0 ? 1149356237 : 682674374) {
         case 682674374:
            return ((switch (!var0.isBlank() ? -1016618600 : -911616511) {
               case -1016618600 -> {
                  switch (var0.chars().noneMatch(_jvm_bridge_53()) ? -1662744749 : -473782643) {
                     case -1662744749:
                        yield (46794872 ^ -46794871) + ((46794872 & -46794871) << 1);
                        switch (495745868) {
                           case 495745868:
                           default:
                              throw null;
                        }
                     case -473782643:
                        break;
                     default:
                        throw null;
                  }
               }
               case -911616511 -> (188786091 ^ -188786091) + ((188786091 & -188786091) << 1);
               default -> throw null;
            }) != 0);
         case 1149356237:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_28(ArrayList var0, String var1) {
      switch ((9991 * 9992 & 1) != 0 ? 691866683 : -595883113) {
         case -595883113:
            var0.add(new TravelTargets.Target(var1, var1, ""));
            return;
         case 691866683:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_29(ArrayList var0, String var1) {
      switch ((5457 * 5458 & 1) != 0 ? 83294400 : -1678415955) {
         case -1678415955:
            var0.add(new TravelTargets.Target(var1, var1, ""));
            return;
         case 83294400:
            throw null;
         default:
            throw null;
      }
   }

   private static Predicate _jvm_bridge_30() {
      return TravelTargets::safe;
   }

   private static Consumer _jvm_bridge_31(ArrayList var0) {
      return var1 -> _native_api_29(var0, var1);
   }

   private static Predicate _jvm_bridge_32() {
      return TravelTargets::safe;
   }

   private static Consumer _jvm_bridge_33(ArrayList var0) {
      return var1 -> _native_api_28(var0, var1);
   }

   private static Function _jvm_bridge_34() {
      return TravelTargets.Target::name;
   }

   private static IntPredicate _jvm_bridge_35() {
      return Character::isWhitespace;
   }

   private static void _native_clinit_36() {
      _c_1830a8 = new String[21];
      _b_297101 = new byte[21][];
      _str_chunk_0();
      _str_chunk_1();
      _sec_e225cf();
   }

   private static Essentials _jvm_bridge_37() {
      return essentials();
   }

   private static User _jvm_bridge_38(Essentials var0, Player var1) {
      return var0.getUser(var1);
   }

   private static boolean _jvm_bridge_39(User var0, String var1) {
      return var0.isAuthorized(var1);
   }

   private static Essentials _jvm_bridge_40() {
      return essentials();
   }

   private static User _jvm_bridge_41(Essentials var0, Player var1) {
      return var0.getUser(var1);
   }

   private static List _jvm_bridge_42(User var0) {
      return var0.getHomes();
   }

   private static Predicate _jvm_bridge_43() {
      return _lambda_bridge_9();
   }

   private static Consumer _jvm_bridge_44(ArrayList var0) {
      return _lambda_bridge_10(var0);
   }

   private static ClanPlayerManager _jvm_bridge_45(ClansPlugin var0) {
      return var0.playerManager();
   }

   private static Predicate _jvm_bridge_46() {
      return _lambda_bridge_11();
   }

   private static Consumer _jvm_bridge_47(ArrayList var0) {
      return _lambda_bridge_12(var0);
   }

   private static boolean _jvm_bridge_48(Player var0, Player var1) {
      return sameClan(var0, var1);
   }

   private static Function _jvm_bridge_49() {
      return _lambda_bridge_13();
   }

   private static ClanPlayerManager _jvm_bridge_50(ClansPlugin var0) {
      return var0.playerManager();
   }

   private static ClanPlayerManager _jvm_bridge_51(ClansPlugin var0) {
      return var0.playerManager();
   }

   private static YamlConfiguration _jvm_bridge_52(File var0) {
      return SqlYamlConfiguration.loadConfiguration(var0);
   }

   private static IntPredicate _jvm_bridge_53() {
      return _lambda_bridge_14();
   }

   static record Target(String name, String value, String price) {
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
      private static String[] _c_d635b;
      private static byte[][] _b_d781a2;

      @Override
      public final String toString() {
         return this._native_api_11();
      }

      @Override
      public final int hashCode() {
         return this._native_api_12();
      }

      @Override
      public final boolean equals(Object var1) {
         return this._native_api_13(var1);
      }

      public String name() {
         return this._native_api_14();
      }

      public String value() {
         return this._native_api_15();
      }

      public String price() {
         return this._native_api_16();
      }

      private static void _sec_684705() {
      }

      static {
         _native_clinit_17();
      }

      private static String _str_737103(int var0, int var1) {
         String var2 = _c_d635b[var0];
         switch (var2 != null ? -1772708481 : -739035612) {
            case -1772708481:
               return var2;
            case -739035612:
               byte[] var3 = _b_d781a2[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -71,
                  -66,
                  57,
                  123,
                  -46,
                  14,
                  -34,
                  -76,
                  64,
                  -22,
                  72,
                  -6,
                  -85,
                  64,
                  76,
                  55,
                  90,
                  -3,
                  40,
                  105,
                  -64,
                  -75,
                  -87,
                  56,
                  60,
                  -113,
                  36,
                  34,
                  -84,
                  44,
                  37,
                  -87
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -870099066 : -694629575) {
                     case -870099066:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (1868377872) {
                           case 1868377872:
                              continue;
                           default:
                              throw null;
                        }
                     case -694629575:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_d635b[var0] = var7;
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
         _b_d781a2[0] = new byte[]{115, 14, 109, 113, 91, -85, -127, -78, -59, 1, 17, -15, 59, -31};
         _b_d781a2[1] = new byte[]{-89, 79, 72, -29, -44, -5, -5, 44, 94, 14, 40, 108, -87, -71, 61, -65, 10, 11, 76, -15, -36, 80, -34, -84};
         _b_d781a2[2] = new byte[]{-51, -126, 21, 93, -27, 32, -28, -112, 105};
         _b_d781a2[3] = new byte[]{-56, 81, -53, -85, -20, -20, 47};
         _b_d781a2[4] = new byte[]{-29, 64, -76, 13, -100};
         _b_d781a2[5] = new byte[]{24, 96, 106, 107, 115, -47};
      }

      private String _native_api_11() {
         switch ((6207 * 6208 & 1) != 0 ? -1364258550 : -1599396665) {
            case -1599396665:
               return _jvm_bridge_18(this);
            case -1364258550:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_12() {
         switch ((933 * 934 & 1) != 0 ? -4421633 : -603619342) {
            case -603619342:
               return _jvm_bridge_19(this);
            case -4421633:
               throw null;
            default:
               throw null;
         }
      }

      private boolean _native_api_13(Object var1) {
         switch ((4118 * 4119 & 1) != 0 ? 2111631512 : -796659604) {
            case -796659604:
               return _jvm_bridge_20(this, var1);
            case 2111631512:
               throw null;
            default:
               throw null;
         }
      }

      private String _native_api_14() {
         switch ((7429 * 7430 & 1) != 0 ? 1748434254 : 149629037) {
            case 149629037:
               return this.name;
            case 1748434254:
               throw null;
            default:
               throw null;
         }
      }

      private String _native_api_15() {
         switch ((3025 * 3026 & 1) != 0 ? -338140268 : -1732209062) {
            case -1732209062:
               return this.value;
            case -338140268:
               throw null;
            default:
               throw null;
         }
      }

      private String _native_api_16() {
         switch ((2414 * 2415 & 1) != 0 ? 2005409907 : -2041873620) {
            case -2041873620:
               return this.price;
            case 2005409907:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_17() {
         _c_d635b = new String[6];
         _b_d781a2 = new byte[6][];
         _str_chunk_0();
         _sec_684705();
      }

      private static String _jvm_bridge_18(TravelTargets.Target var0) {
         return ("TravelTargets.Target[name=" + (var0).name() + ", value=" + (var0).value() + ", price=" + (var0).price() + "]");
      }

      private static int _jvm_bridge_19(TravelTargets.Target var0) {
         return java.util.Objects.hash((var0).name(), (var0).value(), (var0).price());
      }

      private static boolean _jvm_bridge_20(TravelTargets.Target var0, Object var1) {
         return ((var1) instanceof TravelTargets.Target _o && java.util.Objects.equals((var0).name(), _o.name()) && java.util.Objects.equals((var0).value(), _o.value()) && java.util.Objects.equals((var0).price(), _o.price()));
      }
   }
}
