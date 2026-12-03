package t.me.bruhstudio.bruhfunsettings.listener.list;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.TimeUnit;
import me.clip.placeholderapi.PlaceholderAPI;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.plugin.java.JavaPlugin;
import t.me.bruhstudio.bruhfunsettings.config.list.Messages;
import t.me.bruhstudio.bruhfunsettings.config.list.Settings;
import t.me.bruhstudio.bruhfunsettings.model.ChatChannel;
import t.me.bruhstudio.bruhfunsettings.model.ChatSpec;
import t.me.bruhstudio.bruhfunsettings.setting.PermissionWriter;
import t.me.bruhstudio.bruhfunsettings.util.PlaceholderUtil;
import t.me.bruhstudio.bruhfunsettings.util.TextUtil;

public final class ThemedChatListener implements Listener, AutoCloseable {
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
   private static final String NAME = "name";
   private static final String SECONDS = "seconds";
   private static final String NO_PERMISSION_ACTION = "chat.noPermissionAction";
   private final Messages messages;
   private final PermissionWriter permissions;
   private final ChatSpec spec;
   private final Map<String, ChatChannel> aliases = new HashMap<>();
   private final ChatCooldowns cooldowns;
   private final long publicCooldownNanos;
   private final long donateCooldownNanos;
   private static String[] _c_52024b;
   private static byte[][] _b_c9ba29;

   public ThemedChatListener(JavaPlugin var1, Settings var2, Messages var3, PermissionWriter var4) {
      this.messages = var3;
      this.cooldowns = new ChatCooldowns(var3);
      this.permissions = var4;
      this.spec = var2.chat();
      this.publicCooldownNanos = TimeUnit.SECONDS.toNanos(this.spec.publicCooldownSeconds());
      this.donateCooldownNanos = TimeUnit.SECONDS.toNanos(this.spec.donateCooldownSeconds());

      for (Entry var6 : this.spec.aliases().entrySet()) {
         for (String var8 : (List)var6.getValue()) {
            this.aliases.putIfAbsent(var8, (ChatChannel)var6.getKey());
         }
      }
   }

   @EventHandler(
      priority = EventPriority.LOW,
      ignoreCancelled = true
   )
   public void onCommand(PlayerCommandPreprocessEvent var1) {
      this._native_api_18(var1);
   }

   public void unload(UUID var1) {
      this._native_api_19(var1);
   }

   @Override
   public void close() {
      this._native_api_20();
   }

   private void publish(Player var1, String var2, ChatChannel var3, boolean var4) {
      this._native_api_21(var1, var2, var3, var4);
   }

   private void donate(Player var1, String var2, ChatChannel var3) {
      this._native_api_22(var1, var2, var3);
   }

   private void donateToggle(Player var1) {
      this._native_api_23(var1);
   }

   private void usage(Player var1, ChatChannel var2) {
      this._native_api_24(var1, var2);
   }

   private String template(ChatChannel var1, String var2, String var3) {
      return this._native_api_25(var1, var2, var3);
   }

   private String profile(String var1) {
      return this._native_api_26(var1);
   }

   private void sendRelational(Player var1, Player var2, String var3) {
      this._native_api_27(var1, var2, var3);
   }

   private String escaped(String var1) {
      return this._native_api_28(var1);
   }

   private static void _sec_bd07af() {
   }

   static {
      _native_clinit_29();
   }

