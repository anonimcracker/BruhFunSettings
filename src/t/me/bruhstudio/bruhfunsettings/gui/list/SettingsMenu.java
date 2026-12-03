package t.me.bruhstudio.bruhfunsettings.gui.list;

import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.function.Function;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunmenu.animation.Animator;
import t.me.bruhstudio.bruhfunmenu.loader.MenuConfig;
import t.me.bruhstudio.bruhfunmenu.menu.AbstractMenu;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;
import t.me.bruhstudio.bruhfunmenu.menu.MenuMatrix;
import t.me.bruhstudio.bruhfunmenu.slot.SlotContent;
import t.me.bruhstudio.bruhfunsettings.config.list.Messages;
import t.me.bruhstudio.bruhfunsettings.hook.list.PlaceholderHook;
import t.me.bruhstudio.bruhfunsettings.model.SettingDefinition;
import t.me.bruhstudio.bruhfunsettings.model.SettingMode;
import t.me.bruhstudio.bruhfunsettings.model.SettingState;
import t.me.bruhstudio.bruhfunsettings.setting.SettingsKeeper;

public final class SettingsMenu extends AbstractMenu {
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
   private static final float OPEN_PITCH = 1.0F;
   private static final float SWITCH_PITCH = 0.8F;
   private final SettingsKeeper keeper;
   private final Messages messages;
   private final List<SettingDefinition> definitions;
   private final PlaceholderHook placeholders;
   private final SettingsItems items = new SettingsItems(_lambda_bridge_10(this));
   private static String[] _c_1c18bc;
   private static byte[][] _b_196b15;

   public SettingsMenu(
      MenuConfig var1, Player var2, @Nullable Menu var3, SettingsKeeper var4, Messages var5, List<SettingDefinition> var6, PlaceholderHook var7
   ) {
      super(var1, var2, var3);
      this.keeper = var4;
      this.messages = var5;
      this.definitions = var6;
      this.placeholders = var7;
   }

   public void open(boolean var1) {
      this._native_api_17(var1);
   }

   protected void generate() {
      this._native_api_18();
   }

   public void onClick(InventoryClickEvent var1) {
      this._native_api_19(var1);
   }

   private void fillSelector(SlotContent[] var1, SettingDefinition var2, int var3) {
      this._native_api_20(var1, var2, var3);
   }

   private void fillCycle(SlotContent[] var1, SettingDefinition var2, int var3) {
      this._native_api_21(var1, var2, var3);
   }

   private void fill(SlotContent[] var1, List<Integer> var2, SlotContent var3) {
      this._native_api_22(var1, var2, var3);
   }

   private void updateArguments() {
      this._native_api_23();
   }

   private String format(@Nullable String var1) {
      return this._native_api_24(var1);
   }

   private void sound(float var1) {
      this._native_api_25(var1);
   }

   private static Function _lambda_bridge_10(SettingsMenu var0) {
      return _jvm_bridge_26(var0);
   }

   private static void _sec_701147() {
   }

   static {
      _native_clinit_27();
   }

