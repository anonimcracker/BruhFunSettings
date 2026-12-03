package t.me.bruhstudio.bruhfunsettings.travel;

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
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;
import t.me.bruhstudio.bruhfunsettings.storage.SqlYamlConfiguration;

final class TravelConfigurationMigration {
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
   private static String[] _c_104c28;
   private static byte[][] _b_4ae0bc;

   private TravelConfigurationMigration() {
   }

   static boolean apply(JavaPlugin var0) {
      return _native_api_10(var0);
   }

   private static void _sec_805e20() {
   }

   static {
      _native_clinit_11();
   }

   private static String _str_249216(int var0, int var1) {
      String var2 = _c_104c28[var0];
      switch (var2 != null ? 465360188 : 510676358) {
         case 465360188:
            return var2;
         case 510676358:
            byte[] var3 = _b_4ae0bc[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -51,
               42,
               125,
               117,
               -58,
               34,
               127,
               73,
               25,
               -23,
               -35,
               -109,
               -73,
               91,
               -70,
               -61,
               2,
               -67,
               -127,
               -113,
               9,
               -125,
               -101,
               -101,
               -21,
               51,
               9,
               -58,
               116,
               34,
               12,
               30
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1643149207 : -925938647) {
                  case -925938647:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_104c28[var0] = var7;
                     return var7;
                  case 1643149207:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (375480701) {
                        case 375480701:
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
      _b_4ae0bc[0] = new byte[]{-21, -70, 7, 45, -38, -71, 22, 22};
      _b_4ae0bc[1] = new byte[]{72, 126, 40, -94, 103, 124, 52, -113, -69, -10, -99, 76, 10};
      _b_4ae0bc[2] = new byte[]{69, -83, 111, 8, 73, -66, 50, 47, -110, 115, -50, -22, 54, -35};
      _b_4ae0bc[3] = new byte[]{
         -80,
         63,
         5,
         54,
         -69,
         56,
         7,
         10,
         101,
         -63,
         -91,
         -40,
         -54,
         67,
         -61,
         -70,
         -113,
         -59,
         -101,
         -87,
         17,
         -6,
         -77,
         -68,
         -57,
         75,
         25,
         -31,
         86,
         -86,
         116,
         84,
         -80,
         55,
         5,
         62,
         -70,
         4,
         -9,
         110,
         54,
         -111,
         -64,
         -75,
         -95,
         35,
         -89,
         -27,
         16,
         -59,
         -105,
         -88,
         36,
         -6,
         -79,
         -67,
         -10,
         74,
         39,
         -32,
         97,
         90,
         28
      };
      _b_4ae0bc[4] = new byte[]{
         116,
         -113,
         121,
         -108,
         126,
         -72,
         -117,
         -52,
         -15,
         32,
         -116,
         23,
         107,
         -109,
         -46,
         70,
         -32,
         -123,
         -123,
         103,
         -80,
         46,
         -97,
         114,
         83,
         -91,
         -3,
         67,
         -97,
         -22,
         109,
         -102,
         31,
         -30,
         28,
         -15,
         16,
         -22,
         21,
         -52,
         -16,
         32,
         -117,
         23,
         110,
         -110,
         -24,
         71,
         -45,
         117,
         -19
      };
      _b_4ae0bc[5] = new byte[]{-125, 63, 20, 62, -116};
      _b_4ae0bc[6] = new byte[]{10, -128, 94, -98, 72, -103, 73};
      _b_4ae0bc[7] = new byte[]{-89, 45, -125, 102, -67, 63, -37, 68, 119};
      _b_4ae0bc[8] = new byte[]{-32, -39, -92, -58, -15};
      _b_4ae0bc[9] = new byte[]{-93, 43, -23, -72};
      _b_4ae0bc[10] = new byte[]{-46, 93, 63, 18, -38};
      _b_4ae0bc[11] = new byte[]{9, -82, 99, -27, 6, -23};
      _b_4ae0bc[12] = new byte[]{-88, -23, -126, 86, -2, -13, -114, 117, 105};
      _b_4ae0bc[13] = new byte[]{17, 74, -14, 63, 0, 15, -6, 0, -36, -98, 68, -102, 99, 52, 54, -114, -46, -51};
      _b_4ae0bc[14] = new byte[]{58, -27, 21, -112, 43, -96, 10, -74, -9, 104, -65, 118, 93, -123, -60};
   }

   private static void _str_chunk_1() {
      _b_4ae0bc[15] = new byte[]{7, 119, 66};
      _b_4ae0bc[16] = new byte[]{71, -87, 116, -108};
      _b_4ae0bc[17] = new byte[]{-91, -69, -65, -73, -18};
      _b_4ae0bc[18] = new byte[]{-126, -8, -28, 107, -98, -22, -30, 8, 93};
      _b_4ae0bc[19] = new byte[]{75, -55, 2, -119, 90, -116};
      _b_4ae0bc[20] = new byte[]{111, -87, 83, 117, 96, -18, 83, 79, -68, 37, -30, -116, 15, -44, -121, -35, -77};
      _b_4ae0bc[21] = new byte[]{-79, 92, -115, -58, -79, 83, -107, -2, 108, -97, 100, 50, -49, 44, 73, 53, 127, -35, 99, 45, 120, -25, 106, 40, -100, 87};
      _b_4ae0bc[22] = new byte[]{-122, -1, -46, -81, -115, -88, -42, -110, 94, 35, 118, 73, -7};
      _b_4ae0bc[23] = new byte[]{-124, 29, -7, 31, -40, 16, -20, 50, 83, -41, 74, -5, -20, 99, 45};
      _b_4ae0bc[24] = new byte[]{
         110, 11, 44, -23, 65, 9, 48, -60, -99, -125, -103, 7, 44, 49, -27, 95, -109, -106, -50, 19, -45, -93, -61, 22, 125, 30, 88, 76, -82, 16, 5
      };
      _b_4ae0bc[25] = new byte[]{
         -82, 23, 116, 79, -127, 21, 104, 98, 93, -97, -63, -95, -20, 45, -69, -23, 88, -107, -55, -68, 95, -94, -111, -79, -88, 70, 2, -4, 52
      };
      _b_4ae0bc[26] = new byte[]{
         -107,
         -121,
         0,
         -7,
         -98,
         -116,
         2,
         -54,
         65,
         72,
         -96,
         21,
         -17,
         -3,
         -57,
         67,
         91,
         37,
         12,
         98,
         61,
         64,
         -125,
         118,
         -34,
         -15,
         42,
         -37,
         45,
         -77,
         113,
         -106,
         -107,
         -126,
         0,
         -3,
         -98,
         -114,
         2,
         -54,
         64,
         122,
         -95,
         44,
         -17,
         -8,
         -58,
         120,
         90,
         22,
         -4,
         10,
         -95,
         64,
         -119,
         118,
         -35,
         0,
         116,
         79,
         44,
         -127,
         113,
         -97,
         -107,
         -122,
         0,
         -8,
         -98,
         -115,
         -23,
         84,
         64,
         122,
         -96,
         27,
         -17,
         -2,
         -57,
         70,
         90,
         18,
         -3,
         57,
         -95,
         -30,
         66,
         -42,
         67,
         -15,
         37,
         43,
         66,
         -32,
         36,
         -14,
         -59,
         -23,
         96,
         -104,
         -13,
         -31,
         103,
         -92,
         44,
         43,
         -5
      };
   }

   private static void _str_chunk_2() {
      _b_4ae0bc[27] = new byte[]{
         -16,
         -65,
         117,
         67,
         11,
         -38,
         25,
         26,
         69,
         17,
         -72,
         -64,
         -28,
         -93,
         -48,
         -112,
         84,
         69,
         -20,
         -36,
         89,
         122,
         -56,
         56,
         -42,
         -89,
         1,
         -16,
         73,
         -73,
         5,
         19,
         0,
         -45,
         39,
         38,
         -98,
         -38,
         28,
         26,
         65,
         17,
         -70,
         -64,
         -28,
         -94,
         -30,
         -111,
         109,
         69,
         -23,
         -35,
         98,
         123,
         -5,
         -56,
         -66
      };
      _b_4ae0bc[28] = new byte[]{54, 81, 58, 114, 126, 76, 51, 66, -83, -55, -105, -107, 22, 49};
      _b_4ae0bc[29] = new byte[]{74, -112, 79, -36, 89, -100, 25, -32, -98, 70, -2, 52, 44, -23, -120, 122, -53, 0, -90, 38, -116, 45, -81, 62};
      _b_4ae0bc[30] = new byte[]{32, 2, -127, -90, 104, 24, -107, -104, -87};
      _b_4ae0bc[31] = new byte[]{119, 31, -93, 20, 51, 26, -94};
      _b_4ae0bc[32] = new byte[]{89, 89, -4, -2, 70};
      _b_4ae0bc[33] = new byte[]{41, 27, 32, 84, 34, 18};
   }

   private static boolean _native_api_10(JavaPlugin var0) {
      if ((1223 * 1224 & 1) != 0) {
         throw null;
      } else {
         Path var1 = var0.getDataFolder().toPath().resolve(_str_249216(0, 739177845)).resolve(var0.getName()).resolve(_str_249216(1, -1304874543));
         if (!Files.isRegularFile(var1)) {
            return ((-167628046 + 167628046) != 0);
         } else {
            YamlConfiguration var2 = _jvm_bridge_12(var1.toFile());
            if (var2.contains(_str_249216(2, 274786542))) {
               if (!var2.isInt(_str_249216(2, 274786542))) {
                  throw new IllegalArgumentException(_str_249216(3, -156718931));
               }

               if (var2.getInt(_str_249216(2, 274786542)) >= (23686375 ^ -23686371) + ((23686375 & -23686371) << 1)) {
                  return ((2038005639 ^ 2038005639) != 0);
               }
            }

            InputStream var3 = var0.getResource(_str_249216(1, -1304874543));

            try {
               if (var3 == null) {
                  throw new IllegalStateException(_str_249216(4, 1423186025));
               }

               YamlConfiguration var15 = _jvm_bridge_13(new InputStreamReader(var3, StandardCharsets.UTF_8));
               HashMap var5 = new HashMap();
               ConfigurationSection var6 = var2.getConfigurationSection(_str_249216(5, 991654969));
               if (var6 != null) {
                  for (String var8 : var6.getKeys((((56075423 ^ -56075423) + ((56075423 & -56075423) << 1)) != 0))) {
                     if (var6.isString(var8 + _str_249216(6, -1723670807))) {
                        var5.put(var8, var6.getString(var8 + _str_249216(6, -1723670807)));
                     }
                  }
               }

               if (var2.getInt(_str_249216(2, 274786542), -206837490 + 206837491) < (788278408 ^ 788278410)) {
                  for (String var20 : List.of(
                     _str_249216(7, 2139778590), _str_249216(8, -575238076), _str_249216(9, -1543675901), _str_249216(5, 991654969), _str_249216(10, 35985007)
                  )) {
                     var2.set(var20, var15.get(var20));
                  }

                  for (Entry var21 : var5.entrySet()) {
                     String var10 = (String)var21.getKey();
                     if (var2.isConfigurationSection(_str_249216(11, -529734221) + var10)) {
                        var10 = (String)var21.getKey();
                        var2.set(_str_249216(11, -529734221) + var10 + _str_249216(6, -1723670807), var21.getValue());
                     }
                  }

                  var2.set(_str_249216(12, 1184408085), null);
               }

               if (var2.getInt(_str_249216(2, 274786542), -550693076 ^ -550693075) < (-1147551697 ^ -1147551700)) {
                  var2.set(_str_249216(13, 618660789), var15.get(_str_249216(13, 618660789)));
                  var2.set(_str_249216(14, -1962431330), var15.get(_str_249216(14, -1962431330)));

                  for (String var22 : var2.getConfigurationSection(_str_249216(15, 1766795704))
                     .getKeys((((147078616 ^ -147078616) + ((147078616 & -147078616) << 1)) != 0))) {
                     String var9 = var15.getString(_str_249216(16, -814090248) + var22 + _str_249216(17, -1381894074), _str_249216(18, 870950461));
                     var2.set(_str_249216(16, -814090248) + var22 + _str_249216(17, -1381894074), var9);
                     var2.set(_str_249216(19, -1844412177) + var9, var15.get(_str_249216(19, -1844412177) + var9));
                  }
               }

               var2.set(_str_249216(20, 1885135573), var15.getString(_str_249216(20, 1885135573)));
               var2.set(_str_249216(2, 274786542), (158218950 ^ -158218946) + ((158218950 & -158218946) << 1));
               if (_str_249216(21, -696056551).equals(var2.getString(_str_249216(22, -1261787350)))) {
                  var2.set(_str_249216(22, -1261787350), _str_249216(23, 452351550));
               }

               Path var10001 = var1.resolveSibling(_str_249216(24, -113425161));
               CopyOption[] var10002 = new CopyOption[-3270167 + 3270168];
               var10002[1359860731 ^ 1359860731] = StandardCopyOption.REPLACE_EXISTING;
               Files.copy(var1, var10001, var10002);
               Path var19 = var1.resolveSibling(_str_249216(25, 1600477239));
               var2.save(var19.toFile());
               var10002 = new CopyOption[-1711755261 ^ -1711755263];
               var10002[-259148769 + 259148769] = StandardCopyOption.REPLACE_EXISTING;
               var10002[862724991 ^ 862724990] = StandardCopyOption.ATOMIC_MOVE;
               Files.move(var19, var1, var10002);
               var0.getLogger().info(_str_249216(26, 1034752904));
               if (var3 == null) {
                  return ((1373427211 ^ 1373427210) != 0);
               }
            } catch (Throwable var14) {
               Throwable var4 = var14;

               try {
                  if (var3 != null) {
                     try {
                        var3.close();
                     } catch (Throwable var11) {
                        var4.addSuppressed(var11);
                     }
                  }

                  throw var4;
               } catch (IOException var12) {
                  throw new IllegalStateException(_str_249216(27, -2082985747), var12);
               }
            }

            try {
               var3.close();
            } catch (IOException var13) {
               throw new IllegalStateException(_str_249216(27, -2082985747), var13);
            }

            return ((1373427211 ^ 1373427210) != 0);
         }
      }
   }

   private static void _native_clinit_11() {
      _c_104c28 = new String[34];
      _b_4ae0bc = new byte[34][];
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _sec_805e20();
   }

   private static YamlConfiguration _jvm_bridge_12(File var0) {
      return SqlYamlConfiguration.loadConfiguration(var0);
   }

   private static YamlConfiguration _jvm_bridge_13(Reader var0) {
      return SqlYamlConfiguration.loadConfiguration(var0);
   }
}
