package t.me.bruhstudio.bruhfunsettings.cmd.list;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import t.me.bruhstudio.bruhfunsettings.config.list.Messages;
import t.me.bruhstudio.bruhfunsettings.config.list.Settings;
import t.me.bruhstudio.bruhfunsettings.config.list.Themes;
import t.me.bruhstudio.bruhfunsettings.gui.helper.GuiRegistry;
import t.me.bruhstudio.bruhfunsettings.model.ThemeSpec;
import t.me.bruhstudio.bruhfunsettings.storage.PlayerPreferenceStore;

public final class SettingsCmd implements CommandExecutor, TabCompleter {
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
   private static final String THEME = "theme";
   private static final String RELOAD = "reload";
   private static final String ADMIN_PERMISSION = "bruhfunsettings.admin";
   private static final String KEY_CONSOLE_USAGE = "console.usage";
   private static final String PLACEHOLDER_MAX = "max";
   private final Settings settings;
   private final Messages messages;
   private final Themes themes;
   private final GuiRegistry menus;
   private final PlayerPreferenceStore themeStore;
   private final Runnable reload;
   private static String[] _c_d78cb8;
   private static byte[][] _b_32ba13;

   public SettingsCmd(Settings var1, Messages var2, Themes var3, GuiRegistry var4, PlayerPreferenceStore var5, Runnable var6) {
      this.settings = var1;
      this.messages = var2;
      this.themes = var3;
      this.menus = var4;
      this.themeStore = var5;
      this.reload = var6;
   }

   public boolean onCommand(@NotNull CommandSender var1, @NotNull Command var2, @NotNull String var3, @NotNull String[] var4) {
      return this._native_api_15(var1, var2, var3, var4);
   }

   @NotNull
   public List<String> onTabComplete(@NotNull CommandSender var1, @NotNull Command var2, @NotNull String var3, @NotNull String[] var4) {
      return this._native_api_16(var1, var2, var3, var4);
   }

   private void console(CommandSender var1, String[] var2) {
      this._native_api_17(var1, var2);
   }

   private boolean theme(Player var1, String var2) {
      return this._native_api_18(var1, var2);
   }

   private void reload(CommandSender var1) {
      this._native_api_19(var1);
   }

   private List<String> numbers() {
      return this._native_api_20();
   }

   private List<String> players() {
      return this._native_api_21();
   }

   private List<String> filter(List<String> var1, String var2) {
      return this._native_api_22(var1, var2);
   }

   private static void _sec_3cc388() {
   }

   static {
      _native_clinit_23();
   }

