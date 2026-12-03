package t.me.bruhstudio.bruhfunsettings.boot;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Map;
import java.util.function.BiConsumer;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;
import t.me.bruhstudio.bruhfunsettings.storage.SqlFiles;
import t.me.bruhstudio.bruhfunsettings.storage.SqlYamlConfiguration;

public final class PreferencesMigration {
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
   private static String[] _c_eb5e3c;
   private static byte[][] _b_9f29ac;

   private PreferencesMigration() {
   }

   public static void apply(JavaPlugin var0) {
      _native_api_12(var0);
   }

   private static void migrate(JavaPlugin var0, String var1, String var2) {
      _native_api_13(var0, var1, var2);
   }

   private static BiConsumer _lambda_bridge_4(JavaPlugin var0) {
      return _jvm_bridge_15(var0);
   }

   private static void _sec_7597ff() {
   }

   static {
      _native_clinit_16();
   }

   private static String _str_92d957(int var0, int var1) {
      String var2 = _c_eb5e3c[var0];
      switch (var2 != null ? 1650196173 : -1097066076) {
         case -1097066076:
            byte[] var3 = _b_9f29ac[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -14, 108, 21, -111, 125, -15, 95, 74, 12, -48, 86, -25, -6, 57, -32, -10, 40, 60, 24, -16, -110, 64, 11, -90, -4, 59, 22, 112, -64, 109, -58, -7
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1889860464 : -1490603847) {
                  case -1889860464:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-108476601) {
                        case -108476601:
                           continue;
                        default:
                           throw null;
                     }
                  case -1490603847:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_eb5e3c[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 1650196173:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_9f29ac[0] = new byte[]{-60, -63, -113, -116, 92};
      _b_9f29ac[1] = new byte[]{-42, -21, -75, 13, 49, 109, -7, -120, 29, 82, -80, 75, -15, -86, 93, 55, 50, -93, -67};
      _b_9f29ac[2] = new byte[]{52, -7, -28, -78, -121, 107, -89, 102, -35};
      _b_9f29ac[3] = new byte[]{-77, -52, 36, 73, 84, 86, 119, -50, 73, 109, 111, 56, -49, -62, -63, 48, 66};
      _b_9f29ac[4] = new byte[]{14, -66, 66, -20, -69, 40, 27, 48, -22, 19, 16, -125, 123};
      _b_9f29ac[5] = new byte[]{126, 66, 41, 66, -16, -32, -109, -3, -48, -109, 15, 80, 39, 123, -113, 65, -12, 126, 117, 70, 126, -13};
      _b_9f29ac[6] = new byte[]{-99, -90, 119, -32, 19, 4, -51, 95, 50, 118, 97, -13, -16, -98, -18, -29, 28, 107};
      _b_9f29ac[7] = new byte[]{-36, -52, 10, -43, 18, 65, 64, 69, 124, 96, 73, -93, -97, -119, -1, -70, 75, -101, 17};
      _b_9f29ac[8] = new byte[]{-83, 74, 53, 124, 56, -115};
      _b_9f29ac[9] = new byte[]{96};
      _b_9f29ac[10] = new byte[]{24, -48, -77, -85, -33, 88, -7, 112, -90, 127, -25, -53, 19, -101, 81, -34};
      _b_9f29ac[11] = new byte[]{
         -46,
         -118,
         88,
         -108,
         93,
         56,
         19,
         119,
         44,
         26,
         26,
         -36,
         -38,
         -5,
         -84,
         -60,
         -8,
         -106,
         58,
         -99,
         -41,
         -21,
         22,
         -53,
         -71,
         -111,
         49,
         29,
         -117,
         -58,
         -43,
         -107,
         -123,
         -58,
         56,
         -3,
         15,
         91,
         119,
         39,
         71,
         123,
         68,
         122
      };
      _b_9f29ac[12] = new byte[]{-74, 114, -64, -86};
      _b_9f29ac[13] = new byte[]{
         -31,
         4,
         -11,
         93,
         -98,
         -12,
         -48,
         -29,
         122,
         -44,
         -26,
         78,
         -116,
         60,
         109,
         95,
         94,
         56,
         -87,
         88,
         -64,
         69,
         -122,
         -1,
         -17,
         81,
         -10,
         -68,
         -46,
         56,
         38,
         53,
         -31,
         3,
         -11,
         83,
         111,
         -86,
         -66,
         -76,
         31,
         -75,
         -73,
         28,
         -23,
         89,
         0,
         52,
         58,
         101,
         8
      };
      _b_9f29ac[14] = new byte[]{14, -80, -124, 34, -62, 56, -59, -11, -65, 87, -54, 85, 92, -12};
   }

   private static void _str_chunk_1() {
      _b_9f29ac[15] = new byte[]{62, 85, -34, -52, -87, -52, -64, 23, -64, -4, -116, -76, 42, 8, 43, -69, -86, 2, -58, -83, 92, 109, -58, -9};
      _b_9f29ac[16] = new byte[]{124, -80, -18, 118, -80, 63, -78, -81, -33};
      _b_9f29ac[17] = new byte[]{-9, -81, 35, 4, 55, 63, 106};
      _b_9f29ac[18] = new byte[]{-49, -43, 110, -98, 84};
      _b_9f29ac[19] = new byte[]{-71, 33, -128, 54, 54, -67};
   }

   private static void _native_api_12(JavaPlugin var0) {
      switch ((5940 * 5941 & 1) != 0 ? -1992227736 : -787925042) {
         case -1992227736:
            throw null;
         case -787925042:
            Map var1 = Map.of(
               new String(
                  new char[]{
                     (char)('뽴' ^ '뼳'),
                     (char)('鍗' ^ '錢'),
                     (char)('鳞' ^ '鲷'),
                     (char)(24154 ^ 24105),
                     (char)('蜧' ^ '蜈'),
                     (char)(6226 ^ 6204),
                     (char)('쬆' ^ '쭩'),
                     (char)('퇤' ^ '퇉'),
                     (char)(28091 ^ 28105),
                     (char)('胄' ^ '肴'),
                     (char)('헜' ^ '헳'),
                     (char)('飱' ^ '颢'),
                     (char)('\ua7ed' ^ 'Ꞃ'),
                     (char)('黕' ^ '麶'),
                     (char)(25540 ^ 25517),
                     (char)(25130 ^ 25163),
                     (char)('ꆌ' ^ 'ꇠ'),
                     (char)('샅' ^ '샫'),
                     (char)('촁' ^ '쵸'),
                     (char)('\uab19' ^ 'ꭴ'),
                     (char)(12660 ^ 12568)
                  }
               ),
               new String(new char[]{(char)('\ued7e' ^ '\ued1a'), (char)('펿' ^ '폊'), (char)('쮶' ^ '쯓'), (char)('쵍' ^ '촡'), (char)('鯥' ^ '鮖')}),
               new String(
                  new char[]{
                     (char)(16892 ^ 16827),
                     (char)(22615 ^ 22562),
                     (char)('띇' ^ '뜮'),
                     (char)('\ue06b' ^ '\ue018'),
                     (char)('봵' ^ '봚'),
                     (char)(17375 ^ 17325),
                     (char)(8788 ^ 8740),
                     (char)('\ue61c' ^ '\ue633'),
                     (char)('쮦' ^ '쯵'),
                     (char)('胍' ^ '肢'),
                     (char)('\ue332' ^ '\ue351'),
                     (char)('\udbd2' ^ '\udbbb'),
                     (char)(11235 ^ 11138),
                     (char)('ꐊ' ^ 'ꑦ'),
                     (char)('쏕' ^ '쏧'),
                     (char)('숿' ^ '숑'),
                     (char)(11190 ^ 11215),
                     (char)('胾' ^ '肓'),
                     (char)(26895 ^ 26979)
                  }
               ),
               _str_92d957(0, 1912592466),
               _str_92d957(1, -271977885),
               _str_92d957(2, 1301346725),
               _str_92d957(3, -1420241658),
               _str_92d957(2, 1301346725)
            );
            var1.forEach(_jvm_bridge_17(var0));
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_13(JavaPlugin var0, String var1, String var2) {
      if ((406 * 407 & 1) != 0) {
         throw null;
      } else {
         File var3 = new File(var0.getDataFolder(), var1);
         if (_jvm_bridge_18(var3)) {
            YamlConfiguration var4 = _jvm_bridge_19(var3);
            if (!var4.isConfigurationSection(_str_92d957(4, 153335727) + var2)) {
               try {
                  try (InputStream var5 = var0.getResource(var1)) {
                     if (var5 == null) {
                        throw new IOException(_str_92d957(5, 1726780252) + var1);
                     }

                     YamlConfiguration var6 = _jvm_bridge_20(new InputStreamReader(var5, StandardCharsets.UTF_8));
                     ConfigurationSection var7 = var6.getConfigurationSection(_str_92d957(4, 153335727) + var2);
                     if (var7 == null) {
                        throw new IOException(_str_92d957(6, -994936897) + var2);
                     }

                     Path var10000 = var3.toPath();
                     String var10 = var3.getName();
                     Path var10001 = var3.toPath().resolveSibling(var10 + _str_92d957(7, 578470400));
                     CopyOption[] var10002 = new CopyOption[(46483906 ^ -46483905) + ((46483906 & -46483905) << 1)];
                     var10002[(30814208 ^ -30814208) + ((30814208 & -30814208) << 1)] = StandardCopyOption.REPLACE_EXISTING;
                     Files.copy(var10000, var10001, var10002);
                     var4.set(_str_92d957(8, -2142940618) + var2, null);
                     var4.createSection(_str_92d957(4, 153335727) + var2);

                     for (String var9 : var7.getKeys((((197454091 ^ -197454090) + ((197454091 & -197454090) << 1)) != 0))) {
                        if (!var7.isConfigurationSection(var9)) {
                           var4.set(_str_92d957(4, 153335727) + var2 + _str_92d957(9, -32620612) + var9, var7.get(var9));
                        }
                     }

                     var10 = var3.getPath();
                     File var15 = new File(var10 + _str_92d957(10, 1607781572));
                     var4.save(var15);
                     var10000 = var15.toPath();
                     var10001 = var3.toPath();
                     var10002 = new CopyOption[(135647071 ^ -135647069) + ((135647071 & -135647069) << 1)];
                     var10002[(19794202 ^ -19794202) + ((19794202 & -19794202) << 1)] = StandardCopyOption.REPLACE_EXISTING;
                     var10002[-195096993 + 195096994] = StandardCopyOption.ATOMIC_MOVE;
                     Files.move(var10000, var10001, var10002);
                     var0.getLogger().info(_str_92d957(11, -1113752848) + var2 + _str_92d957(12, 459787876) + var1);
                  }
               } catch (IOException var14) {
                  throw new IllegalStateException(_str_92d957(13, 2033243587) + var1, var14);
               }
            }
         }
      }
   }

   private static void _native_api_14(JavaPlugin var0, String var1, String var2) {
      switch ((1060 * 1061 & 1) != 0 ? -713664692 : 79713711) {
         case -713664692:
            throw null;
         case 79713711:
            _jvm_bridge_21(var0, var1, var2);
            return;
         default:
            throw null;
      }
   }

   private static BiConsumer _jvm_bridge_15(JavaPlugin var0) {
      return (var1, var2) -> _native_api_14(var0, var1, var2);
   }

   private static void _native_clinit_16() {
      _c_eb5e3c = new String[20];
      _b_9f29ac = new byte[20][];
      _str_chunk_0();
      _str_chunk_1();
      _sec_7597ff();
   }

   private static BiConsumer _jvm_bridge_17(JavaPlugin var0) {
      return _lambda_bridge_4(var0);
   }

   private static boolean _jvm_bridge_18(File var0) {
      return SqlFiles.isFile(var0);
   }

   private static YamlConfiguration _jvm_bridge_19(File var0) {
      return SqlYamlConfiguration.loadConfiguration(var0);
   }

   private static YamlConfiguration _jvm_bridge_20(Reader var0) {
      return SqlYamlConfiguration.loadConfiguration(var0);
   }

   private static void _jvm_bridge_21(JavaPlugin var0, String var1, String var2) {
      migrate(var0, var1, var2);
   }
}
