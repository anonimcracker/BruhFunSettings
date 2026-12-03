package t.me.bruhstudio.bruhfunsettings.travel;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import t.me.bruhstudio.bruhfunsettings.api.SettingsScope;

final class TravelLayout {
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
   private static String[] _c_d69357;
   private static byte[][] _b_c3a8a1;

   TravelLayout(TravelMenus var1) {
      this.owner = var1;
   }

   void draw(TravelScreen var1, Player var2, String var3, boolean var4, int var5) {
      this._native_api_33(var1, var2, var3, var4, var5);
   }

   private void main(TravelScreen var1, Player var2, boolean var3) {
      this._native_api_34(var1, var2, var3);
   }

   private void warps(TravelScreen var1, Player var2, boolean var3) {
      this._native_api_35(var1, var2, var3);
   }

   private void rtp(TravelScreen var1, Player var2, boolean var3) {
      this._native_api_36(var1, var2, var3);
   }

   private void targets(TravelScreen var1, Player var2, String var3, boolean var4, int var5) {
      this._native_api_37(var1, var2, var3, var4, var5);
   }

   private List<Integer> slots(String var1) {
      return this._native_api_38(var1);
   }

   private static Consumer _lambda_bridge_15(TravelLayout var0, String var1, Player var2, boolean var3) {
      switch ((2880 * 2881 & 1) != 0 ? -995665262 : -1753660226) {
         case -1753660226:
            return _jvm_bridge_47(var0, var1, var2, var3);
         case -995665262:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_16(TravelLayout var0, Player var1, String var2) {
      switch ((6829 * 6830 & 1) != 0 ? 1989579738 : 1646774701) {
         case 1646774701:
            return _jvm_bridge_48(var0, var1, var2);
         case 1989579738:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_17(TravelLayout var0, Player var1, TravelTargets.Target var2) {
      switch ((4563 * 4564 & 1) != 0 ? 439693296 : 1985584675) {
         case 439693296:
            throw null;
         case 1985584675:
            return _jvm_bridge_49(var0, var1, var2);
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_18(TravelLayout var0, boolean var1, Player var2, String var3, TravelTargets.Target var4, int var5) {
      switch ((1303 * 1304 & 1) != 0 ? -702330657 : 404565447) {
         case -702330657:
            throw null;
         case 404565447:
            return _jvm_bridge_50(var0, var1, var2, var3, var4, var5);
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_19() {
      return _jvm_bridge_51();
   }

   private static Consumer _lambda_bridge_20(TravelLayout var0, Player var1, boolean var2) {
      switch ((2778 * 2779 & 1) != 0 ? 2028002589 : 152155886) {
         case 152155886:
            return _jvm_bridge_52(var0, var1, var2);
         case 2028002589:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_21(TravelLayout var0, Player var1, String var2, boolean var3, int var4) {
      switch ((2031 * 2032 & 1) != 0 ? 553476057 : -753047295) {
         case -753047295:
            return _jvm_bridge_53(var0, var1, var2, var3, var4);
         case 553476057:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_22(TravelLayout var0, Player var1, String var2, boolean var3, int var4) {
      switch ((3376 * 3377 & 1) != 0 ? 2113346596 : 373290161) {
         case 373290161:
            return _jvm_bridge_54(var0, var1, var2, var3, var4);
         case 2113346596:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_23() {
      return _jvm_bridge_55();
   }

   private static Function _lambda_bridge_24() {
      return _jvm_bridge_56();
   }

   private static void _sec_feb9d4() {
   }

   static {
      _native_clinit_57();
   }

   private static String _str_501545(int var0, int var1) {
      String var2 = _c_d69357[var0];
      switch (var2 != null ? 1444694618 : -1412723956) {
         case -1412723956:
            byte[] var3 = _b_c3a8a1[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -76,
               -9,
               -8,
               92,
               -124,
               62,
               39,
               -114,
               56,
               -73,
               4,
               125,
               -79,
               90,
               -20,
               116,
               -13,
               54,
               31,
               -124,
               -43,
               -62,
               -23,
               69,
               -67,
               -61,
               16,
               41,
               -116,
               -118,
               -34,
               82
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1183026588 : 586008174) {
                  case 586008174:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_d69357[var0] = var7;
                     return var7;
                  case 1183026588:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-946842334) {
                        case -946842334:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 1444694618:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_c3a8a1[0] = new byte[]{-71, 6, -30, 109, -119};
      _b_c3a8a1[1] = new byte[]{-43, 115, -39, -13, -90};
      _b_c3a8a1[2] = new byte[]{-103, 70, -104, 79, -83};
      _b_c3a8a1[3] = new byte[]{-44, 79, 83, -87, -32, -55};
      _b_c3a8a1[4] = new byte[]{7, 11, 58, 22, 124};
      _b_c3a8a1[5] = new byte[]{-16, -12, -13, 102, -119, 44, 57};
      _b_c3a8a1[6] = new byte[]{-67, -42, -93, -37, -50, 29, 125, 0};
      _b_c3a8a1[7] = new byte[]{127, 30, 113, 32, 24};
      _b_c3a8a1[8] = new byte[]{-7, -70, 94, -99, -119};
      _b_c3a8a1[9] = new byte[]{26, -13, 24, -23};
      _b_c3a8a1[10] = new byte[]{65, -105, -61, 64, 115, 95, 21};
      _b_c3a8a1[11] = new byte[]{-104, 93, -126, -86, -85, -37};
      _b_c3a8a1[12] = new byte[]{1, 75, 127, 7};
      _b_c3a8a1[13] = new byte[]{-113, 75, 55, 101, -15, -117, -25, -83, 18, 30};
      _b_c3a8a1[14] = new byte[]{-59, -113, -19, -63, -18};
   }

   private static void _str_chunk_1() {
      _b_c3a8a1[15] = new byte[]{73, -83, -86, 35, 60, 110, 118, -32, -33, -5};
      _b_c3a8a1[16] = new byte[]{-63, 99, -111, -103, -28, -76, 2, 87, 83, 59, 126, -72};
      _b_c3a8a1[17] = new byte[]{7, 65, 64, -19, 110, -42, -110, 61, -43, 6, -83};
      _b_c3a8a1[18] = new byte[]{-58, 26, 18, 104, -22, -109, -50, -94, 64, 67};
      _b_c3a8a1[19] = new byte[]{9, -27, -12, -51, 99, 48, 107, 6, -56, -81, 11};
      _b_c3a8a1[20] = new byte[]{112, 36, -88, 58, 64, -86};
      _b_c3a8a1[21] = new byte[]{84, 117, 106, -102, 33, -13, -89, 71, -103, 35};
      _b_c3a8a1[22] = new byte[]{-3, 86, 38, -19, -44, -126, -23, 58};
      _b_c3a8a1[23] = new byte[]{59, -16, 5, 65};
      _b_c3a8a1[24] = new byte[]{-17, -67, -40, -77, -105};
      _b_c3a8a1[25] = new byte[]{-20, 111, -51};
      _b_c3a8a1[26] = new byte[]{78, -42, 71, 50};
      _b_c3a8a1[27] = new byte[]{72, -27, 56, -55, 59, 57, -20, 23, -117, -2, -55, -23, 23, 89};
      _b_c3a8a1[28] = new byte[]{-1, -31, -29, 36, -41, 44, 104, -10, 115, -76, 14, 11, -26, 68, -9, 28, -10, 39, 17, -4, -100, -64, -12, 49};
      _b_c3a8a1[29] = new byte[]{-68, 24, -78, -102, -49, -61, 123, 74, 109};
   }

   private static void _str_chunk_2() {
      _b_c3a8a1[30] = new byte[]{-96, -97, -100, -17, -33, 91, 64};
      _b_c3a8a1[31] = new byte[]{115, 72, 83, 74, 87};
      _b_c3a8a1[32] = new byte[]{32, 91, 28, -83, 16, -109};
   }

   private void _native_api_33(TravelScreen var1, Player var2, String var3, boolean var4, int var5) {
      switch ((907 * 908 & 1) != 0 ? 1682527041 : -712264181) {
         case -712264181:
            int var7;
            var7 = 491147978 ^ -491147979;
            label64:
            switch (var3.hashCode()) {
               case 113262:
                  switch (var3.equals(new String(new char[]{(char)('遜' ^ '逮'), (char)(12909 ^ 12825), (char)(18471 ^ 18519)})) ? -503233606 : -1749885624) {
                     case -1749885624:
                        break label64;
                     case -503233606:
                        var7 = (61002847 ^ -61002845) + ((61002847 & -61002845) << 1);
                        break label64;
                     default:
                        throw null;
                  }
               case 3343801:
                  switch (var3.equals(new String(new char[]{(char)(19025 ^ 19004), (char)('茫' ^ '荊'), (char)(25331 ^ 25242), (char)(4795 ^ 4821)}))
                     ? 198977146
                     : 2107718553) {
                     case 198977146:
                        var7 = (263127185 ^ -263127185) + ((263127185 & -263127185) << 1);
                        switch (-1118631888) {
                           case -1118631888:
                              break label64;
                           default:
                              throw null;
                        }
                     case 2107718553:
                        break label64;
                     default:
                        throw null;
                  }
               case 112901867:
                  switch (var3.equals(
                        new String(
                           new char[]{(char)(26637 ^ 26746), (char)('침' ^ '츉'), (char)('\ue016' ^ '\ue064'), (char)(13814 ^ 13702), (char)(13192 ^ 13307)}
                        )
                     )
                     ? 771397155
                     : 1417229876) {
                     case 771397155:
                        var7 = -1188061585 ^ -1188061586;
                        switch (-635686506) {
                           case -635686506:
                              break;
                           default:
                              throw null;
                        }
                     case 1417229876:
                        break;
                     default:
                        throw null;
                  }
            }

            switch (var7) {
               case 0:
                  _jvm_bridge_58(this, var1, var2, var4);
                  switch (-1936508181) {
                     case -1936508181:
                        return;
                     default:
                        throw null;
                  }
               case 1:
                  _jvm_bridge_59(this, var1, var2, var4);
                  switch (1898523394) {
                     case 1898523394:
                        return;
                     default:
                        throw null;
                  }
               case 2:
                  _jvm_bridge_60(this, var1, var2, var4);
                  switch (38086814) {
                     case 38086814:
                        return;
                     default:
                        throw null;
                  }
               default:
                  _jvm_bridge_61(this, var1, var2, var3, var4, var5);
                  return;
            }
         case 1682527041:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_34(TravelScreen var1, Player var2, boolean var3) {
      Iterator var4 = switch ((1448 * 1449 & 1) != 0 ? -1622377478 : -1716573157) {
         case -1716573157 -> List.of(
            new String(new char[]{(char)('쎶' ^ '쏕'), (char)(8067 ^ 8175), (char)('蘈' ^ '虩'), (char)('큛' ^ '퀵')}),
            new String(new char[]{(char)('췕' ^ '춽'), (char)(10408 ^ 10439), (char)(11653 ^ 11752), (char)(19474 ^ 19575), (char)('虗' ^ '蘤')}),
            new String(
               new char[]{(char)('질' ^ '즩'), (char)('蝕' ^ '蜹'), (char)('\udb59' ^ '\udb35'), (char)('\ud8c4' ^ '\ud8ad'), (char)('騍' ^ '驨'), (char)('髱' ^ '骂')}
            ),
            new String(new char[]{(char)(15136 ^ 15186), (char)('\ueba8' ^ '\uebdc'), (char)(7851 ^ 7899)}),
            new String(new char[]{(char)(9096 ^ 9215), (char)(17653 ^ 17556), (char)(31160 ^ 31178), (char)(20691 ^ 20643), (char)(29197 ^ 29310)}),
            _str_501545(0, 1602192236)
         )
         .iterator();
         case -1622377478 -> throw null;
         default -> throw null;
      };

      label44:
      while (true) {
         switch (var4.hasNext() ? -890220452 : -1944505040) {
            case -1944505040:
               return;
            case -890220452:
               String var5 = (String)var4.next();
               Iterator var6 = _jvm_bridge_62(this, _str_501545(1, -1052187380) + var5).iterator();

               while (true) {
                  switch (var6.hasNext() ? 762428096 : 1657831144) {
                     case 762428096:
                        int var7 = (Integer)var6.next();
                        _jvm_bridge_64(this.owner, var1, var2, var7, var5, Map.of(), _jvm_bridge_63(this, var5, var2, var3));
                        switch (704288429) {
                           case 704288429:
                              continue;
                           default:
                              throw null;
                        }
                     case 1657831144:
                        switch (-43714832) {
                           case -43714832:
                              continue label44;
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
   }

   private void _native_api_35(TravelScreen var1, Player var2, boolean var3) {
      Iterator var4 = switch ((2420 * 2421 & 1) != 0 ? 1376558401 : -1971503079) {
         case -1971503079 -> this.owner.config.scope.keys(_str_501545(2, 1662177370)).iterator();
         case 1376558401 -> throw null;
         default -> throw null;
      };

      label60:
      while (true) {
         switch (var4.hasNext() ? -426292314 : 1837319063) {
            case -426292314:
               String var5 = (String)var4.next();
               String var6 = this.owner.config.scope.string(_str_501545(3, -2049320681) + var5 + _str_501545(4, 665031325));
               String var7 = this.owner.config.scope.string(_str_501545(3, -2049320681) + var5 + _str_501545(5, 1214936938));
               String var8 = _str_501545(3, -2049320681) + var5 + _str_501545(6, -365673945);

               String var9 = switch (this.owner.config.scope.contains(var8) ? -2024550051 : -1844051024) {
                  case -2024550051 -> {
                     yield this.owner.config.scope.string(var8);
                     switch (-461369325) {
                        case -461369325:
                        default:
                           throw null;
                     }
                  }
                  case -1844051024 -> _str_501545(7, 217811132) + var7;
                  default -> throw null;
               };
               String var10 = this.owner.config.scope.string(_str_501545(3, -2049320681) + var5 + _str_501545(8, -1362811805));
               Iterator var11 = _jvm_bridge_65(this, _str_501545(3, -2049320681) + var5).iterator();

               while (true) {
                  switch (var11.hasNext() ? 795581732 : 896196615) {
                     case 795581732:
                        int var12 = (Integer)var11.next();
                        _jvm_bridge_67(this.owner, var1, var2, var12, var10, Map.of(_str_501545(9, -796039744), var6), _jvm_bridge_66(this, var2, var9));
                        switch (-1634482423) {
                           case -1634482423:
                              continue;
                           default:
                              throw null;
                        }
                     case 896196615:
                        switch (147105422) {
                           case 147105422:
                              continue label60;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
            case 1837319063:
               return;
            default:
               throw null;
         }
      }
   }

   private void _native_api_36(TravelScreen var1, Player var2, boolean var3) {
      Iterator var4 = switch ((8834 * 8835 & 1) != 0 ? 443084449 : -2127420355) {
         case -2127420355 -> _jvm_bridge_68(this.owner.config).iterator();
         case 443084449 -> throw null;
         default -> throw null;
      };

      label44:
      while (true) {
         switch (var4.hasNext() ? -1308930445 : -1649735391) {
            case -1649735391:
               return;
            case -1308930445:
               TravelTargets.Target var5 = (TravelTargets.Target)var4.next();
               SettingsScope var10000 = this.owner.config.scope;
               String var9 = _jvm_bridge_69(var5);
               String var6 = var10000.string(
                  new String(new char[]{(char)(32294 ^ 32340), (char)('\ue5bf' ^ '\ue5cb'), (char)('퀧' ^ '큗'), (char)('ꚨ' ^ 'Ꚇ')})
                     + var9
                     + new String(new char[]{(char)('몁' ^ '몯'), (char)('댏' ^ '덦'), (char)(5851 ^ 5816), (char)(9338 ^ 9237), (char)('\ua4ce' ^ '꒠')})
               );
               var9 = _jvm_bridge_70(var5);
               Iterator var7 = _jvm_bridge_71(
                     this, new String(new char[]{(char)('齏' ^ '鼽'), (char)(11337 ^ 11325), (char)(28429 ^ 28541), (char)('郩' ^ '郇')}) + var9
                  )
                  .iterator();

               while (true) {
                  switch (var7.hasNext() ? -1523538188 : 972383929) {
                     case -1523538188:
                        int var8 = (Integer)var7.next();
                        _jvm_bridge_76(
                           this.owner,
                           var1,
                           var2,
                           var8,
                           var6,
                           Map.of(
                              new String(new char[]{(char)('鴠' ^ '鵎'), (char)(25362 ^ 25459), (char)('벧' ^ '볊'), (char)(10689 ^ 10660)}),
                              _jvm_bridge_72(var5),
                              new String(
                                 new char[]{(char)('\ue402' ^ '\ue472'), (char)('볳' ^ '벁'), (char)('葑' ^ '萸'), (char)('襀' ^ '褣'), (char)(26123 ^ 26222)}
                              ),
                              _jvm_bridge_73(var5),
                              _str_501545(10, 1901465494),
                              _jvm_bridge_74(var5)
                           ),
                           _jvm_bridge_75(this, var2, var5)
                        );
                        switch (-1646935104) {
                           case -1646935104:
                              continue;
                           default:
                              throw null;
                        }
                     case 972383929:
                        switch (1019805378) {
                           case 1019805378:
                              continue label44;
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
   }

   private void _native_api_37(TravelScreen var1, Player var2, String var3, boolean var4, int var5) {
      switch ((393 * 394 & 1) != 0 ? 1532189470 : -1404218091) {
         case -1404218091:
            List var6 = _jvm_bridge_77(var2, var3);
            List var7 = _jvm_bridge_78(this, _str_501545(11, -1826763940) + var3);
            int var8 = var7.size();
            int var9 = Math.max(
               -1736609312 ^ -1736609312,
               Math.min(var5, Math.max((52075668 ^ -52075668) + ((52075668 & -52075668) << 1), (var6.size() - (-1950227142 ^ -1950227141)) / var8))
            );
            int var10 = var9 * var8;

            while (true) {
               switch (var10 < Math.min(var6.size(), (var9 + (-183446309 ^ -183446310)) * var8) ? -559107909 : -1041175879) {
                  case -1041175879:
                     switch (var6.isEmpty() ? 1376201363 : -1729635861) {
                        case 1376201363:
                           switch (this.owner.config.scope.flag(_str_501545(11, -1826763940) + var3 + _str_501545(17, -556743267)) ? -309454246 : -1549900174) {
                              case -1549900174:
                                 break;
                              case -309454246:
                                 _jvm_bridge_83(
                                    this.owner,
                                    var1,
                                    var2,
                                    this.owner.config.scope.integer(_str_501545(18, 1083867159)),
                                    this.owner.config.scope.string(_str_501545(11, -1826763940) + var3 + _str_501545(19, -513706093)),
                                    Map.of(),
                                    _jvm_bridge_82()
                                 );
                                 break;
                              default:
                                 throw null;
                           }
                        case -1729635861:
                           var10 = this.owner.config.scope.integer(_str_501545(20, 53131959) + var3) - (-198512495 + 198512504);
                           int var15 = this.owner.config.scope.integer(_str_501545(11, -1826763940) + var3 + _str_501545(21, -1510743858));
                           _jvm_bridge_85(var1, var15, _jvm_bridge_84(this, var2, var4));
                           switch (var9 > 0 ? -603456009 : -1544103859) {
                              case -603456009:
                                 _jvm_bridge_87(
                                    this.owner,
                                    var1,
                                    var2,
                                    var10 + (-2035702434 ^ -2035702435),
                                    _str_501545(22, -943992007),
                                    Map.of(),
                                    _jvm_bridge_86(this, var2, var3, var4, var9)
                                 );
                              case -1544103859:
                                 switch ((var9 + (643908946 ^ 643908947)) * var8 < var6.size() ? 648117366 : 1023086065) {
                                    case 648117366:
                                       _jvm_bridge_89(
                                          this.owner,
                                          var1,
                                          var2,
                                          var10 + -138236378 + 138236383,
                                          _str_501545(23, 1770349281),
                                          Map.of(),
                                          _jvm_bridge_88(this, var2, var3, var4, var9)
                                       );
                                    case 1023086065:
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
                  case -559107909:
                     TravelTargets.Target var11 = (TravelTargets.Target)var6.get(var10);

                     String var10000_1 = switch (var3.equals(_str_501545(12, 904319190)) ? -88881759 : 1352744056) {
                        case -88881759 -> {
                           yield _str_501545(13, 1471074392);
                           switch (1458542339) {
                              case 1458542339:
                              default:
                                 throw null;
                           }
                        }
                        case 1352744056 -> {
                           switch (var3.equals(_str_501545(14, -126347495)) ? 1262339181 : 1119345386) {
                              case 1119345386:
                                 yield _str_501545(16, -1140262907);
                              case 1262339181:
                                 yield _str_501545(15, 440350101);
                                 switch (-1012450040) {
                                    case -1012450040:
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        }
                        default -> throw null;
                     };

                     Object var12 = var10000;
                     _jvm_bridge_81(
                        this.owner,
                        var1,
                        var2,
                        (Integer)var7.get(var10 % var8),
                        (String)var12,
                        Map.of(_str_501545(9, -796039744), _jvm_bridge_79(var11)),
                        _jvm_bridge_80(this, var4, var2, var3, var11, var9)
                     );
                     var10++;
                     switch (539674495) {
                        case 539674495:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 1532189470:
            throw null;
         default:
            throw null;
      }
   }

   private List<Integer> _native_api_38(String var1) {
      switch ((7715 * 7716 & 1) != 0 ? 718255447 : -589381215) {
         case -589381215:
            return Arrays.stream(
                  this.owner
                     .config
                     .scope
                     .string(
                        var1
                           + new String(
                              new char[]{
                                 (char)(4909 ^ 4867), (char)('뵻' ^ '봈'), (char)('셒' ^ '섾'), (char)(10437 ^ 10410), (char)(9144 ^ 9164), (char)(12741 ^ 12726)
                              }
                           )
                     )
                     .split(new String(new char[]{(char)(31762 ^ 31806)}))
               )
               .map(_jvm_bridge_90())
               .<Integer>map(_jvm_bridge_91())
               .toList();
         case 718255447:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_39(Player var1, String var2, boolean var3, int var4, ClickType var5) {
      switch ((8120 * 8121 & 1) != 0 ? 1044426523 : -1775379363) {
         case -1775379363:
            _jvm_bridge_92(this.owner, var1, var2, var3, var4 + (133740773 ^ -133740772) + ((133740773 & -133740772) << 1));
            return;
         case 1044426523:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_40(Player var1, String var2, boolean var3, int var4, ClickType var5) {
      switch ((6152 * 6153 & 1) != 0 ? -1676576187 : 426881986) {
         case -1676576187:
            throw null;
         case 426881986:
            _jvm_bridge_93(this.owner, var1, var2, var3, var4 - (-219100486 + 219100487));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_41(Player var1, boolean var2, ClickType var3) {
      switch ((1162 * 1163 & 1) != 0 ? -520335059 : -944041661) {
         case -944041661:
            _jvm_bridge_94(
               this.owner,
               var1,
               new String(new char[]{(char)('ꁝ' ^ 'ꀰ'), (char)('\ue2dc' ^ '\ue2bd'), (char)(16190 ^ 16215), (char)(10008 ^ 10102)}),
               var2,
               1124951935 ^ 1124951935
            );
            return;
         case -520335059:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_42(ClickType var0) {
   }

   private void _native_api_43(boolean var1, Player var2, String var3, TravelTargets.Target var4, int var5, ClickType var6) {
      switch ((5623 * 5624 & 1) != 0 ? 1363728660 : -719120709) {
         case -719120709:
            label118:
            switch (var1 ? -1105035714 : 329199925) {
               case -1105035714:
                  switch (_jvm_bridge_95(var2, new String(new char[]{(char)(5848 ^ 5804), (char)('跏' ^ '趿')})) ? -959651165 : 835568745) {
                     case -959651165:
                        break;
                     case 835568745:
                        return;
                     default:
                        throw null;
                  }
               case 329199925:
                  switch (var3.equals(
                        new String(
                           new char[]{
                              (char)(29625 ^ 29656),
                              (char)(15571 ^ 15551),
                              (char)('\ueabf' ^ '\uead3'),
                              (char)(21182 ^ 21207),
                              (char)(12595 ^ 12630),
                              (char)(8872 ^ 8923)
                           }
                        )
                     )
                     ? -322033605
                     : -849400499) {
                     case -322033605:
                        Player var7 = Bukkit.getPlayerExact(_jvm_bridge_96(var4));
                        label105:
                        switch (var7 != null ? -219118825 : -1787697316) {
                           case -1787697316:
                              break label118;
                           case -219118825:
                              switch (var2.canSee(var7) ? 2139174871 : 1376853939) {
                                 case 1376853939:
                                    break label118;
                                 case 2139174871:
                                    switch (!_jvm_bridge_97(var2, var7) ? -163849791 : 335154223) {
                                       case -163849791:
                                          break label118;
                                       case 335154223:
                                          break label105;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case -849400499:
                        String var10 = switch (var3.equals(
                              new String(new char[]{(char)('뚴' ^ '뛗'), (char)('\ue38e' ^ '\ue3e2'), (char)('非' ^ '霿'), (char)('뚥' ^ '뛋')})
                           )
                           ? -114643521
                           : -2046975441) {
                           case -2046975441 -> {
                              switch (var3.equals(
                                    new String(new char[]{(char)(30377 ^ 30401), (char)('隺' ^ '雕'), (char)('밷' ^ '뱚'), (char)('꒠' ^ '꓅'), (char)('뻢' ^ '뺑')})
                                 )
                                 ? -663359557
                                 : -1186318573) {
                                 case -1186318573:
                                    switch (var1 ? 261816712 : -189999310) {
                                       case -189999310:
                                          yield _str_501545(26, 1323192718);
                                       case 261816712:
                                          yield _str_501545(25, 739633196);
                                          switch (981570885) {
                                             case 981570885:
                                             default:
                                                throw null;
                                          }
                                       default:
                                          throw null;
                                    }
                                 case -663359557:
                                    yield _str_501545(24, -1974655693);
                                    switch (-1550852585) {
                                       case -1550852585:
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           }
                           case -114643521 -> {
                              yield new String(
                                 new char[]{
                                    (char)(22197 ^ 22230),
                                    (char)('\ue670' ^ '\ue61c'),
                                    (char)('襪' ^ '褋'),
                                    (char)(5316 ^ 5290),
                                    (char)(31646 ^ 31678),
                                    (char)(23195 ^ 23283),
                                    (char)(28074 ^ 28101),
                                    (char)('돶' ^ '뎛'),
                                    (char)(20815 ^ 20778),
                                    (char)(31140 ^ 31108)
                                 }
                              );
                              switch (-705932709) {
                                 case -705932709:
                                 default:
                                    throw null;
                              }
                           }
                           default -> throw null;
                        };
                        TravelCommands var11 = this.owner.commands;
                        String var9 = _jvm_bridge_99(var4);
                        _jvm_bridge_100(var11, var2, var10 + var9);
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }

            _jvm_bridge_98(this.owner, var2, var3, var1, var5);
            return;
         case 1363728660:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_44(Player var1, TravelTargets.Target var2, ClickType var3) {
      switch ((8318 * 8319 & 1) != 0 ? 246522708 : -280239946) {
         case -280239946:
            TravelCommands var10000 = this.owner.commands;
            String var4 = _jvm_bridge_101(var2);
            _jvm_bridge_102(var10000, var1, new String(new char[]{(char)('\ue357' ^ '\ue325'), (char)('鹁' ^ '鸵'), (char)('酒' ^ '鄢'), (char)('ꭁ' ^ 'ꭡ')}) + var4);
            return;
         case 246522708:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_45(Player var1, String var2, ClickType var3) {
      switch ((3226 * 3227 & 1) != 0 ? -1253724319 : -491966967) {
         case -1253724319:
            throw null;
         case -491966967:
            _jvm_bridge_103(this.owner.commands, var1, var2);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_46(String var1, Player var2, boolean var3, ClickType var4) {
      switch ((9678 * 9679 & 1) != 0 ? -1177981920 : -407040490) {
         case -1177981920:
            throw null;
         case -407040490:
            switch (var1.equals(
                  new String(
                     new char[]{
                        (char)('\ue8e5' ^ '\ue884'), (char)('\udda1' ^ '\uddd3'), (char)('\ue76e' ^ '\ue70b'), (char)(31545 ^ 31575), (char)(7973 ^ 8004)
                     }
                  )
               )
               ? 635592310
               : 1380164081) {
               case 635592310:
                  _jvm_bridge_104(
                     this.owner.commands,
                     var2,
                     this.owner
                        .config
                        .scope
                        .string(
                           new String(
                              new char[]{
                                 (char)(16538 ^ 16635),
                                 (char)(22572 ^ 22622),
                                 (char)('ꎇ' ^ 'ꏢ'),
                                 (char)('ꯏ' ^ 'ꮡ'),
                                 (char)('궜' ^ '귽'),
                                 (char)(29287 ^ 29258),
                                 (char)('꽴' ^ '꼗'),
                                 (char)(30510 ^ 30529),
                                 (char)(29113 ^ 29140),
                                 (char)('퓨' ^ '풅'),
                                 (char)('꧊' ^ 'ꦫ'),
                                 (char)(16578 ^ 16556),
                                 (char)('쟇' ^ '잣')
                              }
                           )
                        )
                  );
                  switch (453269116) {
                     case 453269116:
                        return;
                     default:
                        throw null;
                  }
               case 1380164081:
                  _jvm_bridge_105(
                     this.owner,
                     var2,
                     switch (var1.equals(
                           new String(
                              new char[]{
                                 (char)(21664 ^ 21697),
                                 (char)(19387 ^ 19415),
                                 (char)('죲' ^ '좞'),
                                 (char)('퀲' ^ '큛'),
                                 (char)('빣' ^ '븆'),
                                 (char)('\ue6f9' ^ '\ue68a')
                              }
                           )
                        )
                        ? -470946996
                        : -1543987743) {
                        case -470946996 -> {
                           switch (var4 == ClickType.RIGHT ? 1551509920 : -997773066) {
                              case -997773066:
                                 break;
                              case 1551509920:
                                 yield new String(
                                    new char[]{
                                       (char)(22047 ^ 22127),
                                       (char)(27525 ^ 27625),
                                       (char)('\ue250' ^ '\ue231'),
                                       (char)('\ue4f3' ^ '\ue48a'),
                                       (char)(30842 ^ 30751),
                                       (char)(31087 ^ 31005),
                                       (char)(10637 ^ 10750)
                                    }
                                 );
                                 switch (245573750) {
                                    case 245573750:
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        }
                        case -1543987743 -> var1;
                        default -> throw null;
                     },
                     var3,
                     -216096266 ^ -216096266
                  );
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static Consumer _jvm_bridge_47(TravelLayout var0, String var1, Player var2, boolean var3) {
      return var4 -> this._native_api_46(var1, var2, var3, var4);
   }

   private static Consumer _jvm_bridge_48(TravelLayout var0, Player var1, String var2) {
      return var3 -> this._native_api_45(var1, var2, var3);
   }

   private static Consumer _jvm_bridge_49(TravelLayout var0, Player var1, TravelTargets.Target var2) {
      return var3 -> this._native_api_44(var1, var2, var3);
   }

   private static Consumer _jvm_bridge_50(TravelLayout var0, boolean var1, Player var2, String var3, TravelTargets.Target var4, int var5) {
      return var6 -> this._native_api_43(var1, var2, var3, var4, var5, var6);
   }

   private static Consumer _jvm_bridge_51() {
      return var0 -> _native_api_42(var0);
   }

   private static Consumer _jvm_bridge_52(TravelLayout var0, Player var1, boolean var2) {
      return var3 -> this._native_api_41(var1, var2, var3);
   }

   private static Consumer _jvm_bridge_53(TravelLayout var0, Player var1, String var2, boolean var3, int var4) {
      return var5 -> this._native_api_40(var1, var2, var3, var4, var5);
   }

   private static Consumer _jvm_bridge_54(TravelLayout var0, Player var1, String var2, boolean var3, int var4) {
      return var5 -> this._native_api_39(var1, var2, var3, var4, var5);
   }

   private static Function _jvm_bridge_55() {
      return String::strip;
   }

   private static Function _jvm_bridge_56() {
      return Integer::valueOf;
   }

   private static void _native_clinit_57() {
      _c_d69357 = new String[33];
      _b_c3a8a1 = new byte[33][];
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _sec_feb9d4();
   }

   private static void _jvm_bridge_58(TravelLayout var0, TravelScreen var1, Player var2, boolean var3) {
      var0.main(var1, var2, var3);
   }

   private static void _jvm_bridge_59(TravelLayout var0, TravelScreen var1, Player var2, boolean var3) {
      var0.warps(var1, var2, var3);
   }

   private static void _jvm_bridge_60(TravelLayout var0, TravelScreen var1, Player var2, boolean var3) {
      var0.rtp(var1, var2, var3);
   }

   private static void _jvm_bridge_61(TravelLayout var0, TravelScreen var1, Player var2, String var3, boolean var4, int var5) {
      var0.targets(var1, var2, var3, var4, var5);
   }

   private static List _jvm_bridge_62(TravelLayout var0, String var1) {
      return var0.slots(var1);
   }

   private static Consumer _jvm_bridge_63(TravelLayout var0, String var1, Player var2, boolean var3) {
      return _lambda_bridge_15(var0, var1, var2, var3);
   }

   private static void _jvm_bridge_64(TravelMenus var0, TravelScreen var1, Player var2, int var3, String var4, Map var5, Consumer var6) {
      var0.button(var1, var2, var3, var4, var5, var6);
   }

   private static List _jvm_bridge_65(TravelLayout var0, String var1) {
      return var0.slots(var1);
   }

   private static Consumer _jvm_bridge_66(TravelLayout var0, Player var1, String var2) {
      return _lambda_bridge_16(var0, var1, var2);
   }

   private static void _jvm_bridge_67(TravelMenus var0, TravelScreen var1, Player var2, int var3, String var4, Map var5, Consumer var6) {
      var0.button(var1, var2, var3, var4, var5, var6);
   }

   private static List _jvm_bridge_68(TravelConfig var0) {
      return TravelTargets.rtp(var0);
   }

   private static String _jvm_bridge_69(TravelTargets.Target var0) {
      return var0.value();
   }

   private static String _jvm_bridge_70(TravelTargets.Target var0) {
      return var0.value();
   }

   private static List _jvm_bridge_71(TravelLayout var0, String var1) {
      return var0.slots(var1);
   }

   private static String _jvm_bridge_72(TravelTargets.Target var0) {
      return var0.name();
   }

   private static String _jvm_bridge_73(TravelTargets.Target var0) {
      return var0.price();
   }

   private static String _jvm_bridge_74(TravelTargets.Target var0) {
      return var0.value();
   }

   private static Consumer _jvm_bridge_75(TravelLayout var0, Player var1, TravelTargets.Target var2) {
      return _lambda_bridge_17(var0, var1, var2);
   }

   private static void _jvm_bridge_76(TravelMenus var0, TravelScreen var1, Player var2, int var3, String var4, Map var5, Consumer var6) {
      var0.button(var1, var2, var3, var4, var5, var6);
   }

   private static List _jvm_bridge_77(Player var0, String var1) {
      return TravelTargets.list(var0, var1);
   }

   private static List _jvm_bridge_78(TravelLayout var0, String var1) {
      return var0.slots(var1);
   }

   private static String _jvm_bridge_79(TravelTargets.Target var0) {
      return var0.name();
   }

   private static Consumer _jvm_bridge_80(TravelLayout var0, boolean var1, Player var2, String var3, TravelTargets.Target var4, int var5) {
      return _lambda_bridge_18(var0, var1, var2, var3, var4, var5);
   }

   private static void _jvm_bridge_81(TravelMenus var0, TravelScreen var1, Player var2, int var3, String var4, Map var5, Consumer var6) {
      var0.button(var1, var2, var3, var4, var5, var6);
   }

   private static Consumer _jvm_bridge_82() {
      return _lambda_bridge_19();
   }

   private static void _jvm_bridge_83(TravelMenus var0, TravelScreen var1, Player var2, int var3, String var4, Map var5, Consumer var6) {
      var0.button(var1, var2, var3, var4, var5, var6);
   }

   private static Consumer _jvm_bridge_84(TravelLayout var0, Player var1, boolean var2) {
      return _lambda_bridge_20(var0, var1, var2);
   }

   private static void _jvm_bridge_85(TravelScreen var0, int var1, Consumer var2) {
      var0.action(var1, var2);
   }

   private static Consumer _jvm_bridge_86(TravelLayout var0, Player var1, String var2, boolean var3, int var4) {
      return _lambda_bridge_21(var0, var1, var2, var3, var4);
   }

   private static void _jvm_bridge_87(TravelMenus var0, TravelScreen var1, Player var2, int var3, String var4, Map var5, Consumer var6) {
      var0.button(var1, var2, var3, var4, var5, var6);
   }

   private static Consumer _jvm_bridge_88(TravelLayout var0, Player var1, String var2, boolean var3, int var4) {
      return _lambda_bridge_22(var0, var1, var2, var3, var4);
   }

   private static void _jvm_bridge_89(TravelMenus var0, TravelScreen var1, Player var2, int var3, String var4, Map var5, Consumer var6) {
      var0.button(var1, var2, var3, var4, var5, var6);
   }

   private static Function _jvm_bridge_90() {
      return _lambda_bridge_23();
   }

   private static Function _jvm_bridge_91() {
      return _lambda_bridge_24();
   }

   private static void _jvm_bridge_92(TravelMenus var0, Player var1, String var2, boolean var3, int var4) {
      var0.open(var1, var2, var3, var4);
   }

   private static void _jvm_bridge_93(TravelMenus var0, Player var1, String var2, boolean var3, int var4) {
      var0.open(var1, var2, var3, var4);
   }

   private static void _jvm_bridge_94(TravelMenus var0, Player var1, String var2, boolean var3, int var4) {
      var0.open(var1, var2, var3, var4);
   }

   private static boolean _jvm_bridge_95(Player var0, String var1) {
      return TravelTargets.permission(var0, var1);
   }

   private static String _jvm_bridge_96(TravelTargets.Target var0) {
      return var0.value();
   }

   private static boolean _jvm_bridge_97(Player var0, Player var1) {
      return TravelTargets.sameClan(var0, var1);
   }

   private static void _jvm_bridge_98(TravelMenus var0, Player var1, String var2, boolean var3, int var4) {
      var0.open(var1, var2, var3, var4);
   }

   private static String _jvm_bridge_99(TravelTargets.Target var0) {
      return var0.value();
   }

   private static void _jvm_bridge_100(TravelCommands var0, Player var1, String var2) {
      var0.dispatch(var1, var2);
   }

   private static String _jvm_bridge_101(TravelTargets.Target var0) {
      return var0.value();
   }

   private static void _jvm_bridge_102(TravelCommands var0, Player var1, String var2) {
      var0.dispatch(var1, var2);
   }

   private static void _jvm_bridge_103(TravelCommands var0, Player var1, String var2) {
      var0.dispatch(var1, var2);
   }

   private static void _jvm_bridge_104(TravelCommands var0, Player var1, String var2) {
      var0.dispatch(var1, var2);
   }

   private static void _jvm_bridge_105(TravelMenus var0, Player var1, String var2, boolean var3, int var4) {
      var0.open(var1, var2, var3, var4);
   }
}
