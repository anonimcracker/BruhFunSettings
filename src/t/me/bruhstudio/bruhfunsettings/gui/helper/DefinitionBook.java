package t.me.bruhstudio.bruhfunsettings.gui.helper;

import java.io.File;
import java.io.FilenameFilter;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;
import org.bukkit.NamespacedKey;
import org.bukkit.configuration.file.YamlConfiguration;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunsettings.model.SettingDefinition;
import t.me.bruhstudio.bruhfunsettings.storage.SqlFiles;
import t.me.bruhstudio.bruhfunsettings.storage.SqlYamlConfiguration;

public final class DefinitionBook {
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
   private static final String ID_KEY = "id";
   private final Logger log;
   private final File home;
   private final SettingsParser parser;
   private final Map<String, List<SettingDefinition>> rp = new HashMap<>();
   private final Map<String, List<SettingDefinition>> noRp = new HashMap<>();
   private static String[] _c_6e1c16;
   private static byte[][] _b_b7e9fe;

   public DefinitionBook(Logger var1, File var2) {
      this.log = var1;
      this.home = new File(var2, new String(new char[]{(char)(20546 ^ 20485), (char)(11968 ^ 11957), (char)('횺' ^ '훓'), (char)('鈀' ^ '鉳')}));
      this.parser = new SettingsParser(var1);
   }

   public void scan() {
      this._native_api_12();
   }

   public List<SettingDefinition> definitions(@Nullable NamespacedKey var1, boolean var2) {
      return this._native_api_13(var1, var2);
   }

   @Nullable
   public SettingDefinition find(String var1) {
      return this._native_api_14(var1);
   }

   @Nullable
   private SettingDefinition find(String var1, Map<String, List<SettingDefinition>> var2) {
      return this._native_api_15(var1, var2);
   }

   private void scan(File var1, Map<String, List<SettingDefinition>> var2) {
      this._native_api_16(var1, var2);
   }

   private static FilenameFilter _lambda_bridge_7() {
      return _jvm_bridge_18();
   }

   private static void _sec_2bf944() {
   }

   static {
      _native_clinit_19();
   }

