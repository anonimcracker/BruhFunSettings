package t.me.bruhstudio.bruhfunsettings.boot;

import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.UUID;
import java.util.function.ObjIntConsumer;
import java.util.function.ToIntFunction;
import org.bukkit.entity.Player;
import t.me.bruhstudio.bruhfunsettings.config.list.Settings;
import t.me.bruhstudio.bruhfunsettings.hook.list.EssentialsHook;
import t.me.bruhstudio.bruhfunsettings.hook.list.EventsHook;
import t.me.bruhstudio.bruhfunsettings.model.ChattyNodes;
import t.me.bruhstudio.bruhfunsettings.model.ScopeNodes;
import t.me.bruhstudio.bruhfunsettings.setting.BindingBook;
import t.me.bruhstudio.bruhfunsettings.setting.PermissionWriter;
import t.me.bruhstudio.bruhfunsettings.setting.SettingBinding;
import t.me.bruhstudio.bruhfunsettings.setting.list.AnimationBinding;
import t.me.bruhstudio.bruhfunsettings.setting.list.ClanScopeBinding;
import t.me.bruhstudio.bruhfunsettings.setting.list.DecorationsBinding;
import t.me.bruhstudio.bruhfunsettings.setting.list.DelegateBinding;
import t.me.bruhstudio.bruhfunsettings.setting.list.DuelRequestsBinding;
import t.me.bruhstudio.bruhfunsettings.storage.PlayerPreferenceStore;
import t.me.bruhstudio.bruhfunsettings.storage.SettingsStore;

public final class BindingWiring {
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
   private static final int OFF = 0;
   private static final int ON = 1;
   private static String[] _c_f206c5;
   private static byte[][] _b_b66b31;

   public static void wire(
      BindingBook var0, PermissionWriter var1, Settings var2, SettingsStore var3, EssentialsHook var4, EventsHook var5, PlayerPreferenceStore var6
   ) {
      _native_api_56(var0, var1, var2, var3, var4, var5, var6);
   }

   private static void essentials(BindingBook var0, PermissionWriter var1, Settings var2, EssentialsHook var3) {
      _native_api_57(var0, var1, var2, var3);
   }

   private static void events(BindingBook var0, EventsHook var1) {
      _native_api_58(var0, var1);
   }

   private BindingWiring() {
      throw new UnsupportedOperationException(_str_46ef56(8, -1454876839));
   }

   private static ToIntFunction _lambda_bridge_26(PlayerPreferenceStore var0) {
      return _jvm_bridge_81(var0);
   }

   private static ObjIntConsumer _lambda_bridge_27(PlayerPreferenceStore var0) {
      return _jvm_bridge_82(var0);
   }

   private static ToIntFunction _lambda_bridge_28(EssentialsHook var0) {
      return _jvm_bridge_83(var0);
   }

   private static ObjIntConsumer _lambda_bridge_29(EssentialsHook var0) {
      return _jvm_bridge_84(var0);
   }

   private static ToIntFunction _lambda_bridge_30(EssentialsHook var0) {
      return _jvm_bridge_85(var0);
   }

   private static ObjIntConsumer _lambda_bridge_31(EssentialsHook var0) {
      return _jvm_bridge_86(var0);
   }

   private static ToIntFunction _lambda_bridge_32(EssentialsHook var0) {
      return _jvm_bridge_87(var0);
   }

   private static ObjIntConsumer _lambda_bridge_33(EssentialsHook var0) {
      return _jvm_bridge_88(var0);
   }

   private static ToIntFunction _lambda_bridge_34(EssentialsHook var0) {
      return _jvm_bridge_89(var0);
   }

   private static ObjIntConsumer _lambda_bridge_35(EssentialsHook var0) {
      return _jvm_bridge_90(var0);
   }

   private static ToIntFunction _lambda_bridge_36(EssentialsHook var0) {
      return _jvm_bridge_91(var0);
   }

   private static ObjIntConsumer _lambda_bridge_37(EssentialsHook var0) {
      return _jvm_bridge_92(var0);
   }

   private static ToIntFunction _lambda_bridge_38(EssentialsHook var0) {
      return _jvm_bridge_93(var0);
   }

   private static ObjIntConsumer _lambda_bridge_39(EssentialsHook var0) {
      return _jvm_bridge_94(var0);
   }

   private static ToIntFunction _lambda_bridge_40(EssentialsHook var0) {
      return _jvm_bridge_95(var0);
   }

   private static ObjIntConsumer _lambda_bridge_41(EssentialsHook var0) {
      return _jvm_bridge_96(var0);
   }

   private static ToIntFunction _lambda_bridge_42(EventsHook var0) {
      return _jvm_bridge_97(var0);
   }

   private static ObjIntConsumer _lambda_bridge_43(EventsHook var0) {
      return _jvm_bridge_98(var0);
   }

   private static ToIntFunction _lambda_bridge_44(EventsHook var0) {
      return _jvm_bridge_99(var0);
   }

   private static ObjIntConsumer _lambda_bridge_45(EventsHook var0) {
      return _jvm_bridge_100(var0);
   }

   private static ToIntFunction _lambda_bridge_46(EventsHook var0) {
      return _jvm_bridge_101(var0);
   }

   private static ObjIntConsumer _lambda_bridge_47(EventsHook var0) {
      return _jvm_bridge_102(var0);
   }

   private static ToIntFunction _lambda_bridge_48(EventsHook var0) {
      return _jvm_bridge_103(var0);
   }

   private static ObjIntConsumer _lambda_bridge_49(EventsHook var0) {
      return _jvm_bridge_104(var0);
   }