   private static String _str_6405a0(int var0, int var1) {
      String var2 = _c_d78cb8[var0];
      switch (var2 != null ? 1432242205 : -670231211) {
         case -670231211:
            byte[] var3 = _b_32ba13[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               28, 16, 50, 101, 29, -96, -123, -72, 38, -107, 39, -36, 107, -67, -49, 20, -15, 59, 0, 67, 2, -23, -109, 24, -99, -69, -88, -96, 111, 28, 81, 90
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -517161225 : 2082873714) {
                  case -517161225:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1268105156) {
                        case 1268105156:
                           continue;
                        default:
                           throw null;
                     }
                  case 2082873714:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_d78cb8[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 1432242205:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_32ba13[0] = new byte[]{-57, 100, -122};
      _b_32ba13[1] = new byte[]{65, -127, -89, -64, 99, 59, 10, 46, 121, 20, -78, 104};
      _b_32ba13[2] = new byte[]{10, 53, -3, 120, 24, -124};
      _b_32ba13[3] = new byte[]{123, -34, 61, -100, 107};
      _b_32ba13[4] = new byte[]{-32, 13, 65, 42, -12, -93};
      _b_32ba13[5] = new byte[]{-109, -58, -123, 79, -98, 117, 57, -49, -65, 95, -97, -30, -30};
      _b_32ba13[6] = new byte[]{-59, -115, -34, -25, -5, 63, 100, 58, -11, 20};
      _b_32ba13[7] = new byte[]{84, 12, 29, 29, 22, -87, -95, -52, 33, -46, 5, -91, 121, -80};
      _b_32ba13[8] = new byte[]{72, 105, 62, -77, 81, -35, -35, 110, 114, -7, 58, 4, 35, -52, -61, -46, -21, 69, 25, -107, 84, -124, -103, -62};
      _b_32ba13[9] = new byte[]{-99, 83, 0, -47, -33, -15, -95, 14, -6};
      _b_32ba13[10] = new byte[]{-112, 44, -79, 96, -34, -111, 5};
      _b_32ba13[11] = new byte[]{-13, -34, -1, -122, -26};
      _b_32ba13[12] = new byte[]{-116, -50, 16, 41, -115, 127};
   }

   private boolean _native_api_15(CommandSender var1, Command var2, String var3, String[] var4) {
      switch ((4163 * 4164 & 1) != 0 ? -606424173 : 1527139127) {
         case -606424173:
            throw null;
         case 1527139127:
            switch (var4.length >= (1625135463 ^ 1625135462) ? -1403640489 : -1187490491) {
               case -1403640489:
                  switch (var4[(146002047 ^ -146002047) + ((146002047 & -146002047) << 1)]
                        .equalsIgnoreCase(
                           new String(
                              new char[]{
                                 (char)(7506 ^ 7456),
                                 (char)('鲼' ^ '鳙'),
                                 (char)('\ud989' ^ '\ud9e5'),
                                 (char)(19851 ^ 19940),
                                 (char)('퐳' ^ '푒'),
                                 (char)('謯' ^ '譋')
                              }
                           )
                        )
                     ? 833748594
                     : -1908174280) {
                     case -1908174280:
                        break;
                     case 833748594:
                        _jvm_bridge_24(this, var1);
                        return (((253056399 ^ -253056398) + ((253056399 & -253056398) << 1)) != 0);
                     default:
                        throw null;
                  }
               case -1187490491:
                  switch (var1 instanceof Player ? -166165974 : 318629112) {
                     case -166165974:
                        Player var5 = (Player)var1;
                        switch (-1844768613) {
                           case -1844768613:
                              switch (var4.length >= (-1879431539 ^ -1879431540) ? -1350636599 : -241688648) {
                                 case -1350636599:
                                    switch (var4[(88157787 ^ -88157787) + ((88157787 & -88157787) << 1)]
                                          .equalsIgnoreCase(
                                             new String(
                                                new char[]{(char)('ꣿ' ^ 'ꢋ'), (char)(11686 ^ 11726), (char)('饱' ^ '餔'), (char)('횙' ^ '훴'), (char)('픁' ^ '핤')}
                                             )
                                          )
                                       ? 630040422
                                       : -916966645) {
                                       case -916966645:
                                          break;
                                       case 630040422:
                                          switch (var4.length >= (-1372391017 ^ -1372391019) ? 662835633 : -1840599952) {
                                             case 662835633:
                                                switch (!_jvm_bridge_26(this, var5, var4[-92549462 + 92549463]) ? -1918257181 : -1271915976) {
                                                   case -1918257181:
                                                      break;
                                                   case -1271915976:
                                                      return (((153111212 ^ -153111211) + ((153111212 & -153111211) << 1)) != 0);
                                                   default:
                                                      throw null;
                                                }
                                             case -1840599952:
                                                _jvm_bridge_28(
                                                   this.messages,
                                                   var5,
                                                   new String(
                                                      new char[]{
                                                         (char)('ꇛ' ^ 'ꆯ'),
                                                         (char)('쭅' ^ '쬭'),
                                                         (char)('쳴' ^ '첑'),
                                                         (char)(32332 ^ 32289),
                                                         (char)(7077 ^ 7104),
                                                         (char)(5980 ^ 5897),
                                                         (char)(6596 ^ 6583),
                                                         (char)(21213 ^ 21180),
                                                         (char)(17141 ^ 17042),
                                                         (char)(7099 ^ 7134)
                                                      }
                                                   ),
                                                   Map.of(_str_6405a0(0, 1321997750), String.valueOf(_jvm_bridge_27(this.themes)))
                                                );
                                                return (((153111212 ^ -153111211) + ((153111212 & -153111211) << 1)) != 0);
                                             default:
                                                throw null;
                                          }
                                       default:
                                          throw null;
                                    }
                                 case -241688648:
                                    switch (!_jvm_bridge_30(this.menus, var5, _jvm_bridge_29(this.settings)) ? -1140408135 : -365975227) {
                                       case -1140408135:
                                          _jvm_bridge_31(this.messages, var5, _str_6405a0(1, -788794320));
                                       case -365975227:
                                          return (((3467312 ^ -3467311) + ((3467312 & -3467311) << 1)) != 0);
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 318629112:
                        _jvm_bridge_25(this, var1, var4);
                        return ((1694871280 ^ 1694871281) != 0);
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

   private List<String> _native_api_16(CommandSender var1, Command var2, String var3, String[] var4) {
      switch ((4076 * 4077 & 1) != 0 ? 1466966579 : -1727661799) {
         case -1727661799:
            switch (var4.length == (46928823 ^ -46928822) + ((46928823 & -46928822) << 1) ? 961224883 : 1019394505) {
               case 961224883:
                  ArrayList var5 = new ArrayList<>(
                     List.of(
                        new String(
                           new char[]{
                              (char)('譂' ^ '謶'), (char)('\ue84a' ^ '\ue822'), (char)('\uee4d' ^ '\uee28'), (char)(25393 ^ 25436), (char)(13880 ^ 13917)
                           }
                        )
                     )
                  );
                  switch (var1.hasPermission(
                        new String(
                           new char[]{
                              (char)(28832 ^ 28866),
                              (char)(7385 ^ 7339),
                              (char)('載' ^ '轼'),
                              (char)(21210 ^ 21170),
                              (char)('좕' ^ '죳'),
                              (char)(10252 ^ 10361),
                              (char)('꒙' ^ 'ꓷ'),
                              (char)('팁' ^ '퍲'),
                              (char)(7209 ^ 7244),
                              (char)('蕃' ^ '蔷'),
                              (char)(13029 ^ 12945),
                              (char)(5038 ^ 5063),
                              (char)(16693 ^ 16731),
                              (char)(14063 ^ 13960),
                              (char)('퐴' ^ '푇'),
                              (char)('駨' ^ '駆'),
                              (char)('\ueb35' ^ '\ueb54'),
                              (char)(21135 ^ 21227),
                              (char)(19566 ^ 19459),
                              (char)(13007 ^ 12966),
                              (char)('龚' ^ '鿴')
                           }
                        )
                     )
                     ? 478084333
                     : -383738671) {
                     case 478084333:
                        var5.add(_str_6405a0(2, 1923301476));
                     case -383738671:
                        return _jvm_bridge_32(this, var5, var4[-1359307058 ^ -1359307058]);
                     default:
                        throw null;
                  }
               case 1019394505:
                  switch (!var4[-175251924 + 175251924].equalsIgnoreCase(_str_6405a0(3, -1804949997)) ? 1695712642 : 635808662) {
                     case 635808662:
                        switch (var4.length == (-1578805772 ^ -1578805770) ? 904845882 : 926341211) {
                           case 904845882:
                              switch (var1 instanceof Player ? -6519560 : -281315746) {
                                 case -281315746:
                                    break;
                                 case -6519560:
                                    return _jvm_bridge_34(this, _jvm_bridge_33(this), var4[(181434889 ^ -181434888) + ((181434889 & -181434888) << 1)]);
                                 default:
                                    throw null;
                              }
                           case 926341211:
                              switch (var4.length == (68027011 ^ -68027009) + ((68027011 & -68027009) << 1) ? 2095931711 : -2088236700) {
                                 case -2088236700:
                                    return switch (var4.length == -105742055 + 105742058 ? 2098547246 : -449831018) {
                                       case 2098547246 -> {
                                          switch (!(var1 instanceof Player) ? -237725914 : -1118822632) {
                                             case -1118822632:
                                                break;
                                             case -237725914:
                                                yield _jvm_bridge_38(this, _jvm_bridge_37(this), var4[(92816024 ^ -92816022) + ((92816024 & -92816022) << 1)]);
                                                switch (-875714552) {
                                                   case -875714552:
                                                   default:
                                                      throw null;
                                                }
                                             default:
                                                throw null;
                                          }
                                       }
                                       case -449831018 -> List.of();
                                       default -> throw null;
                                    };
                                 case 2095931711:
                                    return _jvm_bridge_36(this, _jvm_bridge_35(this), var4[-194933980 + 194933981]);
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 1695712642:
                        return List.of();
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 1466966579:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_17(CommandSender var1, String[] var2) {
      switch ((2315 * 2316 & 1) != 0 ? -1416006322 : -610725831) {
         case -1416006322:
            throw null;
         case -610725831:
            switch (var2.length == (852522 ^ -852519) + ((852522 & -852519) << 1) ? -1203398891 : -1236509702) {
               case -1203398891:
                  switch (var2[-91073373 + 91073373]
                        .equalsIgnoreCase(
                           new String(
                              new char[]{
                                 (char)(24938 ^ 24862), (char)(30685 ^ 30645), (char)('\ued82' ^ '\uede7'), (char)(13988 ^ 14025), (char)('\ue13a' ^ '\ue15f')
                              }
                           )
                        )
                     ? 1152362250
                     : -521358887) {
                     case -521358887:
                        break;
                     case 1152362250:
                        Player var3 = Bukkit.getPlayerExact(var2[(103546241 ^ -103546240) + ((103546241 & -103546240) << 1)]);
                        label55:
                        switch (var3 == null ? 2140964503 : -1125952234) {
                           case -1125952234:
                              switch (!_jvm_bridge_40(this, var3, var2[(261623777 ^ -261623775) + ((261623777 & -261623775) << 1)]) ? -1722929682 : 1278145126) {
                                 case -1722929682:
                                    _jvm_bridge_42(
                                       this.messages,
                                       var1,
                                       _str_6405a0(5, 1507441132),
                                       Map.of(_str_6405a0(0, 1321997750), String.valueOf(_jvm_bridge_41(this.themes)))
                                    );
                                 case 1278145126:
                                    break label55;
                                 default:
                                    throw null;
                              }
                           case 2140964503:
                              _jvm_bridge_39(
                                 this.messages,
                                 var1,
                                 new String(
                                    new char[]{
                                       (char)('솣' ^ '쇀'),
                                       (char)('ꌙ' ^ 'ꍶ'),
                                       (char)(30013 ^ 30035),
                                       (char)(10957 ^ 10942),
                                       (char)('韻' ^ '鞔'),
                                       (char)('팔' ^ '퍸'),
                                       (char)(15524 ^ 15553),
                                       (char)(17631 ^ 17649),
                                       (char)('ꏃ' ^ 'ꎳ'),
                                       (char)('輟' ^ '轳'),
                                       (char)('蓛' ^ '蒺'),
                                       (char)('븂' ^ '빻'),
                                       (char)('鷐' ^ '鶵'),
                                       (char)(30492 ^ 30574),
                                       (char)(9599 ^ 9521),
                                       (char)('텢' ^ '턍'),
                                       (char)('뻮' ^ '뺚'),
                                       (char)(32238 ^ 32168),
                                       (char)(24782 ^ 24737),
                                       (char)(7668 ^ 7553),
                                       (char)(10007 ^ 10105),
                                       (char)('\ue475' ^ '\ue411')
                                    }
                                 ),
                                 Map.of(_str_6405a0(4, 907178380), var2[-73382281 + 73382282])
                              );
                              switch (-685842027) {
                                 case -685842027:
                                    break label55;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }

                        switch (-1298567481) {
                           case -1298567481:
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case -1236509702:
                  _jvm_bridge_44(this.messages, var1, switch (var2.length == 0 ? 1783471000 : -1610235241) {
                     case -1610235241 -> _str_6405a0(5, 1507441132);
                     case 1783471000 -> {
                        yield _str_6405a0(6, -75435082);
                        switch (-2080887194) {
                           case -2080887194:
                           default:
                              throw null;
                        }
                     }
                     default -> throw null;
                  }, Map.of(_str_6405a0(0, 1321997750), String.valueOf(_jvm_bridge_43(this.themes))));
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private boolean _native_api_18(Player var1, String var2) {
      if ((9439 * 9440 & 1) != 0) {
         throw null;
      } else {
         int var3;
         try {
            var3 = Integer.parseInt(var2.trim());
         } catch (NumberFormatException var5) {
            return ((-223949345 + 223949345) != 0);
         }

         if (var3 >= (-342018870 ^ -342018869) && var3 <= _jvm_bridge_45(this.themes)) {
            _jvm_bridge_46(this.themeStore, var1, var3);
            _jvm_bridge_49(
               this.messages,
               var1,
               new String(
                  new char[]{
                     (char)('뗨' ^ '떜'),
                     (char)(5321 ^ 5281),
                     (char)('\ud8b5' ^ '\ud8d0'),
                     (char)(12108 ^ 12065),
                     (char)('\ue0ee' ^ '\ue08b'),
                     (char)(21319 ^ 21268),
                     (char)('鵆' ^ '鴣'),
                     (char)(29182 ^ 29066)
                  }
               ),
               Map.of(
                  new String(new char[]{(char)(13616 ^ 13636), (char)(11071 ^ 11095), (char)('\ue1ee' ^ '\ue18b'), (char)('觊' ^ '覧'), (char)(23906 ^ 23815)}),
                  _jvm_bridge_48(_jvm_bridge_47(this.themes, var3))
               )
            );
            return ((-176225411 + 176225412) != 0);
         } else {
            return ((-39095645 + 39095645) != 0);
         }
      }
   }

   private void _native_api_19(CommandSender var1) {
      switch ((5894 * 5895 & 1) != 0 ? -773835183 : 1096423571) {
         case -773835183:
            throw null;
         case 1096423571:
            switch (!var1.hasPermission(
                  new String(
                     new char[]{
                        (char)(28511 ^ 28477),
                        (char)('킹' ^ '탋'),
                        (char)('쇽' ^ '솈'),
                        (char)('쿤' ^ '쾌'),
                        (char)(30992 ^ 31094),
                        (char)(16315 ^ 16334),
                        (char)('늬' ^ '닂'),
                        (char)('脯' ^ '腜'),
                        (char)('\ue7aa' ^ '\ue7cf'),
                        (char)('뀐' ^ '끤'),
                        (char)('췑' ^ '춥'),
                        (char)(9192 ^ 9089),
                        (char)('섂' ^ '셬'),
                        (char)(14635 ^ 14668),
                        (char)(30441 ^ 30362),
                        (char)(18336 ^ 18318),
                        (char)('襴' ^ '褕'),
                        (char)('찆' ^ '챢'),
                        (char)(8290 ^ 8207),
                        (char)(24018 ^ 23995),
                        (char)(26169 ^ 26199)
                     }
                  )
               )
               ? 1609455990
               : -2052058957) {
               case -2052058957:
                  this.reload.run();
                  _jvm_bridge_51(
                     this.messages,
                     var1,
                     new String(
                        new char[]{
                           (char)(5161 ^ 5211),
                           (char)(15786 ^ 15823),
                           (char)('\udaeb' ^ '\uda87'),
                           (char)('펀' ^ '폯'),
                           (char)('쮕' ^ '쯴'),
                           (char)('곊' ^ '겮'),
                           (char)('쒻' ^ '쓞'),
                           (char)('鞨' ^ '韌')
                        }
                     )
                  );
                  return;
               case 1609455990:
                  _jvm_bridge_50(
                     this.messages,
                     var1,
                     new String(
                        new char[]{
                           (char)(27209 ^ 27175),
                           (char)('锝' ^ '镲'),
                           (char)('릈' ^ '맘'),
                           (char)('얧' ^ '엂'),
                           (char)('츥' ^ '칗'),
                           (char)('\ua97f' ^ 'ꤒ'),
                           (char)(4225 ^ 4328),
                           (char)('쁢' ^ '쀑'),
                           (char)(23824 ^ 23907),
                           (char)('얨' ^ '엁'),
                           (char)('꽌' ^ '꼣'),
                           (char)('闇' ^ '閩')
                        }
                     )
                  );
                  switch (1988501113) {
                     case 1988501113:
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

   private List<String> _native_api_20() {
      switch ((5798 * 5799 & 1) != 0 ? 740364037 : 1421081802) {
         case 740364037:
            throw null;
         case 1421081802:
            ArrayList var1 = new ArrayList();
            int var2 = 728474036 ^ 728474037;

            while (true) {
               switch (var2 <= _jvm_bridge_52(this.themes) ? 96253097 : 497075496) {
                  case 96253097:
                     var1.add(String.valueOf(var2));
                     var2++;
                     switch (-1950016933) {
                        case -1950016933:
                           continue;
                        default:
                           throw null;
                     }
                  case 497075496:
                     return var1;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private List<String> _native_api_21() {
      switch ((2869 * 2870 & 1) != 0 ? -67491780 : 602564450) {
         case -67491780:
            throw null;
         case 602564450:
            ArrayList var1 = new ArrayList();
            Iterator var2 = Bukkit.getOnlinePlayers().iterator();

            while (true) {
               switch (var2.hasNext() ? 833823906 : -784971871) {
                  case -784971871:
                     return var1;
                  case 833823906:
                     Player var3 = (Player)var2.next();
                     var1.add(var3.getName());
                     switch (1865034258) {
                        case 1865034258:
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

   private List<String> _native_api_22(List<String> var1, String var2) {
      switch ((5908 * 5909 & 1) != 0 ? 602545294 : 1140445167) {
         case 602545294:
            throw null;
         case 1140445167:
            String var3 = var2.toLowerCase(Locale.ROOT);
            ArrayList var4 = new ArrayList();
            Iterator var5 = var1.iterator();

            while (true) {
               switch (var5.hasNext() ? -1704720568 : -351280845) {
                  case -1704720568:
                     String var6 = (String)var5.next();
                     switch (var6.toLowerCase(Locale.ROOT).startsWith(var3) ? -1539130601 : 761369552) {
                        case -1539130601:
                           var4.add(var6);
                        case 761369552:
                           break;
                        default:
                           throw null;
                     }

                     switch (461456031) {
                        case 461456031:
                           continue;
                        default:
                           throw null;
                     }
                  case -351280845:
                     return var4;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private static void _native_clinit_23() {
      _c_d78cb8 = new String[13];
      _b_32ba13 = new byte[13][];
      _str_chunk_0();
      _sec_3cc388();
   }

   private static void _jvm_bridge_24(SettingsCmd var0, CommandSender var1) {
      var0.reload(var1);
   }

   private static void _jvm_bridge_25(SettingsCmd var0, CommandSender var1, String[] var2) {
      var0.console(var1, var2);
   }

   private static boolean _jvm_bridge_26(SettingsCmd var0, Player var1, String var2) {
      return var0.theme(var1, var2);
   }

   private static int _jvm_bridge_27(Themes var0) {
      return var0.count();
   }

   private static void _jvm_bridge_28(Messages var0, CommandSender var1, String var2, Map var3) {
      var0.send(var1, var2, var3);
   }

   private static String _jvm_bridge_29(Settings var0) {
      return var0.menu();
   }

   private static boolean _jvm_bridge_30(GuiRegistry var0, Player var1, String var2) {
      return var0.open(var1, var2);
   }

   private static void _jvm_bridge_31(Messages var0, CommandSender var1, String var2) {
      var0.send(var1, var2);
   }

   private static List _jvm_bridge_32(SettingsCmd var0, List var1, String var2) {
      return var0.filter(var1, var2);
   }

   private static List _jvm_bridge_33(SettingsCmd var0) {
      return var0.numbers();
   }

   private static List _jvm_bridge_34(SettingsCmd var0, List var1, String var2) {
      return var0.filter(var1, var2);
   }

   private static List _jvm_bridge_35(SettingsCmd var0) {
      return var0.players();
   }

   private static List _jvm_bridge_36(SettingsCmd var0, List var1, String var2) {
      return var0.filter(var1, var2);
   }

   private static List _jvm_bridge_37(SettingsCmd var0) {
      return var0.numbers();
   }

   private static List _jvm_bridge_38(SettingsCmd var0, List var1, String var2) {
      return var0.filter(var1, var2);
   }

   private static void _jvm_bridge_39(Messages var0, CommandSender var1, String var2, Map var3) {
      var0.send(var1, var2, var3);
   }

   private static boolean _jvm_bridge_40(SettingsCmd var0, Player var1, String var2) {
      return var0.theme(var1, var2);
   }

   private static int _jvm_bridge_41(Themes var0) {
      return var0.count();
   }

   private static void _jvm_bridge_42(Messages var0, CommandSender var1, String var2, Map var3) {
      var0.send(var1, var2, var3);
   }

   private static int _jvm_bridge_43(Themes var0) {
      return var0.count();
   }

   private static void _jvm_bridge_44(Messages var0, CommandSender var1, String var2, Map var3) {
      var0.send(var1, var2, var3);
   }

   private static int _jvm_bridge_45(Themes var0) {
      return var0.count();
   }

   private static void _jvm_bridge_46(PlayerPreferenceStore var0, Player var1, int var2) {
      var0.theme(var1, var2);
   }

   private static ThemeSpec _jvm_bridge_47(Themes var0, int var1) {
      return var0.theme(var1);
   }

   private static String _jvm_bridge_48(ThemeSpec var0) {
      return var0.name();
   }

   private static void _jvm_bridge_49(Messages var0, CommandSender var1, String var2, Map var3) {
      var0.send(var1, var2, var3);
   }

   private static void _jvm_bridge_50(Messages var0, CommandSender var1, String var2) {
      var0.send(var1, var2);
   }

   private static void _jvm_bridge_51(Messages var0, CommandSender var1, String var2) {
      var0.send(var1, var2);
   }

   private static int _jvm_bridge_52(Themes var0) {
      return var0.count();
   }
}
