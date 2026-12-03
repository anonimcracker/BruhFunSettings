package t.me.bruhstudio.bruhfunsettings.setting.config;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.logging.Logger;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.Plugin;
import t.me.bruhstudio.bruhfunsettings.storage.SqlYamlConfiguration;

final class SettingsSource {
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
   private final Plugin provider;
   private final Plugin owner;
   private final String resource;
   private final Path file;
   private final File legacy;
   private static String[] _c_7d9986;
   private static byte[][] _b_e6cb82;

   SettingsSource(Plugin var1, Plugin var2, String var3, File var4) {
      this.provider = var1;
      this.owner = var2;
      this.resource = var3;
      this.legacy = var4;
      if (var3 != null && !var3.isBlank()) {
         Path var5 = var1.getDataFolder()
            .toPath()
            .toAbsolutePath()
            .normalize()
            .resolve(
               new String(
                  new char[]{
                     (char)('镤' ^ '锷'),
                     (char)('줷' ^ '쥒'),
                     (char)('規' ^ '觻'),
                     (char)('쓃' ^ '쒷'),
                     (char)('麒' ^ '黻'),
                     (char)('퐏' ^ '푡'),
                     (char)(11174 ^ 11201),
                     (char)('ꀴ' ^ 'ꁇ')
                  }
               )
            )
            .resolve(var2.getName());
         this.file = var5.resolve(var3).normalize();
         if (this.file.equals(var5)
            || !this.file.startsWith(var5)
            || !var3.endsWith(new String(new char[]{(char)('필' ^ '핪'), (char)(16535 ^ 16622), (char)(31877 ^ 31976), (char)(13669 ^ 13577)}))
               && !var3.endsWith(new String(new char[]{(char)('赪' ^ '资'), (char)(25034 ^ 25011), (char)('쒸' ^ '쓙'), (char)('舼' ^ '艑'), (char)(9142 ^ 9178)}))) {
            throw new IllegalArgumentException(
               new String(
                     new char[]{
                        (char)('븲' ^ '먏'),
                        (char)(10526 ^ 11563),
                        (char)('铴' ^ '郆'),
                        (char)('\ue8a2' ^ '\uec97'),
                        (char)(29459 ^ 30547),
                        (char)('휎' ^ '팳'),
                        (char)(30055 ^ 28972),
                        (char)('ꑉ' ^ 'ꁰ'),
                        (char)(24158 ^ 24190),
                        (char)(23998 ^ 22913),
                        (char)('쌥' ^ '읦'),
                        (char)(8187 ^ 7097),
                        (char)(31351 ^ 32315),
                        (char)(30825 ^ 30793),
                        (char)(32673 ^ 31644),
                        (char)('ꕹ' ^ 'ꅉ'),
                        (char)(19699 ^ 18610),
                        (char)(26365 ^ 25279),
                        (char)('뇷' ^ '떷'),
                        (char)(28642 ^ 27612),
                        (char)(18320 ^ 17317),
                        (char)(23485 ^ 24455),
                        (char)(10693 ^ 10751),
                        (char)('뷪' ^ '뷊')
                     }
                  )
                  + var3
            );
         }
      } else {
         throw new IllegalArgumentException(_str_ebbf27(0, 2100225457));
      }
   }

   YamlConfiguration load() {
      return this._native_api_12();
   }

   private void fill(ConfigurationSection var1, ConfigurationSection var2, String var3, LinkedHashSet<String> var4) {
      this._native_api_13(var1, var2, var3, var4);
   }

   private void migrate(YamlConfiguration var1) throws IOException {
      this._native_api_14(var1);
   }

   String shown() {
      return this._native_api_15();
   }

   private static void _sec_be2f4c() {
   }

   static {
      _native_clinit_16();
   }

