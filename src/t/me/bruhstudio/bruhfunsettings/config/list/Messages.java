package t.me.bruhstudio.bruhfunsettings.config.list;

import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import java.util.logging.Logger;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.title.Title;
import net.kyori.adventure.title.Title.Times;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunsettings.config.helper.ConfigException;
import t.me.bruhstudio.bruhfunsettings.config.helper.Yaml;
import t.me.bruhstudio.bruhfunsettings.hook.list.PlaceholderHook;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.YamlDocument;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.block.implementation.Section;
import t.me.bruhstudio.bruhfunsettings.model.SoundEntry;
import t.me.bruhstudio.bruhfunsettings.model.TitleTimes;
import t.me.bruhstudio.bruhfunsettings.util.PlaceholderUtil;
import t.me.bruhstudio.bruhfunsettings.util.TextUtil;

public final class Messages {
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
   private static final String FILE = "Messages.yml";
   private static final String TEXT_KEY = "text";
   private static final String SOUND_KEY = "sound";
   private static final String TITLE_KEY = "title";
   private static final String SUBTITLE_KEY = "subtitle";
   private final Map<String, Messages.Entry> entries = new LinkedHashMap<>();
   private Logger log;
   private PlaceholderHook placeholders;
   private static String[] _c_109eba;
   private static byte[][] _b_257a06;

   public void load(JavaPlugin var1, PlaceholderHook var2) {
      this._native_api_17(var1, var2);
   }

   public boolean has(String var1) {
      return this._native_api_18(var1);
   }

   public String line(String var1) {
      return this._native_api_19(var1);
   }

   public void send(CommandSender var1, String var2) {
      this._native_api_20(var1, var2);
   }

   public void send(CommandSender var1, String var2, Map<String, String> var3) {
      this._native_api_21(var1, var2, var3);
   }

   public void title(Player var1, String var2, Map<String, String> var3, TitleTimes var4) {
      this._native_api_22(var1, var2, var3, var4);
   }

   private Component render(CommandSender var1, String var2, Map<String, String> var3) {
      return this._native_api_23(var1, var2, var3);
   }

   private Messages.Entry entry(String var1) {
      return this._native_api_24(var1);
   }

   private void flatten(Section var1, String var2) {
      this._native_api_25(var1, var2);
   }

   private boolean isEntry(Section var1) {
      return this._native_api_26(var1);
   }

   private Messages.Entry entry(Section var1) {
      return this._native_api_27(var1);
   }

   private static Predicate _lambda_bridge_12() {
      return _jvm_bridge_28();
   }

   private static void _sec_5d6c56() {
   }

   static {
      _native_clinit_29();
   }

