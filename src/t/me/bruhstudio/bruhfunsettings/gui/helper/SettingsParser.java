package t.me.bruhstudio.bruhfunsettings.gui.helper;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.function.ToIntFunction;
import java.util.logging.Logger;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunsettings.model.SettingDefinition;
import t.me.bruhstudio.bruhfunsettings.model.SettingMode;
import t.me.bruhstudio.bruhfunsettings.model.SettingState;
import t.me.bruhstudio.bruhfunsettings.storage.SqlYamlConfiguration;

public final class SettingsParser {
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
   private static final String ROOT = "SettingsItem";
   private static final String SELECTOR = "selector";
   private static final String SLOT = "slot";
   private static final String DEFAULT = "default";
   private static final String CLICK = "click";
   private static final String MODEL_DATA = "model_data";
   private static final String MODEL_DATA_FLOATS = "floats";
   private final Logger log;
   private static String[] _c_39402a;
   private static byte[][] _b_d107c7;

   public SettingsParser(Logger var1) {
      this.log = var1;
   }

   public List<SettingDefinition> parse(File var1) {
      return this._native_api_17(var1);
   }

   private List<SettingState> states(ConfigurationSection var1, String var2, String var3) {
      return this._native_api_18(var1, var2, var3);
   }

   @Nullable
   private SettingState state(int var1, ConfigurationSection var2, String var3, String var4) {
      return this._native_api_19(var1, var2, var3, var4);
   }

   private int modelData(ConfigurationSection var1) {
      return this._native_api_20(var1);
   }

   private List<String> commands(ConfigurationSection var1) {
      return this._native_api_21(var1);
   }

   @Nullable
   private Material material(@Nullable String var1, String var2, String var3) {
      return this._native_api_22(var1, var2, var3);
   }

   private List<Integer> slots(Object var1, String var2, String var3) {
      return this._native_api_23(var1, var2, var3);
   }

   private String text(ConfigurationSection var1, String var2) {
      return this._native_api_24(var1, var2);
   }

   private static ToIntFunction _lambda_bridge_9() {
      return _jvm_bridge_25();
   }

   private static void _sec_26e89a() {
   }

   static {
      _native_clinit_26();
   }

