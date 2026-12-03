package t.me.bruhstudio.bruhfunsettings.listener.list;

import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import me.arial.api.clan.ClanPermission;
import me.arial.api.player.ClanPlayer;
import me.arial.api.player.ClanPlayerManager;
import me.clip.placeholderapi.PlaceholderAPI;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import org.bukkit.entity.Player;
import t.me.bruhstudio.bruhfunclan.ClansPlugin;
import t.me.bruhstudio.bruhfunclan.configuration.ClansConfig;
import t.me.bruhstudio.bruhfunclan.configuration.LangConfig;
import t.me.bruhstudio.bruhfunsettings.api.SettingsScope;
import t.me.bruhstudio.bruhfunsettings.setting.SettingsKeeper;
import t.me.bruhstudio.bruhfunsettings.util.TextUtil;

public final class ClanChannel {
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
   private final SettingsKeeper keeper;
   private final SettingsScope messages;
   private static String[] _c_b03442;
   private static byte[][] _b_ae7159;

   public ClanChannel(SettingsKeeper var1, SettingsScope var2) {
      this.keeper = var1;
      this.messages = var2;
   }

   public boolean enabled(Player var1) {
      return this._native_api_13(var1);
   }

   public boolean hasClan(Player var1) {
      return this._native_api_14(var1);
   }

   public void send(Player var1, String var2) {
      this._native_api_15(var1, var2);
   }

   private ClanPlayer member(Player var1) {
      return this._native_api_16(var1);
   }

   private void existing(Player var1, String var2) {
      this._native_api_17(var1, var2);
   }

   private static void _sec_e6788e() {
   }

   static {
      _native_clinit_18();
   }

