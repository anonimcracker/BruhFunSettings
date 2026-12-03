package t.me.bruhstudio.bruhfunsettings.setting;

import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.logging.Logger;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunsettings.gui.helper.DefinitionBook;
import t.me.bruhstudio.bruhfunsettings.model.SettingDefinition;
import t.me.bruhstudio.bruhfunsettings.model.SettingState;
import t.me.bruhstudio.bruhfunsettings.storage.SettingsStore;

public final class SettingsKeeper {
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
   private static final String PLAYER_PREFIX = "[PLAYER]";
   private static final String CONSOLE_PREFIX = "[CONSOLE]";
   private final Logger log;
   private final SettingsStore store;
   private final BindingBook bindings;
   private final DefinitionBook definitions;
   private static String[] _c_e33ea3;
   private static byte[][] _b_8683fa;

   public SettingsKeeper(Logger var1, SettingsStore var2, BindingBook var3, DefinitionBook var4) {
      this.log = var1;
      this.store = var2;
      this.bindings = var3;
      this.definitions = var4;
   }

   public int current(Player var1, SettingDefinition var2) {
      return this._native_api_12(var1, var2);
   }

   @Nullable
   public Integer value(Player var1, String var2) {
      return this._native_api_13(var1, var2);
   }

   public void toggle(Player var1, SettingDefinition var2) {
      this._native_api_14(var1, var2);
   }

   public void apply(Player var1, SettingDefinition var2, int var3) {
      this._native_api_15(var1, var2, var3);
   }

   private void run(Player var1, List<String> var2) {
      this._native_api_16(var1, var2);
   }

   private static void _sec_f37292() {
   }

   static {
      _native_clinit_17();
   }

