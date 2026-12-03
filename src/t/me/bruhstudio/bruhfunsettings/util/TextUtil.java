package t.me.bruhstudio.bruhfunsettings.util;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import dev.by1337.core.util.text.minimessage.Legacy2MiniMessage;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.jetbrains.annotations.Nullable;

public final class TextUtil {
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
   private static final int MAX_NESTED_PASSES = 3;
   private static final MiniMessage miniMessage = MiniMessage.miniMessage();
   private static final LegacyComponentSerializer legacy = LegacyComponentSerializer.builder().hexColors().useUnusualXRepeatedCharacterHexFormat().build();
   private static final Cache<String, Component> parsed = CacheBuilder.newBuilder().maximumSize(512L).build();
   private static String[] _c_8629d6 = new String[20];
   private static byte[][] _b_a764cc = new byte[20][];

   public static void clearCache() {
      _native_api_28();
   }

   public static Component component(@Nullable String var0) {
      return _native_api_29(var0);
   }

   public static Component component(@Nullable String var0, @Nullable Map<String, String> var1) {
      return _native_api_30(var0, var1);
   }

   public static Component rich(@Nullable String var0, @Nullable Map<String, String> var1) {
      return _native_api_31(var0, var1);
   }

   public static List<Component> components(@Nullable List<String> var0) {
      return _native_api_32(var0);
   }

   public static List<Component> components(@Nullable List<String> var0, @Nullable Map<String, String> var1) {
      return _native_api_33(var0, var1);
   }

   public static String legacy(@Nullable String var0) {
      return _native_api_34(var0);
   }

   public static String legacy(@Nullable String var0, @Nullable Map<String, String> var1) {
      return _native_api_35(var0, var1);
   }

   public static List<String> legacy(@Nullable List<String> var0) {
      return _native_api_36(var0);
   }

   public static String legacyColor(@Nullable String var0) {
      return _native_api_37(var0);
   }

   public static String roman(int var0) {
      return _native_api_38(var0);
   }

   private static Component deserialize(String var0) {
      return _native_api_39(var0);
   }

   private static String fill(String var0, Map<String, String> var1) {
      return _native_api_40(var0, var1);
   }

   private TextUtil() {
      throw new UnsupportedOperationException(_str_50dd08(13, 416939141));
   }

   static {
      _str_chunk_0();
      _str_chunk_1();
      _sec_68bb45();
   }

   private static Function _lambda_bridge_16() {
      return _jvm_bridge_42();
   }

   private static Function _lambda_bridge_17(Map var0) {
      return _jvm_bridge_43(var0);
   }

   private static Function _lambda_bridge_18() {
      return _jvm_bridge_44();
   }

   private static void _sec_68bb45() {
   }

   private static Cache _f_c9fe21() {
      return parsed;
   }

   private static Cache _f_774669() {
      return parsed;
   }

   private static MiniMessage _f_962e1f() {
      return miniMessage;
   }

   private static LegacyComponentSerializer _f_722f5() {
      return legacy;
   }

   private static LegacyComponentSerializer _f_d3e77e() {
      return legacy;
   }

   private static MiniMessage _f_84fa57() {
      return miniMessage;
   }

   private static LegacyComponentSerializer _f_cd3021() {
      return legacy;
   }