   private static String _str_57074(int var0, int var1) {
      String var2 = _c_1c18bc[var0];
      switch (var2 != null ? -80205610 : 2910785) {
         case -80205610:
            return var2;
         case 2910785:
            byte[] var3 = _b_196b15[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -89,
               117,
               105,
               7,
               104,
               -72,
               -116,
               -48,
               68,
               -118,
               -22,
               -127,
               75,
               -120,
               29,
               56,
               103,
               -111,
               81,
               86,
               80,
               -64,
               -30,
               31,
               -78,
               87,
               -37,
               -6,
               -20,
               -82,
               -127,
               -106
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -30985607 : 453116379) {
                  case -30985607:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (684124010) {
                        case 684124010:
                           continue;
                        default:
                           throw null;
                     }
                  case 453116379:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_1c18bc[var0] = var7;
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
      _b_196b15[0] = new byte[]{-97, 6, 15, 90, 19, -34, -31, -127, 51, -94, -127, -35, 41, -22};
      _b_196b15[1] = new byte[]{69, 79, 42, -56, -110, -122, -101, 31, -90, -91, -72, 64, -75, -70, 94, -25, -53, -84, 7, -103, -80, -18, -89, -36};
      _b_196b15[2] = new byte[]{-74, 117, 107, 118, 58, -86, -104, -93, 8};
      _b_196b15[3] = new byte[]{112, 110, -91, -128, -16, -82, 67};
      _b_196b15[4] = new byte[]{68, 11, -41, 38, -97};
      _b_196b15[5] = new byte[]{74, 122, 9, 64, -123, -74};
   }

   private void _native_api_17(boolean var1) {
      switch ((965 * 966 & 1) != 0 ? -428763396 : 160171905) {
         case -428763396:
            throw null;
         case 160171905:
            _jvm_bridge_28(this);
            super.open(var1);
            switch (this.animator != null ? 121417513 : -846892677) {
               case 121417513:
                  switch (_jvm_bridge_29(this.viewer.getUniqueId()) ? -234458375 : 1826892334) {
                     case -234458375:
                        _jvm_bridge_31(this.animator, _jvm_bridge_30(this.layers), this);
                        _jvm_bridge_32(this);
                     case 1826892334:
                        break;
                     default:
                        throw null;
                  }
               case -846892677:
                  _jvm_bridge_33(this, switch (this.previousMenu == null ? -1660895171 : 1191284078) {
                     case -1660895171 -> {
                        switch (!var1 ? 1439407433 : -210976857) {
                           case -210976857:
                              break;
                           case 1439407433:
                              yield (float)1065353216;
                              switch (1298716440) {
                                 case 1298716440:
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     }
                     case 1191284078 -> 0.8F;
                     default -> throw null;
                  });
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_18() {
      switch ((1262 * 1263 & 1) != 0 ? -1393932516 : -584800730) {
         case -1393932516:
            throw null;
         case -584800730:
            SlotContent[] var1 = _jvm_bridge_34(this.layers);
            _jvm_bridge_35(this);
            Iterator var2 = this.definitions.iterator();

            while (true) {
               switch (var2.hasNext() ? 1188735447 : 1968441251) {
                  case 1188735447:
                     SettingDefinition var3 = (SettingDefinition)var2.next();
                     int var4 = _jvm_bridge_36(this.keeper, this.viewer, var3);
                     label37:
                     switch (_jvm_bridge_37(var3) == SettingMode.SELECTOR ? 1312979695 : -471276780) {
                        case -471276780:
                           _jvm_bridge_39(this, var1, var3, var4);
                           break;
                        case 1312979695:
                           _jvm_bridge_38(this, var1, var3, var4);
                           switch (-1355835679) {
                              case -1355835679:
                                 break label37;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }

                     switch (-1414946507) {
                        case -1414946507:
                           continue;
                        default:
                           throw null;
                     }
                  case 1968441251:
                     _jvm_bridge_42(this, _jvm_bridge_41(this, _jvm_bridge_40(this.config)));
                     return;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private void _native_api_19(InventoryClickEvent var1) {
      switch ((9742 * 9743 & 1) != 0 ? 232868025 : 256271295) {
         case 232868025:
            throw null;
         case 256271295:
            switch (var1.getClickedInventory() != null ? 1668570621 : -1347682752) {
               case 1668570621:
                  switch (var1.getClickedInventory().getHolder() == this ? 1936816004 : -414360397) {
                     case -414360397:
                        break;
                     case 1936816004:
                        int var2 = var1.getRawSlot();
                        Iterator var3 = this.definitions.iterator();

                        while (true) {
                           switch (var3.hasNext() ? -1922178223 : -465103116) {
                              case -1922178223:
                                 SettingDefinition var4 = (SettingDefinition)var3.next();

                                 SettingState var10000 = switch (_jvm_bridge_43(var4) == SettingMode.SELECTOR ? -1952712544 : 1933302094) {
                                    case -1952712544 -> {
                                       yield _jvm_bridge_44(var4, var2);
                                       switch (-1776564002) {
                                          case -1776564002:
                                          default:
                                             throw null;
                                       }
                                    }
                                    case 1933302094 -> null;
                                    default -> throw null;
                                 };

                                 SettingState var5;
                                 var5 = var10000;
                                 label110:
                                 switch (var5 == null ? 840925535 : 375601815) {
                                    case 375601815:
                                       break;
                                    case 840925535:
                                       switch (_jvm_bridge_45(var4) != SettingMode.SELECTOR ? 875910924 : -1929328622) {
                                          case 875910924:
                                             switch (_jvm_bridge_46(var4).contains(var2) ? -1308314585 : 1457413004) {
                                                case -1308314585:
                                                   break label110;
                                                case 1457413004:
                                                   break;
                                                default:
                                                   throw null;
                                             }
                                          case -1929328622:
                                             switch (-1802011184) {
                                                case -1802011184:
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

                                 var1.setCancelled(((-1209222861 ^ -1209222862) != 0));
                                 switch (!_jvm_bridge_47(var4, this.viewer) ? -1364759772 : -1173262784) {
                                    case -1364759772:
                                       _jvm_bridge_48(
                                          this.messages,
                                          this.viewer,
                                          new String(
                                             new char[]{
                                                (char)('푖' ^ '퐸'),
                                                (char)(32442 ^ 32469),
                                                (char)('鯕' ^ '鮅'),
                                                (char)(24714 ^ 24815),
                                                (char)('향' ^ '헗'),
                                                (char)(4903 ^ 4938),
                                                (char)(31514 ^ 31603),
                                                (char)('ꂢ' ^ 'ꃑ'),
                                                (char)(22117 ^ 22038),
                                                (char)(31141 ^ 31180),
                                                (char)(25906 ^ 25949),
                                                (char)(28674 ^ 28780)
                                             }
                                          )
                                       );
                                       return;
                                    case -1173262784:
                                       label72:
                                       switch (var5 == null ? -159884015 : -487638045) {
                                          case -487638045:
                                             _jvm_bridge_51(this.keeper, this.viewer, var4, _jvm_bridge_50(var5));
                                             break;
                                          case -159884015:
                                             _jvm_bridge_49(this.keeper, this.viewer, var4);
                                             switch (-1210681297) {
                                                case -1210681297:
                                                   break label72;
                                                default:
                                                   throw null;
                                             }
                                          default:
                                             throw null;
                                       }

                                       _jvm_bridge_52(this, 0.8F);
                                       _jvm_bridge_53(this);
                                       return;
                                    default:
                                       throw null;
                                 }
                              case -465103116:
                                 super.onClick(var1);
                                 switch (-2073179105) {
                                    case -2073179105:
                                       return;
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
               case -1347682752:
                  super.onClick(var1);
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_20(SlotContent[] var1, SettingDefinition var2, int var3) {
      switch ((9263 * 9264 & 1) != 0 ? 1894827329 : -1480885853) {
         case -1480885853:
            Iterator var4 = _jvm_bridge_54(var2).iterator();

            while (true) {
               switch (var4.hasNext() ? -652638193 : -1399161781) {
                  case -1399161781:
                     return;
                  case -652638193:
                     SettingState var5 = (SettingState)var4.next();

                     SettingsItems var10000 = this.items;
                     int var10002 = switch (_jvm_bridge_55(var5) == var3 ? 463501004 : 112810483) {
                        case 112810483 -> 50343279 ^ 50343279;
                        case 463501004 -> {
                           yield -174593543 ^ -174593544;
                           switch (-1156868304) {
                              case -1156868304:
                              default:
                                 throw null;
                           }
                        }
                        default -> throw null;
                     };

                     SlotContent var6 = _jvm_bridge_56(var10000, var5, (boolean)var10002);
                     _jvm_bridge_58(this, var1, _jvm_bridge_57(var5), var6);
                     switch (2111559434) {
                        case 2111559434:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 1894827329:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_21(SlotContent[] var1, SettingDefinition var2, int var3) {
      switch ((7465 * 7466 & 1) != 0 ? -1608224111 : -275532117) {
         case -1608224111:
            throw null;
         case -275532117:
            SettingState var4 = _jvm_bridge_59(var2, var3);
            switch (var4 != null ? 522176767 : 743524922) {
               case 522176767:
                  _jvm_bridge_62(this, var1, _jvm_bridge_60(var2), _jvm_bridge_61(this.items, var4, ((-1112783829 ^ -1112783829) != 0)));
               case 743524922:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_22(SlotContent[] var1, List<Integer> var2, SlotContent var3) {
      switch ((1256 * 1257 & 1) != 0 ? -1158430911 : 1453917700) {
         case -1158430911:
            throw null;
         case 1453917700:
            Iterator var4 = var2.iterator();

            while (true) {
               switch (var4.hasNext() ? 100227673 : -994998376) {
                  case -994998376:
                     return;
                  case 100227673:
                     int var5 = (Integer)var4.next();
                     switch (var5 >= 0 ? -255454480 : 1312106147) {
                        case -255454480:
                           switch (var5 < var1.length ? 1562937360 : 776155212) {
                              case 776155212:
                                 break;
                              case 1562937360:
                                 var1[var5] = var3;
                                 break;
                              default:
                                 throw null;
                           }
                        case 1312106147:
                           switch (-1603596167) {
                              case -1603596167:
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
            }
         default:
            throw null;
      }
   }

   private void _native_api_23() {
      switch ((9372 * 9373 & 1) != 0 ? -107865038 : -1237203566) {
         case -1237203566:
            Iterator var1 = this.definitions.iterator();

            while (true) {
               switch (var1.hasNext() ? 413383488 : 226907929) {
                  case 226907929:
                     return;
                  case 413383488:
                     SettingDefinition var2 = (SettingDefinition)var1.next();
                     SettingState var3 = _jvm_bridge_64(var2, _jvm_bridge_63(this.keeper, this.viewer, var2));

                     String var10001 = _jvm_bridge_65(var2);
                     String var10002 = switch (var3 == null ? -2062503526 : 37478560) {
                        case -2062503526 -> {
                           yield "";
                           switch (2052312739) {
                              case 2052312739:
                              default:
                                 throw null;
                           }
                        }
                        case 37478560 -> _jvm_bridge_66(var3);
                        default -> throw null;
                     };

                     _jvm_bridge_67(this, var10001, var10002);
                     switch (-720771646) {
                        case -720771646:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case -107865038:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_24(String var1) {
      switch ((4291 * 4292 & 1) != 0 ? -332733643 : -1019774010) {
         case -1019774010:
            return switch (var1 != null ? 1320453331 : 1883750231) {
               case 1320453331 -> {
                  switch (!var1.isEmpty() ? -1090655547 : -1610210421) {
                     case -1610210421:
                        break;
                     case -1090655547:
                        yield _jvm_bridge_69(this.placeholders, this.viewer, _jvm_bridge_68(this, var1));
                        switch (15548629) {
                           case 15548629:
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
               case 1883750231 -> "";
               default -> throw null;
            };
         case -332733643:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_25(float var1) {
      switch ((5602 * 5603 & 1) != 0 ? -1474494405 : 902294797) {
         case -1474494405:
            throw null;
         case 902294797:
            this.viewer.playSound(this.viewer, Sound.UI_BUTTON_CLICK, var1, var1);
            return;
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_26(SettingsMenu var0) {
      return var0::format;
   }

   private static void _native_clinit_27() {
      _c_1c18bc = new String[6];
      _b_196b15 = new byte[6][];
      _str_chunk_0();
      _sec_701147();
   }

   private static void _jvm_bridge_28(SettingsMenu var0) {
      var0.updateArguments();
   }

   private static boolean _jvm_bridge_29(UUID var0) {
      return AbstractMenu.isAnimationsDisabled(var0);
   }

   private static SlotContent[] _jvm_bridge_30(MenuMatrix var0) {
      return var0.getAnimationLayer();
   }

   private static void _jvm_bridge_31(Animator var0, SlotContent[] var1, Menu var2) {
      var0.forceEnd(var1, var2);
   }

   private static void _jvm_bridge_32(SettingsMenu var0) {
      var0.flush();
   }

   private static void _jvm_bridge_33(SettingsMenu var0, float var1) {
      var0.sound(var1);
   }

   private static SlotContent[] _jvm_bridge_34(MenuMatrix var0) {
      return var0.getBaseLayer();
   }

   private static void _jvm_bridge_35(SettingsMenu var0) {
      var0.updateArguments();
   }

   private static int _jvm_bridge_36(SettingsKeeper var0, Player var1, SettingDefinition var2) {
      return var0.current(var1, var2);
   }

   private static SettingMode _jvm_bridge_37(SettingDefinition var0) {
      return var0.mode();
   }

   private static void _jvm_bridge_38(SettingsMenu var0, SlotContent[] var1, SettingDefinition var2, int var3) {
      var0.fillSelector(var1, var2, var3);
   }

   private static void _jvm_bridge_39(SettingsMenu var0, SlotContent[] var1, SettingDefinition var2, int var3) {
      var0.fillCycle(var1, var2, var3);
   }

   private static String _jvm_bridge_40(MenuConfig var0) {
      return var0.title();
   }

   private static String _jvm_bridge_41(SettingsMenu var0, String var1) {
      return var0.format(var1);
   }

   private static void _jvm_bridge_42(SettingsMenu var0, String var1) {
      var0.setTitle(var1);
   }

   private static SettingMode _jvm_bridge_43(SettingDefinition var0) {
      return var0.mode();
   }

   private static SettingState _jvm_bridge_44(SettingDefinition var0, int var1) {
      return var0.stateBySlot(var1);
   }

   private static SettingMode _jvm_bridge_45(SettingDefinition var0) {
      return var0.mode();
   }

   private static List _jvm_bridge_46(SettingDefinition var0) {
      return var0.slots();
   }

   private static boolean _jvm_bridge_47(SettingDefinition var0, Player var1) {
      return var0.available(var1);
   }

   private static void _jvm_bridge_48(Messages var0, CommandSender var1, String var2) {
      var0.send(var1, var2);
   }

   private static void _jvm_bridge_49(SettingsKeeper var0, Player var1, SettingDefinition var2) {
      var0.toggle(var1, var2);
   }

   private static int _jvm_bridge_50(SettingState var0) {
      return var0.index();
   }

   private static void _jvm_bridge_51(SettingsKeeper var0, Player var1, SettingDefinition var2, int var3) {
      var0.apply(var1, var2, var3);
   }

   private static void _jvm_bridge_52(SettingsMenu var0, float var1) {
      var0.sound(var1);
   }

   private static void _jvm_bridge_53(SettingsMenu var0) {
      var0.refresh();
   }

   private static List _jvm_bridge_54(SettingDefinition var0) {
      return var0.states();
   }

   private static int _jvm_bridge_55(SettingState var0) {
      return var0.index();
   }

   private static SlotContent _jvm_bridge_56(SettingsItems var0, SettingState var1, boolean var2) {
      return var0.content(var1, var2);
   }

   private static List _jvm_bridge_57(SettingState var0) {
      return var0.slots();
   }

   private static void _jvm_bridge_58(SettingsMenu var0, SlotContent[] var1, List var2, SlotContent var3) {
      var0.fill(var1, var2, var3);
   }

   private static SettingState _jvm_bridge_59(SettingDefinition var0, int var1) {
      return var0.state(var1);
   }

   private static List _jvm_bridge_60(SettingDefinition var0) {
      return var0.slots();
   }

   private static SlotContent _jvm_bridge_61(SettingsItems var0, SettingState var1, boolean var2) {
      return var0.content(var1, var2);
   }

   private static void _jvm_bridge_62(SettingsMenu var0, SlotContent[] var1, List var2, SlotContent var3) {
      var0.fill(var1, var2, var3);
   }

   private static int _jvm_bridge_63(SettingsKeeper var0, Player var1, SettingDefinition var2) {
      return var0.current(var1, var2);
   }

   private static SettingState _jvm_bridge_64(SettingDefinition var0, int var1) {
      return var0.state(var1);
   }

   private static String _jvm_bridge_65(SettingDefinition var0) {
      return var0.key();
   }

   private static String _jvm_bridge_66(SettingState var0) {
      return var0.font();
   }

   private static void _jvm_bridge_67(SettingsMenu var0, String var1, String var2) {
      var0.addArgument(var1, var2);
   }

   private static String _jvm_bridge_68(SettingsMenu var0, String var1) {
      return var0.setPlaceholders(var1);
   }

   private static String _jvm_bridge_69(PlaceholderHook var0, Player var1, String var2) {
      return var0.apply(var1, var2);
   }
}