   private static String _str_ebbf27(int var0, int var1) {
      String var2 = _c_7d9986[var0];
      switch (var2 != null ? 51827600 : -304439302) {
         case -304439302:
            byte[] var3 = _b_e6cb82[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               123,
               110,
               36,
               20,
               -82,
               103,
               91,
               -54,
               103,
               -22,
               113,
               -89,
               -105,
               106,
               -95,
               93,
               99,
               -61,
               -80,
               -40,
               -53,
               55,
               9,
               16,
               48,
               -23,
               -44,
               -98,
               -28,
               18,
               -41,
               37
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -427016662 : 194765111) {
                  case -427016662:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-713915394) {
                        case -713915394:
                           continue;
                        default:
                           throw null;
                     }
                  case 194765111:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_7d9986[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 51827600:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_e6cb82[0] = new byte[]{
         26,
         54,
         -38,
         -36,
         63,
         83,
         -10,
         103,
         108,
         -33,
         -17,
         10,
         -111,
         95,
         63,
         -16,
         111,
         6,
         79,
         37,
         -86,
         103,
         -10,
         -20,
         80,
         -113,
         43,
         99,
         -124,
         118,
         -39,
         -120,
         119,
         91,
         -70,
         -72,
         -98,
         83,
         -9,
         102,
         86,
         -33,
         -31,
         10,
         -109,
         95,
         53
      };
      _b_e6cb82[1] = new byte[]{-11, -67};
      _b_e6cb82[2] = new byte[]{
         -83,
         -34,
         -76,
         -31,
         -110,
         73,
         -53,
         58,
         91,
         -54,
         -31,
         84,
         -85,
         65,
         49,
         -87,
         95,
         -18,
         33,
         18,
         7,
         119,
         -13,
         -127,
         103,
         -88,
         26,
         14,
         -113,
         82,
         47,
         68,
         71,
         70,
         -76,
         -30,
         98,
         -99,
         122,
         -7,
         -79,
         90
      };
      _b_e6cb82[3] = new byte[]{
         102,
         -102,
         125,
         6,
         67,
         -2,
         109,
         -68,
         42,
         115,
         70,
         -47,
         -35,
         -13,
         -112,
         43,
         44,
         90,
         -119,
         -81,
         -69,
         -81,
         11,
         -105,
         45,
         29,
         -115,
         -119,
         -8,
         -38,
         -113,
         0,
         103,
         -89,
         125,
         13,
         -77,
         -105,
         2,
         -41,
         122,
         27,
         -40
      };
      _b_e6cb82[4] = new byte[]{-126, 42};
      _b_e6cb82[5] = new byte[]{
         27,
         127,
         -56,
         -63,
         36,
         -29,
         -74,
         32,
         -19,
         110,
         -99,
         112,
         29,
         -18,
         76,
         -74,
         -23,
         71,
         92,
         15,
         64,
         -115,
         21,
         -85,
         -21,
         9,
         107,
         37,
         55,
         -13,
         94,
         -98,
         -96,
         -114,
         -102,
         -82,
         70,
         -121,
         -28,
         113,
         -77,
         10,
         -60,
         29,
         117,
         -117,
         40,
         23,
         -23,
         79,
         92,
         2,
         64,
         -121,
         -28,
         -8,
         -69,
         88,
         56,
         74,
         110,
         -102,
         59,
         -11,
         -15,
         -25
      };
      _b_e6cb82[6] = new byte[]{
         -93,
         -91,
         -105,
         93,
         119,
         -111,
         -23,
         -68,
         -65,
         45,
         -61,
         -46,
         78,
         -110,
         19,
         44,
         75,
         97,
         86,
         -64,
         115,
         -108,
         -46,
         8,
         -125,
         -70,
         102,
         -23,
         60,
         -44,
         100,
         109,
         -93,
         -88,
         -106,
         97,
         118,
         -86,
         -24,
         -125,
         -65,
         41,
         51,
         -65,
         33,
         -56,
         65,
         68,
         -22,
         97,
         81,
         -63,
         65,
         -107,
         -22,
         9,
         -70,
         74,
         4,
         -121,
         111,
         -79,
         0,
         60,
         -15,
         39,
         102
      };
      _b_e6cb82[7] = new byte[]{-55, -16, -23, 95, 95, -20, -99, -115, -102, 47, -79, -19, 127, -27};
   }

   private static void _str_chunk_1() {
      _b_e6cb82[8] = new byte[]{25, 76, -59, -15, -44, 65, -18, 47, 5, -35, -127, 76, -23, 64, 64, -88, 79, -26, 68, 61, -85, 1, -18, -7};
      _b_e6cb82[9] = new byte[]{124, -56, -117, -109, -22, -45, -30, 79, 61};
      _b_e6cb82[10] = new byte[]{26, 104, 68, 34, -128, 108, 56};
      _b_e6cb82[11] = new byte[]{-72, -66, 10, -60, 121};
      _b_e6cb82[12] = new byte[]{122, -119, -25, 107, -81, -127};
   }

   private YamlConfiguration _native_api_12() {
      if ((131 * 132 & 1) != 0) {
         throw null;
      } else {
         try {
            SqlYamlConfiguration var5;
            try (InputStream var1 = this.owner.getResource(this.resource)) {
               SqlYamlConfiguration var2 = new SqlYamlConfiguration();
               var2.options().pathSeparator((char)(-163113876 + 163113907));
               if (var1 != null) {
                  var2.load(new InputStreamReader(var1, StandardCharsets.UTF_8));
               } else if (this.legacy == null) {
                  throw new IOException(
                     new String(
                        new char[]{
                           (char)(9911 ^ 8951),
                           (char)(25622 ^ 24611),
                           (char)(24661 ^ 25620),
                           (char)('햑' ^ '퇒'),
                           (char)('럗' ^ '뎗'),
                           (char)(18810 ^ 19771),
                           (char)('샾' ^ '샞'),
                           (char)(5528 ^ 4518),
                           (char)('턓' ^ '핑'),
                           (char)(12902 ^ 13863),
                           (char)(5162 ^ 4201),
                           (char)('ꝭ' ^ 'ꌯ'),
                           (char)('鴌' ^ '饍'),
                           (char)('룗' ^ '법'),
                           (char)('\ue428' ^ '\ue01a'),
                           (char)(21278 ^ 22365),
                           (char)(11417 ^ 10412),
                           (char)('뀮' ^ '둬'),
                           (char)(10373 ^ 10405),
                           (char)(20354 ^ 19376),
                           (char)(13321 ^ 13353),
                           (char)('\udd97' ^ '\uddfd'),
                           (char)('둝' ^ '됼'),
                           (char)(21171 ^ 21185)
                        }
                     )
                  );
               }

               if (!Files.isRegularFile(this.file)) {
                  _jvm_bridge_17(this, var2);
               }

               SqlYamlConfiguration var3 = new SqlYamlConfiguration();
               var3.options().pathSeparator((char)((78100182 ^ -78100151) + ((78100182 & -78100151) << 1)));
               var3.load(this.file.toFile());
               LinkedHashSet var4 = new LinkedHashSet();
               _jvm_bridge_18(this, var3, var2, "", var4);
               if (!var4.isEmpty()) {
                  _jvm_bridge_19(var3, this.file);
                  Logger var10000 = this.provider.getLogger();
                  String var10001 = _jvm_bridge_20(this);
                  String var12 = String.join(_str_ebbf27(1, -484838494), var4);
                  String var11 = var10001;
                  var10000.info(var11 + _str_ebbf27(2, 1094750444) + var12);
               }

               var3.options().pathSeparator((char)(-210664472 + 210664518));
               var5 = var3;
            }

            return var5;
         } catch (Exception var10) {
            String var10002 = _jvm_bridge_21(this);
            String var7 = var10.getMessage();
            String var6 = var10002;
            throw new IllegalArgumentException(_str_ebbf27(3, -1484174899) + var6 + _str_ebbf27(4, 99837123) + var7, var10);
         }
      }
   }

   private void _native_api_13(ConfigurationSection var1, ConfigurationSection var2, String var3, LinkedHashSet<String> var4) {
      switch ((2026 * 2027 & 1) != 0 ? -188690437 : -1425521802) {
         case -1425521802:
            Iterator var5 = var2.getKeys((((97003921 ^ -97003921) + ((97003921 & -97003921) << 1)) != 0)).iterator();

            while (true) {
               switch (var5.hasNext() ? -136593829 : 544606648) {
                  case -136593829:
                     String var6 = (String)var5.next();

                     String var10000 = switch (var3.isEmpty() ? -2062147790 : -2093031447) {
                        case -2093031447 -> var3 + new String(new char[]{(char)(15619 ^ 15661)}) + var6;
                        case -2062147790 -> {
                           yield var6;
                           switch (-1619100817) {
                              case -1619100817:
                              default:
                                 throw null;
                           }
                        }
                        default -> throw null;
                     };

                     String var7 = var10000;
                     Object var8 = var2.get(var6);
                     label72:
                     switch (var8 instanceof ConfigurationSection ? -1616769650 : 585769071) {
                        case -1616769650:
                           ConfigurationSection var9 = (ConfigurationSection)var8;
                           switch (!var1.contains(var6) ? -364131507 : 1642165014) {
                              case -364131507:
                                 var1.createSection(var6);
                              case 1642165014:
                                 ConfigurationSection var10 = var1.getConfigurationSection(var6);
                                 switch (var10 != null ? -631514000 : -406943928) {
                                    case -631514000:
                                       _jvm_bridge_22(this, var10, var9, var7, var4);
                                    case -406943928:
                                       switch (1719732536) {
                                          case 1719732536:
                                             break label72;
                                          default:
                                             throw null;
                                       }
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        case 585769071:
                           switch (!var1.contains(var6) ? 1900855648 : -1805500136) {
                              case -1805500136:
                                 break label72;
                              case 1900855648:
                                 var1.set(var6, _jvm_bridge_23(var8));
                                 var4.add(var7);
                                 break label72;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }

                     switch (1957984792) {
                        case 1957984792:
                           continue;
                        default:
                           throw null;
                     }
                  case 544606648:
                     return;
                  default:
                     throw null;
               }
            }
         case -188690437:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_14(YamlConfiguration var1) {
      switch ((1967 * 1968 & 1) != 0 ? -17526065 : -1644607768) {
         case -1644607768:
            Path var2 = this.owner.getDataFolder().toPath().toAbsolutePath().normalize();

            Path var3 = switch (this.legacy == null ? 989850857 : 728149643) {
               case 728149643 -> this.legacy.toPath();
               case 989850857 -> {
                  yield var2.resolve(this.resource).normalize();
                  switch (732358970) {
                     case 732358970:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
            switch (this.legacy == null ? 1492436528 : -615165355) {
               case 1492436528:
                  switch (!var3.startsWith(var2) ? -764501821 : -1863878065) {
                     case -1863878065:
                        break;
                     case -764501821:
                        throw new IOException(
                           new String(
                              new char[]{
                                 (char)('뿄' ^ '믻'),
                                 (char)(30569 ^ 29482),
                                 (char)(8878 ^ 9964),
                                 (char)(17915 ^ 16823),
                                 (char)('\uedc2' ^ '\uede2'),
                                 (char)('턲' ^ '픀'),
                                 (char)(6225 ^ 7194),
                                 (char)(29465 ^ 30556),
                                 (char)(5810 ^ 4748),
                                 (char)(18210 ^ 17174),
                                 (char)(4623 ^ 5687),
                                 (char)('\uec38' ^ '\ue87a'),
                                 (char)(32334 ^ 32366),
                                 (char)(7689 ^ 6718),
                                 (char)(5075 ^ 6115),
                                 (char)(5705 ^ 5737),
                                 (char)('臞' ^ '藡'),
                                 (char)('莺' ^ '螊'),
                                 (char)(31725 ^ 32722),
                                 (char)(20722 ^ 21704),
                                 (char)('밲' ^ '롱'),
                                 (char)(6332 ^ 6300),
                                 (char)('飆' ^ '鳴'),
                                 (char)(29093 ^ 30110),
                                 (char)(14419 ^ 15459),
                                 (char)(27857 ^ 26853),
                                 (char)('퐖' ^ '퀣'),
                                 (char)(11768 ^ 10691),
                                 (char)('좨' ^ '쳤'),
                                 (char)(14193 ^ 13111),
                                 (char)(27570 ^ 28546)
                              }
                           )
                        );
                     default:
                        throw null;
                  }
               case -615165355:
                  Files.createDirectories(this.file.getParent());
                  switch (Files.isRegularFile(var3) ? -2065484107 : -451115434) {
                     case -2065484107:
                        Files.copy(var3, this.file);
                        Logger var6 = this.provider.getLogger();
                        String var5 = _jvm_bridge_24(this);
                        var6.info(var5 + _str_ebbf27(5, 1782329690));
                        switch (-443531552) {
                           case -443531552:
                              return;
                           default:
                              throw null;
                        }
                     case -451115434:
                        switch (this.legacy != null ? 575963652 : -388537427) {
                           case -388537427:
                              _jvm_bridge_25(var1, this.file);
                              return;
                           case 575963652:
                              String var4 = String.valueOf(var3);
                              throw new IOException(_str_ebbf27(6, -933072120) + var4);
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case -17526065:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_15() {
      switch ((5510 * 5511 & 1) != 0 ? -797408475 : -1251325873) {
         case -1251325873:
            String var10000 = this.owner.getName();
            String var2 = this.resource;
            String var1 = var10000;
            return new String(
                  new char[]{
                     (char)('\uea51' ^ '\uea02'),
                     (char)(28600 ^ 28637),
                     (char)('릲' ^ '맆'),
                     (char)(16719 ^ 16699),
                     (char)(26756 ^ 26861),
                     (char)('雸' ^ '隖'),
                     (char)('쿞' ^ '쾹'),
                     (char)(9213 ^ 9102),
                     (char)(13929 ^ 13894)
                  }
               )
               + var1
               + new String(new char[]{(char)(9391 ^ 9344)})
               + var2;
         case -797408475:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_16() {
      _c_7d9986 = new String[13];
      _b_e6cb82 = new byte[13][];
      _str_chunk_0();
      _str_chunk_1();
      _sec_be2f4c();
   }

   private static void _jvm_bridge_17(SettingsSource var0, YamlConfiguration var1) {
      var0.migrate(var1);
   }

   private static void _jvm_bridge_18(SettingsSource var0, ConfigurationSection var1, ConfigurationSection var2, String var3, LinkedHashSet var4) {
      var0.fill(var1, var2, var3, var4);
   }

   private static void _jvm_bridge_19(YamlConfiguration var0, Path var1) {
      SettingsWriter.save(var0, var1);
   }

   private static String _jvm_bridge_20(SettingsSource var0) {
      return var0.shown();
   }

   private static String _jvm_bridge_21(SettingsSource var0) {
      return var0.shown();
   }

   private static void _jvm_bridge_22(SettingsSource var0, ConfigurationSection var1, ConfigurationSection var2, String var3, LinkedHashSet var4) {
      var0.fill(var1, var2, var3, var4);
   }

   private static Object _jvm_bridge_23(Object var0) {
      return SettingsTree.copy(var0);
   }

   private static String _jvm_bridge_24(SettingsSource var0) {
      return var0.shown();
   }

   private static void _jvm_bridge_25(YamlConfiguration var0, Path var1) {
      SettingsWriter.save(var0, var1);
   }
}
