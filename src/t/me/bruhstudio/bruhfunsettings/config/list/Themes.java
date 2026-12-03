package t.me.bruhstudio.bruhfunsettings.config.list;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.bukkit.plugin.java.JavaPlugin;
import t.me.bruhstudio.bruhfunsettings.config.helper.ConfigException;
import t.me.bruhstudio.bruhfunsettings.config.helper.Values;
import t.me.bruhstudio.bruhfunsettings.config.helper.Yaml;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.block.implementation.Section;
import t.me.bruhstudio.bruhfunsettings.model.ThemeSpec;

public final class Themes {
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
   private static final String FILE = "Themes.yml";
   private static final String LIST_KEY = "themes";
   private static final String[] REQUIRED = new String[]{
      _str_c46108(11, -18330058),
      _str_c46108(12, 1478268899),
      _str_c46108(13, 978667336),
      _str_c46108(14, -1785888226),
      _str_c46108(15, 2009460252),
      _str_c46108(16, -772656584),
      _str_c46108(17, -1289047891),
      _str_c46108(18, 761496337),
      _str_c46108(19, -1935901257),
      _str_c46108(20, 1859131599),
      _str_c46108(21, -938852425),
      _str_c46108(22, -1438505586),
      _str_c46108(23, 75455077),
      _str_c46108(24, -407391059),
      _str_c46108(25, 1106234883),
      _str_c46108(26, 589841669),
      _str_c46108(27, -1654843639),
      _str_c46108(28, 2090153056),
      _str_c46108(29, -556931668),
      _str_c46108(30, -1207535432)
   };
   private static final String[] EVENT_LINES = new String[]{
      _str_c46108(31, 439549991), _str_c46108(32, -194281497), _str_c46108(33, 1470313526), _str_c46108(34, 836540557)
   };
   private String visualTitle;
   private List<ThemeSpec> list;
   private static String[] _c_742f = new String[41];
   private static byte[][] _b_38d048 = new byte[41][];

   public void load(JavaPlugin var1) {
      this._native_api_21(var1);
   }

   public int count() {
      return this._native_api_22();
   }

   public ThemeSpec theme(int var1) {
      return this._native_api_23(var1);
   }

   private ThemeSpec theme(Map<?, ?> var1, String var2) {
      return this._native_api_24(var1, var2);
   }

   private String text(Map<?, ?> var1, String var2, String var3) {
      return this._native_api_25(var1, var2, var3);
   }

   public String visualTitle() {
      return this._native_api_26();
   }

   public List<ThemeSpec> list() {
      return this._native_api_27();
   }

   static {
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _sec_478c14();
   }

   private static void _sec_478c14() {
   }

   private static String[] _f_a2f1ae() {
      return REQUIRED;
   }

   private static String[] _f_32e94b() {
      return REQUIRED;
   }

   private static String[] _f_1cfb14() {
      return REQUIRED;
   }

   private static String[] _f_3bde3d() {
      return EVENT_LINES;
   }

   private static String[] _f_9ddcc() {
      return EVENT_LINES;
   }

   private static String[] _f_45686b() {
      return EVENT_LINES;
   }

