package t.me.bruhstudio.bruhfunsettings.storage;

import java.io.File;
import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.YamlConfiguration;
import t.me.bruhstudio.bruhfunsettings.config.api.BoostedConfiguration;
import t.me.bruhstudio.bruhfunsettings.config.api.ConfigApi;

public class SqlYamlConfiguration extends BoostedConfiguration {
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
   private static String[] _c_ecf496;
   private static byte[][] _b_232ba2;

   public static YamlConfiguration loadConfiguration(File var0) {
      return _native_api_14(var0);
   }

   public static YamlConfiguration loadConfiguration(Reader var0) {
      return _native_api_15(var0);
   }

   public void load(File var1) throws IOException, InvalidConfigurationException {
      this._native_api_16(var1);
   }

   public void save(File var1) throws IOException {
      this._native_api_17(var1);
   }

   @Override
   public void loadFromString(String var1) throws InvalidConfigurationException {
      this._native_api_18(var1);
   }

   private static YamlConfiguration detached(YamlConfiguration var0) {
      return _native_api_19(var0);
   }

   private static void replaceDocument(YamlConfiguration var0, YamlConfiguration var1) {
      _native_api_20(var0, var1);
   }

   private static void copySection(ConfigurationSection var0, ConfigurationSection var1) {
      _native_api_21(var0, var1);
   }

   private static void _sec_edd9b2() {
   }

   static {
      _native_clinit_22();
   }