   private static String _str_ef5320(int var0, int var1) {
      String var2 = _c_109eba[var0];
      switch (var2 != null ? -1540572767 : 94208479) {
         case -1540572767:
            return var2;
         case 94208479:
            byte[] var3 = _b_257a06[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -15,
               -37,
               109,
               -86,
               -10,
               -38,
               -37,
               -43,
               63,
               -27,
               117,
               -103,
               -61,
               -58,
               50,
               89,
               117,
               -115,
               -112,
               -33,
               28,
               75,
               48,
               -54,
               32,
               -78,
               -15,
               -53,
               43,
               -70,
               -14,
               71
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1706877796 : -1498819050) {
                  case -1706877796:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1496841790) {
                        case -1496841790:
                           continue;
                        default:
                           throw null;
                     }
                  case -1498819050:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_109eba[var0] = var7;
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
      _b_257a06[0] = new byte[]{-98, 111};
      _b_257a06[1] = new byte[]{-50, -14, 42, 121};
      _b_257a06[2] = new byte[]{-89, -30, 127, -63, -73};
      _b_257a06[3] = new byte[]{-85, 77, -79, 58, -128, 78, 17, 69, 6, 111, -73, 22};
      _b_257a06[4] = new byte[]{111, -112, 105, 92, -126, 3, -34, 23, 75, 52, -127, -1};
      _b_257a06[5] = new byte[]{104, -29, -96, 57, -104, 119, -26, 42, 1, 45, -40, 102, -4, 14, -112, -89, 117, 69, 58, 33, 31, -125, -99, 52, 35};
      _b_257a06[6] = new byte[]{119, 84, 92, 74, 97};
      _b_257a06[7] = new byte[]{29, 123, -126, -76, 0, 123, 58, -38};
      _b_257a06[8] = new byte[]{-107, 106, -72, 7, -47, 126, 5, 116, 20, 15, -83, 53, -3, 102};
      _b_257a06[9] = new byte[]{-50, -77, -30, 117, -47, -74, 0, 10, 0, -104, -21, 72, -32, -90, -67, -106, 4, -30, 10, 0, 33, 55, -71, 25};
      _b_257a06[10] = new byte[]{9, 20, 60, -56, 77, 7, -100, -75, -102};
      _b_257a06[11] = new byte[]{-86, 118, 98, 58, -30, 122, -41};
      _b_257a06[12] = new byte[]{30, 109, -98, -104, 13};
      _b_257a06[13] = new byte[]{99, -16, -64, -13, 100, -16};
   }

   private void _native_api_17(JavaPlugin var1, PlaceholderHook var2) {
      switch ((971 * 972 & 1) != 0 ? 1267431883 : 795103421) {
         case 795103421:
            this.log = var1.getLogger();
            this.placeholders = var2;
            this.entries.clear();
            _jvm_bridge_32(
               this,
               _jvm_bridge_31(
                  _jvm_bridge_30(
                     new Yaml(
                        var1,
                        new String(
                           new char[]{
                              (char)('難' ^ '隮'),
                              (char)('\ue9d3' ^ '\ue9b6'),
                              (char)(28273 ^ 28162),
                              (char)('规' ^ '覷'),
                              (char)(22354 ^ 22323),
                              (char)(30522 ^ 30557),
                              (char)('섏' ^ '셪'),
                              (char)('駤' ^ '馗'),
                              (char)('\uee58' ^ '\uee76'),
                              (char)(29318 ^ 29439),
                              (char)(6989 ^ 6944),
                              (char)('풨' ^ '퓄')
                           }
                        )
                     )
                  )
               ),
               ""
            );
            switch (this.entries.isEmpty() ? -1882800933 : 407106475) {
               case -1882800933:
                  throw new ConfigException(
                     new String(
                        new char[]{
                           (char)('ꨐ' ^ '꩝'),
                           (char)(10406 ^ 10435),
                           (char)('\ueb8a' ^ '\uebf9'),
                           (char)('릷' ^ '맄'),
                           (char)(30002 ^ 30035),
                           (char)(8168 ^ 8079),
                           (char)('혔' ^ '홱'),
                           (char)(17046 ^ 17125),
                           (char)(18013 ^ 18035),
                           (char)('홢' ^ '혛'),
                           (char)('걻' ^ '갖'),
                           (char)(6434 ^ 6478),
                           (char)(22357 ^ 22389),
                           (char)('엛' ^ '쇤'),
                           (char)('訽' ^ '蹾'),
                           (char)('膏' ^ '藎'),
                           (char)(5490 ^ 4400)
                        }
                     )
                  );
               case 407106475:
                  return;
               default:
                  throw null;
            }
         case 1267431883:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_18(String var1) {
      switch ((3334 * 3335 & 1) != 0 ? -1172053538 : 1994640056) {
         case -1172053538:
            throw null;
         case 1994640056:
            return this.entries.containsKey(var1);
         default:
            throw null;
      }
   }

   private String _native_api_19(String var1) {
      switch ((7807 * 7808 & 1) != 0 ? 618288795 : -2084041997) {
         case -2084041997:
            List var2 = _jvm_bridge_34(_jvm_bridge_33(this, var1));

            return switch (var2.isEmpty() ? -1906404827 : -1988152546) {
               case -1988152546 -> (String)var2.getFirst();
               case -1906404827 -> {
                  yield "";
                  switch (-2130703915) {
                     case -2130703915:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
         case 618288795:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_20(CommandSender var1, String var2) {
      switch ((8378 * 8379 & 1) != 0 ? 1045427117 : 565005808) {
         case 565005808:
            _jvm_bridge_35(this, var1, var2, Map.of());
            return;
         case 1045427117:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_21(CommandSender var1, String var2, Map<String, String> var3) {
      switch ((722 * 723 & 1) != 0 ? -1867866191 : 2086986504) {
         case -1867866191:
            throw null;
         case 2086986504:
            Messages.Entry var4 = _jvm_bridge_36(this, var2);
            Iterator var5 = _jvm_bridge_37(var4).iterator();

            while (true) {
               switch (var5.hasNext() ? -808198996 : -1564112597) {
                  case -1564112597:
                     switch (_jvm_bridge_39(var4) != null ? 350139299 : 1619434506) {
                        case 350139299:
                           switch (var1 instanceof Player ? -1569733246 : 1744379918) {
                              case -1569733246:
                                 Player var7 = (Player)var1;
                                 _jvm_bridge_41(_jvm_bridge_40(var4), var7);
                              case 1744379918:
                                 break;
                              default:
                                 throw null;
                           }
                        case 1619434506:
                           return;
                        default:
                           throw null;
                     }
                  case -808198996:
                     String var6 = (String)var5.next();
                     var1.sendMessage(_jvm_bridge_38(this, var1, var6, var3));
                     switch (796763086) {
                        case 796763086:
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

   private void _native_api_22(Player var1, String var2, Map<String, String> var3, TitleTimes var4) {
      switch ((8901 * 8902 & 1) != 0 ? -1088862688 : 1083805045) {
         case -1088862688:
            throw null;
         case 1083805045:
            Messages.Entry var5 = _jvm_bridge_42(this, var2);
            switch (_jvm_bridge_43(var5) == null ? 1970793914 : -687012881) {
               case 1970793914:
                  switch (_jvm_bridge_44(var5) == null ? 694787554 : -1778519725) {
                     case -1778519725:
                        break;
                     case 694787554:
                        Logger var10000 = this.log;
                        String var8 = new String(
                              new char[]{
                                 (char)('\uefaf' ^ '\uefe2'),
                                 (char)('鹩' ^ '鸌'),
                                 (char)(9142 ^ 9157),
                                 (char)(5622 ^ 5509),
                                 (char)(4501 ^ 4596),
                                 (char)(10996 ^ 10899),
                                 (char)(11821 ^ 11848),
                                 (char)('赊' ^ '费'),
                                 (char)(7051 ^ 7077),
                                 (char)('舞' ^ '艧'),
                                 (char)('꒢' ^ '\ua4cf'),
                                 (char)(24611 ^ 24655)
                              }
                           )
                           .toLowerCase(Locale.ROOT);
                        var10000.warning(
                           new String(
                                 new char[]{
                                    (char)(13199 ^ 14258),
                                    (char)(31619 ^ 32694),
                                    (char)(21238 ^ 22196),
                                    (char)(26828 ^ 26860),
                                    (char)(19294 ^ 19242),
                                    (char)(20491 ^ 20578),
                                    (char)(22096 ^ 22052),
                                    (char)('킞' ^ '탲'),
                                    (char)('ꉎ' ^ 'ꈫ'),
                                    (char)('눐' ^ '눿'),
                                    (char)(24209 ^ 24290),
                                    (char)(30510 ^ 30555),
                                    (char)(15869 ^ 15775),
                                    (char)('륥' ^ '뤑'),
                                    (char)(26141 ^ 26228),
                                    (char)(4843 ^ 4767),
                                    (char)('鏜' ^ '鎰'),
                                    (char)('鳢' ^ '鲇'),
                                    (char)('퐙' ^ '퐹'),
                                    (char)('깻' ^ 'ꩉ'),
                                    (char)(9324 ^ 9292)
                                 }
                              )
                              + var8
                              + _str_ef5320(0, 956994645)
                              + var2
                        );
                        return;
                     default:
                        throw null;
                  }
               case -687012881:
                  Object var6 = switch (_jvm_bridge_45(var5) == null ? -894402635 : 34716080) {
                     case -894402635 -> {
                        yield _jvm_bridge_46();
                        switch (246898603) {
                           case 246898603:
                           default:
                              throw null;
                        }
                     }
                     case 34716080 -> _jvm_bridge_48(this, var1, _jvm_bridge_47(var5), var3);
                     default -> throw null;
                  };

                  Object var7 = switch (_jvm_bridge_49(var5) == null ? 644394376 : 407550476) {
                     case 407550476 -> _jvm_bridge_52(this, var1, _jvm_bridge_51(var5), var3);
                     case 644394376 -> {
                        yield _jvm_bridge_50();
                        switch (-842364761) {
                           case -842364761:
                           default:
                              throw null;
                        }
                     }
                     default -> throw null;
                  };
                  var1.showTitle(_jvm_bridge_54((Component)var6, (Component)var7, _jvm_bridge_53(var4)));
                  switch (_jvm_bridge_55(var5) != null ? 1309083561 : -334152100) {
                     case 1309083561:
                        _jvm_bridge_57(_jvm_bridge_56(var5), var1);
                     case -334152100:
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

   private Component _native_api_23(CommandSender var1, String var2, Map<String, String> var3) {
      switch ((2243 * 2244 & 1) != 0 ? -1901209796 : -1057910194) {
         case -1901209796:
            throw null;
         case -1057910194:
            String var4 = _jvm_bridge_58(var2, var3);
            switch (var1 instanceof Player ? 333529077 : -414746120) {
               case 333529077:
                  Player var5 = (Player)var1;
                  var4 = _jvm_bridge_59(this.placeholders, var5, var4);
               case -414746120:
                  return _jvm_bridge_60(var4);
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private Messages.Entry _native_api_24(String var1) {
      switch ((2116 * 2117 & 1) != 0 ? -1248018966 : -1929309570) {
         case -1929309570:
            Messages.Entry var2 = this.entries.get(var1);
            switch (var2 != null ? 830952291 : -1721590232) {
               case -1721590232:
                  Logger var10000 = this.log;
                  String var3 = new String(
                        new char[]{
                           (char)('틸' ^ '튵'),
                           (char)('\udae7' ^ '\uda82'),
                           (char)(27625 ^ 27546),
                           (char)(17652 ^ 17543),
                           (char)(28207 ^ 28238),
                           (char)('躢' ^ '軅'),
                           (char)(16119 ^ 16018),
                           (char)('聟' ^ '耬'),
                           (char)('釼' ^ '釒'),
                           (char)('钟' ^ '铦'),
                           (char)(14490 ^ 14583),
                           (char)(11080 ^ 11044)
                        }
                     )
                     .toLowerCase(Locale.ROOT);
                  var10000.warning(
                     var3
                        + new String(
                           new char[]{
                              (char)('\udb90' ^ '\udbaa'),
                              (char)('얯' ^ '얏'),
                              (char)('\ue9cd' ^ '\uedf3'),
                              (char)('\ud91d' ^ '\udd5f'),
                              (char)(23134 ^ 24095),
                              (char)('驻' ^ '鸸'),
                              (char)('说' ^ '辶'),
                              (char)(22139 ^ 21050),
                              (char)('詀' ^ '踂'),
                              (char)(19034 ^ 20072),
                              (char)('\ud9ca' ^ '\udd89'),
                              (char)(7539 ^ 6470),
                              (char)(4278 ^ 5364),
                              (char)(11037 ^ 11069),
                              (char)(17499 ^ 16481),
                              (char)('\ue93f' ^ '\ued04'),
                              (char)(30952 ^ 31910),
                              (char)(16165 ^ 15202),
                              (char)(19389 ^ 19357)
                           }
                        )
                        + var1
                  );
                  return new Messages.Entry(List.of(), null, null, null);
               case 830952291:
                  return var2;
               default:
                  throw null;
            }
         case -1248018966:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_25(Section var1, String var2) {
      switch ((1660 * 1661 & 1) != 0 ? -653591243 : -1248375116) {
         case -1248375116:
            Iterator var3 = _jvm_bridge_61(var1).iterator();

            while (true) {
               switch (var3.hasNext() ? 1685946192 : 1883583773) {
                  case 1685946192:
                     Object var4 = var3.next();
                     String var5 = String.valueOf(var4);

                     String var10000 = switch (var2.isEmpty() ? 910196606 : -1531701066) {
                        case -1531701066 -> var2 + new String(new char[]{(char)('혓' ^ '혽')}) + var5;
                        case 910196606 -> {
                           yield var5;
                           switch (-2086413339) {
                              case -2086413339:
                              default:
                                 throw null;
                           }
                        }
                        default -> throw null;
                     };

                     String var6 = var10000;
                     Section var7 = _jvm_bridge_62(var1, var5);
                     switch (var7 != null ? -483093161 : -561079749) {
                        case -561079749:
                           Object var8 = _jvm_bridge_66(var1, var5);
                           switch (var8 instanceof List ? -1769409842 : -2027451261) {
                              case -2027451261:
                                 switch (var8 == null ? 629947151 : 1854411108) {
                                    case 629947151:
                                       switch (550142928) {
                                          case 550142928:
                                             continue;
                                          default:
                                             throw null;
                                       }
                                    case 1854411108:
                                       this.entries.put(var6, new Messages.Entry(List.of(String.valueOf(var8)), null, null, null));
                                       switch (1029193293) {
                                          case 1029193293:
                                             continue;
                                          default:
                                             throw null;
                                       }
                                    default:
                                       throw null;
                                 }
                              case -1769409842:
                                 this.entries.put(var6, new Messages.Entry(List.copyOf(_jvm_bridge_67(var1, var5)), null, null, null));
                                 switch (-2064877498) {
                                    case -2064877498:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        case -483093161:
                           switch (_jvm_bridge_63(this, var7) ? -1949206342 : 1783906369) {
                              case -1949206342:
                                 this.entries.put(var6, _jvm_bridge_64(this, var7));
                                 switch (-102285512) {
                                    case -102285512:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              case 1783906369:
                                 _jvm_bridge_65(this, var7, var6);
                                 switch (983684627) {
                                    case 983684627:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  case 1883583773:
                     return;
                  default:
                     throw null;
               }
            }
         case -653591243:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_26(Section var1) {
      switch ((7450 * 7451 & 1) != 0 ? 2050620929 : 1886447075) {
         case 1886447075:
            return ((switch (!_jvm_bridge_68(
                  var1, new String(new char[]{(char)(16029 ^ 16105), (char)(8446 ^ 8347), (char)(11467 ^ 11443), (char)(16724 ^ 16672)})
               )
               ? -357540602
               : 1492936186) {
               case -357540602 -> {
                  label55:
                  switch (!_jvm_bridge_69(
                        var1, new String(new char[]{(char)(9907 ^ 9920), (char)('딅' ^ '땪'), (char)('쓽' ^ '쒈'), (char)(31881 ^ 31975), (char)(10527 ^ 10619)})
                     )
                     ? 41542011
                     : -853770269) {
                     case -853770269:
                        break;
                     case 41542011:
                        switch (!_jvm_bridge_70(
                              var1,
                              new String(
                                 new char[]{
                                    (char)(11027 ^ 11111), (char)(20369 ^ 20472), (char)(19555 ^ 19479), (char)(5168 ^ 5212), (char)('\uedd2' ^ '\uedb7')
                                 }
                              )
                           )
                           ? 56034701
                           : -1253063293) {
                           case -1253063293:
                              break label55;
                           case 56034701:
                              switch (_jvm_bridge_71(
                                    var1,
                                    new String(
                                       new char[]{
                                          (char)(30548 ^ 30503),
                                          (char)('\ue7c7' ^ '\ue7b2'),
                                          (char)(31504 ^ 31602),
                                          (char)('\ud946' ^ '\ud932'),
                                          (char)(13676 ^ 13573),
                                          (char)(27401 ^ 27517),
                                          (char)('킻' ^ '탗'),
                                          (char)(12703 ^ 12794)
                                       }
                                    )
                                 )
                                 ? 2142251795
                                 : -941605186) {
                                 case -941605186:
                                    yield (134990813 ^ -134990813) + ((134990813 & -134990813) << 1);
                                 case 2142251795:
                                    break label55;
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
               case 1492936186 -> {
                  yield -1175753175 ^ -1175753176;
                  switch (754059250) {
                     case 754059250:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }) != 0);
         case 2050620929:
            throw null;
         default:
            throw null;
      }
   }

   private Messages.Entry _native_api_27(Section var1) {
      switch ((6987 * 6988 & 1) != 0 ? -909907385 : -234417167) {
         case -909907385:
            throw null;
         case -234417167:
            ArrayList var3;
            var3 = new ArrayList();
            label57:
            switch (_jvm_bridge_72(var1, _str_ef5320(1, -1489023925)) ? -1421354551 : -1967964874) {
               case -1967964874:
                  switch (_jvm_bridge_74(var1, _str_ef5320(1, -1489023925)) ? -495786868 : -1202373969) {
                     case -1202373969:
                        break label57;
                     case -495786868:
                        String var2;
                        switch ((var2 = _jvm_bridge_75(var1, _str_ef5320(1, -1489023925))) != null ? 1160549894 : -2037324515) {
                           case -2037324515:
                              break label57;
                           case 1160549894:
                              var3.add(var2);
                              break label57;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case -1421354551:
                  var3.addAll(_jvm_bridge_73(var1, _str_ef5320(1, -1489023925)));
                  switch (-605359066) {
                     case -605359066:
                        break label57;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }

            var3.removeIf(_jvm_bridge_76());
            SoundEntry var6 = _jvm_bridge_78(_jvm_bridge_77(var1, _str_ef5320(2, 90658341)));
            switch (var6 == null ? 1898427272 : -1066986574) {
               case 1898427272:
                  switch (_jvm_bridge_79(var1, _str_ef5320(2, 90658341)) ? -2109488105 : -1570962191) {
                     case -2109488105:
                        Logger var10000 = this.log;
                        String var10001 = _str_ef5320(3, -475008233).toLowerCase(Locale.ROOT);
                        String var5 = _jvm_bridge_80(var1, _str_ef5320(2, 90658341));
                        String var4 = var10001;
                        var10000.warning(var4 + _str_ef5320(4, 1104440228) + var5 + _str_ef5320(5, 773658814));
                     case -1570962191:
                        break;
                     default:
                        throw null;
                  }
               case -1066986574:
                  return new Messages.Entry(
                     List.copyOf(var3), var6, _jvm_bridge_81(var1, _str_ef5320(6, -1941575950)), _jvm_bridge_82(var1, _str_ef5320(7, 1787680159))
                  );
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static Predicate _jvm_bridge_28() {
      return String::isEmpty;
   }

   private static void _native_clinit_29() {
      _c_109eba = new String[14];
      _b_257a06 = new byte[14][];
      _str_chunk_0();
      _sec_5d6c56();
   }

   private static Yaml _jvm_bridge_30(Yaml var0) {
      return var0.load();
   }

   private static YamlDocument _jvm_bridge_31(Yaml var0) {
      return var0.config();
   }

   private static void _jvm_bridge_32(Messages var0, Section var1, String var2) {
      var0.flatten(var1, var2);
   }

   private static Messages.Entry _jvm_bridge_33(Messages var0, String var1) {
      return var0.entry(var1);
   }

   private static List _jvm_bridge_34(Messages.Entry var0) {
      return var0.lines();
   }

   private static void _jvm_bridge_35(Messages var0, CommandSender var1, String var2, Map var3) {
      var0.send(var1, var2, var3);
   }

   private static Messages.Entry _jvm_bridge_36(Messages var0, String var1) {
      return var0.entry(var1);
   }

   private static List _jvm_bridge_37(Messages.Entry var0) {
      return var0.lines();
   }

   private static Component _jvm_bridge_38(Messages var0, CommandSender var1, String var2, Map var3) {
      return var0.render(var1, var2, var3);
   }

   private static SoundEntry _jvm_bridge_39(Messages.Entry var0) {
      return var0.sound();
   }

   private static SoundEntry _jvm_bridge_40(Messages.Entry var0) {
      return var0.sound();
   }

   private static void _jvm_bridge_41(SoundEntry var0, Player var1) {
      var0.play(var1);
   }

   private static Messages.Entry _jvm_bridge_42(Messages var0, String var1) {
      return var0.entry(var1);
   }

   private static String _jvm_bridge_43(Messages.Entry var0) {
      return var0.title();
   }

   private static String _jvm_bridge_44(Messages.Entry var0) {
      return var0.subtitle();
   }

   private static String _jvm_bridge_45(Messages.Entry var0) {
      return var0.title();
   }

   private static TextComponent _jvm_bridge_46() {
      return Component.empty();
   }

   private static String _jvm_bridge_47(Messages.Entry var0) {
      return var0.title();
   }

   private static Component _jvm_bridge_48(Messages var0, CommandSender var1, String var2, Map var3) {
      return var0.render(var1, var2, var3);
   }

   private static String _jvm_bridge_49(Messages.Entry var0) {
      return var0.subtitle();
   }

   private static TextComponent _jvm_bridge_50() {
      return Component.empty();
   }

   private static String _jvm_bridge_51(Messages.Entry var0) {
      return var0.subtitle();
   }

   private static Component _jvm_bridge_52(Messages var0, CommandSender var1, String var2, Map var3) {
      return var0.render(var1, var2, var3);
   }

   private static Times _jvm_bridge_53(TitleTimes var0) {
      return var0.toTimes();
   }

   private static Title _jvm_bridge_54(Component var0, Component var1, Times var2) {
      return Title.title(var0, var1, var2);
   }

   private static SoundEntry _jvm_bridge_55(Messages.Entry var0) {
      return var0.sound();
   }

   private static SoundEntry _jvm_bridge_56(Messages.Entry var0) {
      return var0.sound();
   }

   private static void _jvm_bridge_57(SoundEntry var0, Player var1) {
      var0.play(var1);
   }

   private static String _jvm_bridge_58(String var0, Map var1) {
      return PlaceholderUtil.apply(var0, var1);
   }

   private static String _jvm_bridge_59(PlaceholderHook var0, Player var1, String var2) {
      return var0.apply(var1, var2);
   }

   private static Component _jvm_bridge_60(String var0) {
      return TextUtil.component(var0);
   }

   private static Set _jvm_bridge_61(Section var0) {
      return var0.getKeys();
   }

   private static Section _jvm_bridge_62(Section var0, String var1) {
      return var0.getSection(var1);
   }

   private static boolean _jvm_bridge_63(Messages var0, Section var1) {
      return var0.isEntry(var1);
   }

   private static Messages.Entry _jvm_bridge_64(Messages var0, Section var1) {
      return var0.entry(var1);
   }

   private static void _jvm_bridge_65(Messages var0, Section var1, String var2) {
      var0.flatten(var1, var2);
   }

   private static Object _jvm_bridge_66(Section var0, String var1) {
      return var0.get(var1);
   }

   private static List _jvm_bridge_67(Section var0, String var1) {
      return var0.getStringList(var1);
   }

   private static boolean _jvm_bridge_68(Section var0, String var1) {
      return var0.contains(var1);
   }

   private static boolean _jvm_bridge_69(Section var0, String var1) {
      return var0.contains(var1);
   }

   private static boolean _jvm_bridge_70(Section var0, String var1) {
      return var0.contains(var1);
   }

   private static boolean _jvm_bridge_71(Section var0, String var1) {
      return var0.contains(var1);
   }

   private static boolean _jvm_bridge_72(Section var0, String var1) {
      return var0.isList(var1);
   }

   private static List _jvm_bridge_73(Section var0, String var1) {
      return var0.getStringList(var1);
   }

   private static boolean _jvm_bridge_74(Section var0, String var1) {
      return var0.isString(var1);
   }

   private static String _jvm_bridge_75(Section var0, String var1) {
      return var0.getString(var1);
   }

   private static Predicate _jvm_bridge_76() {
      return _lambda_bridge_12();
   }

   private static String _jvm_bridge_77(Section var0, String var1) {
      return var0.getString(var1);
   }

   private static SoundEntry _jvm_bridge_78(String var0) {
      return SoundEntry.parse(var0);
   }

   private static boolean _jvm_bridge_79(Section var0, String var1) {
      return var0.contains(var1);
   }

   private static String _jvm_bridge_80(Section var0, String var1) {
      return var0.getString(var1);
   }

   private static String _jvm_bridge_81(Section var0, String var1) {
      return var0.getString(var1);
   }

   private static String _jvm_bridge_82(Section var0, String var1) {
      return var0.getString(var1);
   }

   private static record Entry(List<String> lines, @Nullable SoundEntry sound, @Nullable String title, @Nullable String subtitle) {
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
      private static String[] _c_408c8d;
      private static byte[][] _b_c68353;

      @Override
      public final String toString() {
         return this._native_api_12();
      }

      @Override
      public final int hashCode() {
         return this._native_api_13();
      }

      @Override
      public final boolean equals(Object var1) {
         return this._native_api_14(var1);
      }

      public List<String> lines() {
         return this._native_api_15();
      }

      @Nullable
      public SoundEntry sound() {
         return this._native_api_16();
      }

      @Nullable
      public String title() {
         return this._native_api_17();
      }

      @Nullable
      public String subtitle() {
         return this._native_api_18();
      }

      private static void _sec_a80cc1() {
      }

      static {
         _native_clinit_19();
      }

      private static String _str_be3e4f(int var0, int var1) {
         String var2 = _c_408c8d[var0];
         switch (var2 != null ? -13498147 : -1423447675) {
            case -1423447675:
               byte[] var3 = _b_c68353[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  38,
                  80,
                  43,
                  -62,
                  -108,
                  -26,
                  107,
                  41,
                  116,
                  -69,
                  53,
                  33,
                  55,
                  69,
                  94,
                  -44,
                  -84,
                  82,
                  3,
                  -9,
                  -110,
                  39,
                  -11,
                  -41,
                  55,
                  56,
                  123,
                  126,
                  -105,
                  12,
                  112,
                  3
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -703175540 : 1053170159) {
                     case -703175540:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (935914816) {
                           case 935914816:
                              continue;
                           default:
                              throw null;
                        }
                     case 1053170159:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_408c8d[var0] = var7;
                        return var7;
                     default:
                        throw null;
                  }
               }
            case -13498147:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_c68353[0] = new byte[]{-3, -26, -66, -65, 12, 69, -11, 88, -32, 86, -83, 93, -74, -30};
         _b_c68353[1] = new byte[]{-21, -30, -102, 45, 65, 80, -114, -58, -71, 28, -107, -64, -26, -1, -17, 43, 47, -25, -89, 24, 93, -127, 66, 52};
         _b_c68353[2] = new byte[]{-11, -21, -60, -109, 4, 79, -110, 122, -6};
         _b_c68353[3] = new byte[]{24, -31, 27, 101, -27, 90, 88};
         _b_c68353[4] = new byte[]{-127, -93, 120, -61, 39};
         _b_c68353[5] = new byte[]{-1, 35, -73, -91, 77, -108};
      }

      private String _native_api_12() {
         switch ((7600 * 7601 & 1) != 0 ? 1181724831 : 1028237906) {
            case 1028237906:
               return _jvm_bridge_20(this);
            case 1181724831:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_13() {
         switch ((2174 * 2175 & 1) != 0 ? -359580344 : 468487204) {
            case -359580344:
               throw null;
            case 468487204:
               return _jvm_bridge_21(this);
            default:
               throw null;
         }
      }

      private boolean _native_api_14(Object var1) {
         switch ((173 * 174 & 1) != 0 ? 952769082 : -552067596) {
            case -552067596:
               return _jvm_bridge_22(this, var1);
            case 952769082:
               throw null;
            default:
               throw null;
         }
      }

      private List<String> _native_api_15() {
         switch ((2302 * 2303 & 1) != 0 ? -1490955231 : 398030717) {
            case -1490955231:
               throw null;
            case 398030717:
               return this.lines;
            default:
               throw null;
         }
      }

      private SoundEntry _native_api_16() {
         switch ((2317 * 2318 & 1) != 0 ? -332196263 : -376254434) {
            case -376254434:
               return this.sound;
            case -332196263:
               throw null;
            default:
               throw null;
         }
      }

      private String _native_api_17() {
         switch ((7666 * 7667 & 1) != 0 ? 106679624 : -1934616434) {
            case -1934616434:
               return this.title;
            case 106679624:
               throw null;
            default:
               throw null;
         }
      }

      private String _native_api_18() {
         switch ((9987 * 9988 & 1) != 0 ? 1761605041 : 27047601) {
            case 27047601:
               return this.subtitle;
            case 1761605041:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_19() {
         _c_408c8d = new String[6];
         _b_c68353 = new byte[6][];
         _str_chunk_0();
         _sec_a80cc1();
      }

      private static String _jvm_bridge_20(Messages.Entry var0) {
         return ("Messages.Entry[lines=" + (var0).lines() + ", sound=" + (var0).sound() + ", title=" + (var0).title() + ", subtitle=" + (var0).subtitle() + "]");
      }

      private static int _jvm_bridge_21(Messages.Entry var0) {
         return java.util.Objects.hash((var0).lines(), (var0).sound(), (var0).title(), (var0).subtitle());
      }

      private static boolean _jvm_bridge_22(Messages.Entry var0, Object var1) {
         return ((var1) instanceof Messages.Entry _o && java.util.Objects.equals((var0).lines(), _o.lines()) && java.util.Objects.equals((var0).sound(), _o.sound()) && java.util.Objects.equals((var0).title(), _o.title()) && java.util.Objects.equals((var0).subtitle(), _o.subtitle()));
      }
   }
}