   private static String _str_c46108(int var0, int var1) {
      String var2 = _c_742f[var0];
      switch (var2 != null ? 560435734 : -1738917316) {
         case -1738917316:
            byte[] var3 = _b_38d048[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -75,
               119,
               49,
               -53,
               47,
               106,
               95,
               -106,
               50,
               -69,
               -34,
               108,
               93,
               -85,
               82,
               -71,
               61,
               -44,
               49,
               -108,
               -73,
               91,
               -96,
               24,
               -25,
               42,
               40,
               -41,
               -91,
               -21,
               -3,
               15
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 577101365 : -2070135261) {
                  case -2070135261:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_742f[var0] = var7;
                     return var7;
                  case 577101365:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (972955587) {
                        case 972955587:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 560435734:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_38d048[0] = new byte[]{-38, 105, -46, -108, 81, 111};
      _b_38d048[1] = new byte[]{-94, 13, -25, 10, 9, 11, -62, 67, 28, -59, 87, -32, 106, -47, -124, 120, 27, -75, -39};
      _b_38d048[2] = new byte[]{
         -78,
         -34,
         10,
         113,
         -91,
         93,
         100,
         35,
         -72,
         -124,
         -27,
         -41,
         -41,
         -97,
         -103,
         103,
         -42,
         -116,
         81,
         75,
         111,
         3,
         -57,
         54,
         108,
         34,
         19,
         108,
         47,
         -40,
         -57,
         -121,
         63,
         70,
         10,
         112,
         -91,
         90
      };
      _b_38d048[3] = new byte[]{81, -67, 112, 78, -38, -69, 32};
      _b_38d048[4] = new byte[]{46};
      _b_38d048[5] = new byte[]{
         -119,
         -118,
         -59,
         -125,
         34,
         -116,
         -32,
         -54,
         55,
         66,
         117,
         105,
         -28,
         -65,
         19,
         35,
         -123,
         -7,
         113,
         48,
         15,
         112,
         -31,
         -121,
         -81,
         -53,
         -47,
         -105,
         -96,
         27,
         31,
         10,
         13,
         93,
         113,
         109,
         -106,
         126,
         31,
         49
      };
      _b_38d048[6] = new byte[]{-23, -123, -99, 34, 98, -94, -1, 127, 110, 76};
      _b_38d048[7] = new byte[]{-61, 106, 86, -57, 104, 108, 115, -114, 125, -94, -26, 45};
      _b_38d048[8] = new byte[]{
         15,
         98,
         121,
         109,
         -43,
         110,
         45,
         60,
         -56,
         -82,
         -109,
         -113,
         25,
         101,
         -67,
         -8,
         120,
         37,
         -34,
         -44,
         -14,
         -87,
         79,
         90,
         -94,
         -40,
         -58,
         -90,
         -32,
         24,
         19,
         121,
         -16,
         -123
      };
      _b_38d048[9] = new byte[]{41, -100, 48, 19, -13, -112, 100, 66, -18, 80, -38};
      _b_38d048[10] = new byte[]{-121, 103, -16, -74, 20, 106, -109};
      _b_38d048[11] = new byte[]{-19, 88, -76, 80};
      _b_38d048[12] = new byte[]{38, -110, 68, -2, -83, -113, 58};
      _b_38d048[13] = new byte[]{-100, 83, 7, -108, 9, 89};
      _b_38d048[14] = new byte[]{-33, -112, -60, 42};
   }

   private static void _str_chunk_1() {
      _b_38d048[15] = new byte[]{-38, -20, -105, -33, 86, -9, -23};
      _b_38d048[16] = new byte[]{-23, 36, -83, 125, 114, 42};
      _b_38d048[17] = new byte[]{112, -82, 124, 16, -18, -77, 18, 77, -21};
      _b_38d048[18] = new byte[]{-55, -127, 38, -125, 90};
      _b_38d048[19] = new byte[]{96, 101, -33, 35, -3, 101};
      _b_38d048[20] = new byte[]{14, 6, -107, -55, -123};
      _b_38d048[21] = new byte[]{108, 41, 86, 102, -36, 60, 38, 46, -23, -27, -83};
      _b_38d048[22] = new byte[]{84, 39, 7, 4, -45, 2, 124, 72, -39, -20, -11, -89, -65};
      _b_38d048[23] = new byte[]{-71, 67, 32, -86, 56, 125, 65, -26, 50, -109, -56, 9, 84};
      _b_38d048[24] = new byte[]{113, -96, -23, 66, -49, -65, -100, 20, -19, 102, 8, -25};
      _b_38d048[25] = new byte[]{-39, -52, -86, -17, 94, -22, -47, -70, 84};
      _b_38d048[26] = new byte[]{-39, 92, 119, -115, 88, 97, 22, -40, 82};
      _b_38d048[27] = new byte[]{-33, 15, 2, 48, 79, 15, 111, 69, 90, -63, -26};
      _b_38d048[28] = new byte[]{-80, 53, -63, -39, 59, 14, -72, -125, 63, -18, 57, 105};
      _b_38d048[29] = new byte[]{124, -28, -103, 123, -9, -50, -15, 43, -5, 48, 103};
   }

   private static void _str_chunk_2() {
      _b_38d048[30] = new byte[]{104, 121, 82, 29, -29, 90, 48, 73, -30, -81, -79, -77, -115, -89};
      _b_38d048[31] = new byte[]{-13, 30, 112, -75, 122, 5, 28, -60, 112, -38, -119, 19, 8};
      _b_38d048[32] = new byte[]{51, 100, 46, 94, -70, 93, 81, 3, -79, -95, -57};
      _b_38d048[33] = new byte[]{-30, 47, -26, -3, 107, 24, -109, -82, 112, -22, 15};
      _b_38d048[34] = new byte[]{90, -118, -116, -103, -51, -100, -53, -62, -34, 71, 103, 47};
      _b_38d048[35] = new byte[]{-38, -101, 70, 61, 3, -109, 35, 108, 18, 12, -92, -101, 104, 86};
      _b_38d048[36] = new byte[]{110, 95, 12, -81, -20, 70, 54, -14, -23, -122, -14, 6, -102, -117, 111, -51, -88, -5, 25, -16, 110, 103, -101, 112};
      _b_38d048[37] = new byte[]{-63, -92, -62, 82, 24, -85, -70, 13, 27};
      _b_38d048[38] = new byte[]{-104, -54, -20, -32, 77, -38, -127};
      _b_38d048[39] = new byte[]{-125, -88, -92, -126, 13};
      _b_38d048[40] = new byte[]{-65, -108, 106, 41, 37, -120};
   }

   private void _native_api_21(JavaPlugin var1) {
      switch ((6502 * 6503 & 1) != 0 ? -745200275 : 581919192) {
         case -745200275:
            throw null;
         case 581919192:
            Values var2 = _jvm_bridge_29(
               _jvm_bridge_28(
                  new Yaml(
                     var1,
                     new String(
                        new char[]{
                           (char)('\ueb5b' ^ '\ueb0f'),
                           (char)('馏' ^ '駧'),
                           (char)('\uee54' ^ '\uee31'),
                           (char)('\udd3d' ^ '\udd50'),
                           (char)('걩' ^ '갌'),
                           (char)(27849 ^ 27834),
                           (char)('뛙' ^ '뛷'),
                           (char)('\ueec8' ^ '\ueeb1'),
                           (char)(4832 ^ 4749),
                           (char)('첥' ^ '쳉')
                        }
                     )
                  )
               )
            );
            this.visualTitle = _jvm_bridge_30(
               var2,
               new String(
                  new char[]{
                     (char)('윂' ^ '이'),
                     (char)('\ud800' ^ '\ud869'),
                     (char)('퍺' ^ '팉'),
                     (char)(13472 ^ 13525),
                     (char)('髃' ^ '骢'),
                     (char)(19681 ^ 19597),
                     (char)('깟' ^ '긋'),
                     (char)(26559 ^ 26582),
                     (char)('邮' ^ '郚'),
                     (char)('켃' ^ '콯'),
                     (char)(19200 ^ 19301)
                  }
               )
            );
            List var3 = _jvm_bridge_32(_jvm_bridge_31(var2), _str_c46108(0, 847672859));
            switch (var3 != null ? 1833783879 : -369133867) {
               case 1833783879:
                  switch (!var3.isEmpty() ? 906112701 : -1735718239) {
                     case -1735718239:
                        break;
                     case 906112701:
                        ArrayList var4 = new ArrayList(var3.size());
                        int var5 = (217880561 ^ -217880561) + ((217880561 & -217880561) << 1);

                        while (true) {
                           switch (var5 < var3.size() ? -91917965 : 1074869287) {
                              case -91917965:
                                 Object var7 = var3.get(var5);
                                 switch (var7 instanceof Map ? -1207470637 : 61540040) {
                                    case -1207470637:
                                       Map var6 = (Map)var7;
                                       switch (-1151005215) {
                                          case -1151005215:
                                             var4.add(_jvm_bridge_33(this, var6, _str_c46108(3, -400252272) + var5 + _str_c46108(4, 1247324870)));
                                             var5++;
                                             switch (1871048028) {
                                                case 1871048028:
                                                   continue;
                                                default:
                                                   throw null;
                                             }
                                          default:
                                             throw null;
                                       }
                                    case 61540040:
                                       throw new ConfigException(_str_c46108(1, -1397550525) + var5 + _str_c46108(2, 250317146));
                                    default:
                                       throw null;
                                 }
                              case 1074869287:
                                 this.list = List.copyOf(var4);
                                 switch (-743846381) {
                                    case -743846381:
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
               case -369133867:
                  throw new ConfigException(_str_c46108(5, 630297960));
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private int _native_api_22() {
      switch ((3673 * 3674 & 1) != 0 ? 951665639 : 1189859733) {
         case 951665639:
            throw null;
         case 1189859733:
            return this.list.size();
         default:
            throw null;
      }
   }

   private ThemeSpec _native_api_23(int var1) {
      switch ((5018 * 5019 & 1) != 0 ? -2102425262 : 1214405266) {
         case -2102425262:
            throw null;
         case 1214405266:
            int var2 = Math.max(-151751357 + 151751357, Math.min(this.list.size() - (-110032806 + 110032807), var1 - (-2004143685 ^ -2004143686)));
            return this.list.get(var2);
         default:
            throw null;
      }
   }

   private ThemeSpec _native_api_24(Map<?, ?> var1, String var2) {
      switch ((3835 * 3836 & 1) != 0 ? -953412820 : -1969739660) {
         case -1969739660:
            String[] var3 = new String[_jvm_bridge_34().length];
            int var4 = (241216145 ^ -241216145) + ((241216145 & -241216145) << 1);

            while (true) {
               switch (var4 < _jvm_bridge_35().length ? 291003823 : 685859635) {
                  case 291003823:
                     var3[var4] = _jvm_bridge_37(this, var1, _jvm_bridge_36()[var4], var2);
                     var4++;
                     switch (445349056) {
                        case 445349056:
                           continue;
                        default:
                           throw null;
                     }
                  case 685859635:
                     Object var5 = var1.get(_str_c46108(6, -2016836551));
                     switch (var5 instanceof Map ? 842148496 : -1359984289) {
                        case -1359984289:
                           throw new ConfigException(_str_c46108(7, 1627551010) + var2 + _str_c46108(8, -1019318124));
                        case 842148496:
                           Map var9 = (Map)var5;
                           switch (-1906244844) {
                              case -1906244844:
                                 var5 = new String[_jvm_bridge_38().length];
                                 int var6 = -1586576335 ^ -1586576335;

                                 while (true) {
                                    switch (var6 < _jvm_bridge_39().length ? 311401587 : -770857006) {
                                       case -770857006:
                                          Object var11 = var1.get(_str_c46108(10, 481257814));

                                          int var7 = switch (var11 instanceof Boolean ? -1890562691 : 269816307) {
                                             case -1890562691 -> {
                                                switch ((Boolean)var11 ? -876435666 : 1185333361) {
                                                   case -876435666:
                                                      yield 468100866 ^ 468100867;
                                                      switch (-495318783) {
                                                         case -495318783:
                                                         default:
                                                            throw null;
                                                      }
                                                   case 1185333361:
                                                      break;
                                                   default:
                                                      throw null;
                                                }
                                             }
                                             case 269816307 -> 901785434 ^ 901785434;
                                             default -> throw null;
                                          };
                                          return new ThemeSpec(
                                             var3[308827123 ^ 308827123],
                                             (boolean)var7,
                                             var3[-103894421 + 103894422],
                                             var3[(45926258 ^ -45926256) + ((45926258 & -45926256) << 1)],
                                             var3[-220979493 + 220979496],
                                             var3[-25291568 + 25291572],
                                             var3[(211848641 ^ -211848636) + ((211848641 & -211848636) << 1)],
                                             var3[502131609 ^ 502131615],
                                             var3[-204242168 + 204242175],
                                             var3[(80627824 ^ -80627816) + ((80627824 & -80627816) << 1)],
                                             var3[(152578041 ^ -152578032) + ((152578041 & -152578032) << 1)],
                                             var3[(155040618 ^ -155040608) + ((155040618 & -155040608) << 1)],
                                             var3[(8633100 ^ -8633089) + ((8633100 & -8633089) << 1)],
                                             var3[-16600620 + 16600632],
                                             var3[-174417837 + 174417850],
                                             var3[-11286302 + 11286316],
                                             var3[166134138 ^ 166134133],
                                             var3[(51491785 ^ -51491769) + ((51491785 & -51491769) << 1)],
                                             var3[(15892647 ^ -15892630) + ((15892647 & -15892630) << 1)],
                                             var3[(107056904 ^ -107056886) + ((107056904 & -107056886) << 1)],
                                             var3[-234258353 + 234258372],
                                             (String)((Object[])var5)[(137713407 ^ -137713407) + ((137713407 & -137713407) << 1)],
                                             (String)((Object[])var5)[(21408875 ^ -21408874) + ((21408875 & -21408874) << 1)],
                                             (String)((Object[])var5)[-217035332 + 217035334],
                                             (String)((Object[])var5)[214232347 ^ 214232344]
                                          );
                                       case 311401587:
                                          ((Object[])var5)[var6] = _jvm_bridge_41(this, var9, _jvm_bridge_40()[var6], var2 + _str_c46108(9, -1116238158));
                                          var6++;
                                          switch (1398114583) {
                                             case 1398114583:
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
                  default:
                     throw null;
               }
            }
         case -953412820:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_25(Map<?, ?> var1, String var2, String var3) {
      switch ((1542 * 1543 & 1) != 0 ? 1701229847 : 126905507) {
         case 126905507:
            Object var4 = var1.get(var2);
            switch (var4 == null ? 163379006 : -1101092781) {
               case -1101092781:
                  return String.valueOf(var4);
               case 163379006:
                  throw new ConfigException(
                     new String(
                           new char[]{
                              (char)(27726 ^ 27674),
                              (char)('콼' ^ '켔'),
                              (char)(22050 ^ 22087),
                              (char)('췓' ^ '춾'),
                              (char)('댣' ^ '덆'),
                              (char)('엨' ^ '얛'),
                              (char)('녅' ^ '녫'),
                              (char)(14260 ^ 14285),
                              (char)(32739 ^ 32654),
                              (char)(30044 ^ 30000),
                              (char)('썓' ^ '썩'),
                              (char)(22916 ^ 22948)
                           }
                        )
                        + var3
                        + new String(new char[]{(char)('\ue3af' ^ '\ue381')})
                        + var2
                        + new String(
                           new char[]{
                              (char)(26964 ^ 26996),
                              (char)(13769 ^ 12791),
                              (char)(22348 ^ 21262),
                              (char)(8174 ^ 7087),
                              (char)('꜑' ^ 'ꍒ'),
                              (char)(25211 ^ 26169),
                              (char)('즷' ^ '췶'),
                              (char)('\ue0d5' ^ '\ue497'),
                              (char)('髤' ^ '黖'),
                              (char)('ꧯ' ^ '궬'),
                              (char)(24451 ^ 23478),
                              (char)(20114 ^ 19152)
                           }
                        )
                  );
               default:
                  throw null;
            }
         case 1701229847:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_26() {
      switch ((6765 * 6766 & 1) != 0 ? -1830960520 : -1291581584) {
         case -1830960520:
            throw null;
         case -1291581584:
            return this.visualTitle;
         default:
            throw null;
      }
   }

   private List<ThemeSpec> _native_api_27() {
      switch ((556 * 557 & 1) != 0 ? 195353211 : 1253529145) {
         case 195353211:
            throw null;
         case 1253529145:
            return this.list;
         default:
            throw null;
      }
   }

   private static Yaml _jvm_bridge_28(Yaml var0) {
      return var0.load();
   }

   private static Values _jvm_bridge_29(Yaml var0) {
      return var0.values();
   }

   private static String _jvm_bridge_30(Values var0, String var1) {
      return var0.required(var1);
   }

   private static Section _jvm_bridge_31(Values var0) {
      return var0.raw();
   }

   private static List _jvm_bridge_32(Section var0, String var1) {
      return var0.getList(var1);
   }

   private static ThemeSpec _jvm_bridge_33(Themes var0, Map var1, String var2) {
      return var0.theme(var1, var2);
   }

   private static String[] _jvm_bridge_34() {
      return _f_a2f1ae();
   }

   private static String[] _jvm_bridge_35() {
      return _f_32e94b();
   }

   private static String[] _jvm_bridge_36() {
      return _f_1cfb14();
   }

   private static String _jvm_bridge_37(Themes var0, Map var1, String var2, String var3) {
      return var0.text(var1, var2, var3);
   }

   private static String[] _jvm_bridge_38() {
      return _f_3bde3d();
   }

   private static String[] _jvm_bridge_39() {
      return _f_9ddcc();
   }

   private static String[] _jvm_bridge_40() {
      return _f_45686b();
   }

   private static String _jvm_bridge_41(Themes var0, Map var1, String var2, String var3) {
      return var0.text(var1, var2, var3);
   }
}