   private static String _str_b5efc1(int var0, int var1) {
      String var2 = _c_6e1c16[var0];
      switch (var2 != null ? -351072218 : -275736831) {
         case -351072218:
            return var2;
         case -275736831:
            byte[] var3 = _b_b7e9fe[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -56,
               52,
               -51,
               113,
               -114,
               10,
               -117,
               19,
               94,
               -3,
               -78,
               -23,
               90,
               -24,
               86,
               -33,
               -57,
               16,
               -40,
               -29,
               -70,
               -113,
               -116,
               22,
               124,
               -63,
               -14,
               -3,
               60,
               -113,
               -13,
               13
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 737610527 : -110848684) {
                  case -110848684:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_6e1c16[var0] = var7;
                     return var7;
                  case 737610527:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1658297804) {
                        case 1658297804:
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
      _b_b7e9fe[0] = new byte[]{90, -101};
      _b_b7e9fe[1] = new byte[]{
         -7,
         4,
         -96,
         101,
         -66,
         5,
         22,
         98,
         5,
         -96,
         -79,
         -103,
         59,
         -76,
         107,
         -82,
         -109,
         77,
         -33,
         -109,
         -39,
         -46,
         -116,
         103,
         35,
         -100,
         -4,
         -116,
         99,
         34,
         39,
         -56,
         9,
         105,
         -62,
         -16
      };
      _b_b7e9fe[2] = new byte[]{
         17,
         110,
         -8,
         -49,
         -85,
         -64,
         -65,
         -111,
         122,
         5,
         -122,
         106,
         127,
         44,
         99,
         101,
         -30,
         -48,
         -19,
         88,
         111,
         37,
         -44,
         -59,
         60,
         -101,
         -57,
         73,
         25,
         69,
         -58,
         -67,
         -20,
         -50,
         -7,
         -15,
         -85,
         -58,
         -66,
         -91,
         123,
         58,
         -122,
         97
      };
      _b_b7e9fe[3] = new byte[]{-63, 121, 48, 23, -121, 66, 119, 77, 87, -68, 78, -74, 83, -95, -85, -72, 62, 57, 72, -42, -42, -90, 29, 34, 43, 24};
      _b_b7e9fe[4] = new byte[]{-99, -120, 39, 22};
      _b_b7e9fe[5] = new byte[]{-42, -44, 53, 60, -45, -1, 120, 82, 15, 70, 71, -91, 30, 25};
      _b_b7e9fe[6] = new byte[]{54, -23, 127, -110, 104, -45, 109, -16, -96, 53, 17, 4, -72, 61, -28, 44, 119, -54, 127, 0, 70, 70, 56, -7};
      _b_b7e9fe[7] = new byte[]{115, 79, -80, 104, 118, 99, -32, 8, -72};
      _b_b7e9fe[8] = new byte[]{-79, 80, -101, -38, -72, 99, -34};
      _b_b7e9fe[9] = new byte[]{-8, 10, -41, -96, -86};
      _b_b7e9fe[10] = new byte[]{-54, 106, 24, 8, -116, 85};
   }

   private void _native_api_12() {
      switch ((5648 * 5649 & 1) != 0 ? -1853266654 : 1754787529) {
         case -1853266654:
            throw null;
         case 1754787529:
            this.rp.clear();
            this.noRp.clear();
            _jvm_bridge_20(
               this,
               new File(
                  this.home,
                  new String(
                     new char[]{(char)('\udd7f' ^ '\udd11'), (char)(4327 ^ 4232), (char)(11251 ^ 11230), (char)('쎨' ^ '쏚'), (char)('\ued28' ^ '\ued58')}
                  )
               ),
               this.noRp
            );
            _jvm_bridge_21(this, new File(this.home, new String(new char[]{(char)(13970 ^ 14048), (char)('꿤' ^ '꾔')})), this.rp);
            return;
         default:
            throw null;
      }
   }

   private List<SettingDefinition> _native_api_13(NamespacedKey var1, boolean var2) {
      switch ((5214 * 5215 & 1) != 0 ? -1295539616 : 364917739) {
         case -1295539616:
            throw null;
         case 364917739:
            switch (var1 == null ? 1751084290 : 748787709) {
               case 748787709:
                  String var3;
                  List var4 = (List)(switch (var2 ? -1525318603 : 1344768312) {
                     case -1525318603 -> {
                        yield this.rp;
                        switch (1091845677) {
                           case 1091845677:
                           default:
                              throw null;
                        }
                     }
                     case 1344768312 -> this.noRp;
                     default -> throw null;
                  }).get(var3 = var1.getKey());
                  switch (var4 != null ? -236256425 : -1769346354) {
                     case -1769346354:
                        List var5 = (List)(switch (var2 ? -1632716745 : 1054633260) {
                           case -1632716745 -> {
                              yield this.noRp;
                              switch (-1299342636) {
                                 case -1299342636:
                                 default:
                                    throw null;
                              }
                           }
                           case 1054633260 -> this.rp;
                           default -> throw null;
                        }).get(var3);

                        return switch (var5 == null ? -1979647407 : -166218887) {
                           case -1979647407 -> {
                              yield List.of();
                              switch (1834082292) {
                                 case 1834082292:
                                 default:
                                    throw null;
                              }
                           }
                           case -166218887 -> var5;
                           default -> throw null;
                        };
                     case -236256425:
                        return var4;
                     default:
                        throw null;
                  }
               case 1751084290:
                  return List.of();
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private SettingDefinition _native_api_14(String var1) {
      switch ((3911 * 3912 & 1) != 0 ? 581433234 : 1761400689) {
         case 581433234:
            throw null;
         case 1761400689:
            SettingDefinition var2 = _jvm_bridge_22(this, var1, this.rp);

            return switch (var2 != null ? 60425672 : 1707291854) {
               case 60425672 -> {
                  yield var2;
                  switch (510621746) {
                     case 510621746:
                     default:
                        throw null;
                  }
               }
               case 1707291854 -> _jvm_bridge_23(this, var1, this.noRp);
               default -> throw null;
            };
         default:
            throw null;
      }
   }

   private SettingDefinition _native_api_15(String var1, Map<String, List<SettingDefinition>> var2) {
      Iterator var3 = switch ((7818 * 7819 & 1) != 0 ? 13251699 : 1005705560) {
         case 13251699 -> throw null;
         case 1005705560 -> var2.values().iterator();
         default -> throw null;
      };

      label53:
      while (true) {
         switch (var3.hasNext() ? -648365365 : -1227780568) {
            case -1227780568:
               return null;
            case -648365365:
               List var4 = (List)var3.next();
               Iterator var5 = var4.iterator();

               while (true) {
                  switch (var5.hasNext() ? -1031156451 : 1483730798) {
                     case -1031156451:
                        SettingDefinition var6 = (SettingDefinition)var5.next();
                        switch (!_jvm_bridge_24(var6).equalsIgnoreCase(var1) ? -2008422761 : 2040676403) {
                           case -2008422761:
                              switch (2105137176) {
                                 case 2105137176:
                                    continue;
                                 default:
                                    throw null;
                              }
                           case 2040676403:
                              return var6;
                           default:
                              throw null;
                        }
                     case 1483730798:
                        switch (1609784374) {
                           case 1609784374:
                              continue label53;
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

   private void _native_api_16(File var1, Map<String, List<SettingDefinition>> var2) {
      switch ((3664 * 3665 & 1) != 0 ? 424083073 : -1972374720) {
         case -1972374720:
            File[] var3 = _jvm_bridge_26(var1, _jvm_bridge_25());
            switch (var3 == null ? 494948634 : -452376809) {
               case -452376809:
                  File[] var4 = var3;
                  int var5 = var3.length;
                  int var6 = 1540068534 ^ 1540068534;

                  while (true) {
                     switch (var6 < var5 ? -1246111478 : -1047369559) {
                        case -1246111478:
                           File var7 = var4[var6];
                           String var9 = _jvm_bridge_27(var7).getString(_str_b5efc1(0, 1066060795));

                           NamespacedKey var15 = switch (var9 == null ? -1255509864 : -1708378655) {
                              case -1708378655 -> NamespacedKey.fromString(var9);
                              case -1255509864 -> {
                                 yield null;
                                 switch (-926479844) {
                                    case -926479844:
                                    default:
                                       throw null;
                                 }
                              }
                              default -> throw null;
                           };

                           NamespacedKey var8 = var15;
                           label63:
                           switch (var8 == null ? 749155304 : -1229905857) {
                              case -1229905857:
                                 List var11 = _jvm_bridge_28(this.parser, var7);
                                 switch (var2.putIfAbsent(var8.getKey(), var11) == null ? 65633820 : -390569927) {
                                    case -390569927:
                                       Logger var17 = this.log;
                                       String var13 = var7.getName().toLowerCase();
                                       var17.warning(_str_b5efc1(3, -450037287) + var9 + _str_b5efc1(4, 1196977269) + var13);
                                       break label63;
                                    case 65633820:
                                       switch (-1861792755) {
                                          case -1861792755:
                                             break label63;
                                          default:
                                             throw null;
                                       }
                                    default:
                                       throw null;
                                 }
                              case 749155304:
                                 Logger var16 = this.log;
                                 String var14 = var7.getName().toLowerCase();
                                 var16.warning(_str_b5efc1(1, -1581412895) + var14 + _str_b5efc1(2, 65370869));
                                 switch (1609093074) {
                                    case 1609093074:
                                       break label63;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }

                           var6++;
                           switch (631674125) {
                              case 631674125:
                                 continue;
                              default:
                                 throw null;
                           }
                        case -1047369559:
                           return;
                        default:
                           throw null;
                     }
                  }
               case 494948634:
                  Logger var10000 = this.log;
                  String var12 = String.valueOf(var1);
                  var10000.warning(
                     new String(
                           new char[]{
                              (char)('\udf39' ^ '\udb06'),
                              (char)(16860 ^ 17900),
                              (char)(25766 ^ 24729),
                              (char)('띓' ^ '덩'),
                              (char)(20600 ^ 21576),
                              (char)(12214 ^ 12182)
                           }
                        )
                        + var12
                        + new String(
                           new char[]{
                              (char)(27482 ^ 27514),
                              (char)('袺' ^ '貇'),
                              (char)(27511 ^ 28482),
                              (char)(12524 ^ 12492),
                              (char)(24883 ^ 25870),
                              (char)('飭' ^ '鳝'),
                              (char)('촇' ^ '줾'),
                              (char)(14706 ^ 15686),
                              (char)(16760 ^ 17741),
                              (char)('찆' ^ '젻'),
                              (char)(8447 ^ 9423),
                              (char)(14596 ^ 14632),
                              (char)(11560 ^ 11528),
                              (char)('ꮣ' ^ '꾞'),
                              (char)(14191 ^ 13151),
                              (char)('\udee3' ^ '\udaa2'),
                              (char)(18093 ^ 17135),
                              (char)('\udb87' ^ '\udfc7'),
                              (char)(12647 ^ 13657),
                              (char)('钥' ^ '邜'),
                              (char)(16290 ^ 15256),
                              (char)('颎' ^ '鲶'),
                              (char)(9562 ^ 9594),
                              (char)('ꔽ' ^ 'ꄅ'),
                              (char)('꺑' ^ 'ꪦ'),
                              (char)('髿' ^ '髟'),
                              (char)('꺰' ^ 'ꪍ'),
                              (char)('飽' ^ '鳈'),
                              (char)('藶' ^ '膧'),
                              (char)('鵽' ^ '鵝'),
                              (char)(19667 ^ 18670),
                              (char)(19923 ^ 18918),
                              (char)('쵀' ^ '쵠'),
                              (char)(16202 ^ 15229),
                              (char)('ꮜ' ^ '꾬'),
                              (char)('뜉' ^ '댺'),
                              (char)(29609 ^ 30697),
                              (char)('엝' ^ '솞'),
                              (char)(8646 ^ 9712),
                              (char)(31166 ^ 32139),
                              (char)('헕' ^ '퇨'),
                              (char)(24615 ^ 25708)
                           }
                        )
                  );
                  return;
               default:
                  throw null;
            }
         case 424083073:
            throw null;
         default:
            throw null;
      }
   }

   private static boolean _native_api_17(File var0, String var1) {
      switch ((579 * 580 & 1) != 0 ? 1691483079 : -1399617855) {
         case -1399617855:
            return var1.endsWith(new String(new char[]{(char)(8844 ^ 8866), (char)(23246 ^ 23223), (char)('蚳' ^ '蛞'), (char)('숛' ^ '쉷')}));
         case 1691483079:
            throw null;
         default:
            throw null;
      }
   }

   private static FilenameFilter _jvm_bridge_18() {
      return (var0, var1) -> _native_api_17(var0, var1);
   }

   private static void _native_clinit_19() {
      _c_6e1c16 = new String[11];
      _b_b7e9fe = new byte[11][];
      _str_chunk_0();
      _sec_2bf944();
   }

   private static void _jvm_bridge_20(DefinitionBook var0, File var1, Map var2) {
      var0.scan(var1, var2);
   }

   private static void _jvm_bridge_21(DefinitionBook var0, File var1, Map var2) {
      var0.scan(var1, var2);
   }

   private static SettingDefinition _jvm_bridge_22(DefinitionBook var0, String var1, Map var2) {
      return var0.find(var1, var2);
   }

   private static SettingDefinition _jvm_bridge_23(DefinitionBook var0, String var1, Map var2) {
      return var0.find(var1, var2);
   }

   private static String _jvm_bridge_24(SettingDefinition var0) {
      return var0.key();
   }

   private static FilenameFilter _jvm_bridge_25() {
      return _lambda_bridge_7();
   }

   private static File[] _jvm_bridge_26(File var0, FilenameFilter var1) {
      return SqlFiles.listFiles(var0, var1);
   }

   private static YamlConfiguration _jvm_bridge_27(File var0) {
      return SqlYamlConfiguration.loadConfiguration(var0);
   }

   private static List _jvm_bridge_28(SettingsParser var0, File var1) {
      return var0.parse(var1);
   }
}