   private static void _sec_43693f() {
   }

   static {
      _native_clinit_105();
   }

   private static String _str_46ef56(int var0, int var1) {
      String var2 = _c_f206c5[var0];
      switch (var2 != null ? -1966605841 : -192450355) {
         case -1966605841:
            return var2;
         case -192450355:
            byte[] var3 = _b_b66b31[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               88, 49, 39, 37, 56, -86, -99, -110, -20, 76, 37, 93, -105, -109, -93, 39, 74, -15, -15, 86, 60, 7, 77, -93, -44, -6, 69, 50, 13, -113, 65, -85
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1560626955 : -1225392367) {
                  case -1225392367:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_f206c5[var0] = var7;
                     return var7;
                  case 1560626955:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1132375002) {
                        case 1132375002:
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
      _b_b66b31[0] = new byte[]{126, 71, -74, 17, 9, -10, 27, -81, -33, 58, -76, 118, -95, -29};
      _b_b66b31[1] = new byte[]{-21, 73, -111, -122, -128, -43, 49, 53, 86, 52, -65, -17, 49, -57, 20, -124, -19, -113, 81, -29, -98, 127};
      _b_b66b31[2] = new byte[]{-12, 121, -54, 36, -97, -27, 106, -105, 73, 4, -28, 73, 63, -47};
      _b_b66b31[3] = new byte[]{-60, -83, 29, -41, -78, 10, -91, 99, 100};
      _b_b66b31[4] = new byte[]{32, 96, 102, 117, 86, -57, -57, -62};
      _b_b66b31[5] = new byte[]{-125, 34, -81, 26, -11, -123, 10, -68, 61};
      _b_b66b31[6] = new byte[]{86, 30, -19, -96, 50, -126, 76, 26, -10, 116, -12, -60, -120, -111, 111, -65, 75, -63, 33, -43, 53, 62, -83, 35, -53, -64};
      _b_b66b31[7] = new byte[]{47, 76, 42, 70, 75, -48, -117, -4, -113, 38, 51, 34, -15, -61, -88, 73, 45, -120, -20, 47, 118, 101, 70, -49};
      _b_b66b31[8] = new byte[]{
         85,
         14,
         6,
         -1,
         65,
         -108,
         -90,
         27,
         -44,
         59,
         24,
         -128,
         -89,
         -88,
         -126,
         -6,
         106,
         -122,
         -38,
         -109,
         4,
         35,
         118,
         42,
         -20,
         -61,
         105,
         -69,
         55,
         -71,
         103,
         108,
         110,
         18,
         79,
         -18,
         4,
         -35,
         -68,
         85,
         -58,
         111,
         12,
         -102,
         -70,
         -83,
         -118,
         -6,
         118,
         -62
      };
      _b_b66b31[9] = new byte[]{-86, 61, 65, -105, -119, -77, -16, 44, 81, 27, 78, -18, 63, -114};
      _b_b66b31[10] = new byte[]{-72, 22, -118, 58, -64, -119, 100, -115, 12, 126, -103, 76, 107, -68, 14, 40, -28, -47, 73, 73, -34, 52, -26, -80};
      _b_b66b31[11] = new byte[]{-15, -68, -57, -60, -46, 53, 107, 113, 24};
      _b_b66b31[12] = new byte[]{-48, -73, 41, 114, -1, 33, -112};
      _b_b66b31[13] = new byte[]{103, 74, 103, 20, 19};
      _b_b66b31[14] = new byte[]{-51, -64, -88, -78, -83, 90};
   }

   private static void _native_api_56(
      BindingBook var0, PermissionWriter var1, Settings var2, SettingsStore var3, EssentialsHook var4, EventsHook var5, PlayerPreferenceStore var6
   ) {
      switch ((5939 * 5940 & 1) != 0 ? -1334170333 : -331787552) {
         case -1334170333:
            throw null;
         case -331787552:
            switch (_jvm_bridge_106(var4) ? 1999842211 : 1497108271) {
               case 1999842211:
                  _jvm_bridge_107(var0, var1, var2, var4);
               case 1497108271:
                  _jvm_bridge_108(var0, var5);
                  String var10001 = new String(
                     new char[]{
                        (char)(26644 ^ 26724),
                        (char)(24688 ^ 24604),
                        (char)(10142 ^ 10239),
                        (char)(15830 ^ 15791),
                        (char)(16518 ^ 16611),
                        (char)('魍' ^ '鬿'),
                        (char)('튀' ^ '틟'),
                        (char)(15715 ^ 15639),
                        (char)('遰' ^ '逘'),
                        (char)(31781 ^ 31808),
                        (char)('\uead9' ^ '\ueab4'),
                        (char)('舰' ^ '艕')
                     }
                  );
                  Objects.requireNonNull(var6);
                  ToIntFunction var10004 = _jvm_bridge_109(var6);
                  Objects.requireNonNull(var6);
                  _jvm_bridge_111(var0, var10001, new DelegateBinding(var10004, _jvm_bridge_110(var6)));
                  _jvm_bridge_113(
                     var0,
                     new String(
                        new char[]{
                           (char)('협' ^ '홲'),
                           (char)(15681 ^ 15657),
                           (char)(18191 ^ 18286),
                           (char)(28438 ^ 28514),
                           (char)('쥟' ^ '줫'),
                           (char)('슢' ^ '싛'),
                           (char)('턇' ^ '텘'),
                           (char)('큄' ^ '퀧'),
                           (char)('\ue35a' ^ '\ue335'),
                           (char)('腎' ^ '脢'),
                           (char)(13023 ^ 12976),
                           (char)(16459 ^ 16441),
                           (char)('\ue446' ^ '\ue435')
                        }
                     ),
                     new DecorationsBinding(var1, _jvm_bridge_112(var2))
                  );
                  _jvm_bridge_114(
                     var0,
                     new String(
                        new char[]{
                           (char)('许' ^ '试'),
                           (char)(13618 ^ 13655),
                           (char)('\ue6c2' ^ '\ue6ac'),
                           (char)('ꎻ' ^ 'ꏎ'),
                           (char)('鯉' ^ '鮖'),
                           (char)('\ue470' ^ '\ue411'),
                           (char)(6682 ^ 6772),
                           (char)(31381 ^ 31484),
                           (char)('럒' ^ '랿'),
                           (char)('\ueb45' ^ '\ueb24'),
                           (char)('썳' ^ '쌇'),
                           (char)('ꁍ' ^ 'ꀤ'),
                           (char)('꼚' ^ '꽵'),
                           (char)('걤' ^ '갊'),
                           (char)(16092 ^ 16047)
                        }
                     ),
                     new AnimationBinding(var3)
                  );
                  _jvm_bridge_115(var0, _str_46ef56(0, 1492386626), new DuelRequestsBinding());
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static void _native_api_57(BindingBook var0, PermissionWriter var1, Settings var2, EssentialsHook var3) {
      switch ((5757 * 5758 & 1) != 0 ? 1200757087 : 1462420198) {
         case 1200757087:
            throw null;
         case 1462420198:
            _jvm_bridge_118(
               var0,
               new String(
                  new char[]{
                     (char)(10824 ^ 10797),
                     (char)('\uef0a' ^ '\uef79'),
                     (char)(8467 ^ 8544),
                     (char)('豰' ^ '谕'),
                     (char)(31725 ^ 31619),
                     (char)(28292 ^ 28400),
                     (char)(15735 ^ 15646),
                     (char)(26178 ^ 26147),
                     (char)(8204 ^ 8288),
                     (char)('깶' ^ '긅'),
                     (char)('苷' ^ '芨'),
                     (char)('鏠' ^ '鎍'),
                     (char)('蔭' ^ '蕞'),
                     (char)(16629 ^ 16530)
                  }
               ),
               new DelegateBinding(_jvm_bridge_116(var3), _jvm_bridge_117(var3))
            );
            _jvm_bridge_121(
               var0,
               new String(
                  new char[]{
                     (char)(25165 ^ 25128),
                     (char)('덂' ^ '댱'),
                     (char)(17422 ^ 17533),
                     (char)(22717 ^ 22744),
                     (char)(30004 ^ 30042),
                     (char)(8939 ^ 8863),
                     (char)('麀' ^ '黩'),
                     (char)('躒' ^ '軳'),
                     (char)(30190 ^ 30082),
                     (char)(25757 ^ 25838),
                     (char)('\ud9c6' ^ '\ud999'),
                     (char)(20559 ^ 20526),
                     (char)(19335 ^ 19442),
                     (char)(19360 ^ 19412),
                     (char)('韐' ^ '鞿'),
                     (char)(4938 ^ 4885),
                     (char)(31593 ^ 31517),
                     (char)('ꨔ' ^ 'ꩤ')
                  }
               ),
               new DelegateBinding(_jvm_bridge_119(var3), _jvm_bridge_120(var3))
            );
            _jvm_bridge_124(var0, _str_46ef56(1, -960164906), new DelegateBinding(_jvm_bridge_122(var3), _jvm_bridge_123(var3)));
            _jvm_bridge_127(var0, _str_46ef56(2, 1688091593), new DelegateBinding(_jvm_bridge_125(var3), _jvm_bridge_126(var3)));
            _jvm_bridge_132(
               var0,
               _str_46ef56(3, -2108293137),
               new ClanScopeBinding(var1, _jvm_bridge_128(var3), _jvm_bridge_129(var3), _jvm_bridge_131(_jvm_bridge_130(var2)))
            );
            _jvm_bridge_137(
               var0,
               _str_46ef56(4, 539898379),
               new ClanScopeBinding(var1, _jvm_bridge_133(var3), _jvm_bridge_134(var3), _jvm_bridge_136(_jvm_bridge_135(var2)))
            );
            _jvm_bridge_142(
               var0,
               _str_46ef56(5, 1340567720),
               new ClanScopeBinding(var1, _jvm_bridge_138(var3), _jvm_bridge_139(var3), _jvm_bridge_141(_jvm_bridge_140(var2)))
            );
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_58(BindingBook var0, EventsHook var1) {
      switch ((5514 * 5515 & 1) != 0 ? -1452113675 : 1973147279) {
         case -1452113675:
            throw null;
         case 1973147279:
            _jvm_bridge_145(
               var0,
               new String(
                  new char[]{
                     (char)('邱' ^ '郓'),
                     (char)(32614 ^ 32532),
                     (char)(11844 ^ 11825),
                     (char)('\udb94' ^ '\udbfc'),
                     (char)('귫' ^ '궍'),
                     (char)('\uec42' ^ '\uec37'),
                     (char)('\ue701' ^ '\ue76f'),
                     (char)(15555 ^ 15526),
                     (char)('霥' ^ '靓'),
                     (char)('바' ^ '뱱'),
                     (char)(25596 ^ 25490),
                     (char)('놶' ^ '뇂'),
                     (char)('\ud81b' ^ '\ud868'),
                     (char)(14518 ^ 14569),
                     (char)(24462 ^ 24573),
                     (char)(4999 ^ 5096),
                     (char)(7815 ^ 7922),
                     (char)('뉌' ^ '눢'),
                     (char)(5349 ^ 5249),
                     (char)('\ue496' ^ '\ue4c9'),
                     (char)(4678 ^ 4651),
                     (char)('鳵' ^ '鲔'),
                     (char)('軘' ^ '躱'),
                     (char)(29126 ^ 29096)
                  }
               ),
               new DelegateBinding(_jvm_bridge_143(var1), _jvm_bridge_144(var1))
            );
            _jvm_bridge_148(
               var0,
               new String(
                  new char[]{
                     (char)('\uef3b' ^ '\uef59'),
                     (char)(18409 ^ 18331),
                     (char)(22156 ^ 22265),
                     (char)(28780 ^ 28676),
                     (char)('鬑' ^ '魷'),
                     (char)(9107 ^ 9190),
                     (char)(29336 ^ 29430),
                     (char)(17883 ^ 17854),
                     (char)(30852 ^ 30962),
                     (char)('쯣' ^ '쮆'),
                     (char)(16106 ^ 16004),
                     (char)('\ue383' ^ '\ue3f7'),
                     (char)('온' ^ '왛'),
                     (char)(25368 ^ 25415),
                     (char)('\ue4b2' ^ '\ue4c1'),
                     (char)('쉌' ^ '숣'),
                     (char)('녿' ^ '넊'),
                     (char)('\ue5ae' ^ '\ue5c0'),
                     (char)(24800 ^ 24708),
                     (char)('뜢' ^ '락'),
                     (char)('뚺' ^ '뛗'),
                     (char)('\ue4df' ^ '\ue4b6'),
                     (char)(27681 ^ 27727),
                     (char)('\ud8f5' ^ '\ud89c')
                  }
               ),
               new DelegateBinding(_jvm_bridge_146(var1), _jvm_bridge_147(var1))
            );
            _jvm_bridge_151(var0, _str_46ef56(6, -306225812), new DelegateBinding(_jvm_bridge_149(var1), _jvm_bridge_150(var1)));
            _jvm_bridge_154(var0, _str_46ef56(7, 192417557), new DelegateBinding(_jvm_bridge_152(var1), _jvm_bridge_153(var1)));
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_59(EventsHook var0, Player var1, int var2) {
      switch ((3960 * 3961 & 1) != 0 ? -341082909 : 631434412) {
         case -341082909:
            throw null;
         case 631434412:
            _jvm_bridge_155(var0, var1.getUniqueId(), ((switch (var2 == -153739862 + 153739863 ? 56540979 : -1492105895) {
               case -1492105895 -> 647188168 ^ 647188168;
               case 56540979 -> {
                  yield (84498083 ^ -84498082) + ((84498083 & -84498082) << 1);
                  switch (2077519221) {
                     case 2077519221:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }) != 0));
            return;
         default:
            throw null;
      }
   }

   private static int _native_api_60(EventsHook var0, Player var1) {
      switch ((920 * 921 & 1) != 0 ? 683571162 : -95515452) {
         case -95515452:
            return switch (_jvm_bridge_156(var0, var1.getUniqueId()) ? -1214802767 : -948531904) {
               case -1214802767 -> {
                  yield -140011700 + 140011701;
                  switch (-883817433) {
                     case -883817433:
                     default:
                        throw null;
                  }
               }
               case -948531904 -> 376091565 ^ 376091565;
               default -> throw null;
            };
         case 683571162:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_61(EventsHook var0, Player var1, int var2) {
      switch ((4543 * 4544 & 1) != 0 ? -405080690 : -1658547863) {
         case -1658547863:
            _jvm_bridge_157(var0, var1.getUniqueId(), ((switch (var2 == (1741081637 ^ 1741081636) ? 775081974 : 1266193011) {
               case 775081974 -> {
                  yield -77187796 + 77187797;
                  switch (1840784271) {
                     case 1840784271:
                     default:
                        throw null;
                  }
               }
               case 1266193011 -> -451165515 ^ -451165515;
               default -> throw null;
            }) != 0));
            return;
         case -405080690:
            throw null;
         default:
            throw null;
      }
   }

   private static int _native_api_62(EventsHook var0, Player var1) {
      switch ((7219 * 7220 & 1) != 0 ? -137813290 : -730423339) {
         case -730423339:
            return switch (_jvm_bridge_158(var0, var1.getUniqueId()) ? -380173695 : 97817951) {
               case -380173695 -> {
                  yield (81440814 ^ -81440813) + ((81440814 & -81440813) << 1);
                  switch (1483890785) {
                     case 1483890785:
                     default:
                        throw null;
                  }
               }
               case 97817951 -> -488522245 ^ -488522245;
               default -> throw null;
            };
         case -137813290:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_63(EventsHook var0, Player var1, int var2) {
      switch ((2943 * 2944 & 1) != 0 ? 1970079754 : 2062444424) {
         case 1970079754:
            throw null;
         case 2062444424:
            _jvm_bridge_159(var0, var1.getUniqueId(), var2);
            return;
         default:
            throw null;
      }
   }

   private static int _native_api_64(EventsHook var0, Player var1) {
      switch ((2741 * 2742 & 1) != 0 ? -754382777 : -1610104087) {
         case -1610104087:
            return _jvm_bridge_160(var0, var1.getUniqueId());
         case -754382777:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_65(EventsHook var0, Player var1, int var2) {
      switch ((5446 * 5447 & 1) != 0 ? -250330281 : -139846615) {
         case -250330281:
            throw null;
         case -139846615:
            _jvm_bridge_161(var0, var1.getUniqueId(), var2);
            return;
         default:
            throw null;
      }
   }

   private static int _native_api_66(EventsHook var0, Player var1) {
      switch ((8120 * 8121 & 1) != 0 ? -98088786 : -381001631) {
         case -381001631:
            return _jvm_bridge_162(var0, var1.getUniqueId());
         case -98088786:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_67(EssentialsHook var0, Player var1, int var2) {
      switch ((1216 * 1217 & 1) != 0 ? 7713753 : -1165615615) {
         case -1165615615:
            _jvm_bridge_163(var0, var1, ((switch (var2 == (-480138833 ^ -480138834) ? 226679409 : 1935935606) {
               case 226679409 -> {
                  yield -1025052083 ^ -1025052084;
                  switch (-997774342) {
                     case -997774342:
                     default:
                        throw null;
                  }
               }
               case 1935935606 -> -1335442070 ^ -1335442070;
               default -> throw null;
            }) != 0));
            return;
         case 7713753:
            throw null;
         default:
            throw null;
      }
   }

   private static int _native_api_68(EssentialsHook var0, Player var1) {
      switch ((4114 * 4115 & 1) != 0 ? 1773714585 : -893352255) {
         case -893352255:
            return switch (_jvm_bridge_164(var0, var1) ? 412611398 : -520879111) {
               case -520879111 -> (112441199 ^ -112441199) + ((112441199 & -112441199) << 1);
               case 412611398 -> {
                  yield (252777880 ^ -252777879) + ((252777880 & -252777879) << 1);
                  switch (-765243973) {
                     case -765243973:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
         case 1773714585:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_69(EssentialsHook var0, Player var1, int var2) {
      switch ((8692 * 8693 & 1) != 0 ? 259982156 : -1841655463) {
         case -1841655463:
            _jvm_bridge_165(var0, var1, ((switch (var2 == (96884148 ^ -96884147) + ((96884148 & -96884147) << 1) ? 583086685 : -438868091) {
               case -438868091 -> 312055988 ^ 312055988;
               case 583086685 -> {
                  yield (250518898 ^ -250518897) + ((250518898 & -250518897) << 1);
                  switch (933871513) {
                     case 933871513:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }) != 0));
            return;
         case 259982156:
            throw null;
         default:
            throw null;
      }
   }

   private static int _native_api_70(EssentialsHook var0, Player var1) {
      switch ((6818 * 6819 & 1) != 0 ? 1692348928 : 1214325674) {
         case 1214325674:
            return switch (_jvm_bridge_166(var0, var1) ? -1707700547 : 772218902) {
               case -1707700547 -> {
                  yield (182490716 ^ -182490715) + ((182490716 & -182490715) << 1);
                  switch (-1639140652) {
                     case -1639140652:
                     default:
                        throw null;
                  }
               }
               case 772218902 -> -249066999 + 249066999;
               default -> throw null;
            };
         case 1692348928:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_71(EssentialsHook var0, Player var1, int var2) {
      switch ((8197 * 8198 & 1) != 0 ? 536913454 : -1439974415) {
         case -1439974415:
            _jvm_bridge_167(var0, var1, ((switch (var2 == 0 ? -1114090565 : 1039277703) {
               case -1114090565 -> {
                  yield 1350980486 ^ 1350980487;
                  switch (-1312584981) {
                     case -1312584981:
                     default:
                        throw null;
                  }
               }
               case 1039277703 -> -102905313 + 102905313;
               default -> throw null;
            }) != 0));
            return;
         case 536913454:
            throw null;
         default:
            throw null;
      }
   }

   private static int _native_api_72(EssentialsHook var0, Player var1) {
      switch ((1771 * 1772 & 1) != 0 ? -2138765253 : 1875011019) {
         case -2138765253:
            throw null;
         case 1875011019:
            return switch (_jvm_bridge_168(var0, var1) ? -385158254 : -379081898) {
               case -385158254 -> {
                  yield -1744717264 ^ -1744717264;
                  switch (1502553999) {
                     case 1502553999:
                     default:
                        throw null;
                  }
               }
               case -379081898 -> 1171147419 ^ 1171147418;
               default -> throw null;
            };
         default:
            throw null;
      }
   }

   private static void _native_api_73(EssentialsHook var0, Player var1, int var2) {
      switch ((2624 * 2625 & 1) != 0 ? 931251633 : -293909947) {
         case -293909947:
            _jvm_bridge_169(var0, var1, ((switch (var2 == (138843125 ^ -138843124) + ((138843125 & -138843124) << 1) ? 2006788370 : -1626119121) {
               case -1626119121 -> -54334808 + 54334808;
               case 2006788370 -> {
                  yield -174347292 + 174347293;
                  switch (-212002267) {
                     case -212002267:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }) != 0));
            return;
         case 931251633:
            throw null;
         default:
            throw null;
      }
   }

   private static int _native_api_74(EssentialsHook var0, Player var1) {
      switch ((2652 * 2653 & 1) != 0 ? 118637993 : -1539324093) {
         case -1539324093:
            return switch (_jvm_bridge_170(var0, var1) ? 2062002285 : 555678613) {
               case 555678613 -> (159622605 ^ -159622605) + ((159622605 & -159622605) << 1);
               case 2062002285 -> {
                  yield -135158516 + 135158517;
                  switch (2098054523) {
                     case 2098054523:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
         case 118637993:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_75(EssentialsHook var0, Player var1, int var2) {
      switch ((6999 * 7000 & 1) != 0 ? -2093620983 : 300120889) {
         case -2093620983:
            throw null;
         case 300120889:
            _jvm_bridge_171(var0, var1, ((switch (var2 == -243586931 + 243586932 ? -660958670 : -857613949) {
               case -857613949 -> -1013576164 ^ -1013576164;
               case -660958670 -> {
                  yield -222006565 + 222006566;
                  switch (668717912) {
                     case 668717912:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }) != 0));
            return;
         default:
            throw null;
      }
   }

   private static int _native_api_76(EssentialsHook var0, Player var1) {
      switch ((5330 * 5331 & 1) != 0 ? -1750304466 : 245440694) {
         case -1750304466:
            throw null;
         case 245440694:
            return switch (_jvm_bridge_172(var0, var1) ? -866419281 : 587941719) {
               case -866419281 -> {
                  yield -206561768 + 206561769;
                  switch (-1905214891) {
                     case -1905214891:
                     default:
                        throw null;
                  }
               }
               case 587941719 -> 268161327 ^ 268161327;
               default -> throw null;
            };
         default:
            throw null;
      }
   }

   private static void _native_api_77(EssentialsHook var0, Player var1, int var2) {
      switch ((2695 * 2696 & 1) != 0 ? -6901518 : 1413759484) {
         case -6901518:
            throw null;
         case 1413759484:
            _jvm_bridge_173(var0, var1, ((switch (var2 == -172460519 + 172460520 ? -12170940 : -1326645311) {
               case -1326645311 -> -11029302 + 11029302;
               case -12170940 -> {
                  yield -1221582622 ^ -1221582621;
                  switch (473546765) {
                     case 473546765:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }) != 0));
            return;
         default:
            throw null;
      }
   }

   private static int _native_api_78(EssentialsHook var0, Player var1) {
      switch ((5186 * 5187 & 1) != 0 ? 1843622760 : 1484551678) {
         case 1484551678:
            return switch (_jvm_bridge_174(var0, var1) ? 2031323124 : -1825724584) {
               case -1825724584 -> -1846349556 ^ -1846349556;
               case 2031323124 -> {
                  yield 293145809 ^ 293145808;
                  switch (92281426) {
                     case 92281426:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
         case 1843622760:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_79(EssentialsHook var0, Player var1, int var2) {
      switch ((785 * 786 & 1) != 0 ? -19322336 : 1939236933) {
         case -19322336:
            throw null;
         case 1939236933:
            _jvm_bridge_175(var0, var1, ((switch (var2 == 0 ? 1855697807 : -268636184) {
               case -268636184 -> -135940622 + 135940622;
               case 1855697807 -> {
                  yield 952589156 ^ 952589157;
                  switch (430672860) {
                     case 430672860:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }) != 0));
            return;
         default:
            throw null;
      }
   }

   private static int _native_api_80(EssentialsHook var0, Player var1) {
      switch ((5802 * 5803 & 1) != 0 ? 1369753146 : -2102335898) {
         case -2102335898:
            return switch (_jvm_bridge_176(var0, var1) ? -1075244938 : -117276303) {
               case -1075244938 -> {
                  yield -290569278 ^ -290569278;
                  switch (1580639680) {
                     case 1580639680:
                     default:
                        throw null;
                  }
               }
               case -117276303 -> -260154002 + 260154003;
               default -> throw null;
            };
         case 1369753146:
            throw null;
         default:
            throw null;
      }
   }

   private static ToIntFunction _jvm_bridge_81(PlayerPreferenceStore var0) {
      return var0::theme;
   }

   private static ObjIntConsumer _jvm_bridge_82(PlayerPreferenceStore var0) {
      return var0::theme;
   }

   private static ToIntFunction _jvm_bridge_83(EssentialsHook var0) {
      return var1 -> _native_api_80(var0, var1);
   }

   private static ObjIntConsumer _jvm_bridge_84(EssentialsHook var0) {
      return (var1, var2) -> _native_api_79(var0, var1, var2);
   }

   private static ToIntFunction _jvm_bridge_85(EssentialsHook var0) {
      return var1 -> _native_api_78(var0, var1);
   }

   private static ObjIntConsumer _jvm_bridge_86(EssentialsHook var0) {
      return (var1, var2) -> _native_api_77(var0, var1, var2);
   }

   private static ToIntFunction _jvm_bridge_87(EssentialsHook var0) {
      return var1 -> _native_api_76(var0, var1);
   }

   private static ObjIntConsumer _jvm_bridge_88(EssentialsHook var0) {
      return (var1, var2) -> _native_api_75(var0, var1, var2);
   }

   private static ToIntFunction _jvm_bridge_89(EssentialsHook var0) {
      return var1 -> _native_api_74(var0, var1);
   }

   private static ObjIntConsumer _jvm_bridge_90(EssentialsHook var0) {
      return (var1, var2) -> _native_api_73(var0, var1, var2);
   }

   private static ToIntFunction _jvm_bridge_91(EssentialsHook var0) {
      return var1 -> _native_api_72(var0, var1);
   }

   private static ObjIntConsumer _jvm_bridge_92(EssentialsHook var0) {
      return (var1, var2) -> _native_api_71(var0, var1, var2);
   }

   private static ToIntFunction _jvm_bridge_93(EssentialsHook var0) {
      return var1 -> _native_api_70(var0, var1);
   }

   private static ObjIntConsumer _jvm_bridge_94(EssentialsHook var0) {
      return (var1, var2) -> _native_api_69(var0, var1, var2);
   }

   private static ToIntFunction _jvm_bridge_95(EssentialsHook var0) {
      return var1 -> _native_api_68(var0, var1);
   }

   private static ObjIntConsumer _jvm_bridge_96(EssentialsHook var0) {
      return (var1, var2) -> _native_api_67(var0, var1, var2);
   }

   private static ToIntFunction _jvm_bridge_97(EventsHook var0) {
      return var1 -> _native_api_66(var0, var1);
   }

   private static ObjIntConsumer _jvm_bridge_98(EventsHook var0) {
      return (var1, var2) -> _native_api_65(var0, var1, var2);
   }

   private static ToIntFunction _jvm_bridge_99(EventsHook var0) {
      return var1 -> _native_api_64(var0, var1);
   }

   private static ObjIntConsumer _jvm_bridge_100(EventsHook var0) {
      return (var1, var2) -> _native_api_63(var0, var1, var2);
   }

   private static ToIntFunction _jvm_bridge_101(EventsHook var0) {
      return var1 -> _native_api_62(var0, var1);
   }

   private static ObjIntConsumer _jvm_bridge_102(EventsHook var0) {
      return (var1, var2) -> _native_api_61(var0, var1, var2);
   }

   private static ToIntFunction _jvm_bridge_103(EventsHook var0) {
      return var1 -> _native_api_60(var0, var1);
   }

   private static ObjIntConsumer _jvm_bridge_104(EventsHook var0) {
      return (var1, var2) -> _native_api_59(var0, var1, var2);
   }

   private static void _native_clinit_105() {
      _c_f206c5 = new String[15];
      _b_b66b31 = new byte[15][];
      _str_chunk_0();
      _sec_43693f();
   }

   private static boolean _jvm_bridge_106(EssentialsHook var0) {
      return var0.available();
   }

   private static void _jvm_bridge_107(BindingBook var0, PermissionWriter var1, Settings var2, EssentialsHook var3) {
      essentials(var0, var1, var2, var3);
   }

   private static void _jvm_bridge_108(BindingBook var0, EventsHook var1) {
      events(var0, var1);
   }

   private static ToIntFunction _jvm_bridge_109(PlayerPreferenceStore var0) {
      return _lambda_bridge_26(var0);
   }

   private static ObjIntConsumer _jvm_bridge_110(PlayerPreferenceStore var0) {
      return _lambda_bridge_27(var0);
   }

   private static void _jvm_bridge_111(BindingBook var0, String var1, SettingBinding var2) {
      var0.register(var1, var2);
   }

   private static ChattyNodes _jvm_bridge_112(Settings var0) {
      return var0.chattyNodes();
   }

   private static void _jvm_bridge_113(BindingBook var0, String var1, SettingBinding var2) {
      var0.register(var1, var2);
   }

   private static void _jvm_bridge_114(BindingBook var0, String var1, SettingBinding var2) {
      var0.register(var1, var2);
   }

   private static void _jvm_bridge_115(BindingBook var0, String var1, SettingBinding var2) {
      var0.register(var1, var2);
   }

   private static ToIntFunction _jvm_bridge_116(EssentialsHook var0) {
      return _lambda_bridge_28(var0);
   }

   private static ObjIntConsumer _jvm_bridge_117(EssentialsHook var0) {
      return _lambda_bridge_29(var0);
   }

   private static void _jvm_bridge_118(BindingBook var0, String var1, SettingBinding var2) {
      var0.register(var1, var2);
   }

   private static ToIntFunction _jvm_bridge_119(EssentialsHook var0) {
      return _lambda_bridge_30(var0);
   }

   private static ObjIntConsumer _jvm_bridge_120(EssentialsHook var0) {
      return _lambda_bridge_31(var0);
   }

   private static void _jvm_bridge_121(BindingBook var0, String var1, SettingBinding var2) {
      var0.register(var1, var2);
   }

   private static ToIntFunction _jvm_bridge_122(EssentialsHook var0) {
      return _lambda_bridge_32(var0);
   }

   private static ObjIntConsumer _jvm_bridge_123(EssentialsHook var0) {
      return _lambda_bridge_33(var0);
   }

   private static void _jvm_bridge_124(BindingBook var0, String var1, SettingBinding var2) {
      var0.register(var1, var2);
   }

   private static ToIntFunction _jvm_bridge_125(EssentialsHook var0) {
      return _lambda_bridge_34(var0);
   }

   private static ObjIntConsumer _jvm_bridge_126(EssentialsHook var0) {
      return _lambda_bridge_35(var0);
   }

   private static void _jvm_bridge_127(BindingBook var0, String var1, SettingBinding var2) {
      var0.register(var1, var2);
   }

   private static ToIntFunction _jvm_bridge_128(EssentialsHook var0) {
      return _lambda_bridge_36(var0);
   }

   private static ObjIntConsumer _jvm_bridge_129(EssentialsHook var0) {
      return _lambda_bridge_37(var0);
   }

   private static ScopeNodes _jvm_bridge_130(Settings var0) {
      return var0.scopeNodes();
   }

   private static String _jvm_bridge_131(ScopeNodes var0) {
      return var0.msg();
   }

   private static void _jvm_bridge_132(BindingBook var0, String var1, SettingBinding var2) {
      var0.register(var1, var2);
   }

   private static ToIntFunction _jvm_bridge_133(EssentialsHook var0) {
      return _lambda_bridge_38(var0);
   }

   private static ObjIntConsumer _jvm_bridge_134(EssentialsHook var0) {
      return _lambda_bridge_39(var0);
   }

   private static ScopeNodes _jvm_bridge_135(Settings var0) {
      return var0.scopeNodes();
   }

   private static String _jvm_bridge_136(ScopeNodes var0) {
      return var0.tp();
   }

   private static void _jvm_bridge_137(BindingBook var0, String var1, SettingBinding var2) {
      var0.register(var1, var2);
   }

   private static ToIntFunction _jvm_bridge_138(EssentialsHook var0) {
      return _lambda_bridge_40(var0);
   }

   private static ObjIntConsumer _jvm_bridge_139(EssentialsHook var0) {
      return _lambda_bridge_41(var0);
   }

   private static ScopeNodes _jvm_bridge_140(Settings var0) {
      return var0.scopeNodes();
   }

   private static String _jvm_bridge_141(ScopeNodes var0) {
      return var0.pay();
   }

   private static void _jvm_bridge_142(BindingBook var0, String var1, SettingBinding var2) {
      var0.register(var1, var2);
   }

   private static ToIntFunction _jvm_bridge_143(EventsHook var0) {
      return _lambda_bridge_42(var0);
   }

   private static ObjIntConsumer _jvm_bridge_144(EventsHook var0) {
      return _lambda_bridge_43(var0);
   }

   private static void _jvm_bridge_145(BindingBook var0, String var1, SettingBinding var2) {
      var0.register(var1, var2);
   }

   private static ToIntFunction _jvm_bridge_146(EventsHook var0) {
      return _lambda_bridge_44(var0);
   }

   private static ObjIntConsumer _jvm_bridge_147(EventsHook var0) {
      return _lambda_bridge_45(var0);
   }

   private static void _jvm_bridge_148(BindingBook var0, String var1, SettingBinding var2) {
      var0.register(var1, var2);
   }

   private static ToIntFunction _jvm_bridge_149(EventsHook var0) {
      return _lambda_bridge_46(var0);
   }

   private static ObjIntConsumer _jvm_bridge_150(EventsHook var0) {
      return _lambda_bridge_47(var0);
   }

   private static void _jvm_bridge_151(BindingBook var0, String var1, SettingBinding var2) {
      var0.register(var1, var2);
   }

   private static ToIntFunction _jvm_bridge_152(EventsHook var0) {
      return _lambda_bridge_48(var0);
   }

   private static ObjIntConsumer _jvm_bridge_153(EventsHook var0) {
      return _lambda_bridge_49(var0);
   }

   private static void _jvm_bridge_154(BindingBook var0, String var1, SettingBinding var2) {
      var0.register(var1, var2);
   }

   private static void _jvm_bridge_155(EventsHook var0, UUID var1, boolean var2) {
      var0.mainMessage(var1, var2);
   }

   private static boolean _jvm_bridge_156(EventsHook var0, UUID var1) {
      return var0.mainMessage(var1);
   }

   private static void _jvm_bridge_157(EventsHook var0, UUID var1, boolean var2) {
      var0.miniMessage(var1, var2);
   }

   private static boolean _jvm_bridge_158(EventsHook var0, UUID var1) {
      return var0.miniMessage(var1);
   }

   private static void _jvm_bridge_159(EventsHook var0, UUID var1, int var2) {
      var0.miniVolume(var1, var2);
   }

   private static int _jvm_bridge_160(EventsHook var0, UUID var1) {
      return var0.miniVolume(var1);
   }

   private static void _jvm_bridge_161(EventsHook var0, UUID var1, int var2) {
      var0.mainVolume(var1, var2);
   }

   private static int _jvm_bridge_162(EventsHook var0, UUID var1) {
      return var0.mainVolume(var1);
   }

   private static void _jvm_bridge_163(EssentialsHook var0, Player var1, boolean var2) {
      var0.acceptingPay(var1, var2);
   }

   private static boolean _jvm_bridge_164(EssentialsHook var0, Player var1) {
      return var0.acceptingPay(var1);
   }

   private static void _jvm_bridge_165(EssentialsHook var0, Player var1, boolean var2) {
      var0.teleportEnabled(var1, var2);
   }

   private static boolean _jvm_bridge_166(EssentialsHook var0, Player var1) {
      return var0.teleportEnabled(var1);
   }

   private static void _jvm_bridge_167(EssentialsHook var0, Player var1, boolean var2) {
      var0.ignoreMsg(var1, var2);
   }

   private static boolean _jvm_bridge_168(EssentialsHook var0, Player var1) {
      return var0.ignoreMsg(var1);
   }

   private static void _jvm_bridge_169(EssentialsHook var0, Player var1, boolean var2) {
      var0.acceptingPay(var1, var2);
   }

   private static boolean _jvm_bridge_170(EssentialsHook var0, Player var1) {
      return var0.acceptingPay(var1);
   }

   private static void _jvm_bridge_171(EssentialsHook var0, Player var1, boolean var2) {
      var0.teleportEnabled(var1, var2);
   }

   private static boolean _jvm_bridge_172(EssentialsHook var0, Player var1) {
      return var0.teleportEnabled(var1);
   }

   private static void _jvm_bridge_173(EssentialsHook var0, Player var1, boolean var2) {
      var0.autoTeleport(var1, var2);
   }

   private static boolean _jvm_bridge_174(EssentialsHook var0, Player var1) {
      return var0.autoTeleport(var1);
   }

   private static void _jvm_bridge_175(EssentialsHook var0, Player var1, boolean var2) {
      var0.ignoreMsg(var1, var2);
   }

   private static boolean _jvm_bridge_176(EssentialsHook var0, Player var1) {
      return var0.ignoreMsg(var1);
   }
}