   private static String _str_2c6d96(int var0, int var1) {
      String var2 = _c_39402a[var0];
      switch (var2 != null ? -1916313981 : -386481365) {
         case -1916313981:
            return var2;
         case -386481365:
            byte[] var3 = _b_d107c7[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -39,
               -42,
               58,
               45,
               -18,
               82,
               -51,
               -127,
               65,
               -89,
               31,
               -77,
               117,
               45,
               -94,
               23,
               70,
               -30,
               126,
               96,
               -52,
               -101,
               88,
               -59,
               60,
               -41,
               113,
               101,
               28,
               118,
               -62,
               48
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 848496511 : -47190465) {
                  case -47190465:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_39402a[var0] = var7;
                     return var7;
                  case 848496511:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-808387440) {
                        case -808387440:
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
      _b_d107c7[0] = new byte[]{16, 48, -65, 105, 29, -65, 91, -62, -110, 80, -117, -18};
      _b_d107c7[1] = new byte[]{
         12, 87, 44, 54, 59, -36, -37, -102, -107, 27, 9, -96, -96, -95, -75, 54, 99, 15, 57, 30, 124, 119, 36, -70, -65, 59, 15, 26, -106, 106
      };
      _b_d107c7[2] = new byte[]{-5, 119, -55, 68, -126, -89, 4, -29, 62, 85, -10, -53, 8, -63, 44};
      _b_d107c7[3] = new byte[]{
         30, -117, -67, 114, 40, 48, -70, -70, -41, -105, -10, -120, -29, 28, 119, 45, -17, -45, -90, 90, 102, -85, -73, -1, -110, 23, -10, 61, 43
      };
      _b_d107c7[4] = new byte[]{7, 58};
      _b_d107c7[5] = new byte[]{1, -50, -78, 111, 38, 91, 70, -44};
      _b_d107c7[6] = new byte[]{-105, 85, -29, -51};
      _b_d107c7[7] = new byte[]{-48, 25, 41, 47, -10, -108, -52};
      _b_d107c7[8] = new byte[]{-27, 43, 30, -104};
      _b_d107c7[9] = new byte[]{-102, 30, 86, -10, -90, -99, -88};
      _b_d107c7[10] = new byte[]{-113, -3, -105, 70, -93, 110, 116, -20};
      _b_d107c7[11] = new byte[]{-82, -4, -59, -76, -119, 105, 59, 25, 104, -122, -19, 34, 20};
      _b_d107c7[12] = new byte[]{-58, -89, 63, 18, -31, 50, -63, -65, 0, -33, 25, -101, 124};
      _b_d107c7[13] = new byte[]{105, 45, 116, 97};
      _b_d107c7[14] = new byte[]{12, 68, -92, -33, 120, -43, 88, 127, -37, 110, -116, 64, -6, -82};
   }

   private static void _str_chunk_1() {
      _b_d107c7[15] = new byte[]{-42, 124, -1, 49, -7, -4, 92, -99, 78, 24, -53, -95, 102, -113, 103, 27, 7, 79, -82, 124, -63, 37, -101, -43};
      _b_d107c7[16] = new byte[]{-100, -55, -49, -117, -24, 95, 46, 37, 89};
      _b_d107c7[17] = new byte[]{73, -119, 1, -7, 49, 0, -11};
      _b_d107c7[18] = new byte[]{117, -71, 65, 99, 86};
      _b_d107c7[19] = new byte[]{78, -76, -66, -53, 121, 49};
   }

   private List<SettingDefinition> _native_api_17(File var1) {
      switch ((1751 * 1752 & 1) != 0 ? 1115941556 : -1838397861) {
         case -1838397861:
            ArrayList var2 = new ArrayList();
            ConfigurationSection var3 = _jvm_bridge_27(var1).getConfigurationSection(_str_2c6d96(0, 821134234));
            switch (var3 == null ? 1962314792 : 534382959) {
               case 534382959:
                  Iterator var4 = var3.getKeys(((972669949 ^ 972669949) != 0)).iterator();

                  while (true) {
                     switch (var4.hasNext() ? -977198847 : -785735343) {
                        case -977198847:
                           String var5 = (String)var4.next();
                           ConfigurationSection var6 = var3.getConfigurationSection(var5);
                           label83:
                           switch (var6 == null ? 2109607668 : -1208660466) {
                              case -1208660466:
                                 List var7 = _jvm_bridge_28(this, var6, var1.getName(), var5);
                                 switch (var7.isEmpty() ? 1134991047 : 351526971) {
                                    case 351526971:
                                       SettingMode var14 = switch (_str_2c6d96(5, 669285803).equalsIgnoreCase(var6.getString(_str_2c6d96(6, -2051150813)))
                                          ? -1939416085
                                          : -758275036) {
                                          case -1939416085 -> {
                                             yield SettingMode.SELECTOR;
                                             switch (-1392981531) {
                                                case -1392981531:
                                                default:
                                                   throw null;
                                             }
                                          }
                                          case -758275036 -> SettingMode.CYCLE;
                                          default -> throw null;
                                       };

                                       SettingMode var8 = var14;

                                       int var9 = switch (var6.isInt(_str_2c6d96(7, 1668655725)) ? 2015406489 : 106094230) {
                                          case 106094230 -> (178342146 ^ -178342147) + ((178342146 & -178342147) << 1);
                                          case 2015406489 -> {
                                             yield var6.getInt(_str_2c6d96(7, 1668655725));
                                             switch (783782408) {
                                                case 783782408:
                                                default:
                                                   throw null;
                                             }
                                          }
                                          default -> throw null;
                                       };
                                       var2.add(
                                          new SettingDefinition(
                                             var5,
                                             var8,
                                             _jvm_bridge_29(this, var6.get(_str_2c6d96(8, -1052012209)), var1.getName(), var5),
                                             var7,
                                             var6.getString(_str_2c6d96(9, -1090346719)),
                                             var9,
                                             var6.getString(_str_2c6d96(10, 517754404))
                                          )
                                       );
                                       break label83;
                                    case 1134991047:
                                       Logger var13 = this.log;
                                       String var12 = var1.getName().toLowerCase(Locale.ROOT);
                                       var13.warning(_str_2c6d96(3, -363339753) + var12 + _str_2c6d96(4, 1210895588) + var5);
                                       switch (-1730800895) {
                                          case -1730800895:
                                             break label83;
                                          default:
                                             throw null;
                                       }
                                    default:
                                       throw null;
                                 }
                              case 2109607668:
                                 Logger var10000 = this.log;
                                 String var10 = var1.getName().toLowerCase(Locale.ROOT);
                                 var10000.warning(_str_2c6d96(1, -1362740219) + var10 + _str_2c6d96(2, 211845400) + var5);
                                 switch (1525507182) {
                                    case 1525507182:
                                       break label83;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }

                           switch (-473970570) {
                              case -473970570:
                                 continue;
                              default:
                                 throw null;
                           }
                        case -785735343:
                           return List.copyOf(var2);
                        default:
                           throw null;
                     }
                  }
               case 1962314792:
                  return var2;
               default:
                  throw null;
            }
         case 1115941556:
            throw null;
         default:
            throw null;
      }
   }

   private List<SettingState> _native_api_18(ConfigurationSection var1, String var2, String var3) {
      if ((998 * 999 & 1) != 0) {
         throw null;
      } else {
         ArrayList var4 = new ArrayList();

         for (String var6 : var1.getKeys((((167497716 ^ -167497716) + ((167497716 & -167497716) << 1)) != 0))) {
            ConfigurationSection var7 = var1.getConfigurationSection(var6);
            if (var7 != null) {
               int var8;
               try {
                  var8 = Integer.parseInt(var6);
               } catch (NumberFormatException var10) {
                  continue;
               }

               SettingState var9 = _jvm_bridge_30(this, var8, var7, var2, var3);
               if (var9 != null) {
                  var4.add(var9);
               }
            }
         }

         var4.sort(Comparator.comparingInt(_jvm_bridge_31()));
         return List.copyOf(var4);
      }
   }

   private SettingState _native_api_19(int var1, ConfigurationSection var2, String var3, String var4) {
      switch ((7253 * 7254 & 1) != 0 ? 1477934270 : 1364254717) {
         case 1364254717:
            String var5 = var4 + new String(new char[]{(char)(23666 ^ 23644)}) + var1;
            Material var6 = _jvm_bridge_32(
               this,
               var2.getString(
                  new String(
                     new char[]{
                        (char)('鞑' ^ '韼'),
                        (char)(10186 ^ 10155),
                        (char)('꒑' ^ 'ꓥ'),
                        (char)(27150 ^ 27243),
                        (char)(18225 ^ 18243),
                        (char)(17572 ^ 17613),
                        (char)('ꗲ' ^ 'ꖓ'),
                        (char)('ꑒ' ^ 'ꐾ')
                     }
                  )
               ),
               var3,
               var5
            );

            return switch (var6 == null ? -1252293939 : 585840835) {
               case -1252293939 -> {
                  yield null;
                  switch (-513580158) {
                     case -513580158:
                     default:
                        throw null;
                  }
               }
               case 585840835 -> new SettingState(
               var1,
               var6,
               _jvm_bridge_33(this, var2, new String(new char[]{(char)(18017 ^ 17935), (char)(24301 ^ 24204), (char)('馇' ^ '駪'), (char)(28141 ^ 28040)})),
               List.copyOf(
                  var2.getStringList(new String(new char[]{(char)(21546 ^ 21574), (char)(14124 ^ 14147), (char)(25176 ^ 25130), (char)(18617 ^ 18652)}))
               ),
               _jvm_bridge_34(this, var2),
               _jvm_bridge_35(this, var2),
               _jvm_bridge_36(
                  this, var2.get(new String(new char[]{(char)('\udc33' ^ '\udc40'), (char)(7462 ^ 7498), (char)('엦' ^ '얉'), (char)('鶐' ^ '鷤')})), var3, var5
               ),
               _jvm_bridge_37(this, var2, _str_2c6d96(11, -57454844)),
               List.copyOf(var2.getStringList(_str_2c6d96(12, 1516835948))),
               _jvm_bridge_38(this, var2, _str_2c6d96(13, 941659350))
            );
               default -> throw null;
            };
         case 1477934270:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_20(ConfigurationSection var1) {
      switch ((1358 * 1359 & 1) != 0 ? 670046696 : -716567015) {
         case -716567015:
            ConfigurationSection var2 = var1.getConfigurationSection(
               new String(
                  new char[]{
                     (char)('ꟊ' ^ 'ꞧ'),
                     (char)(25769 ^ 25798),
                     (char)(29365 ^ 29393),
                     (char)(18377 ^ 18348),
                     (char)(12547 ^ 12655),
                     (char)('蠁' ^ '衞'),
                     (char)('蚑' ^ '蛵'),
                     (char)('閱' ^ '闐'),
                     (char)(13036 ^ 12952),
                     (char)('阪' ^ '陋')
                  }
               )
            );
            switch (var2 != null ? -1965128940 : 1699682047) {
               case -1965128940:
                  switch (var2.isDouble(
                        new String(
                           new char[]{
                              (char)('꼯' ^ '꽉'), (char)(22885 ^ 22793), (char)(8827 ^ 8724), (char)(24383 ^ 24414), (char)('謢' ^ '譖'), (char)(4794 ^ 4809)
                           }
                        )
                     )
                     ? 684317902
                     : -1187744156) {
                     case -1187744156:
                        break;
                     case 684317902:
                        return (int)var2.getDouble(
                           new String(
                              new char[]{
                                 (char)(49370 ^ 49340),
                                 (char)(15598 ^ 15490),
                                 (char)(18999 ^ 19032),
                                 (char)(9970 ^ 9875),
                                 (char)(4398 ^ 4442),
                                 (char)(31499 ^ 31608)
                              }
                           )
                        );
                     default:
                        throw null;
                  }
               case 1699682047:
                  return switch (var1.isInt(
                        new String(
                           new char[]{
                              (char)(28633 ^ 28596),
                              (char)('녶' ^ '넙'),
                              (char)(9527 ^ 9555),
                              (char)('\ue7fe' ^ '\ue79b'),
                              (char)(9549 ^ 9505),
                              (char)(17184 ^ 17279),
                              (char)('\udf89' ^ '\udfed'),
                              (char)(8705 ^ 8800),
                              (char)(22472 ^ 22460),
                              (char)(29394 ^ 29363)
                           }
                        )
                     )
                     ? -1087774156
                     : 1831576976) {
                     case -1087774156 -> {
                        yield var1.getInt(
                           new String(
                              new char[]{
                                 (char)('\udbce' ^ '\udba3'),
                                 (char)(31633 ^ 31742),
                                 (char)('\ueeec' ^ '\uee88'),
                                 (char)('\ud86b' ^ '\ud80e'),
                                 (char)('칠' ^ '츌'),
                                 (char)(12613 ^ 12570),
                                 (char)(6060 ^ 6088),
                                 (char)('쁡' ^ '쀀'),
                                 (char)(30544 ^ 30500),
                                 (char)('뽡' ^ '뼀')
                              }
                           )
                        );
                        switch (445642399) {
                           case 445642399:
                           default:
                              throw null;
                        }
                     }
                     case 1831576976 -> -37757621 + 37757621;
                     default -> throw null;
                  };
               default:
                  throw null;
            }
         case 670046696:
            throw null;
         default:
            throw null;
      }
   }

   private List<String> _native_api_21(ConfigurationSection var1) {
      switch ((5592 * 5593 & 1) != 0 ? 2057911423 : -1389393139) {
         case -1389393139:
            List var2 = var1.getStringList(
               new String(new char[]{(char)(15597 ^ 15502), (char)(12332 ^ 12352), (char)('ꘀ' ^ 'ꙩ'), (char)('ꃆ' ^ 'ꂥ'), (char)(16079 ^ 16036)})
            );
            switch (!var2.isEmpty() ? -1980833369 : 1519153749) {
               case -1980833369:
                  return List.copyOf(var2);
               case 1519153749:
                  String var3 = var1.getString(
                     new String(new char[]{(char)(13310 ^ 13213), (char)(20630 ^ 20730), (char)(26273 ^ 26312), (char)(14186 ^ 14089), (char)(28173 ^ 28262)})
                  );

                  return switch (var3 == null ? 242948711 : 472082247) {
                     case 242948711 -> {
                        yield List.of();
                        switch (-441982815) {
                           case -441982815:
                           default:
                              throw null;
                        }
                     }
                     case 472082247 -> List.of(var3);
                     default -> throw null;
                  };
               default:
                  throw null;
            }
         case 2057911423:
            throw null;
         default:
            throw null;
      }
   }

   private Material _native_api_22(String var1, String var2, String var3) {
      switch ((2945 * 2946 & 1) != 0 ? -940247280 : -359359610) {
         case -940247280:
            throw null;
         case -359359610:
            switch (var1 != null ? -411454699 : 1915397168) {
               case -411454699:
                  switch (!var1.isBlank() ? 258398631 : -1940730055) {
                     case -1940730055:
                        break;
                     case 258398631:
                        Material var4 = Material.matchMaterial(var1);
                        switch (var4 == null ? 142726215 : 672790027) {
                           case 142726215:
                              var4 = Material.matchMaterial(
                                 var1.toUpperCase(Locale.ROOT)
                                    .replace((char)(52059504 ^ 52059485), (char)((139915531 ^ -139915436) + ((139915531 & -139915436) << 1)))
                              );
                           case 672790027:
                              switch (var4 != null ? -1032364628 : -820091308) {
                                 case -1032364628:
                                    return var4;
                                 case -820091308:
                                    Logger var10000 = this.log;
                                    String var5 = var2.toLowerCase(Locale.ROOT);
                                    var10000.warning(
                                       new String(
                                             new char[]{
                                                (char)(8330 ^ 9399),
                                                (char)('꠲' ^ '갇'),
                                                (char)(6426 ^ 7464),
                                                (char)(7181 ^ 6200),
                                                (char)(24790 ^ 25750),
                                                (char)(12104 ^ 11125),
                                                (char)(21710 ^ 20613),
                                                (char)(32143 ^ 31158),
                                                (char)(18059 ^ 18091),
                                                (char)(25200 ^ 25117),
                                                (char)(5570 ^ 5539),
                                                (char)('\uedeb' ^ '\ued9f'),
                                                (char)(13631 ^ 13658),
                                                (char)('샬' ^ '삞'),
                                                (char)(29073 ^ 29176),
                                                (char)('뒐' ^ '등'),
                                                (char)(18317 ^ 18401),
                                                (char)('숊' ^ '숪'),
                                                (char)(9779 ^ 8705),
                                                (char)(23121 ^ 23153)
                                             }
                                          )
                                          + var5
                                          + new String(new char[]{(char)(31774 ^ 31780), (char)(31438 ^ 31470)})
                                          + var3
                                    );
                                    return null;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 1915397168:
                  Logger var8 = this.log;
                  String var7 = var2.toLowerCase(Locale.ROOT);
                  var8.warning(
                     new String(
                           new char[]{
                              (char)(20517 ^ 21528),
                              (char)('ꟸ' ^ 'ꏍ'),
                              (char)(10074 ^ 8984),
                              (char)(9295 ^ 9327),
                              (char)(23841 ^ 23884),
                              (char)('혏' ^ '홮'),
                              (char)('덐' ^ '댤'),
                              (char)('鮂' ^ '鯧'),
                              (char)(20958 ^ 20908),
                              (char)(14575 ^ 14470),
                              (char)('댢' ^ '덃'),
                              (char)('雫' ^ '隇'),
                              (char)('鰳' ^ '鰓'),
                              (char)(22792 ^ 23866),
                              (char)(30621 ^ 30653)
                           }
                        )
                        + var7
                        + _str_2c6d96(4, 1210895588)
                        + var3
                  );
                  return null;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private List<Integer> _native_api_23(Object var1, String var2, String var3) {
      if ((2714 * 2715 & 1) != 0) {
         throw null;
      } else {
         ArrayList var4 = new ArrayList();
         if (var1 == null) {
            return var4;
         } else {
            String[] var5 = String.valueOf(var1).split(new String(new char[]{(char)(15475 ^ 15455)}));
            int var6 = var5.length;

            for (int var7 = -290609310 ^ -290609310; var7 < var6; var7++) {
               String var8 = var5[var7];
               String var9 = var8.trim();
               if (!var9.isEmpty()) {
                  try {
                     var4.add(Integer.parseInt(var9));
                  } catch (NumberFormatException var13) {
                     Logger var10000 = this.log;
                     String var11 = var2.toLowerCase(Locale.ROOT);
                     var10000.warning(
                        new String(
                              new char[]{
                                 (char)(21704 ^ 20725),
                                 (char)('ꌈ' ^ 'ꜽ'),
                                 (char)('餌' ^ '鴾'),
                                 (char)('삍' ^ '쒸'),
                                 (char)('ꎿ' ^ 'ꟿ'),
                                 (char)('\ue579' ^ '\ue144'),
                                 (char)('舋' ^ '虀'),
                                 (char)(13091 ^ 14106),
                                 (char)(15760 ^ 15792),
                                 (char)('뱉' ^ '밺'),
                                 (char)(12960 ^ 13004),
                                 (char)(18989 ^ 19010),
                                 (char)('貘' ^ '賬'),
                                 (char)('쟞' ^ '쟾'),
                                 (char)(20302 ^ 19324),
                                 (char)(23916 ^ 23884)
                              }
                           )
                           + var11
                           + new String(new char[]{(char)(21203 ^ 21225), (char)(20781 ^ 20749)})
                           + var3
                     );
                  }
               }
            }

            return List.copyOf(var4);
         }
      }
   }

   private String _native_api_24(ConfigurationSection var1, String var2) {
      switch ((4185 * 4186 & 1) != 0 ? -1182768814 : 1770951579) {
         case -1182768814:
            throw null;
         case 1770951579:
            String var3 = var1.getString(var2);

            return switch (var3 == null ? 1614882213 : -471972338) {
               case -471972338 -> var3;
               case 1614882213 -> {
                  yield "";
                  switch (-1710733748) {
                     case -1710733748:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
         default:
            throw null;
      }
   }

   private static ToIntFunction _jvm_bridge_25() {
      return SettingState::index;
   }

   private static void _native_clinit_26() {
      _c_39402a = new String[20];
      _b_d107c7 = new byte[20][];
      _str_chunk_0();
      _str_chunk_1();
      _sec_26e89a();
   }

   private static YamlConfiguration _jvm_bridge_27(File var0) {
      return SqlYamlConfiguration.loadConfiguration(var0);
   }

   private static List _jvm_bridge_28(SettingsParser var0, ConfigurationSection var1, String var2, String var3) {
      return var0.states(var1, var2, var3);
   }

   private static List _jvm_bridge_29(SettingsParser var0, Object var1, String var2, String var3) {
      return var0.slots(var1, var2, var3);
   }

   private static SettingState _jvm_bridge_30(SettingsParser var0, int var1, ConfigurationSection var2, String var3, String var4) {
      return var0.state(var1, var2, var3, var4);
   }

   private static ToIntFunction _jvm_bridge_31() {
      return _lambda_bridge_9();
   }

   private static Material _jvm_bridge_32(SettingsParser var0, String var1, String var2, String var3) {
      return var0.material(var1, var2, var3);
   }

   private static String _jvm_bridge_33(SettingsParser var0, ConfigurationSection var1, String var2) {
      return var0.text(var1, var2);
   }

   private static List _jvm_bridge_34(SettingsParser var0, ConfigurationSection var1) {
      return var0.commands(var1);
   }

   private static int _jvm_bridge_35(SettingsParser var0, ConfigurationSection var1) {
      return var0.modelData(var1);
   }

   private static List _jvm_bridge_36(SettingsParser var0, Object var1, String var2, String var3) {
      return var0.slots(var1, var2, var3);
   }

   private static String _jvm_bridge_37(SettingsParser var0, ConfigurationSection var1, String var2) {
      return var0.text(var1, var2);
   }

   private static String _jvm_bridge_38(SettingsParser var0, ConfigurationSection var1, String var2) {
      return var0.text(var1, var2);
   }
}