   private static String _str_50dd08(int var0, int var1) {
      String var2 = _c_8629d6[var0];
      switch (var2 != null ? 1240137934 : 1424552002) {
         case 1240137934:
            return var2;
         case 1424552002:
            byte[] var3 = _b_a764cc[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -128, -22, -119, -55, 65, -58, 25, -46, -6, 36, 105, -112, -62, 64, -43, 65, 68, 19, -29, 61, 25, 44, 36, -5, 96, -12, -40, 121, 40, 83, -8, -79
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 2111958970 : -1900684355) {
                  case -1900684355:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_8629d6[var0] = var7;
                     return var7;
                  case 2111958970:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (968207724) {
                        case 968207724:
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
      _b_a764cc[0] = new byte[]{27};
      _b_a764cc[1] = new byte[]{69, -43};
      _b_a764cc[2] = new byte[]{-107};
      _b_a764cc[3] = new byte[]{-77, 78};
      _b_a764cc[4] = new byte[]{-11};
      _b_a764cc[5] = new byte[]{52, -102};
      _b_a764cc[6] = new byte[]{32};
      _b_a764cc[7] = new byte[]{-13, 2};
      _b_a764cc[8] = new byte[]{-17};
      _b_a764cc[9] = new byte[]{117, 100};
      _b_a764cc[10] = new byte[]{113};
      _b_a764cc[11] = new byte[]{-85, -122};
      _b_a764cc[12] = new byte[]{51};
      _b_a764cc[13] = new byte[]{
         81,
         126,
         57,
         -94,
         -28,
         83,
         -77,
         -22,
         30,
         -8,
         -59,
         -4,
         46,
         -48,
         101,
         45,
         -72,
         -49,
         89,
         73,
         -3,
         -93,
         -114,
         -61,
         -124,
         102,
         101,
         65,
         -50,
         -50,
         79,
         -57,
         106,
         98,
         112,
         -77,
         -95,
         26,
         -87,
         -92,
         12,
         -84,
         -47,
         -26,
         51,
         -43,
         109,
         45,
         -92,
         -117
      };
      _b_a764cc[14] = new byte[]{-83, -49, -17, 27, 47, -10, 116, 12, -104, 90, 2, 67, -75, 116};
   }

   private static void _str_chunk_1() {
      _b_a764cc[15] = new byte[]{123, 113, -75, -11, -94, 89, 113, -18, 1, -86, 68, -94, 37, -45, -23, 109, -15, -113, -54, 1, -32, -93, 30, -53};
      _b_a764cc[16] = new byte[]{-37, 75, 123, 79, 89, 117, -3, 86, -4};
      _b_a764cc[17] = new byte[]{-107, -70, 69, 61, 27, -101, -42};
      _b_a764cc[18] = new byte[]{-1, -22, 5, -89, 42};
      _b_a764cc[19] = new byte[]{-42, -111, -22, 15, 23, -68};
   }

   private static void _native_api_28() {
      switch ((646 * 647 & 1) != 0 ? -196559899 : -1690792263) {
         case -1690792263:
            _jvm_bridge_45().invalidateAll();
            return;
         case -196559899:
            throw null;
         default:
            throw null;
      }
   }

   private static Component _native_api_29(String var0) {
      switch ((5879 * 5880 & 1) != 0 ? -53254983 : 2124180465) {
         case -53254983:
            throw null;
         case 2124180465:
            return _jvm_bridge_46(var0, Map.of());
         default:
            throw null;
      }
   }

   private static Component _native_api_30(String var0, Map<String, String> var1) {
      switch ((5840 * 5841 & 1) != 0 ? 1358734396 : 162724801) {
         case 162724801:
            String var2 = _jvm_bridge_47(switch (var0 == null ? -1042771201 : 26724275) {
               case -1042771201 -> {
                  yield "";
                  switch (1581069337) {
                     case 1581069337:
                     default:
                        throw null;
                  }
               }
               case 26724275 -> var0;
               default -> throw null;
            }, switch (var1 == null ? -1568423579 : 187907463) {
               case -1568423579 -> {
                  yield Map.of();
                  switch (702573969) {
                     case 702573969:
                     default:
                        throw null;
                  }
               }
               case 187907463 -> var1;
               default -> throw null;
            });

            return (Component)(switch (var2.isEmpty() ? -2136002786 : -425158928) {
               case -2136002786 -> {
                  yield _jvm_bridge_48();
                  switch (-194895676) {
                     case -194895676:
                     default:
                        throw null;
                  }
               }
               case -425158928 -> (Component)_jvm_bridge_49().asMap().computeIfAbsent(var2, _jvm_bridge_50());
               default -> throw null;
            });
         case 1358734396:
            throw null;
         default:
            throw null;
      }
   }

   private static Component _native_api_31(String var0, Map<String, String> var1) {
      if ((2277 * 2278 & 1) != 0) {
         throw null;
      } else {
         String var2 = _jvm_bridge_51(var0 == null ? "" : var0, var1 == null ? Map.of() : var1)
            .replace(
               new String(new char[]{(char)('ꚶ' ^ 'Ꚋ'), (char)('貌' ^ '賣'), (char)('뺄' ^ '뻦'), (char)('鑚' ^ '鐼'), (char)(10020 ^ 10010)}),
               new String(
                  new char[]{
                     (char)('션' ^ '셤'),
                     (char)('遯' ^ '退'),
                     (char)(4894 ^ 4988),
                     (char)(13973 ^ 14067),
                     (char)(11362 ^ 11287),
                     (char)(29750 ^ 29765),
                     (char)('녒' ^ '넱'),
                     (char)('鰣' ^ '鱂'),
                     (char)(31408 ^ 31428),
                     (char)('鏆' ^ '鎣'),
                     (char)('껕' ^ '꺱'),
                     (char)('\ued09' ^ '\ued37')
                  }
               )
            )
            .replace(
               new String(
                  new char[]{(char)(9917 ^ 9857), (char)('ꎮ' ^ 'ꎁ'), (char)('굪' ^ '괅'), (char)(26186 ^ 26152), (char)('\udd9f' ^ '\uddf9'), (char)('膣' ^ '膝')}
               ),
               new String(
                  new char[]{
                     (char)(32257 ^ 32317),
                     (char)(6432 ^ 6415),
                     (char)('쬳' ^ '쭜'),
                     (char)('\ue0d0' ^ '\ue0b2'),
                     (char)(16679 ^ 16705),
                     (char)(29214 ^ 29291),
                     (char)(17045 ^ 17126),
                     (char)(9297 ^ 9266),
                     (char)('룃' ^ '뢢'),
                     (char)('\ue0d7' ^ '\ue0a3'),
                     (char)('鶙' ^ '鷼'),
                     (char)(12053 ^ 12145),
                     (char)(30252 ^ 30226)
                  }
               )
            );

         try {
            return _jvm_bridge_52().deserialize(var2);
         } catch (RuntimeException var4) {
            return _jvm_bridge_53(var2);
         }
      }
   }

   private static List<Component> _native_api_32(List<String> var0) {
      switch ((967 * 968 & 1) != 0 ? 1928984078 : -1497069416) {
         case -1497069416:
            return _jvm_bridge_54(var0, Map.of());
         case 1928984078:
            throw null;
         default:
            throw null;
      }
   }

   private static List<Component> _native_api_33(List<String> var0, Map<String, String> var1) {
      switch ((5662 * 5663 & 1) != 0 ? 634143348 : 1356329102) {
         case 634143348:
            throw null;
         case 1356329102:
            return switch (var0 == null ? 340187359 : 1234499120) {
               case 340187359 -> {
                  yield List.of();
                  switch (-35312660) {
                     case -35312660:
                     default:
                        throw null;
                  }
               }
               case 1234499120 -> var0.stream().map(_jvm_bridge_55(var1)).toList();
               default -> throw null;
            };
         default:
            throw null;
      }
   }

   private static String _native_api_34(String var0) {
      switch ((9852 * 9853 & 1) != 0 ? -1019673572 : 578471258) {
         case -1019673572:
            throw null;
         case 578471258:
            return _jvm_bridge_56(var0, Map.of());
         default:
            throw null;
      }
   }

   private static String _native_api_35(String var0, Map<String, String> var1) {
      switch ((8484 * 8485 & 1) != 0 ? 1647402458 : 662974843) {
         case 662974843:
            return _jvm_bridge_57().serialize(_jvm_bridge_58(var0, var1));
         case 1647402458:
            throw null;
         default:
            throw null;
      }
   }

   private static List<String> _native_api_36(List<String> var0) {
      switch ((5659 * 5660 & 1) != 0 ? 195455293 : 1400910252) {
         case 195455293:
            throw null;
         case 1400910252:
            return switch (var0 == null ? -1976095545 : 757134901) {
               case -1976095545 -> {
                  yield List.of();
                  switch (450750036) {
                     case 450750036:
                     default:
                        throw null;
                  }
               }
               case 757134901 -> var0.stream().map(_jvm_bridge_59()).toList();
               default -> throw null;
            };
         default:
            throw null;
      }
   }

   private static String _native_api_37(String var0) {
      switch ((7132 * 7133 & 1) != 0 ? -1809612468 : 915358204) {
         case -1809612468:
            throw null;
         case 915358204:
            switch (var0 != null ? -1713624014 : 1412738783) {
               case -1713624014:
                  switch (!var0.isBlank() ? -30936124 : -954067884) {
                     case -954067884:
                        break;
                     case -30936124:
                        String var1 = _jvm_bridge_60().serialize(_jvm_bridge_61(var0 + new String(new char[]{(char)(16159 ^ 16231)})));

                        return switch (var1.endsWith(new String(new char[]{(char)('\uefac' ^ '\uefd4')})) ? 155163986 : -782709561) {
                           case -782709561 -> "";
                           case 155163986 -> {
                              yield var1.substring(
                                 (191458683 ^ -191458683) + ((191458683 & -191458683) << 1),
                                 var1.length() - ((177006250 ^ -177006249) + ((177006250 & -177006249) << 1))
                              );
                              switch (-230587967) {
                                 case -230587967:
                                 default:
                                    throw null;
                              }
                           }
                           default -> throw null;
                        };
                     default:
                        throw null;
                  }
               case 1412738783:
                  return "";
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static String _native_api_38(int var0) {
      switch ((9897 * 9898 & 1) != 0 ? 1206362600 : -1832680205) {
         case -1832680205:
            switch (var0 > 0 ? 580693241 : -750858845) {
               case 580693241:
                  switch (var0 <= -87203922 + 87207921 ? 335400410 : -1104293694) {
                     case -1104293694:
                        break;
                     case 335400410:
                        int[] var10000 = new int[1443899917 ^ 1443899904];
                        var10000[(74838555 ^ -74838555) + ((74838555 & -74838555) << 1)] = -563940801 ^ -563940905;
                        var10000[-23254235 + 23254236] = -214429567 + 214430467;
                        var10000[1623306555 ^ 1623306553] = 1198096848 ^ 1198096420;
                        var10000[1843812591 ^ 1843812588] = -1625794703 ^ -1625794847;
                        var10000[(258665049 ^ -258665045) + ((258665049 & -258665045) << 1)] = 1298631694 ^ 1298631786;
                        var10000[(83615083 ^ -83615078) + ((83615083 & -83615078) << 1)] = 546477413 ^ 546477375;
                        var10000[(143456105 ^ -143456099) + ((143456105 & -143456099) << 1)] = -1800802123 ^ -1800802169;
                        var10000[(205823047 ^ -205823040) + ((205823047 & -205823040) << 1)] = -63052325 + 63052365;
                        var10000[(181745039 ^ -181745031) + ((181745039 & -181745031) << 1)] = -2128638281 ^ -2128638275;
                        var10000[(67621920 ^ -67621911) + ((67621920 & -67621911) << 1)] = 630972298 ^ 630972291;
                        var10000[-69204344 + 69204354] = -122397680 + 122397685;
                        var10000[218912936 ^ 218912931] = -216064334 + 216064338;
                        var10000[(204651887 ^ -204651875) + ((204651887 & -204651875) << 1)] = (82661623 ^ -82661622) + ((82661623 & -82661622) << 1);
                        int[] var1 = var10000;
                        String[] var6 = new String[-153521379 + 153521392];
                        var6[(225934732 ^ -225934732) + ((225934732 & -225934732) << 1)] = _str_50dd08(0, 269044694);
                        var6[(178613343 ^ -178613342) + ((178613343 & -178613342) << 1)] = _str_50dd08(1, -1908444538);
                        var6[421303490 ^ 421303488] = _str_50dd08(2, 744932945);
                        var6[639000483 ^ 639000480] = _str_50dd08(3, -894508944);
                        var6[-225102964 + 225102968] = _str_50dd08(4, 1758833974);
                        var6[(83709297 ^ -83709292) + ((83709297 & -83709292) << 1)] = _str_50dd08(5, 119354348);
                        var6[-78577045 + 78577051] = _str_50dd08(6, -1522221076);
                        var6[(223058782 ^ -223058775) + ((223058782 & -223058775) << 1)] = _str_50dd08(7, 1133290539);
                        var6[50768233 ^ 50768225] = _str_50dd08(8, -508288201);
                        var6[-220808179 ^ -220808188] = _str_50dd08(9, -1610885444);
                        var6[1020992212 ^ 1020992222] = _str_50dd08(10, 1042498727);
                        var6[-11130820 + 11130831] = _str_50dd08(11, -596952478);
                        var6[1509243929 ^ 1509243925] = _str_50dd08(12, 2056401914);
                        String[] var2 = var6;
                        StringBuilder var3 = new StringBuilder();
                        int var4 = var0;
                        int var5 = (11342543 ^ -11342543) + ((11342543 & -11342543) << 1);

                        label55:
                        while (true) {
                           switch (var5 < var1.length ? -1264971819 : -368026279) {
                              case -1264971819:
                                 while (true) {
                                    switch (var4 >= var1[var5] ? 729107952 : -483534296) {
                                       case -483534296:
                                          var5++;
                                          switch (-775642273) {
                                             case -775642273:
                                                continue label55;
                                             default:
                                                throw null;
                                          }
                                       case 729107952:
                                          var3.append(var2[var5]);
                                          var4 -= var1[var5];
                                          switch (-571880641) {
                                             case -571880641:
                                                continue;
                                             default:
                                                throw null;
                                          }
                                       default:
                                          throw null;
                                    }
                                 }
                              case -368026279:
                                 return var3.toString();
                              default:
                                 throw null;
                           }
                        }
                     default:
                        throw null;
                  }
               case -750858845:
                  return Integer.toString(var0);
               default:
                  throw null;
            }
         case 1206362600:
            throw null;
         default:
            throw null;
      }
   }

   private static Component _native_api_39(String var0) {
      if ((5704 * 5705 & 1) != 0) {
         throw null;
      } else {
         try {
            return _jvm_bridge_62().deserialize(_jvm_bridge_63(var0));
         } catch (RuntimeException var2) {
            return _jvm_bridge_64()
               .deserialize(
                  var0.replace((char)((10193791 ^ -10193753) + ((10193791 & -10193753) << 1)), (char)((98779458 ^ -98779291) + ((98779458 & -98779291) << 1)))
               );
         }
      }
   }

   private static String _native_api_40(String var0, Map<String, String> var1) {
      switch ((5502 * 5503 & 1) != 0 ? 159155597 : -519754992) {
         case -519754992:
            String var2 = var0;
            int var3 = -62958108 + 62958108;

            while (true) {
               switch (var3 < -158448546 + 158448549 ? 901732991 : -249022562) {
                  case 901732991:
                     switch (!var1.isEmpty() ? 1441118103 : 961416206) {
                        case 961416206:
                           break;
                        case 1441118103:
                           String var4 = _jvm_bridge_65(var2, var1);
                           switch (var4.equals(var2) ? 342791827 : 1048299354) {
                              case 342791827:
                                 switch (-393692263) {
                                    case -393692263:
                                       return var2;
                                    default:
                                       throw null;
                                 }
                              case 1048299354:
                                 var2 = var4;
                                 var3++;
                                 switch (-1989427520) {
                                    case -1989427520:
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
                  case -249022562:
                     return var2;
                  default:
                     throw null;
               }
            }
         case 159155597:
            throw null;
         default:
            throw null;
      }
   }

   private static Component _native_api_41(Map var0, String var1) {
      switch ((2412 * 2413 & 1) != 0 ? -595331854 : 1355068961) {
         case -595331854:
            throw null;
         case 1355068961:
            return _jvm_bridge_66(var1, var0);
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_42() {
      return TextUtil::deserialize;
   }

   private static Function _jvm_bridge_43(Map var0) {
      return var1 -> _native_api_41(var0, var1);
   }

   private static Function _jvm_bridge_44() {
      return TextUtil::legacy;
   }

   private static Cache _jvm_bridge_45() {
      return _f_c9fe21();
   }

   private static Component _jvm_bridge_46(String var0, Map var1) {
      return component(var0, var1);
   }

   private static String _jvm_bridge_47(String var0, Map var1) {
      return fill(var0, var1);
   }

   private static TextComponent _jvm_bridge_48() {
      return Component.empty();
   }

   private static Cache _jvm_bridge_49() {
      return _f_774669();
   }

   private static Function _jvm_bridge_50() {
      return _lambda_bridge_16();
   }

   private static String _jvm_bridge_51(String var0, Map var1) {
      return fill(var0, var1);
   }

   private static MiniMessage _jvm_bridge_52() {
      return _f_962e1f();
   }

   private static Component _jvm_bridge_53(String var0) {
      return component(var0);
   }

   private static List _jvm_bridge_54(List var0, Map var1) {
      return components(var0, var1);
   }

   private static Function _jvm_bridge_55(Map var0) {
      return _lambda_bridge_17(var0);
   }

   private static String _jvm_bridge_56(String var0, Map var1) {
      return legacy(var0, var1);
   }

   private static LegacyComponentSerializer _jvm_bridge_57() {
      return _f_722f5();
   }

   private static Component _jvm_bridge_58(String var0, Map var1) {
      return component(var0, var1);
   }

   private static Function _jvm_bridge_59() {
      return _lambda_bridge_18();
   }

   private static LegacyComponentSerializer _jvm_bridge_60() {
      return _f_d3e77e();
   }

   private static Component _jvm_bridge_61(String var0) {
      return component(var0);
   }

   private static MiniMessage _jvm_bridge_62() {
      return _f_84fa57();
   }

   private static String _jvm_bridge_63(String var0) {
      return Legacy2MiniMessage.convert(var0);
   }

   private static LegacyComponentSerializer _jvm_bridge_64() {
      return _f_cd3021();
   }

   private static String _jvm_bridge_65(String var0, Map var1) {
      return PlaceholderUtil.apply(var0, var1);
   }

   private static Component _jvm_bridge_66(String var0, Map var1) {
      return component(var0, var1);
   }
}
