package t.me.bruhstudio.bruhfunsettings.storage;

import java.io.File;
import java.io.IOException;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;
import t.me.bruhstudio.bruhfunsettings.config.api.ConfigApi;

public record SqlSettings(
   Path root,
   boolean mysql,
   String host,
   int port,
   String database,
   String username,
   String password,
   String sslMode,
   String tablePrefix,
   Path sqliteDirectory,
   Map<String, String> sqliteFiles,
   int maximumPoolSize,
   long connectionTimeout,
   long idleTimeout,
   long maxLifetime,
   boolean importLegacy
) {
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
   private static String[] _c_68f6c4;
   private static byte[][] _b_d93e39;

   public static SqlSettings load(JavaPlugin var0) {
      return _native_api_36(var0);
   }

   public String backend() {
      return this._native_api_37();
   }

   public String dataset(File var1) {
      return this._native_api_38(var1);
   }

   public Path sqliteFile(File var1) {
      return this._native_api_39(var1);
   }

   public String url(File var1) {
      return this._native_api_40(var1);
   }

   public Properties properties() {
      return this._native_api_41();
   }

   public String driver() {
      return this._native_api_42();
   }

   @Override
   public final String toString() {
      return this._native_api_43();
   }

   @Override
   public final int hashCode() {
      return this._native_api_44();
   }

   @Override
   public final boolean equals(Object var1) {
      return this._native_api_45(var1);
   }

   public Path root() {
      return this._native_api_46();
   }

   public boolean mysql() {
      return this._native_api_47();
   }

   public String host() {
      return this._native_api_48();
   }

   public int port() {
      return this._native_api_49();
   }

   public String database() {
      return this._native_api_50();
   }

   public String username() {
      return this._native_api_51();
   }

   public String password() {
      return this._native_api_52();
   }

   public String sslMode() {
      return this._native_api_53();
   }

   public String tablePrefix() {
      return this._native_api_54();
   }

   public Path sqliteDirectory() {
      return this._native_api_55();
   }

   public Map<String, String> sqliteFiles() {
      return this._native_api_56();
   }

   public int maximumPoolSize() {
      return this._native_api_57();
   }

   public long connectionTimeout() {
      return this._native_api_58();
   }

   public long idleTimeout() {
      return this._native_api_59();
   }

   public long maxLifetime() {
      return this._native_api_60();
   }

   public boolean importLegacy() {
      return this._native_api_61();
   }

   private static void _sec_b93bba() {
   }

   static {
      _native_clinit_62();
   }

   private static String _str_f4d16c(int var0, int var1) {
      String var2 = _c_68f6c4[var0];
      switch (var2 != null ? -1706919452 : -1497930773) {
         case -1706919452:
            return var2;
         case -1497930773:
            byte[] var3 = _b_d93e39[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               37,
               -90,
               -119,
               78,
               84,
               81,
               26,
               125,
               -11,
               33,
               62,
               -12,
               -44,
               16,
               -45,
               121,
               -13,
               -92,
               103,
               -70,
               -69,
               34,
               -3,
               65,
               -122,
               -7,
               -44,
               -116,
               52,
               49,
               110,
               76
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1372912029 : -1369882702) {
                  case -1372912029:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (340390500) {
                        case 340390500:
                           continue;
                        default:
                           throw null;
                     }
                  case -1369882702:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_68f6c4[var0] = var7;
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
      _b_d93e39[0] = new byte[]{-67, 61, 27, 71, -52, -34, -112, 45, 119, -91, -89, -93, 17, -125, 64, 49};
      _b_d93e39[1] = new byte[]{-76, -105, 32, -97, -62, 111, -76};
      _b_d93e39[2] = new byte[]{-27, 14, 117, 63, -109, -19};
      _b_d93e39[3] = new byte[]{11, 45, -94, -63, 123};
      _b_d93e39[4] = new byte[]{
         57,
         1,
         -58,
         63,
         72,
         -30,
         77,
         85,
         -13,
         -103,
         122,
         -37,
         -107,
         -65,
         -99,
         73,
         -90,
         82,
         38,
         -121,
         -73,
         -97,
         -69,
         115,
         -115,
         15,
         -102,
         -91,
         40,
         -109,
         109,
         114,
         47,
         80,
         -39,
         99,
         87,
         -18,
         77,
         68,
         -70,
         -104,
         111,
         -120,
         -42,
         -65,
         -125,
         84,
         -16
      };
      _b_d93e39[5] = new byte[]{115, -25, 22, 12, 3, 71, -98, 33, -67, 109};
      _b_d93e39[6] = new byte[]{-104, -29, 12, -15, -24, 8, -104, -62, 72};
      _b_d93e39[7] = new byte[]{-122, 25, -127, 72, -10, -71, 17, 101, 73, -109};
      _b_d93e39[8] = new byte[]{-30, -100, -68, -22, -110, 60, 56, -55, 43, 3, 26, 64, 13, 54};
      _b_d93e39[9] = new byte[]{-58, -126, -12, -108, -74, 34, 96, -73, 25, 16, 85, 114, 42, 63, -72, -76, 20, -127};
      _b_d93e39[10] = new byte[]{-82};
      _b_d93e39[11] = new byte[]{-32, -26, 57, -36, -117, 93, -35, -91, 70, 57, -115, 38, 22, 106, 18, -52, 50, -88, -89, 121};
      _b_d93e39[12] = new byte[]{119, 111, -61, 122, 28, -44, 39, 3, -47, -80, 6, -98, -16, -27, -49, 6, -42, 58, 52, -119};
      _b_d93e39[13] = new byte[]{2, 1, -117, 24, 105, -70, 111, 97, -92, -34, 78, -123, -45, -26, -48, 102, -67, 31};
      _b_d93e39[14] = new byte[]{
         39,
         -114,
         19,
         -32,
         86,
         109,
         -104,
         -118,
         -19,
         22,
         -81,
         4,
         -117,
         48,
         72,
         -106,
         -72,
         -35,
         -8,
         87,
         -68,
         26,
         103,
         -85,
         -109,
         -128,
         111,
         118,
         22,
         57,
         -44,
         -17,
         60,
         -112,
         12,
         -71,
         9,
         40,
         -100,
         -111,
         -10,
         12,
         -28,
         87,
         -63,
         40,
         81,
         -101,
         -32,
         -100,
         -30,
         92,
         -22,
         20,
         121,
         -30,
         -125,
         -63,
         64,
         99,
         32,
         69,
         -24,
         -67,
         49,
         -103,
         22,
         -75
      };
   }

   private static void _str_chunk_1() {
      _b_d93e39[15] = new byte[]{-94, 66, 68, 94, -46, -30, -41, 111, 115, -111, -19, -6, 90, -24};
      _b_d93e39[16] = new byte[]{-45, 11, 83, -56, -92, -7, -42, -2};
      _b_d93e39[17] = new byte[]{-6, 10, -99, -83, -98, -3, 25, -99, 62};
      _b_d93e39[18] = new byte[]{-39, 23, -64, 32, -77, -9, 71, 2};
      _b_d93e39[19] = new byte[]{32, -73, 58, -99, 65, 92, -92, -92, -25};
      _b_d93e39[20] = new byte[]{74, -87, 112, 127, 43, 66, -18, 76, -120, 46, -37, -40, -92, 14, 33};
      _b_d93e39[21] = new byte[]{
         74,
         -48,
         -106,
         -67,
         59,
         51,
         29,
         -41,
         -128,
         72,
         42,
         89,
         -26,
         110,
         -51,
         -53,
         -43,
         -125,
         125,
         10,
         -47,
         68,
         -30,
         -10,
         -2,
         -34,
         -44,
         33,
         68,
         27,
         112,
         -3,
         93,
         -60
      };
      _b_d93e39[22] = new byte[]{103, 124, -34, -101, 17, -97, 15, -91, -83, -8, 96, 43, -111, -44, -102, -68};
      _b_d93e39[23] = new byte[]{-40};
      _b_d93e39[24] = new byte[]{21, -47, 43, -42, 99, 50, -6, -22, -33, 75, -107, 118};
      _b_d93e39[25] = new byte[]{-47, -27, 111, 104, -95, 69, -6, 89, 9, 105, -59, -62, 32, 79};
      _b_d93e39[26] = new byte[]{-84, 67, -89, 10, -36, -29, 55, 41, 98, -50, 20, -82, 66, -24};
      _b_d93e39[27] = new byte[]{-52, 71, -63, -87, -29, -78, 92, -114, 5, -62, 108, 18, 96, -19, -99, -120, 15};
      _b_d93e39[28] = new byte[]{-113, 111, 22, 72, -96, -108, -123, 121, 65, -30, -83, -22, 103, -39, 77, 62, 93, 107, -6, -75, 14, -15, 121, 6, 49, 44};
      _b_d93e39[29] = new byte[]{102, 98, 80, -22, 73, -109, -56, -39, -93, -89, -4, 85, -118, -34, 10, -60, -76, 34, -68, 1};
   }

   private static void _str_chunk_2() {
      _b_d93e39[30] = new byte[]{95, -2, -103, -116, 112, 11, 4, -85, -106, 123, 52, 55, -13, 75, -59, -79, -100, -25, 113, 121, -44, 56, -17, -100};
      _b_d93e39[31] = new byte[]{121, 26, -89, 48, 4, -16, 58, 30, -86, -38, 30, -107, -107, -86, -24, 1, -17, 29, 75, -47, -21, -108, -51};
      _b_d93e39[32] = new byte[]{15, -77, -11, -62, 82, 81, 40, -13, -13, 52, 72, 54, -50, 21, -83, -74, -23, -75, 1, 44, -69, 56, -120, -48, -63, -12, -85, 2};
      _b_d93e39[33] = new byte[]{-50, -69, 48, 34, -98, 83, -17, 102, 117, 79, -33, -24, 79};
      _b_d93e39[34] = new byte[]{-83, -125, 3, 21, -35, 0, -97};
      _b_d93e39[35] = new byte[]{-114, 30, -93, -26, -98, -108, 71};
      _b_d93e39[36] = new byte[]{
         -77,
         75,
         -43,
         52,
         -106,
         -66,
         77,
         18,
         32,
         -35,
         79,
         -127,
         7,
         -15,
         -125,
         11,
         45,
         77,
         110,
         -12,
         95,
         -22,
         -28,
         98,
         16,
         20,
         -113,
         -7,
         -22,
         -38,
         57,
         35,
         -4,
         71,
         -45,
         22,
         -117,
         -77,
         66,
         7,
         49,
         -58,
         101,
         -127,
         89,
         -21,
         -109,
         4,
         123,
         71,
         49,
         -107,
         84,
         -50,
         -96,
         52,
         16,
         20,
         -113,
         -7,
         -22,
         -38,
         57,
         35,
         -63,
         65,
         -48,
         48,
         -117,
         -86,
         90,
         91
      };
      _b_d93e39[37] = new byte[]{-111, 68, 28, -41, -83, -91, -108, -45, 14, -35, -95, 97, 51, -11, 20};
      _b_d93e39[38] = new byte[]{76, -110, 38, 122, 116, 115, -108, 80, -42, 0, -108, -3, -18, 32, 98, 72, -39, -126, -103, -124, -107, 27, 77, 124};
      _b_d93e39[39] = new byte[]{70, -28, 114, 21};
      _b_d93e39[40] = new byte[]{94, 67, -72, -73, 108, -95, 32, -120, -63, -97, 2, 12, -11, -28};
      _b_d93e39[41] = new byte[]{-67, -128, -32, 85, -44, 115, 39, 102, 109, 18, 70, -31, 80, 62, -70, 114, 37, -123, 27, -95, 33, 16, -110, 86};
      _b_d93e39[42] = new byte[]{77, -9, 19, -22, 127, 18, -106, -37, -64};
      _b_d93e39[43] = new byte[]{-32, -120, 93, -100, -34, 114, -51};
      _b_d93e39[44] = new byte[]{54, 111, -100, 58, 83};
   }

   private static void _str_chunk_3() {
      _b_d93e39[45] = new byte[]{77, 95, -62, -51, 60, -87};
   }

   private static SqlSettings _native_api_36(JavaPlugin var0) {
      if ((70 * 71 & 1) != 0) {
         throw null;
      } else {
         Path var1 = var0.getDataFolder().toPath().toAbsolutePath().normalize();

         try {
            Files.createDirectories(var1);
            Path var2 = var1.resolve(_str_f4d16c(0, 620686059));
            if (!Files.exists(var2)) {
               var0.saveResource(_str_f4d16c(0, 620686059), (((103034808 ^ -103034808) + ((103034808 & -103034808) << 1)) != 0));
            }

            YamlConfiguration var3 = _jvm_bridge_63(var2.toFile());
            String var4 = var3.getString(_str_f4d16c(1, -1161146125), _str_f4d16c(2, 412146099)).toLowerCase(Locale.ROOT);
            if (!Set.of(_str_f4d16c(2, 412146099), _str_f4d16c(3, -27725245)).contains(var4)) {
               throw new IllegalArgumentException(_str_f4d16c(4, 1545852527));
            } else {
               String var5 = var3.getString(_str_f4d16c(5, 871118907), _str_f4d16c(6, -1850574964));
               int var6 = var3.getInt(_str_f4d16c(7, 2004600526), -1747795715 ^ -1747792873);
               String var7 = var3.getString(_str_f4d16c(8, -716815446), var0.getName().toLowerCase(Locale.ROOT));
               String var10001 = _str_f4d16c(9, -1425121906);
               String var16 = var0.getName().toLowerCase(Locale.ROOT);
               String var8 = var3.getString(var10001, var16 + _str_f4d16c(10, 181753300));
               if (var5.matches(_str_f4d16c(11, -392355426))
                  && var6 >= (262416993 ^ -262416992) + ((262416993 & -262416992) << 1)
                  && var6 <= (193647375 ^ -193581840) + ((193647375 & -193581840) << 1)
                  && var7.matches(_str_f4d16c(12, 1315416073))
                  && var8.matches(_str_f4d16c(13, 741328508))) {
                  String var9 = var3.getString(_str_f4d16c(15, 1639882218), _str_f4d16c(16, -947264334)).toUpperCase(Locale.ROOT);
                  if (!Set.of(
                        _str_f4d16c(16, -947264334),
                        _str_f4d16c(17, -1521353073),
                        _str_f4d16c(18, 991491246),
                        _str_f4d16c(19, -1696508845),
                        _str_f4d16c(20, 2024491577)
                     )
                     .contains(var9)) {
                     throw new IllegalArgumentException(_str_f4d16c(21, -562886884));
                  } else {
                     String var10 = var3.getString(_str_f4d16c(22, -1136940239), _str_f4d16c(23, 302385875));
                     Path var11 = Path.of(var10);
                     if (!var11.isAbsolute()) {
                        var11 = var1.resolve(var11);
                     }

                     var11 = var11.normalize();
                     LinkedHashMap var12 = new LinkedHashMap();
                     ConfigurationSection var13 = var3.getConfigurationSection(_str_f4d16c(24, -238156221));
                     if (var13 != null) {
                        for (String var15 : var13.getKeys(((-50413516 + 50413516) != 0))) {
                           var12.put(var15, var13.getString(var15));
                        }
                     }

                     return new SqlSettings(
                        var1,
                        var4.equals(_str_f4d16c(3, -27725245)),
                        var5,
                        var6,
                        var7,
                        var3.getString(_str_f4d16c(25, 1469397657), ""),
                        var3.getString(_str_f4d16c(26, 895327460), ""),
                        var9,
                        var8,
                        var11,
                        Map.copyOf(var12),
                        Math.max(
                           -30199995 + 30199996,
                           Math.min(
                              (184688602 ^ -184688538) + ((184688602 & -184688538) << 1),
                              var3.getInt(_str_f4d16c(27, -1960341863), (242063693 ^ -242063689) + ((242063693 & -242063689) << 1))
                           )
                        ),
                        Math.max(
                           -5512691613880560700L ^ -5512691613880561620L,
                           var3.getLong(_str_f4d16c(28, 1794156250), 8264450685559913284L ^ 8264450685559905364L)
                        ),
                        Math.max(
                           -1222730604623829052L ^ -1222730604623839020L,
                           var3.getLong(_str_f4d16c(29, -927552717), -8438141385832294864L ^ -8438141385831829008L)
                        ),
                        Math.max(
                           5345161960170855622L ^ 5345161960170875382L, var3.getLong(_str_f4d16c(30, -1367394550), -442467520851840459L ^ -442467520853506699L)
                        ),
                        var3.getBoolean(_str_f4d16c(31, 206165297), ((-902621789 ^ -902621790) != 0))
                     );
                  }
               } else {
                  throw new IllegalArgumentException(_str_f4d16c(14, -2081007247));
               }
            }
         } catch (IOException var17) {
            throw new SqlStorageException(_str_f4d16c(32, -502107031), var17);
         }
      }
   }

   private String _native_api_37() {
      switch ((6942 * 6943 & 1) != 0 ? 962349924 : -1096821444) {
         case -1096821444:
            return switch (this.mysql ? -2142636301 : -1820711882) {
               case -2142636301 -> {
                  yield new String(new char[]{(char)(17738 ^ 17703), (char)('艮' ^ '舗'), (char)('뚤' ^ '뛗'), (char)(24838 ^ 24951), (char)(11320 ^ 11348)});
                  switch (-1386104284) {
                     case -1386104284:
                     default:
                        throw null;
                  }
               }
               case -1820711882 -> new String(
               new char[]{
                  (char)(28004 ^ 27927), (char)(20396 ^ 20445), (char)(25554 ^ 25534), (char)('譀' ^ '謩'), (char)(17861 ^ 17841), (char)('\udf86' ^ '\udfe3')
               }
            );
               default -> throw null;
            };
         case 962349924:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_38(File var1) {
      if ((8166 * 8167 & 1) != 0) {
         throw null;
      } else {
         Path var2 = var1.toPath().toAbsolutePath().normalize();
         String var3 = var2.startsWith(this.root) ? this.root.relativize(var2).toString() : var2.getFileName().toString();
         var3 = var3.replace((char)(-89217054 + 89217146), (char)(-54776929 + 54776976)).toLowerCase(Locale.ROOT);
         String var4 = var3.replaceFirst(
               new String(
                  new char[]{
                     (char)('鴭' ^ '鴅'),
                     (char)(12385 ^ 12382),
                     (char)(6293 ^ 6396),
                     (char)(27734 ^ 27775),
                     (char)('푮' ^ '퐲'),
                     (char)(19418 ^ 19444),
                     (char)('좔' ^ '좼'),
                     (char)('몖' ^ '뫲'),
                     (char)('휅' ^ '흧'),
                     (char)(6225 ^ 6189),
                     (char)(30422 ^ 30373),
                     (char)('쯏' ^ '쮾'),
                     (char)('섴' ^ '션'),
                     (char)(21904 ^ 22009),
                     (char)(5477 ^ 5393),
                     (char)(25954 ^ 25863),
                     (char)('뉎' ^ '눲'),
                     (char)(29064 ^ 29179),
                     (char)('뽃' ^ '뼲'),
                     (char)(29095 ^ 29131),
                     (char)(26825 ^ 26784),
                     (char)('쪐' ^ '쫤'),
                     (char)(24950 ^ 24851),
                     (char)(14767 ^ 14748),
                     (char)(10589 ^ 10529),
                     (char)(25782 ^ 25819),
                     (char)(10224 ^ 10118),
                     (char)(18932 ^ 18856),
                     (char)('\ued2c' ^ '\ued02'),
                     (char)('\ue571' ^ '\ue515'),
                     (char)(20877 ^ 20975),
                     (char)('픣' ^ '픊'),
                     (char)('ꦫ' ^ 'ꦏ')
                  }
               ),
               ""
            )
            .replaceAll(_str_f4d16c(33, 1104692144), _str_f4d16c(10, 181753300))
            .replaceAll(_str_f4d16c(34, 664894166), "");

         try {
            String var5 = HexFormat.of()
               .formatHex(
                  MessageDigest.getInstance(_str_f4d16c(35, -2056523528)).digest(var3.getBytes(StandardCharsets.UTF_8)),
                  -107584061 + 107584061,
                  -75703719 + 75703725
               );
            String var6 = var4.substring(
               (44640118 ^ -44640118) + ((44640118 & -44640118) << 1), Math.min((250955918 ^ -250955894) + ((250955918 & -250955894) << 1), var4.length())
            );
            return var6 + _str_f4d16c(10, 181753300) + var5;
         } catch (Exception var8) {
            throw new IllegalStateException(var8);
         }
      }
   }

   private Path _native_api_39(File var1) {
      switch ((3909 * 3910 & 1) != 0 ? -1937739608 : 1246162817) {
         case -1937739608:
            throw null;
         case 1246162817:
            String var2 = _jvm_bridge_64(this, var1);
            String var3 = this.sqliteFiles.get(var2);
            switch (var3 != null ? 956920415 : -190952868) {
               case 956920415:
                  switch (!var3.isBlank() ? 635928863 : 1978851425) {
                     case 635928863:
                        Path var6 = Path.of(var3);

                        return (switch (var6.isAbsolute() ? 2034900953 : 195975838) {
                           case 195975838 -> this.sqliteDirectory.resolve(var6);
                           case 2034900953 -> {
                              yield var6;
                              switch (-1069595480) {
                                 case -1069595480:
                                 default:
                                    throw null;
                              }
                           }
                           default -> throw null;
                        }).normalize();
                     case 1978851425:
                        break;
                     default:
                        throw null;
                  }
               case -190952868:
                  Path var4 = var1.toPath().toAbsolutePath().normalize();

                  Path var5 = switch (var4.startsWith(this.root) ? -367743503 : 909296361) {
                     case -367743503 -> {
                        yield this.root.relativize(var4);
                        switch (-680707832) {
                           case -680707832:
                           default:
                              throw null;
                        }
                     }
                     case 909296361 -> var4.getFileName();
                     default -> throw null;
                  };
                  return this.sqliteDirectory.resolve(var5).normalize();
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private String _native_api_40(File var1) {
      switch ((7912 * 7913 & 1) != 0 ? -48038545 : 148996588) {
         case -48038545:
            throw null;
         case 148996588:
            switch (!this.mysql ? 180282317 : 1728629789) {
               case 180282317:
                  String var10 = String.valueOf(_jvm_bridge_65(this, var1));
                  return new String(
                        new char[]{
                           (char)(9286 ^ 9260),
                           (char)(15412 ^ 15440),
                           (char)(17011 ^ 16913),
                           (char)('뒜' ^ '듿'),
                           (char)('솟' ^ '솥'),
                           (char)(7593 ^ 7642),
                           (char)('\ue57b' ^ '\ue50a'),
                           (char)('ꚽ' ^ 'ꛑ'),
                           (char)('跠' ^ '趉'),
                           (char)(21862 ^ 21778),
                           (char)(28443 ^ 28542),
                           (char)(24630 ^ 24588)
                        }
                     )
                     + var10;
               case 1728629789:
                  String var10000 = this.host;
                  int var10001 = this.port;
                  String var10002 = this.database;
                  String var10003 = this.sslMode;
                  long var10004 = this.connectionTimeout;
                  long var8 = Math.max(this.connectionTimeout, 1586574814404456149L ^ 1586574814404467685L);
                  long var6 = var10004;
                  String var5 = var10003;
                  String var4 = var10002;
                  int var3 = var10001;
                  String var2 = var10000;
                  return new String(
                        new char[]{
                           (char)(9580 ^ 9478),
                           (char)('뗙' ^ '떽'),
                           (char)(4827 ^ 4793),
                           (char)(31517 ^ 31614),
                           (char)('뿙' ^ '뿣'),
                           (char)('ꯖ' ^ 'ꮻ'),
                           (char)('ꑰ' ^ 'ꐉ'),
                           (char)(14169 ^ 14122),
                           (char)('\ue7e1' ^ '\ue790'),
                           (char)(6836 ^ 6872),
                           (char)('跬' ^ '跖'),
                           (char)('鈋' ^ '鈤'),
                           (char)('配' ^ '酢')
                        }
                     )
                     + var2
                     + new String(new char[]{(char)('蒇' ^ '蒽')})
                     + var3
                     + new String(new char[]{(char)('\ue4fe' ^ '\ue4d1')})
                     + var4
                     + new String(
                        new char[]{
                           (char)('Ꞑ' ^ 'ꞯ'),
                           (char)('ꐼ' ^ 'ꑏ'),
                           (char)(24310 ^ 24197),
                           (char)(17653 ^ 17561),
                           (char)('ꅼ' ^ 'ꄱ'),
                           (char)('쌧' ^ '썈'),
                           (char)('\uab1d' ^ 'ꭹ'),
                           (char)('藂' ^ '薧'),
                           (char)(10002 ^ 10031)
                        }
                     )
                     + var5
                     + _str_f4d16c(36, 456429232)
                     + var6
                     + _str_f4d16c(37, -84242030)
                     + var8
                     + _str_f4d16c(38, 1489196367);
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private Properties _native_api_41() {
      switch ((119 * 120 & 1) != 0 ? 1205290876 : -1438885229) {
         case -1438885229:
            Properties var1 = new Properties();
            switch (this.mysql ? -430394425 : -976155867) {
               case -976155867:
                  var1.setProperty(
                     new String(
                        new char[]{
                           (char)('\ude88' ^ '\udeea'),
                           (char)(16845 ^ 16824),
                           (char)(14016 ^ 14003),
                           (char)('肾' ^ '胇'),
                           (char)('텯' ^ '터'),
                           (char)('顒' ^ '頦'),
                           (char)(20896 ^ 20937),
                           (char)(27739 ^ 27702),
                           (char)(14723 ^ 14822),
                           (char)(4229 ^ 4330),
                           (char)(24122 ^ 24143),
                           (char)(7796 ^ 7680)
                        }
                     ),
                     new String(new char[]{(char)(11725 ^ 11772), (char)('胦' ^ '胖'), (char)(10301 ^ 10253), (char)('동' ^ '돩'), (char)(27640 ^ 27592)})
                  );
                  var1.setProperty(
                     new String(
                        new char[]{
                           (char)(12597 ^ 12627),
                           (char)(24477 ^ 24562),
                           (char)(23569 ^ 23651),
                           (char)(19006 ^ 19035),
                           (char)('ꀌ' ^ 'ꁥ'),
                           (char)(19274 ^ 19245),
                           (char)('蝗' ^ '蜹'),
                           (char)(10017 ^ 10110),
                           (char)('늁' ^ '닪'),
                           (char)(31092 ^ 30993),
                           (char)(25541 ^ 25532),
                           (char)(22665 ^ 22778)
                        }
                     ),
                     _str_f4d16c(39, 1049505815)
                  );
                  return var1;
               case -430394425:
                  var1.setProperty(
                     new String(new char[]{(char)(32234 ^ 32159), (char)(31610 ^ 31497), (char)(16690 ^ 16727), (char)('謎' ^ '譼')}), this.username
                  );
                  var1.setProperty(
                     new String(
                        new char[]{
                           (char)(26848 ^ 26768),
                           (char)('싔' ^ '습'),
                           (char)('萅' ^ '葶'),
                           (char)(16361 ^ 16282),
                           (char)(17539 ^ 17652),
                           (char)('궽' ^ '귒'),
                           (char)(27323 ^ 27337),
                           (char)('\uda9b' ^ '\udaff')
                        }
                     ),
                     this.password
                  );
                  switch (110196028) {
                     case 110196028:
                        return var1;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 1205290876:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_42() {
      switch ((4569 * 4570 & 1) != 0 ? -2107288400 : -368524011) {
         case -2107288400:
            throw null;
         case -368524011:
            return switch (this.mysql ? 1635825682 : 1262534486) {
               case 1262534486 -> new String(
               new char[]{
                  (char)(7248 ^ 7231),
                  (char)(31891 ^ 31969),
                  (char)('\ue77f' ^ '\ue718'),
                  (char)('박' ^ '밻'),
                  (char)('\udafd' ^ '\uda8e'),
                  (char)(10667 ^ 10714),
                  (char)(19397 ^ 19369),
                  (char)('밢' ^ '뱋'),
                  (char)(31947 ^ 31935),
                  (char)('횷' ^ '훒'),
                  (char)(18239 ^ 18193),
                  (char)('뼗' ^ '뽝'),
                  (char)('ꍌ' ^ 'ꌈ'),
                  (char)(26951 ^ 26885),
                  (char)('죐' ^ '좓')
               }
            );
               case 1635825682 -> {
                  yield new String(
                     new char[]{
                        (char)('ꁐ' ^ 'ꀳ'),
                        (char)('董' ^ '萌'),
                        (char)(28848 ^ 28893),
                        (char)('鋣' ^ '鋍'),
                        (char)(19813 ^ 19720),
                        (char)(10951 ^ 10942),
                        (char)('숫' ^ '쉘'),
                        (char)('컠' ^ '캑'),
                        (char)(18056 ^ 18148),
                        (char)(8482 ^ 8460),
                        (char)('\ue919' ^ '\ue97a'),
                        (char)(27578 ^ 27600),
                        (char)(15127 ^ 15161),
                        (char)('틑' ^ '튻'),
                        (char)(15810 ^ 15782),
                        (char)(16478 ^ 16444),
                        (char)('聂' ^ '耡'),
                        (char)(26966 ^ 27000),
                        (char)('ꯌ' ^ 'ꮈ'),
                        (char)('\ud85a' ^ '\ud828'),
                        (char)('聨' ^ '老'),
                        (char)('豥' ^ '谓'),
                        (char)(24367 ^ 24394),
                        (char)(24951 ^ 24837)
                     }
                  );
                  switch (1573309799) {
                     case 1573309799:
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

   private String _native_api_43() {
      switch ((1280 * 1281 & 1) != 0 ? 193674049 : 1008908441) {
         case 193674049:
            throw null;
         case 1008908441:
            return _jvm_bridge_66(this);
         default:
            throw null;
      }
   }

   private int _native_api_44() {
      switch ((8647 * 8648 & 1) != 0 ? 1042899548 : 195217009) {
         case 195217009:
            return _jvm_bridge_67(this);
         case 1042899548:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_45(Object var1) {
      switch ((9473 * 9474 & 1) != 0 ? -1801917404 : -1580680385) {
         case -1801917404:
            throw null;
         case -1580680385:
            return _jvm_bridge_68(this, var1);
         default:
            throw null;
      }
   }

   private Path _native_api_46() {
      switch ((9718 * 9719 & 1) != 0 ? 1587918484 : -1528276622) {
         case -1528276622:
            return this.root;
         case 1587918484:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_47() {
      switch ((315 * 316 & 1) != 0 ? 1248027113 : 403738948) {
         case 403738948:
            return this.mysql;
         case 1248027113:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_48() {
      switch ((9633 * 9634 & 1) != 0 ? 1470769471 : -728927429) {
         case -728927429:
            return this.host;
         case 1470769471:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_49() {
      switch ((1010 * 1011 & 1) != 0 ? 435882499 : 925805599) {
         case 435882499:
            throw null;
         case 925805599:
            return this.port;
         default:
            throw null;
      }
   }

   private String _native_api_50() {
      switch ((7990 * 7991 & 1) != 0 ? 466753268 : -569027475) {
         case -569027475:
            return this.database;
         case 466753268:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_51() {
      switch ((9339 * 9340 & 1) != 0 ? 15889641 : 1853262789) {
         case 15889641:
            throw null;
         case 1853262789:
            return this.username;
         default:
            throw null;
      }
   }

   private String _native_api_52() {
      switch ((7336 * 7337 & 1) != 0 ? 1196708887 : 1723779054) {
         case 1196708887:
            throw null;
         case 1723779054:
            return this.password;
         default:
            throw null;
      }
   }

   private String _native_api_53() {
      switch ((1916 * 1917 & 1) != 0 ? -353358955 : 391839307) {
         case -353358955:
            throw null;
         case 391839307:
            return this.sslMode;
         default:
            throw null;
      }
   }

   private String _native_api_54() {
      switch ((1653 * 1654 & 1) != 0 ? 763559569 : -1199613546) {
         case -1199613546:
            return this.tablePrefix;
         case 763559569:
            throw null;
         default:
            throw null;
      }
   }

   private Path _native_api_55() {
      switch ((8728 * 8729 & 1) != 0 ? -524073708 : 1617812083) {
         case -524073708:
            throw null;
         case 1617812083:
            return this.sqliteDirectory;
         default:
            throw null;
      }
   }

   private Map<String, String> _native_api_56() {
      switch ((8759 * 8760 & 1) != 0 ? -854189913 : 2091064392) {
         case -854189913:
            throw null;
         case 2091064392:
            return this.sqliteFiles;
         default:
            throw null;
      }
   }

   private int _native_api_57() {
      switch ((1671 * 1672 & 1) != 0 ? -83700368 : -1738713826) {
         case -1738713826:
            return this.maximumPoolSize;
         case -83700368:
            throw null;
         default:
            throw null;
      }
   }

   private long _native_api_58() {
      switch ((7389 * 7390 & 1) != 0 ? -1165488558 : 1209563044) {
         case -1165488558:
            throw null;
         case 1209563044:
            return this.connectionTimeout;
         default:
            throw null;
      }
   }

   private long _native_api_59() {
      switch ((9801 * 9802 & 1) != 0 ? 1091624373 : -2083635) {
         case -2083635:
            return this.idleTimeout;
         case 1091624373:
            throw null;
         default:
            throw null;
      }
   }

   private long _native_api_60() {
      switch ((7042 * 7043 & 1) != 0 ? -1261604187 : 232185051) {
         case -1261604187:
            throw null;
         case 232185051:
            return this.maxLifetime;
         default:
            throw null;
      }
   }

   private boolean _native_api_61() {
      switch ((9434 * 9435 & 1) != 0 ? -666618049 : -1655687924) {
         case -1655687924:
            return this.importLegacy;
         case -666618049:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_62() {
      _c_68f6c4 = new String[46];
      _b_d93e39 = new byte[46][];
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _str_chunk_3();
      _sec_b93bba();
   }

   private static YamlConfiguration _jvm_bridge_63(File var0) {
      return ConfigApi.loadConfiguration(var0);
   }

   private static String _jvm_bridge_64(SqlSettings var0, File var1) {
      return var0.dataset(var1);
   }

   private static Path _jvm_bridge_65(SqlSettings var0, File var1) {
      return var0.sqliteFile(var1);
   }

   private static String _jvm_bridge_66(SqlSettings var0) {
      return ("SqlSettings[root=" + (var0).root() + ", mysql=" + (var0).mysql() + ", host=" + (var0).host() + ", port=" + (var0).port() + ", database=" + (var0).database() + ", username=" + (var0).username() + ", password=" + (var0).password() + ", sslMode=" + (var0).sslMode() + ", tablePrefix=" + (var0).tablePrefix() + ", sqliteDirectory=" + (var0).sqliteDirectory() + ", sqliteFiles=" + (var0).sqliteFiles() + ", maximumPoolSize=" + (var0).maximumPoolSize() + ", connectionTimeout=" + (var0).connectionTimeout() + ", idleTimeout=" + (var0).idleTimeout() + ", maxLifetime=" + (var0).maxLifetime() + ", importLegacy=" + (var0).importLegacy() + "]");
   }

   private static int _jvm_bridge_67(SqlSettings var0) {
      return java.util.Objects.hash((var0).root(), (var0).mysql(), (var0).host(), (var0).port(), (var0).database(), (var0).username(), (var0).password(), (var0).sslMode(), (var0).tablePrefix(), (var0).sqliteDirectory(), (var0).sqliteFiles(), (var0).maximumPoolSize(), (var0).connectionTimeout(), (var0).idleTimeout(), (var0).maxLifetime(), (var0).importLegacy());
   }

   private static boolean _jvm_bridge_68(SqlSettings var0, Object var1) {
      return ((var1) instanceof SqlSettings _o && java.util.Objects.equals((var0).root(), _o.root()) && java.util.Objects.equals((var0).mysql(), _o.mysql()) && java.util.Objects.equals((var0).host(), _o.host()) && java.util.Objects.equals((var0).port(), _o.port()) && java.util.Objects.equals((var0).database(), _o.database()) && java.util.Objects.equals((var0).username(), _o.username()) && java.util.Objects.equals((var0).password(), _o.password()) && java.util.Objects.equals((var0).sslMode(), _o.sslMode()) && java.util.Objects.equals((var0).tablePrefix(), _o.tablePrefix()) && java.util.Objects.equals((var0).sqliteDirectory(), _o.sqliteDirectory()) && java.util.Objects.equals((var0).sqliteFiles(), _o.sqliteFiles()) && java.util.Objects.equals((var0).maximumPoolSize(), _o.maximumPoolSize()) && java.util.Objects.equals((var0).connectionTimeout(), _o.connectionTimeout()) && java.util.Objects.equals((var0).idleTimeout(), _o.idleTimeout()) && java.util.Objects.equals((var0).maxLifetime(), _o.maxLifetime()) && java.util.Objects.equals((var0).importLegacy(), _o.importLegacy()));
   }
}