   private static String _str_97ee80(int var0, int var1) {
      String var2 = _c_e33ea3[var0];
      switch (var2 != null ? 538240268 : 1572088651) {
         case 538240268:
            return var2;
         case 1572088651:
            byte[] var3 = _b_8683fa[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -102,
               117,
               -13,
               92,
               67,
               -74,
               -83,
               -67,
               -35,
               -23,
               -2,
               -81,
               55,
               -99,
               109,
               -41,
               -100,
               -106,
               -92,
               -6,
               105,
               67,
               -76,
               57,
               52,
               106,
               0,
               -68,
               -20,
               84,
               -28,
               -50
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1645074726 : 448234618) {
                  case -1645074726:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1543362679) {
                        case -1543362679:
                           continue;
                        default:
                           throw null;
                     }
                  case 448234618:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_e33ea3[var0] = var7;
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
      _b_8683fa[0] = new byte[]{-105, 12, -116, 51, 70, -61, -47, -39, -42};
      _b_8683fa[1] = new byte[]{
         106,
         -80,
         58,
         93,
         -77,
         117,
         100,
         -78,
         45,
         43,
         55,
         -92,
         -57,
         82,
         84,
         -72,
         1,
         57,
         13,
         -108,
         -56,
         -19,
         47,
         87,
         -108,
         -59,
         -89,
         -45,
         117,
         -5,
         71,
         -95,
         2,
         42,
         -51
      };
      _b_8683fa[2] = new byte[]{
         11,
         71,
         97,
         -16,
         37,
         17,
         63,
         23,
         75,
         43,
         3,
         99,
         1,
         95,
         -102,
         27,
         -82,
         84,
         94,
         55,
         101,
         -128,
         119,
         -12,
         50,
         88,
         25,
         -15,
         22,
         7,
         -1,
         -106,
         126,
         58,
         -98,
         26,
         -74,
         -21,
         -95,
         -13,
         36,
         -73,
         -7,
         -17,
         -95,
         95,
         -112,
         27,
         -86,
         84,
         88,
         55,
         96,
         -128,
         117,
         -11,
         11,
         -88,
         -9,
         113,
         -25,
         -106,
         22
      };
      _b_8683fa[3] = new byte[]{26, -61, 29, -62, -128, 21, 72, 47, 18, 4, 29, 48, -19, 58};
      _b_8683fa[4] = new byte[]{-50, -22, 117, 108, 15, 45, 127, -115, -119, 99, 105, -111, 127, 10, -21, -9, -122, 14, 55, -54, 63, -56, 52, 5};
      _b_8683fa[5] = new byte[]{79, 0, -70, 31, -43, -47, -14, -4, 85};
      _b_8683fa[6] = new byte[]{74, 40, -12, -83, -36, -26, -87};
      _b_8683fa[7] = new byte[]{-75, -106, 60, 79, 120};
      _b_8683fa[8] = new byte[]{26, 108, 19, -28, -61, -82};
   }

   private int _native_api_12(Player var1, SettingDefinition var2) {
      switch ((8019 * 8020 & 1) != 0 ? -989199369 : -1480666559) {
         case -1480666559:
            SettingBinding var3 = _jvm_bridge_19(this.bindings, _jvm_bridge_18(var2));
            switch (var3 != null ? -715348658 : -1027826478) {
               case -1027826478:
                  Integer var4 = _jvm_bridge_21(this.store, var1.getUniqueId(), _jvm_bridge_20(var2));

                  return switch (var4 == null ? 1098835835 : -546242703) {
                     case -546242703 -> var4;
                     case 1098835835 -> {
                        yield _jvm_bridge_22(var2);
                        switch (-96192494) {
                           case -96192494:
                           default:
                              throw null;
                        }
                     }
                     default -> throw null;
                  };
               case -715348658:
                  return var3.read(var1);
               default:
                  throw null;
            }
         case -989199369:
            throw null;
         default:
            throw null;
      }
   }

   private Integer _native_api_13(Player var1, String var2) {
      switch ((6557 * 6558 & 1) != 0 ? 40746485 : -1238193419) {
         case -1238193419:
            SettingDefinition var3 = _jvm_bridge_23(this.definitions, var2);
            switch (new String(
                     new char[]{
                        (char)(13794 ^ 13699),
                        (char)('꧶' ^ 'ꦃ'),
                        (char)(30283 ^ 30271),
                        (char)(8145 ^ 8126),
                        (char)('螷' ^ '蟨'),
                        (char)(18119 ^ 18101),
                        (char)(29379 ^ 29350),
                        (char)('萼' ^ '葏'),
                        (char)(4830 ^ 4782),
                        (char)(31809 ^ 31776),
                        (char)(29684 ^ 29571),
                        (char)('耫' ^ '聅')
                     }
                  )
                  .equals(var2)
               ? 582173073
               : -280354861) {
               case 582173073:
                  switch (var3 != null ? -548957431 : 2076417931) {
                     case -548957431:
                        switch (!_jvm_bridge_24(this.store, var1.getUniqueId()) ? 252312654 : 496416111) {
                           case 252312654:
                              return -1910510876 ^ -1910510876;
                           case 496416111:
                              break;
                           default:
                              throw null;
                        }
                     case 2076417931:
                        break;
                     default:
                        throw null;
                  }
               case -280354861:
                  return switch (var3 == null ? -1737094697 : -19504617) {
                     case -1737094697 -> {
                        yield null;
                        switch (-1625763106) {
                           case -1625763106:
                           default:
                              throw null;
                        }
                     }
                     case -19504617 -> _jvm_bridge_25(this, var1, var3);
                     default -> throw null;
                  };
               default:
                  throw null;
            }
         case 40746485:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_14(Player var1, SettingDefinition var2) {
      switch ((8847 * 8848 & 1) != 0 ? 1629784376 : -2131059962) {
         case -2131059962:
            _jvm_bridge_28(this, var1, var2, _jvm_bridge_27(var2, _jvm_bridge_26(this, var1, var2)));
            return;
         case 1629784376:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_15(Player var1, SettingDefinition var2, int var3) {
      switch ((3085 * 3086 & 1) != 0 ? -48515004 : 1781997870) {
         case -48515004:
            throw null;
         case 1781997870:
            SettingBinding var4;
            var4 = _jvm_bridge_30(this.bindings, _jvm_bridge_29(var2));
            label48:
            switch (var4 != null ? 63652190 : -1970482822) {
               case -1970482822:
                  _jvm_bridge_32(this.store, var1.getUniqueId(), _jvm_bridge_31(var2), var3);
                  break;
               case 63652190:
                  var4.write(var1, var3);
                  switch (-1304965519) {
                     case -1304965519:
                        break label48;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }

            switch (var4 == null ? 969800757 : 2081845121) {
               case 969800757:
                  switch (_jvm_bridge_33(var2) != null ? 394300257 : 722074580) {
                     case 394300257:
                        Logger var10000 = this.log;
                        String var7 = _jvm_bridge_35(var2);
                        String var6 = _jvm_bridge_34(var2);
                        var10000.warning(
                           new String(
                                 new char[]{
                                    (char)('옄' ^ '숻'),
                                    (char)('륣' ^ '봣'),
                                    (char)(4988 ^ 5956),
                                    (char)('\udb59' ^ '\udf6b'),
                                    (char)('썱' ^ '윾'),
                                    (char)(13094 ^ 14097),
                                    (char)(9448 ^ 8402),
                                    (char)(27978 ^ 27002),
                                    (char)(25871 ^ 25903)
                                 }
                              )
                              + var6
                              + new String(
                                 new char[]{
                                    (char)('酽' ^ '酝'),
                                    (char)('랕' ^ '뎨'),
                                    (char)(13053 ^ 14029),
                                    (char)('饸' ^ '鴹'),
                                    (char)('跖' ^ '覔'),
                                    (char)('믤' ^ '뾤'),
                                    (char)(32032 ^ 31006),
                                    (char)(4352 ^ 5433),
                                    (char)(13904 ^ 12906),
                                    (char)(10206 ^ 9190),
                                    (char)('꽖' ^ '꽶')
                                 }
                              )
                              + var7
                              + new String(
                                 new char[]{
                                    (char)(5325 ^ 5357),
                                    (char)('蠹' ^ '谄'),
                                    (char)('鰇' ^ '頲'),
                                    (char)('\uee08' ^ '\uee28'),
                                    (char)(22313 ^ 21268),
                                    (char)(31048 ^ 32120),
                                    (char)(11088 ^ 12137),
                                    (char)('ꆐ' ^ 'ꖤ'),
                                    (char)(25721 ^ 24652),
                                    (char)(28165 ^ 27192),
                                    (char)(28468 ^ 27396),
                                    (char)(32737 ^ 32717),
                                    (char)(18393 ^ 18425),
                                    (char)(10620 ^ 11595),
                                    (char)('꼒' ^ '\uab2f'),
                                    (char)('\udf57' ^ '\udb67'),
                                    (char)(27884 ^ 26795),
                                    (char)('뒻' ^ '낎'),
                                    (char)(21083 ^ 22118),
                                    (char)('\ue41a' ^ '\ue022'),
                                    (char)('퇛' ^ '헮'),
                                    (char)('\ue101' ^ '\ue121'),
                                    (char)(10084 ^ 8997),
                                    (char)('뙅' ^ '뉻'),
                                    (char)(28748 ^ 29705),
                                    (char)(22429 ^ 21469),
                                    (char)('턹' ^ '픉'),
                                    (char)('\ued6e' ^ '\ue953'),
                                    (char)('꼣' ^ 'ꬖ'),
                                    (char)('\ue810' ^ '\uec2d'),
                                    (char)(17290 ^ 18356),
                                    (char)(4158 ^ 4126),
                                    (char)('\ue207' ^ '\ue635'),
                                    (char)(30023 ^ 30055),
                                    (char)(8521 ^ 9592),
                                    (char)('롔' ^ '뱤'),
                                    (char)(14887 ^ 15888),
                                    (char)('뙗' ^ '눔')
                                 }
                              )
                        );
                     case 722074580:
                        break;
                     default:
                        throw null;
                  }
               case 2081845121:
                  SettingState var5 = _jvm_bridge_36(var2, var3);
                  switch (var5 != null ? -52529092 : -1609724147) {
                     case -52529092:
                        _jvm_bridge_38(this, var1, _jvm_bridge_37(var5));
                     case -1609724147:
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

   private void _native_api_16(Player var1, List<String> var2) {
      switch ((243 * 244 & 1) != 0 ? 981327146 : 1245093657) {
         case 981327146:
            throw null;
         case 1245093657:
            Iterator var3 = var2.iterator();

            while (true) {
               switch (var3.hasNext() ? 822460257 : 1145805881) {
                  case 822460257:
                     String var4 = (String)var3.next();
                     switch (var4 != null ? 847864670 : 2036182580) {
                        case 847864670:
                           switch (!var4.isBlank() ? -131797345 : -4443635) {
                              case -131797345:
                                 String var5 = var4.replace(
                                       new String(
                                          new char[]{
                                             (char)(13232 ^ 13205),
                                             (char)('\ua8dc' ^ 'ꢬ'),
                                             (char)('플' ^ '할'),
                                             (char)(20864 ^ 20961),
                                             (char)('郆' ^ '邿'),
                                             (char)(28463 ^ 28490),
                                             (char)('뒷' ^ '듅'),
                                             (char)(27041 ^ 27134),
                                             (char)(10686 ^ 10704),
                                             (char)(21211 ^ 21178),
                                             (char)('뱫' ^ '밆'),
                                             (char)('쵭' ^ '초'),
                                             (char)('ꉄ' ^ 'ꉡ')
                                          }
                                       ),
                                       var1.getName()
                                    )
                                    .trim();
                                 label59:
                                 switch (var5.startsWith(
                                       new String(
                                          new char[]{
                                             (char)(30525 ^ 30566),
                                             (char)('ꃃ' ^ 'ꂓ'),
                                             (char)('쳬' ^ '철'),
                                             (char)(6244 ^ 6181),
                                             (char)('\ued34' ^ '\ued6d'),
                                             (char)(5992 ^ 5933),
                                             (char)(22405 ^ 22487),
                                             (char)(10263 ^ 10314)
                                          }
                                       )
                                    )
                                    ? 1868660827
                                    : -632116355) {
                                    case -632116355:
                                       switch (var5.startsWith(_str_97ee80(0, 556808790)) ? 2040925704 : 1108594094) {
                                          case 1108594094:
                                             this.log.warning(_str_97ee80(1, -1088848096) + var4 + _str_97ee80(2, 490869430));
                                             break label59;
                                          case 2040925704:
                                             Bukkit.dispatchCommand(Bukkit.getConsoleSender(), var5.substring(_str_97ee80(0, 556808790).length()).trim());
                                             switch (-1290431309) {
                                                case -1290431309:
                                                   break label59;
                                                default:
                                                   throw null;
                                             }
                                          default:
                                             throw null;
                                       }
                                    case 1868660827:
                                       var1.performCommand(
                                          var5.substring(
                                                new String(
                                                      new char[]{
                                                         (char)('덐' ^ '댋'),
                                                         (char)('\ude82' ^ '\uded2'),
                                                         (char)(32765 ^ 32689),
                                                         (char)(32623 ^ 32558),
                                                         (char)(32289 ^ 32376),
                                                         (char)('诽' ^ '许'),
                                                         (char)('麍' ^ '黟'),
                                                         (char)('칽' ^ '츠')
                                                      }
                                                   )
                                                   .length()
                                             )
                                             .trim()
                                       );
                                       switch (2061510859) {
                                          case 2061510859:
                                             break label59;
                                          default:
                                             throw null;
                                       }
                                    default:
                                       throw null;
                                 }
                              case -4443635:
                                 break;
                              default:
                                 throw null;
                           }
                        case 2036182580:
                           switch (1502305525) {
                              case 1502305525:
                                 continue;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  case 1145805881:
                     return;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private static void _native_clinit_17() {
      _c_e33ea3 = new String[9];
      _b_8683fa = new byte[9][];
      _str_chunk_0();
      _sec_f37292();
   }

   private static String _jvm_bridge_18(SettingDefinition var0) {
      return var0.binding();
   }

   private static SettingBinding _jvm_bridge_19(BindingBook var0, String var1) {
      return var0.find(var1);
   }

   private static String _jvm_bridge_20(SettingDefinition var0) {
      return var0.key();
   }

   private static Integer _jvm_bridge_21(SettingsStore var0, UUID var1, String var2) {
      return var0.value(var1, var2);
   }

   private static int _jvm_bridge_22(SettingDefinition var0) {
      return var0.firstIndex();
   }

   private static SettingDefinition _jvm_bridge_23(DefinitionBook var0, String var1) {
      return var0.find(var1);
   }

   private static boolean _jvm_bridge_24(SettingsStore var0, UUID var1) {
      return var0.isLoaded(var1);
   }

   private static int _jvm_bridge_25(SettingsKeeper var0, Player var1, SettingDefinition var2) {
      return var0.current(var1, var2);
   }

   private static int _jvm_bridge_26(SettingsKeeper var0, Player var1, SettingDefinition var2) {
      return var0.current(var1, var2);
   }

   private static int _jvm_bridge_27(SettingDefinition var0, int var1) {
      return var0.nextIndex(var1);
   }

   private static void _jvm_bridge_28(SettingsKeeper var0, Player var1, SettingDefinition var2, int var3) {
      var0.apply(var1, var2, var3);
   }

   private static String _jvm_bridge_29(SettingDefinition var0) {
      return var0.binding();
   }

   private static SettingBinding _jvm_bridge_30(BindingBook var0, String var1) {
      return var0.find(var1);
   }

   private static String _jvm_bridge_31(SettingDefinition var0) {
      return var0.key();
   }

   private static void _jvm_bridge_32(SettingsStore var0, UUID var1, String var2, int var3) {
      var0.set(var1, var2, var3);
   }

   private static String _jvm_bridge_33(SettingDefinition var0) {
      return var0.binding();
   }

   private static String _jvm_bridge_34(SettingDefinition var0) {
      return var0.binding();
   }

   private static String _jvm_bridge_35(SettingDefinition var0) {
      return var0.key();
   }

   private static SettingState _jvm_bridge_36(SettingDefinition var0, int var1) {
      return var0.state(var1);
   }

   private static List _jvm_bridge_37(SettingState var0) {
      return var0.commands();
   }

   private static void _jvm_bridge_38(SettingsKeeper var0, Player var1, List var2) {
      var0.run(var1, var2);
   }
}