   private static String _str_65a219(int var0, int var1) {
      String var2 = _c_b03442[var0];
      switch (var2 != null ? 447232894 : 1071439000) {
         case 447232894:
            return var2;
         case 1071439000:
            byte[] var3 = _b_ae7159[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -9, 109, 42, 86, 106, -83, -28, 84, -113, -120, 33, 76, -100, 68, -16, -17, 81, 64, -42, 92, 20, -116, -4, -45, 34, -26, -33, 91, 90, 10, 82, 52
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1288405859 : 1542121717) {
                  case 1288405859:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1004690670) {
                        case 1004690670:
                           continue;
                        default:
                           throw null;
                     }
                  case 1542121717:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_b03442[var0] = var7;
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
      _b_ae7159[0] = new byte[]{-48, 66, -63, 28, 3, -118, 7, 3, -86, -87, -57, 13, -68};
      _b_ae7159[1] = new byte[]{
         108, 18, -7, -127, -13, -45, 62, -64, 20, -12, -2, -104, 73, 55, 38, 52, -35, 126, 24, -125, -98, -15, 111, 12, -88, -124, 14, -109
      };
      _b_ae7159[2] = new byte[]{41, 117, -94, 35, -74, -76, 101, 98, 81, -109, -91, 58, 12, 80, 125, -106, -104, 25, 91, 33, -59, -117};
      _b_ae7159[3] = new byte[]{
         -120, -101, 103, -58, 88, 71, -70, -49, -11, 123, 117, -100, -28, -69, -70, 112, 56, -74, -114, -113, 103, 97, -66, 72, 76, 81, -123, -60, 42, -27, 27
      };
      _b_ae7159[4] = new byte[]{-71, -89, 19, 100, 105, 123, -50, 109, -60, 71, 1, 62, -43, -121, -50, -46, 9, -118, -6, 45, 79, 75, -56, -6, 106};
      _b_ae7159[5] = new byte[]{-81, 116, -40, 8, 48, -75, 31, 73, -41, -110, -33, 17, -118, 81, 7, -67, 30, 24, 47, 0, 93, -105, 2, -108};
      _b_ae7159[6] = new byte[]{-62, -125, -97, -94, 28, 90, 91, -32};
      _b_ae7159[7] = new byte[]{18, -112, 72, 64, -45, 69, -104, 6};
      _b_ae7159[8] = new byte[]{104, 125, 125, -16, -93, -79, -79, -28, 16};
      _b_ae7159[9] = new byte[]{
         98, 74, 61, -112, -3, -117, -6, -47, 26, -84, 58, -119, 71, 111, -30, 37, -45, 38, -37, -98, -106, -84, -23, 13, -96, -125, -58, -100, -51, 44
      };
      _b_ae7159[10] = new byte[]{96, -36, -22, 50, -77, 5, 43, 63, 13, 52, -23, 42, 9, -5, 61, -128};
      _b_ae7159[11] = new byte[]{-104, -97, -91, -37, 70, 74, 96, -43, -81, 33, -93, -64, -87, -89};
      _b_ae7159[12] = new byte[]{-56, 12, 74, 113, 77, -56, -48, 115, -80, -4, 80, 101, -65, 45, -112, -40, 32, 38, -93, 123, 41, -7, -102, -8};
      _b_ae7159[13] = new byte[]{9, -123, 3, 15, -41, 87, -37, 15, 44};
      _b_ae7159[14] = new byte[]{126, 88, -51, -80, -84, -107, 0};
   }

   private static void _str_chunk_1() {
      _b_ae7159[15] = new byte[]{38, -52, -125, 86, -81};
      _b_ae7159[16] = new byte[]{-109, 63, -96, -7, 14, -2};
   }

   private boolean _native_api_13(Player var1) {
      switch ((5577 * 5578 & 1) != 0 ? -104666596 : 947046185) {
         case -104666596:
            throw null;
         case 947046185:
            return Integer.valueOf((102834296 ^ -102834295) + ((102834296 & -102834295) << 1))
               .equals(
                  _jvm_bridge_19(
                     this.keeper,
                     var1,
                     new String(
                        new char[]{
                           (char)('\ua6ff' ^ 'ꚜ'),
                           (char)(26617 ^ 26517),
                           (char)(8397 ^ 8364),
                           (char)(19673 ^ 19639),
                           (char)('콸' ^ '켧'),
                           (char)('鋫' ^ '銈'),
                           (char)(29453 ^ 29541),
                           (char)(18056 ^ 18153),
                           (char)('錋' ^ '鍿')
                        }
                     )
                  )
               );
         default:
            throw null;
      }
   }

   private boolean _native_api_14(Player var1) {
      switch ((95 * 96 & 1) != 0 ? 1584986344 : 2144825116) {
         case 1584986344:
            throw null;
         case 2144825116:
            ClanPlayer var2 = _jvm_bridge_20(this, var1);

            return ((switch (var2 != null ? -770215121 : -488768233) {
               case -770215121 -> {
                  switch (var2.hasClan() ? -1933262697 : -82854338) {
                     case -1933262697:
                        yield (95535095 ^ -95535094) + ((95535095 & -95535094) << 1);
                        switch (607490387) {
                           case 607490387:
                           default:
                              throw null;
                        }
                     case -82854338:
                        break;
                     default:
                        throw null;
                  }
               }
               case -488768233 -> -427701688 ^ -427701688;
               default -> throw null;
            }) != 0);
         default:
            throw null;
      }
   }

   private void _native_api_15(Player var1, String var2) {
      switch ((6527 * 6528 & 1) != 0 ? -641957814 : 1282787780) {
         case -641957814:
            throw null;
         case 1282787780:
            switch (!_jvm_bridge_21(this, var1) ? 1784075003 : -1904545020) {
               case -1904545020:
                  ClansPlugin var3 = _jvm_bridge_23();
                  switch (var3 != null ? 189560588 : 1257582431) {
                     case 189560588:
                        switch (_jvm_bridge_24(var3) ? -1826201733 : -255308449) {
                           case -1826201733:
                              switch (_jvm_bridge_26(_jvm_bridge_25(var3)) ? 1624181920 : -1243997603) {
                                 case -1243997603:
                                    break;
                                 case 1624181920:
                                    ClanPlayer var4 = _jvm_bridge_27(this, var1);
                                    label203:
                                    switch (var4 != null ? 1632587903 : -476131219) {
                                       case 1632587903:
                                          switch (var4.hasClan() ? -590436779 : 261188916) {
                                             case -590436779:
                                                switch (!var4.hasPermission(ClanPermission.CLAN_CHAT_MESSAGE) ? 1438739028 : -1485866652) {
                                                   case -1485866652:
                                                      switch (var2.isBlank() ? 303409886 : 508769716) {
                                                         case 303409886:
                                                            _jvm_bridge_29(this, var1, _str_65a219(2, 417691581));
                                                            switch (-1458781998) {
                                                               case -1458781998:
                                                                  break label203;
                                                               default:
                                                                  throw null;
                                                            }
                                                         case 508769716:
                                                            String var5 = var4.getPrefix();
                                                            switch (var5 == null ? 1836872497 : 695866215) {
                                                               case 1836872497:
                                                                  var5 = _jvm_bridge_31(
                                                                     _jvm_bridge_30(var3), switch (var4.isClanOwner() ? -805125351 : -542641724) {
                                                                        case -805125351 -> {
                                                                           yield _str_65a219(3, -30631396);
                                                                           switch (-895455790) {
                                                                              case -895455790:
                                                                              default:
                                                                                 throw null;
                                                                           }
                                                                        }
                                                                        case -542641724 -> _str_65a219(4, 1549313581);
                                                                        default -> throw null;
                                                                     }
                                                                  );
                                                               case 695866215:
                                                                  String var6 = _jvm_bridge_33(_jvm_bridge_32(var3), _str_65a219(5, 866088507));
                                                                  String var7 = var2.replace(
                                                                        (char)((100677761 ^ -100677594) + ((100677761 & -100677594) << 1)),
                                                                        (char)((10448779 ^ -10448747) + ((10448779 & -10448747) << 1))
                                                                     )
                                                                     .replace((char)(1454337674 ^ 1454337708), (char)(-231221566 + 231286852));
                                                                  Iterator var8 = var4.getClan().getOnlineMembers().iterator();

                                                                  while (true) {
                                                                     switch (var8.hasNext() ? -245914999 : 2035644907) {
                                                                        case -245914999:
                                                                           Player var9 = (Player)var8.next();
                                                                           ClanPlayer var10 = _jvm_bridge_34(this, var9);
                                                                           switch (var10 != null ? -943112327 : 1887186670) {
                                                                              case -943112327:
                                                                                 switch (var10.hasPermission(ClanPermission.CLAN_CHAT_VIEW)
                                                                                    ? -1873647152
                                                                                    : 944013558) {
                                                                                    case -1873647152:
                                                                                       label176:
                                                                                       switch (_jvm_bridge_35(this, var9) ? 1636004721 : 1059884609) {
                                                                                          case 1059884609:
                                                                                             break;
                                                                                          case 1636004721:
                                                                                             String var11 = _jvm_bridge_36(
                                                                                                var9,
                                                                                                var6.replace(_str_65a219(6, -1849188848), var5)
                                                                                                   .replace(_str_65a219(7, 1997442496), var4.getName())
                                                                                             );
                                                                                             String[] var12 = var11.split(
                                                                                                _str_65a219(8, -718111302),
                                                                                                (257495461 ^ -257495462) + ((257495461 & -257495462) << 1)
                                                                                             );
                                                                                             Component var13 = _jvm_bridge_37(var12[-741555816 ^ -741555816]);
                                                                                             int var14 = 265905156 ^ 265905157;

                                                                                             while (true) {
                                                                                                switch (var14 < var12.length ? -1431967233 : 179471497) {
                                                                                                   case -1431967233:
                                                                                                      var13 = var13.append(_jvm_bridge_38(var7))
                                                                                                         .append(_jvm_bridge_39(var12[var14]));
                                                                                                      var14++;
                                                                                                      switch (-823924493) {
                                                                                                         case -823924493:
                                                                                                            continue;
                                                                                                         default:
                                                                                                            throw null;
                                                                                                      }
                                                                                                   case 179471497:
                                                                                                      var9.sendMessage(var13);
                                                                                                      break label176;
                                                                                                   default:
                                                                                                      throw null;
                                                                                                }
                                                                                             }
                                                                                          default:
                                                                                             throw null;
                                                                                       }
                                                                                    case 944013558:
                                                                                       break;
                                                                                    default:
                                                                                       throw null;
                                                                                 }
                                                                              case 1887186670:
                                                                                 break;
                                                                              default:
                                                                                 throw null;
                                                                           }

                                                                           switch (1795158622) {
                                                                              case 1795158622:
                                                                                 continue;
                                                                              default:
                                                                                 throw null;
                                                                           }
                                                                        case 2035644907:
                                                                           switch (1213007816) {
                                                                              case 1213007816:
                                                                                 break label203;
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
                                                   case 1438739028:
                                                      _jvm_bridge_28(this, var1, _str_65a219(1, -1161948936));
                                                      switch (-785029862) {
                                                         case -785029862:
                                                            break label203;
                                                         default:
                                                            throw null;
                                                      }
                                                   default:
                                                      throw null;
                                                }
                                             case 261188916:
                                                break;
                                             default:
                                                throw null;
                                          }
                                       case -476131219:
                                          _jvm_bridge_40(this, var1, _str_65a219(9, -1418049290));
                                          break;
                                       default:
                                          throw null;
                                    }

                                    switch (443885727) {
                                       case 443885727:
                                          return;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case -255308449:
                              break;
                           default:
                              throw null;
                        }
                     case 1257582431:
                        var1.sendMessage(_jvm_bridge_41(this.messages.text(var1, _str_65a219(10, 178380276))));
                        return;
                     default:
                        throw null;
                  }
               case 1784075003:
                  var1.sendMessage(_jvm_bridge_22(this.messages.text(var1, _str_65a219(0, 613040964))));
                  switch (1925088507) {
                     case 1925088507:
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

   private ClanPlayer _native_api_16(Player var1) {
      switch ((9855 * 9856 & 1) != 0 ? 1992219900 : 951209321) {
         case 951209321:
            ClansPlugin var2 = _jvm_bridge_42();

            return switch (var2 != null ? 224923121 : 835108120) {
               case 224923121 -> {
                  switch (_jvm_bridge_43(var2) ? 1337504213 : -2003157185) {
                     case -2003157185:
                        break;
                     case 1337504213:
                        yield _jvm_bridge_44(var2).getPlayer(var1);
                        switch (-1084094980) {
                           case -1084094980:
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
               case 835108120 -> null;
               default -> throw null;
            };
         case 1992219900:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_17(Player var1, String var2) {
      switch ((7228 * 7229 & 1) != 0 ? -1498411039 : 125254506) {
         case -1498411039:
            throw null;
         case 125254506:
            var1.sendMessage(_jvm_bridge_49(_jvm_bridge_48(var1, _jvm_bridge_47(_jvm_bridge_46(_jvm_bridge_45()), var2))));
            return;
         default:
            throw null;
      }
   }

   private static void _native_clinit_18() {
      _c_b03442 = new String[17];
      _b_ae7159 = new byte[17][];
      _str_chunk_0();
      _str_chunk_1();
      _sec_e6788e();
   }

   private static Integer _jvm_bridge_19(SettingsKeeper var0, Player var1, String var2) {
      return var0.value(var1, var2);
   }

   private static ClanPlayer _jvm_bridge_20(ClanChannel var0, Player var1) {
      return var0.member(var1);
   }

   private static boolean _jvm_bridge_21(ClanChannel var0, Player var1) {
      return var0.enabled(var1);
   }

   private static Component _jvm_bridge_22(String var0) {
      return TextUtil.component(var0);
   }

   private static ClansPlugin _jvm_bridge_23() {
      return ClansPlugin.getInstance();
   }

   private static boolean _jvm_bridge_24(ClansPlugin var0) {
      return var0.isEnabled();
   }

   private static ClansConfig _jvm_bridge_25(ClansPlugin var0) {
      return var0.getClansConfig();
   }

   private static boolean _jvm_bridge_26(ClansConfig var0) {
      return var0.isClanChatEnabled();
   }

   private static ClanPlayer _jvm_bridge_27(ClanChannel var0, Player var1) {
      return var0.member(var1);
   }

   private static void _jvm_bridge_28(ClanChannel var0, Player var1, String var2) {
      var0.existing(var1, var2);
   }

   private static void _jvm_bridge_29(ClanChannel var0, Player var1, String var2) {
      var0.existing(var1, var2);
   }

   private static LangConfig _jvm_bridge_30(ClansPlugin var0) {
      return var0.lang();
   }

   private static String _jvm_bridge_31(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static LangConfig _jvm_bridge_32(ClansPlugin var0) {
      return var0.lang();
   }

   private static String _jvm_bridge_33(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static ClanPlayer _jvm_bridge_34(ClanChannel var0, Player var1) {
      return var0.member(var1);
   }

   private static boolean _jvm_bridge_35(ClanChannel var0, Player var1) {
      return var0.enabled(var1);
   }

   private static String _jvm_bridge_36(Player var0, String var1) {
      return PlaceholderAPI.setPlaceholders(var0, var1);
   }

   private static Component _jvm_bridge_37(String var0) {
      return TextUtil.component(var0);
   }

   private static TextComponent _jvm_bridge_38(String var0) {
      return Component.text(var0);
   }

   private static Component _jvm_bridge_39(String var0) {
      return TextUtil.component(var0);
   }

   private static void _jvm_bridge_40(ClanChannel var0, Player var1, String var2) {
      var0.existing(var1, var2);
   }

   private static Component _jvm_bridge_41(String var0) {
      return TextUtil.component(var0);
   }

   private static ClansPlugin _jvm_bridge_42() {
      return ClansPlugin.getInstance();
   }

   private static boolean _jvm_bridge_43(ClansPlugin var0) {
      return var0.isEnabled();
   }

   private static ClanPlayerManager _jvm_bridge_44(ClansPlugin var0) {
      return var0.playerManager();
   }

   private static ClansPlugin _jvm_bridge_45() {
      return ClansPlugin.getInstance();
   }

   private static LangConfig _jvm_bridge_46(ClansPlugin var0) {
      return var0.lang();
   }

   private static String _jvm_bridge_47(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static String _jvm_bridge_48(Player var0, String var1) {
      return PlaceholderAPI.setPlaceholders(var0, var1);
   }

   private static Component _jvm_bridge_49(String var0) {
      return TextUtil.component(var0);
   }
}