   private static String _str_dde491(int var0, int var1) {
      String var2 = _c_ecf496[var0];
      switch (var2 != null ? -296140214 : -1999802630) {
         case -1999802630:
            byte[] var3 = _b_232ba2[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -75, -21, 99, 76, 93, 10, 48, 62, -67, 52, 4, -52, -8, 38, -45, 15, 63, 104, 33, -4, -71, 49, 31, 87, -29, -112, 74, 57, -65, -111, -46, 26
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1168449235 : 446510910) {
                  case 446510910:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_ecf496[var0] = var7;
                     return var7;
                  case 1168449235:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-871028449) {
                        case -871028449:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case -296140214:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_232ba2[0] = new byte[]{-43, 32, -27, 59, 126, -44, -67, 69, -110, -92, -113, -70, -62, -4};
      _b_232ba2[1] = new byte[]{29, 10, -49, -87, -19, -17, -56, -37, 21, -64, -71, 39, 76, -49, 127, -6, -39, -114, -104, 25, 19, -60, -75, -66};
      _b_232ba2[2] = new byte[]{-103, 1, -97, 23, 50, -14, -38, 103, -52};
      _b_232ba2[3] = new byte[]{23, -82, 64, -31, -80, 66, 16};
      _b_232ba2[4] = new byte[]{123, 112, 61, 71, -121};
      _b_232ba2[5] = new byte[]{-49, 54, -30, 33, 39, -42};
   }

   private static YamlConfiguration _native_api_14(File var0) {
      if ((2842 * 2843 & 1) != 0) {
         throw null;
      } else if (!_jvm_bridge_23(var0)) {
         return _jvm_bridge_25(_jvm_bridge_24(var0));
      } else {
         SqlYamlConfiguration var1 = new SqlYamlConfiguration();

         try {
            _jvm_bridge_26(var1, var0);
            return var1;
         } catch (InvalidConfigurationException | IOException var4) {
            String var3 = var0.getName();
            throw new SqlStorageException(
               new String(
                     new char[]{
                        (char)(23174 ^ 23237),
                        (char)(32628 ^ 32533),
                        (char)('谎' ^ '豠'),
                        (char)(8210 ^ 8316),
                        (char)(6361 ^ 6326),
                        (char)('艰' ^ '舄'),
                        (char)(27020 ^ 27052),
                        (char)('쵷' ^ '촅'),
                        (char)('뤽' ^ '류'),
                        (char)(29610 ^ 29643),
                        (char)('턠' ^ '텄'),
                        (char)('貯' ^ '貏'),
                        (char)('\ue87e' ^ '\ue81a'),
                        (char)(29922 ^ 29827),
                        (char)(12462 ^ 12506),
                        (char)(24278 ^ 24247),
                        (char)('쥭' ^ '쥍'),
                        (char)(20327 ^ 20227),
                        (char)(31778 ^ 31821),
                        (char)(28579 ^ 28608),
                        (char)(16802 ^ 16855),
                        (char)(32541 ^ 32624),
                        (char)('膣' ^ '臆'),
                        (char)('룐' ^ '뢾'),
                        (char)('\ua7e9' ^ 'ꞝ'),
                        (char)(30434 ^ 30402)
                     }
                  )
                  + var3,
               var4
            );
         }
      }
   }

   private static YamlConfiguration _native_api_15(Reader var0) {
      if ((3237 * 3238 & 1) != 0) {
         throw null;
      } else {
         SqlYamlConfiguration var1 = new SqlYamlConfiguration();

         try {
            _jvm_bridge_27(var1, var0);
            return var1;
         } catch (InvalidConfigurationException | IOException var3) {
            throw new SqlStorageException(
               new String(
                  new char[]{
                     (char)(11279 ^ 11340),
                     (char)(17327 ^ 17358),
                     (char)('뤑' ^ '륿'),
                     (char)('쯰' ^ '쮞'),
                     (char)('\uec15' ^ '\uec7a'),
                     (char)('\ue194' ^ '\ue1e0'),
                     (char)('醸' ^ '醘'),
                     (char)(22952 ^ 22988),
                     (char)('ꄎ' ^ 'ꅫ'),
                     (char)('뾋' ^ '뿨'),
                     (char)('鍡' ^ '錎'),
                     (char)('茏' ^ '荫'),
                     (char)('올' ^ '왉'),
                     (char)(19056 ^ 19024),
                     (char)('휹' ^ '흝'),
                     (char)('\udefa' ^ '\ude9b'),
                     (char)(12089 ^ 12109),
                     (char)(16352 ^ 16257),
                     (char)('\udd5f' ^ '\udd7f'),
                     (char)('퇟' ^ '톻'),
                     (char)(26173 ^ 26194),
                     (char)(28125 ^ 28094),
                     (char)(8539 ^ 8494),
                     (char)('뱨' ^ '밅'),
                     (char)(7550 ^ 7451),
                     (char)('횆' ^ '훨'),
                     (char)(4425 ^ 4413)
                  }
               ),
               var3
            );
         }
      }
   }

   private void _native_api_16(File var1) {
      switch ((546 * 547 & 1) != 0 ? 842293850 : -1956788593) {
         case -1956788593:
            switch (!_jvm_bridge_28(var1) ? 763906330 : 1458743344) {
               case 763906330:
                  super.load(var1);
                  return;
               case 1458743344:
                  String var2 = _jvm_bridge_29(var1);

                  _jvm_bridge_30(this, switch (var2 == null ? 656742836 : 1441009079) {
                     case 656742836 -> {
                        yield "";
                        switch (792770667) {
                           case 792770667:
                           default:
                              throw null;
                        }
                     }
                     case 1441009079 -> var2;
                     default -> throw null;
                  });
                  return;
               default:
                  throw null;
            }
         case 842293850:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_17(File var1) {
      switch ((2166 * 2167 & 1) != 0 ? -405485556 : -1868924356) {
         case -1868924356:
            switch (!_jvm_bridge_31(var1) ? 1702890809 : -296524435) {
               case -296524435:
                  _jvm_bridge_33(var1, _jvm_bridge_32(this));
                  return;
               case 1702890809:
                  super.save(var1);
                  return;
               default:
                  throw null;
            }
         case -405485556:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_18(String var1) {
      switch ((3814 * 3815 & 1) != 0 ? -2136503357 : -976414387) {
         case -2136503357:
            throw null;
         case -976414387:
            super.loadFromString(var1);
            return;
         default:
            throw null;
      }
   }

   private static YamlConfiguration _native_api_19(YamlConfiguration var0) {
      switch ((4667 * 4668 & 1) != 0 ? -1791290411 : -825563085) {
         case -1791290411:
            throw null;
         case -825563085:
            BoostedConfiguration var1 = _jvm_bridge_34();
            var1.options().pathSeparator(var0.options().pathSeparator());
            var1.options().parseComments(var0.options().parseComments()).codePointLimit(var0.options().codePointLimit());
            _jvm_bridge_35(var1, var0);
            return var1;
         default:
            throw null;
      }
   }

   private static void _native_api_20(YamlConfiguration var0, YamlConfiguration var1) {
      switch ((9310 * 9311 & 1) != 0 ? -1288228787 : 1987722705) {
         case -1288228787:
            throw null;
         case 1987722705:
            Iterator var2 = List.copyOf(var0.getKeys(((-1284668303 ^ -1284668303) != 0))).iterator();

            while (true) {
               switch (var2.hasNext() ? 921224717 : -1329029866) {
                  case -1329029866:
                     _jvm_bridge_36(var1, var0);
                     var0.options().setHeader(var1.options().getHeader()).setFooter(var1.options().getFooter());
                     return;
                  case 921224717:
                     String var3 = (String)var2.next();

                     String var10001 = switch (var3.isEmpty() ? 1424726505 : 1618960691) {
                        case 1424726505 -> {
                           yield String.valueOf(var0.options().pathSeparator());
                           switch (952492181) {
                              case 952492181:
                              default:
                                 throw null;
                           }
                        }
                        case 1618960691 -> var3;
                        default -> throw null;
                     };

                     var0.set(var10001, null);
                     switch (-1418170676) {
                        case -1418170676:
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

   private static void _native_api_21(ConfigurationSection var0, ConfigurationSection var1) {
      switch ((1400 * 1401 & 1) != 0 ? 1247705518 : 866912685) {
         case 866912685:
            Iterator var2 = var0.getValues((((83303431 ^ -83303431) + ((83303431 & -83303431) << 1)) != 0)).entrySet().iterator();

            while (true) {
               switch (var2.hasNext() ? 985317558 : 1162147882) {
                  case 985317558:
                     Entry var3 = (Entry)var2.next();
                     String var4 = (String)var3.getKey();
                     Object var5 = var3.getValue();

                     String var10000 = switch (var4.isEmpty() ? 1526254980 : 452613312) {
                        case 452613312 -> var4;
                        case 1526254980 -> {
                           yield String.valueOf(var1.getRoot().options().pathSeparator());
                           switch (300053372) {
                              case 300053372:
                              default:
                                 throw null;
                           }
                        }
                        default -> throw null;
                     };

                     String var6;
                     var6 = var10000;
                     label45:
                     switch (var5 instanceof ConfigurationSection ? 995490919 : 1975933065) {
                        case 995490919:
                           ConfigurationSection var7 = (ConfigurationSection)var5;
                           _jvm_bridge_37(var7, var1.createSection(var6));
                           switch (1669071938) {
                              case 1669071938:
                                 break label45;
                              default:
                                 throw null;
                           }
                        case 1975933065:
                           var1.set(var6, var5);
                           break;
                        default:
                           throw null;
                     }

                     var1.setComments(var6, var0.getComments(var6));
                     var1.setInlineComments(var6, var0.getInlineComments(var6));
                     switch (605277120) {
                        case 605277120:
                           continue;
                        default:
                           throw null;
                     }
                  case 1162147882:
                     return;
                  default:
                     throw null;
               }
            }
         case 1247705518:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_22() {
      _c_ecf496 = new String[6];
      _b_232ba2 = new byte[6][];
      _str_chunk_0();
      _sec_edd9b2();
   }

   private static boolean _jvm_bridge_23(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static YamlConfiguration _jvm_bridge_24(File var0) {
      return ConfigApi.loadConfiguration(var0);
   }

   private static YamlConfiguration _jvm_bridge_25(YamlConfiguration var0) {
      return detached(var0);
   }

   private static void _jvm_bridge_26(SqlYamlConfiguration var0, File var1) {
      var0.load(var1);
   }

   private static void _jvm_bridge_27(SqlYamlConfiguration var0, Reader var1) {
      var0.load(var1);
   }

   private static boolean _jvm_bridge_28(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static String _jvm_bridge_29(File var0) {
      return SqlDocuments.readText(var0);
   }

   private static void _jvm_bridge_30(SqlYamlConfiguration var0, String var1) {
      var0.loadFromString(var1);
   }

   private static boolean _jvm_bridge_31(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static String _jvm_bridge_32(SqlYamlConfiguration var0) {
      return var0.saveToString();
   }

   private static void _jvm_bridge_33(File var0, String var1) {
      SqlDocuments.writeText(var0, var1);
   }

   private static BoostedConfiguration _jvm_bridge_34() {
      return ConfigApi.createConfiguration();
   }

   private static void _jvm_bridge_35(YamlConfiguration var0, YamlConfiguration var1) {
      replaceDocument(var0, var1);
   }

   private static void _jvm_bridge_36(ConfigurationSection var0, ConfigurationSection var1) {
      copySection(var0, var1);
   }

   private static void _jvm_bridge_37(ConfigurationSection var0, ConfigurationSection var1) {
      copySection(var0, var1);
   }
}