   private static String _str_696b68(int var0, int var1) {
      String var2 = _c_52024b[var0];
      switch (var2 != null ? -501387021 : 1989975333) {
         case -501387021:
            return var2;
         case 1989975333:
            byte[] var3 = _b_c9ba29[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -26,
               -82,
               -74,
               -31,
               -27,
               -29,
               40,
               49,
               118,
               -34,
               71,
               -60,
               -38,
               20,
               75,
               119,
               -107,
               49,
               -4,
               80,
               -114,
               82,
               -11,
               -39,
               -103,
               75,
               -116,
               105,
               39,
               -28,
               -35,
               -108
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -764879598 : -1133040398) {
                  case -1133040398:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_52024b[var0] = var7;
                     return var7;
                  case -764879598:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-731527781) {
                        case -731527781:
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
      _b_c9ba29[0] = new byte[]{-119, 112, 51, -27, -100};
      _b_c9ba29[1] = new byte[]{-4, 98, 4, 123, -78, 35, -108, -79, 110, 14, -15, 101, -51};
      _b_c9ba29[2] = new byte[]{-94, -96, 92, -39, -20, -31, -52, 19, 48, -52, -87, -57, -101, 20};
      _b_c9ba29[3] = new byte[]{-67, -32, -101, 61, -25, -73, 80, -24, 121, -105, 114, 49, -55, 87, 113, -87, -56, 48};
      _b_c9ba29[4] = new byte[]{50, -115, -80, -118, 122, -105, 113, 82, -65, -79, 8, -94, 118, 106, 30, 18, 11, 77, -88, 60, 71, 104};
      _b_c9ba29[5] = new byte[]{-36, -32};
      _b_c9ba29[6] = new byte[]{44, 51, 124, 72, 122, 50, -22, -54, -68, 67, -122, 110, 90, -61, -112, -116};
      _b_c9ba29[7] = new byte[]{28, 81, -79, -89, 92, 9, 36, 123, -61, 122, 77, -125, 122, -6};
      _b_c9ba29[8] = new byte[]{25, -116, -94, 9, 2, -59, 104, -39, -119, -23, 66, 34, 57, 62, 95, -113, 36, 20, -3, -72, 115, 100, -25, 61};
      _b_c9ba29[9] = new byte[]{-89, -104, -45, 107, -25, -57, 91, -71, 106};
      _b_c9ba29[10] = new byte[]{10, -83, 29, -38, 70, -19, -128};
      _b_c9ba29[11] = new byte[]{39, 80, 83, 60, 48};
      _b_c9ba29[12] = new byte[]{95, -79, -68, -109, 92, -3};
   }

   private void _native_api_18(PlayerCommandPreprocessEvent var1) {
      switch ((2571 * 2572 & 1) != 0 ? -1053179676 : -1050912093) {
         case -1053179676:
            throw null;
         case -1050912093:
            String var2 = var1.getMessage();
            int var3 = var2.indexOf(-2020982273 ^ -2020982305);

            String var4 = (switch (var3 < 0 ? -1454805315 : 283327412) {
               case -1454805315 -> {
                  yield var2.substring(-132930621 + 132930622);
                  switch (713185686) {
                     case 713185686:
                     default:
                        throw null;
                  }
               }
               case 283327412 -> var2.substring((60539673 ^ -60539672) + ((60539673 & -60539672) << 1), var3);
               default -> throw null;
            }).toLowerCase(Locale.ROOT);
            ChatChannel var5 = this.aliases.get(var4);
            switch (var5 == null ? -878103622 : -1536596746) {
               case -1536596746:
                  var1.setCancelled(((-25155911 + 25155912) != 0));

                  String var6 = switch (var3 < 0 ? -496106834 : 1496856912) {
                     case -496106834 -> {
                        yield "";
                        switch (284710732) {
                           case 284710732:
                           default:
                              throw null;
                        }
                     }
                     case 1496856912 -> var2.substring(var3 + -180383988 + 180383989).trim();
                     default -> throw null;
                  };
                  Player var7 = var1.getPlayer();
                  switch (_jvm_bridge_30(var5) ? -1621306469 : -1265057379) {
                     case -1621306469:
                        switch (var6.equalsIgnoreCase(
                              new String(
                                 new char[]{
                                    (char)(11030 ^ 11106),
                                    (char)(5033 ^ 5062),
                                    (char)('\uda29' ^ '\uda4e'),
                                    (char)(11753 ^ 11662),
                                    (char)(24268 ^ 24224),
                                    (char)('\ue069' ^ '\ue00c')
                                 }
                              )
                           )
                           ? -1638202020
                           : 1407703238) {
                           case -1638202020:
                              _jvm_bridge_31(this, var7);
                              switch (543756107) {
                                 case 543756107:
                                    return;
                                 default:
                                    throw null;
                              }
                           case 1407703238:
                              _jvm_bridge_32(this, var7, var6, var5);
                              switch (456604568) {
                                 case 456604568:
                                    return;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case -1265057379:
                        switch (var5 == ChatChannel.ACTION ? 1307354705 : -969672131) {
                           case -969672131:
                              _jvm_bridge_34(this, var7, var6, var5, ((-1117049480 ^ -1117049480) != 0));
                              return;
                           case 1307354705:
                              _jvm_bridge_33(this, var7, var6, var5, ((-1264168701 ^ -1264168702) != 0));
                              switch (-1342198427) {
                                 case -1342198427:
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
               case -878103622:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_19(UUID var1) {
      switch ((5104 * 5105 & 1) != 0 ? 1509870146 : 42946824) {
         case 42946824:
            _jvm_bridge_35(this.cooldowns, var1);
            return;
         case 1509870146:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_20() {
      switch ((549 * 550 & 1) != 0 ? -1223882522 : 593244015) {
         case -1223882522:
            throw null;
         case 593244015:
            _jvm_bridge_36(this.cooldowns);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_21(Player var1, String var2, ChatChannel var3, boolean var4) {
      switch ((3661 * 3662 & 1) != 0 ? -1716358393 : 1022869237) {
         case -1716358393:
            throw null;
         case 1022869237:
            switch (!var1.hasPermission(_jvm_bridge_37(this.spec)) ? -895493711 : -2071510006) {
               case -2071510006:
                  switch (var2.isEmpty() ? 1416170407 : 1856312374) {
                     case 1416170407:
                        _jvm_bridge_39(this, var1, var3);
                        return;
                     case 1856312374:
                        switch (!_jvm_bridge_40(this.cooldowns, var1, var3, this.publicCooldownNanos) ? -321302873 : 1308570284) {
                           case -321302873:
                              return;
                           case 1308570284:
                              String var5 = _jvm_bridge_43(this, var3, _jvm_bridge_41(this, var2), _jvm_bridge_42(this, var1.getName()));
                              Iterator var6 = Bukkit.getOnlinePlayers().iterator();

                              while (true) {
                                 switch (var6.hasNext() ? 1884367822 : 1453526930) {
                                    case 1453526930:
                                       _jvm_bridge_45(this.cooldowns, var1, var3, this.publicCooldownNanos);
                                       return;
                                    case 1884367822:
                                       Player var7 = (Player)var6.next();
                                       _jvm_bridge_44(this, var7, var1, var5);
                                       switch (1887913312) {
                                          case 1887913312:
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
                     default:
                        throw null;
                  }
               case -895493711:
                  _jvm_bridge_38(
                     this.messages,
                     var1,
                     switch (var4 ? -386633976 : -1334221224) {
                        case -1334221224 -> new String(
                        new char[]{
                           (char)(25951 ^ 25916),
                           (char)('\udfb3' ^ '\udfdb'),
                           (char)('謞' ^ '譿'),
                           (char)('콸' ^ '켌'),
                           (char)(30019 ^ 30061),
                           (char)(8860 ^ 8946),
                           (char)('ꢨ' ^ '\ua8c7'),
                           (char)('麭' ^ '黽'),
                           (char)(21912 ^ 22013),
                           (char)(18316 ^ 18430),
                           (char)('鬂' ^ '魯'),
                           (char)('싘' ^ '슱'),
                           (char)('콁' ^ '켲'),
                           (char)(18047 ^ 17932),
                           (char)('銠' ^ '鋉'),
                           (char)('顿' ^ '預'),
                           (char)(23109 ^ 23083)
                        }
                     );
                        case -386633976 -> {
                           yield new String(
                              new char[]{
                                 (char)(9382 ^ 9413),
                                 (char)('ꐁ' ^ 'ꑩ'),
                                 (char)('렒' ^ '롳'),
                                 (char)(20011 ^ 20063),
                                 (char)(18886 ^ 18920),
                                 (char)(20570 ^ 20532),
                                 (char)('\ueb8d' ^ '\uebe2'),
                                 (char)('ꁂ' ^ 'ꀒ'),
                                 (char)('\ue67a' ^ '\ue61f'),
                                 (char)('鄯' ^ '酝'),
                                 (char)(14841 ^ 14740),
                                 (char)('ꡡ' ^ 'ꠈ'),
                                 (char)(7495 ^ 7476),
                                 (char)('넣' ^ '념'),
                                 (char)('\ue62a' ^ '\ue643'),
                                 (char)('\uecb4' ^ '\uecdb'),
                                 (char)(12870 ^ 12840),
                                 (char)('끀' ^ '뀁'),
                                 (char)('\uef36' ^ '\uef55'),
                                 (char)(31380 ^ 31456),
                                 (char)(6138 ^ 6035),
                                 (char)('聡' ^ '耎'),
                                 (char)(26576 ^ 26558)
                              }
                           );
                           switch (2119174626) {
                              case 2119174626:
                              default:
                                 throw null;
                           }
                        }
                        default -> throw null;
                     }
                  );
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_22(Player var1, String var2, ChatChannel var3) {
      switch ((3810 * 3811 & 1) != 0 ? -636459519 : -2091874002) {
         case -2091874002:
            switch (!var1.hasPermission(_jvm_bridge_46(this.spec)) ? -1697927897 : 432447087) {
               case -1697927897:
                  _jvm_bridge_47(
                     this.messages,
                     var1,
                     new String(
                        new char[]{
                           (char)('蒣' ^ '蓀'),
                           (char)(16718 ^ 16678),
                           (char)(24377 ^ 24408),
                           (char)(26238 ^ 26122),
                           (char)(13151 ^ 13169),
                           (char)(9227 ^ 9317),
                           (char)(18215 ^ 18248),
                           (char)('\ua9dd' ^ 'ꦍ'),
                           (char)(28121 ^ 28092),
                           (char)('쫜' ^ '쪮'),
                           (char)('锹' ^ '镔'),
                           (char)(5750 ^ 5663),
                           (char)(23063 ^ 23140),
                           (char)(10515 ^ 10592),
                           (char)('螅' ^ '蟬'),
                           (char)('\ue183' ^ '\ue1ec'),
                           (char)(10017 ^ 10063),
                           (char)('셗' ^ '섖'),
                           (char)(28583 ^ 28612),
                           (char)(6123 ^ 6047),
                           (char)('黚' ^ '麳'),
                           (char)('뻂' ^ '뺭'),
                           (char)(22630 ^ 22536)
                        }
                     )
                  );
                  return;
               case 432447087:
                  switch (var2.isEmpty() ? -1797087014 : -1137601398) {
                     case -1797087014:
                        _jvm_bridge_48(
                           this.messages,
                           var1,
                           new String(
                              new char[]{
                                 (char)('蝪' ^ '蜉'),
                                 (char)('\uec05' ^ '\uec6d'),
                                 (char)('뎅' ^ '돤'),
                                 (char)(5125 ^ 5233),
                                 (char)('錽' ^ '錓'),
                                 (char)(15850 ^ 15758),
                                 (char)(5129 ^ 5222),
                                 (char)(32312 ^ 32342),
                                 (char)('얍' ^ '여'),
                                 (char)(19556 ^ 19472),
                                 (char)(22386 ^ 22295),
                                 (char)(6757 ^ 6701),
                                 (char)(29121 ^ 29092),
                                 (char)(6617 ^ 6581),
                                 (char)('사' ^ '샜')
                              }
                           )
                        );
                        return;
                     case -1137601398:
                        switch (!_jvm_bridge_49(this.cooldowns, var1, var3, this.donateCooldownNanos) ? 1328395463 : 1482017163) {
                           case 1328395463:
                              return;
                           case 1482017163:
                              String var4 = _jvm_bridge_52(this, var3, _jvm_bridge_50(this, var2), _jvm_bridge_51(this, var1.getName()));
                              String var5 = _jvm_bridge_53(var1, var4);
                              Iterator var6 = Bukkit.getOnlinePlayers().iterator();

                              while (true) {
                                 switch (var6.hasNext() ? -1978459122 : 1958384146) {
                                    case -1978459122:
                                       Player var7 = (Player)var6.next();
                                       switch (!var7.hasPermission(_jvm_bridge_54(this.spec)) ? -334905552 : -276544424) {
                                          case -334905552:
                                             switch (!var7.hasPermission(_jvm_bridge_55(this.spec)) ? 1926283362 : 1336262926) {
                                                case 1336262926:
                                                   break;
                                                case 1926283362:
                                                   switch (805680672) {
                                                      case 805680672:
                                                         continue;
                                                      default:
                                                         throw null;
                                                   }
                                                default:
                                                   throw null;
                                             }
                                          case -276544424:
                                             _jvm_bridge_56(this, var7, var1, var5);
                                             switch (1107002261) {
                                                case 1107002261:
                                                   continue;
                                                default:
                                                   throw null;
                                             }
                                          default:
                                             throw null;
                                       }
                                    case 1958384146:
                                       _jvm_bridge_57(this.cooldowns, var1, var3, this.donateCooldownNanos);
                                       return;
                                    default:
                                       throw null;
                                 }
                              }
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case -636459519:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_23(Player var1) {
      switch ((878 * 879 & 1) != 0 ? 1388200402 : 232336874) {
         case 232336874:
            switch (!var1.hasPermission(_jvm_bridge_58(this.spec)) ? 1230541790 : 1134429987) {
               case 1134429987:
                  int var2 = switch (!var1.hasPermission(_jvm_bridge_60(this.spec)) ? 808283409 : -1144002839) {
                     case -1144002839 -> (210043825 ^ -210043825) + ((210043825 & -210043825) << 1);
                     case 808283409 -> {
                        yield 36814029 ^ 36814028;
                        switch (1360045692) {
                           case 1360045692:
                           default:
                              throw null;
                        }
                     }
                     default -> throw null;
                  };
                  _jvm_bridge_62(this.permissions, var1, _jvm_bridge_61(this.spec), (boolean)var2);

                  _jvm_bridge_64(
                     this.messages,
                     var1,
                     new String(
                        new char[]{
                           (char)('톈' ^ '퇫'),
                           (char)('즺' ^ '짒'),
                           (char)(9943 ^ 9910),
                           (char)('촓' ^ '쵧'),
                           (char)(14548 ^ 14586),
                           (char)('苕' ^ '花'),
                           (char)(11102 ^ 11057),
                           (char)('쳶' ^ '처'),
                           (char)(26721 ^ 26624),
                           (char)('썮' ^ '쌚'),
                           (char)(13018 ^ 12991),
                           (char)('몉' ^ '뫝'),
                           (char)('녞' ^ '넱'),
                           (char)('胒' ^ '肵'),
                           (char)(23708 ^ 23803),
                           (char)(21706 ^ 21670),
                           (char)(18481 ^ 18516)
                        }
                     ),
                     Map.of(_str_696b68(0, 1894033948), _jvm_bridge_63(this.messages, switch (var2 != 0 ? 1639234994 : -169557734) {
                        case -169557734 -> _str_696b68(2, 1284204071);
                        case 1639234994 -> {
                           yield _str_696b68(1, -288119687);
                           switch (-16572458) {
                              case -16572458:
                              default:
                                 throw null;
                           }
                        }
                        default -> throw null;
                     }))
                  );
                  return;
               case 1230541790:
                  _jvm_bridge_59(
                     this.messages,
                     var1,
                     new String(
                        new char[]{
                           (char)(10623 ^ 10524),
                           (char)(30891 ^ 30915),
                           (char)('\ueff2' ^ '\uef93'),
                           (char)(19086 ^ 19194),
                           (char)(11449 ^ 11415),
                           (char)(20373 ^ 20475),
                           (char)('쭾' ^ '쬑'),
                           (char)(8595 ^ 8643),
                           (char)(11559 ^ 11586),
                           (char)('ꋆ' ^ 'ꊴ'),
                           (char)('錩' ^ '鍄'),
                           (char)(4245 ^ 4348),
                           (char)('觞' ^ '覭'),
                           (char)('쑲' ^ '쐁'),
                           (char)('춅' ^ '췬'),
                           (char)(31763 ^ 31868),
                           (char)('ꢯ' ^ 'ꣁ'),
                           (char)(22356 ^ 22293),
                           (char)(26158 ^ 26189),
                           (char)(21787 ^ 21871),
                           (char)(26755 ^ 26858),
                           (char)(17054 ^ 17137),
                           (char)(18136 ^ 18102)
                        }
                     )
                  );
                  return;
               default:
                  throw null;
            }
         case 1388200402:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_24(Player var1, ChatChannel var2) {
      switch ((4666 * 4667 & 1) != 0 ? -112931710 : -745341012) {
         case -745341012:
            Messages var10000 = this.messages;
            String var10002 = new String(
               new char[]{
                  (char)('\ue319' ^ '\ue37a'),
                  (char)('퓩' ^ '풁'),
                  (char)(14282 ^ 14251),
                  (char)('썻' ^ '쌏'),
                  (char)('꾼' ^ '꾒'),
                  (char)(25212 ^ 25097),
                  (char)(15982 ^ 15901),
                  (char)('홾' ^ '혟'),
                  (char)('묾' ^ '뭙'),
                  (char)(5099 ^ 5006)
               }
            );
            String var10003 = new String(
               new char[]{(char)(25539 ^ 25526), (char)(13617 ^ 13634), (char)('\ue140' ^ '\ue121'), (char)('쳮' ^ '첉'), (char)('쬬' ^ '쭉')}
            );
            Messages var10004 = this.messages;
            String var3 = _jvm_bridge_65(var2);
            _jvm_bridge_67(
               var10000,
               var1,
               var10002,
               Map.of(
                  var10003,
                  _jvm_bridge_66(
                     var10004,
                     new String(
                           new char[]{
                              (char)('\ud8fa' ^ '\ud899'),
                              (char)('诠' ^ '讈'),
                              (char)('\ud876' ^ '\ud817'),
                              (char)(4924 ^ 4936),
                              (char)(31679 ^ 31633),
                              (char)(25451 ^ 25374),
                              (char)('껏' ^ '꺼'),
                              (char)('귁' ^ '궠'),
                              (char)(14328 ^ 14239),
                              (char)('괛' ^ '굾'),
                              (char)(31489 ^ 31602),
                              (char)(31464 ^ 31430)
                           }
                        )
                        + var3
                  )
               )
            );
            return;
         case -112931710:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_25(ChatChannel var1, String var2, String var3) {
      switch ((3539 * 3540 & 1) != 0 ? -2104308173 : 432284262) {
         case -2104308173:
            throw null;
         case 432284262:
            Messages var10000 = this.messages;
            String var4 = _jvm_bridge_68(var1);
            return _jvm_bridge_70(
               _jvm_bridge_69(
                  var10000,
                  new String(
                        new char[]{
                           (char)('饨' ^ '餋'),
                           (char)(23938 ^ 24042),
                           (char)('꜏' ^ 'Ꝯ'),
                           (char)('넲' ^ '녆'),
                           (char)(27255 ^ 27225),
                           (char)('쒼' ^ '쓈'),
                           (char)('\uee7b' ^ '\uee1e'),
                           (char)(4211 ^ 4126),
                           (char)(6533 ^ 6645),
                           (char)('힊' ^ 'ퟦ'),
                           (char)('膎' ^ '臯'),
                           (char)('룘' ^ '뢬'),
                           (char)('餄' ^ '饡'),
                           (char)(31867 ^ 31752),
                           (char)('꿔' ^ '꿺')
                        }
                     )
                     + var4
               ),
               Map.of(
                  new String(
                     new char[]{
                        (char)('隤' ^ '雉'),
                        (char)('ꀚ' ^ 'ꁿ'),
                        (char)(18383 ^ 18364),
                        (char)(29848 ^ 29931),
                        (char)(16613 ^ 16516),
                        (char)('ꏱ' ^ 'ꎖ'),
                        (char)(8797 ^ 8760)
                     }
                  ),
                  var2,
                  new String(new char[]{(char)(29081 ^ 29175), (char)('밎' ^ '뱯'), (char)(18177 ^ 18284), (char)(7027 ^ 6934)}),
                  var3
               )
            );
         default:
            throw null;
      }
   }

   private String _native_api_26(String var1) {
      switch ((6836 * 6837 & 1) != 0 ? 567260133 : 1633401638) {
         case 567260133:
            throw null;
         case 1633401638:
            Map var2 = Map.of(new String(new char[]{(char)('蔍' ^ '蕣'), (char)(16404 ^ 16501), (char)(27272 ^ 27365), (char)(15385 ^ 15484)}), var1);
            String var3 = _jvm_bridge_72(
               _jvm_bridge_71(
                  this.messages,
                  new String(
                     new char[]{
                        (char)('짵' ^ '즖'),
                        (char)(16740 ^ 16652),
                        (char)('얆' ^ '엧'),
                        (char)(7917 ^ 7833),
                        (char)('齃' ^ '齭'),
                        (char)(18853 ^ 18901),
                        (char)('\udc88' ^ '\udcfa'),
                        (char)(15454 ^ 15409),
                        (char)(14360 ^ 14462),
                        (char)(16215 ^ 16190),
                        (char)(22846 ^ 22866),
                        (char)(25715 ^ 25622),
                        (char)('艙' ^ '舑'),
                        (char)(8618 ^ 8645),
                        (char)(31634 ^ 31716),
                        (char)(23214 ^ 23243),
                        (char)(30302 ^ 30252)
                     }
                  )
               ),
               var2
            );
            String var4 = _jvm_bridge_74(
               _jvm_bridge_73(
                  this.messages,
                  new String(
                     new char[]{
                        (char)(22495 ^ 22460),
                        (char)(10626 ^ 10730),
                        (char)(28515 ^ 28418),
                        (char)('骬' ^ '高'),
                        (char)(27491 ^ 27469),
                        (char)('\ue3bb' ^ '\ue3cb'),
                        (char)('脴' ^ '腆'),
                        (char)('ꖤ' ^ 'ꗋ'),
                        (char)('븸' ^ '빞'),
                        (char)('뷭' ^ '분'),
                        (char)('鹽' ^ '鸑'),
                        (char)(20871 ^ 20962),
                        (char)(12782 ^ 12717),
                        (char)('굀' ^ '괯'),
                        (char)(12581 ^ 12616),
                        (char)('뱎' ^ '밣'),
                        (char)(13111 ^ 13142),
                        (char)('ꓳ' ^ '꒝'),
                        (char)(18955 ^ 19055)
                     }
                  )
               ),
               var2
            );
            return _str_696b68(3, -1438505369) + var3 + _str_696b68(4, 138026483) + var4 + _str_696b68(5, 1743876125) + var1 + _str_696b68(6, -978734346);
         default:
            throw null;
      }
   }

   private void _native_api_27(Player var1, Player var2, String var3) {
      switch ((5222 * 5223 & 1) != 0 ? -603786114 : -359728883) {
         case -603786114:
            throw null;
         case -359728883:
            var1.sendMessage(_jvm_bridge_76(_jvm_bridge_75(var1, var2, var3)));
            return;
         default:
            throw null;
      }
   }

   private String _native_api_28(String var1) {
      switch ((668 * 669 & 1) != 0 ? 185226337 : 234748361) {
         case 185226337:
            throw null;
         case 234748361:
            return _jvm_bridge_77().escapeTags(var1);
         default:
            throw null;
      }
   }

   private static void _native_clinit_29() {
      _c_52024b = new String[13];
      _b_c9ba29 = new byte[13][];
      _str_chunk_0();
      _sec_bd07af();
   }

   private static boolean _jvm_bridge_30(ChatChannel var0) {
      return var0.donate();
   }

   private static void _jvm_bridge_31(ThemedChatListener var0, Player var1) {
      var0.donateToggle(var1);
   }

   private static void _jvm_bridge_32(ThemedChatListener var0, Player var1, String var2, ChatChannel var3) {
      var0.donate(var1, var2, var3);
   }

   private static void _jvm_bridge_33(ThemedChatListener var0, Player var1, String var2, ChatChannel var3, boolean var4) {
      var0.publish(var1, var2, var3, var4);
   }

   private static void _jvm_bridge_34(ThemedChatListener var0, Player var1, String var2, ChatChannel var3, boolean var4) {
      var0.publish(var1, var2, var3, var4);
   }

   private static void _jvm_bridge_35(ChatCooldowns var0, UUID var1) {
      var0.unload(var1);
   }

   private static void _jvm_bridge_36(ChatCooldowns var0) {
      var0.clear();
   }

   private static String _jvm_bridge_37(ChatSpec var0) {
      return var0.publishPermission();
   }

   private static void _jvm_bridge_38(Messages var0, CommandSender var1, String var2) {
      var0.send(var1, var2);
   }

   private static void _jvm_bridge_39(ThemedChatListener var0, Player var1, ChatChannel var2) {
      var0.usage(var1, var2);
   }

   private static boolean _jvm_bridge_40(ChatCooldowns var0, Player var1, ChatChannel var2, long var3) {
      return var0.ready(var1, var2, var3);
   }

   private static String _jvm_bridge_41(ThemedChatListener var0, String var1) {
      return var0.escaped(var1);
   }

   private static String _jvm_bridge_42(ThemedChatListener var0, String var1) {
      return var0.profile(var1);
   }

   private static String _jvm_bridge_43(ThemedChatListener var0, ChatChannel var1, String var2, String var3) {
      return var0.template(var1, var2, var3);
   }

   private static void _jvm_bridge_44(ThemedChatListener var0, Player var1, Player var2, String var3) {
      var0.sendRelational(var1, var2, var3);
   }

   private static void _jvm_bridge_45(ChatCooldowns var0, Player var1, ChatChannel var2, long var3) {
      var0.mark(var1, var2, var3);
   }

   private static String _jvm_bridge_46(ChatSpec var0) {
      return var0.donatePermission();
   }

   private static void _jvm_bridge_47(Messages var0, CommandSender var1, String var2) {
      var0.send(var1, var2);
   }

   private static void _jvm_bridge_48(Messages var0, CommandSender var1, String var2) {
      var0.send(var1, var2);
   }

   private static boolean _jvm_bridge_49(ChatCooldowns var0, Player var1, ChatChannel var2, long var3) {
      return var0.ready(var1, var2, var3);
   }

   private static String _jvm_bridge_50(ThemedChatListener var0, String var1) {
      return var0.escaped(var1);
   }

   private static String _jvm_bridge_51(ThemedChatListener var0, String var1) {
      return var0.profile(var1);
   }

   private static String _jvm_bridge_52(ThemedChatListener var0, ChatChannel var1, String var2, String var3) {
      return var0.template(var1, var2, var3);
   }

   private static String _jvm_bridge_53(Player var0, String var1) {
      return PlaceholderAPI.setPlaceholders(var0, var1);
   }

   private static String _jvm_bridge_54(ChatSpec var0) {
      return var0.donatePermission();
   }

   private static String _jvm_bridge_55(ChatSpec var0) {
      return var0.donateReadPermission();
   }

   private static void _jvm_bridge_56(ThemedChatListener var0, Player var1, Player var2, String var3) {
      var0.sendRelational(var1, var2, var3);
   }

   private static void _jvm_bridge_57(ChatCooldowns var0, Player var1, ChatChannel var2, long var3) {
      var0.mark(var1, var2, var3);
   }

   private static String _jvm_bridge_58(ChatSpec var0) {
      return var0.donatePermission();
   }

   private static void _jvm_bridge_59(Messages var0, CommandSender var1, String var2) {
      var0.send(var1, var2);
   }

   private static String _jvm_bridge_60(ChatSpec var0) {
      return var0.donateReadPermission();
   }

   private static String _jvm_bridge_61(ChatSpec var0) {
      return var0.donateReadPermission();
   }

   private static void _jvm_bridge_62(PermissionWriter var0, Player var1, String var2, boolean var3) {
      var0.set(var1, var2, var3);
   }

   private static String _jvm_bridge_63(Messages var0, String var1) {
      return var0.line(var1);
   }

   private static void _jvm_bridge_64(Messages var0, CommandSender var1, String var2, Map var3) {
      var0.send(var1, var2, var3);
   }

   private static String _jvm_bridge_65(ChatChannel var0) {
      return var0.key();
   }

   private static String _jvm_bridge_66(Messages var0, String var1) {
      return var0.line(var1);
   }

   private static void _jvm_bridge_67(Messages var0, CommandSender var1, String var2, Map var3) {
      var0.send(var1, var2, var3);
   }

   private static String _jvm_bridge_68(ChatChannel var0) {
      return var0.key();
   }

   private static String _jvm_bridge_69(Messages var0, String var1) {
      return var0.line(var1);
   }

   private static String _jvm_bridge_70(String var0, Map var1) {
      return PlaceholderUtil.apply(var0, var1);
   }

   private static String _jvm_bridge_71(Messages var0, String var1) {
      return var0.line(var1);
   }

   private static String _jvm_bridge_72(String var0, Map var1) {
      return PlaceholderUtil.apply(var0, var1);
   }

   private static String _jvm_bridge_73(Messages var0, String var1) {
      return var0.line(var1);
   }

   private static String _jvm_bridge_74(String var0, Map var1) {
      return PlaceholderUtil.apply(var0, var1);
   }

   private static String _jvm_bridge_75(Player var0, Player var1, String var2) {
      return PlaceholderAPI.setRelationalPlaceholders(var0, var1, var2);
   }

   private static Component _jvm_bridge_76(String var0) {
      return TextUtil.component(var0);
   }

   private static MiniMessage _jvm_bridge_77() {
      return MiniMessage.miniMessage();
   }
}
