package t.me.bruhstudio.bruhfunsettings.storage;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.logging.Logger;
import org.bukkit.plugin.java.JavaPlugin;
import t.me.bruhstudio.bruhfunsettings.config.helper.ConfigException;

final class SettingsDatabase implements AutoCloseable {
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
   private static final String FILE = "settings.db";
   private static final String CREATE_TABLE = "CREATE TABLE IF NOT EXISTS player_settings (player_uuid TEXT NOT NULL, setting_key TEXT NOT NULL, setting_value INTEGER NOT NULL DEFAULT 1, PRIMARY KEY (player_uuid, setting_key))";
   private static final String SELECT_ALL = "SELECT setting_key, setting_value FROM player_settings WHERE player_uuid = ?";
   private static final String UPSERT = "INSERT INTO player_settings(player_uuid, setting_key, setting_value) VALUES(?, ?, ?) ON CONFLICT(player_uuid, setting_key) DO UPDATE SET setting_value = excluded.setting_value";
   private final JavaPlugin plugin;
   private Connection connection;
   private static String[] _c_d1e731;
   private static byte[][] _b_63bf73;

   SettingsDatabase(JavaPlugin var1) {
      this.plugin = var1;
   }

   public void open() {
      this._native_api_13();
   }

   Map<String, Integer> read(UUID var1) {
      return this._native_api_14(var1);
   }

   void write(UUID var1, String var2, int var3) {
      this._native_api_15(var1, var2, var3);
   }

   @Override
   public void close() {
      this._native_api_16();
   }

   private static void _sec_36ed9d() {
   }

   static {
      _native_clinit_17();
   }

   private static String _str_cacd71(int var0, int var1) {
      String var2 = _c_d1e731[var0];
      switch (var2 != null ? 643784207 : -447408553) {
         case -447408553:
            byte[] var3 = _b_63bf73[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -79,
               67,
               112,
               -92,
               -9,
               77,
               -44,
               57,
               29,
               -27,
               -108,
               -87,
               -63,
               -102,
               80,
               -43,
               70,
               -118,
               115,
               57,
               55,
               -34,
               -126,
               12,
               -79,
               95,
               38,
               -79,
               114,
               112,
               40,
               45
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -622815855 : 1706560138) {
                  case -622815855:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1449736907) {
                        case -1449736907:
                           continue;
                        default:
                           throw null;
                     }
                  case 1706560138:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_d1e731[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 643784207:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_63bf73[0] = new byte[]{-103, -61, 118, -80, -61, -50, -39, 106, 46, 114, -37, -39, -62, 42, 114};
      _b_63bf73[1] = new byte[]{-32, -110, 68, 99, -10, -117, -13, -15, 79, 36, -89, 55};
      _b_63bf73[2] = new byte[]{
         -80,
         -73,
         58,
         -29,
         -31,
         -82,
         -5,
         107,
         30,
         1,
         -41,
         -22,
         -93,
         117,
         25,
         -13,
         74,
         99,
         40,
         31,
         48,
         32,
         -60,
         89,
         -89,
         -86,
         9,
         -57,
         92,
         -73,
         94,
         78,
         -127,
         -70,
         12,
         -57,
         -63,
         -97,
         -78,
         81,
         56,
         48,
         -69,
         -121,
         -13,
         80,
         62,
         -86,
         97,
         94,
         35,
         74,
         0,
         17,
         -23,
         42,
         -89,
         -68,
         113,
         -29,
         16,
         -104,
         104,
         127,
         -45,
         -85,
         42,
         -18,
         -7,
         -57,
         -5,
         76,
         58,
         55,
         -17,
         -58,
         -19,
         91,
         0,
         -72,
         97,
         85,
         92,
         107,
         48,
         32,
         -39,
         42,
         -67,
         -74,
         125,
         -105,
         126,
         -125,
         107,
         103,
         -33,
         -59,
         12,
         -57,
         -63,
         -97,
         -78,
         81,
         56,
         28,
         -19,
         -50,
         -17,
         73,
         58,
         -13,
         77,
         98,
         40,
         122,
         50,
         61,
         -33,
         42,
         -67,
         -74,
         125,
         -105,
         126,
         -125,
         107,
         103,
         -45,
         -95,
         58,
         -28,
         -12,
         -66,
         -105,
         107,
         127,
         114,
         -73,
         -113,
         -45,
         110,
         22,
         -98,
         69,
         126,
         37,
         31,
         62,
         61,
         -44,
         42,
         -37,
         -119,
         69,
         -42,
         73,
         -77,
         85,
         116,
         -122,
         -112,
         22,
         -58,
         -103,
         -53,
         -88,
         90,
         43,
         55,
         -14,
         -63,
         -28,
         99,
         52,
         -74,
         125,
         5,
         85
      };
      _b_63bf73[3] = new byte[]{
         -63,
         126,
         105,
         -60,
         -121,
         116,
         -52,
         96,
         109,
         -34,
         -116,
         -4,
         -80,
         -109,
         -72,
         70,
         -105,
         111,
         -46,
         -83,
         -14,
         119,
         -102,
         81,
         -63,
         99,
         -50,
         -127,
         111,
         41,
         80,
         29,
         -88,
         26,
         12,
         -108,
         -30,
         20,
         -95,
         -7,
         109,
         -47,
         -116,
         -7,
         65,
         -62,
         25,
         -27,
         83,
         -46,
         59,
         9,
         37,
         -121,
         -1,
         61,
         -111,
         6,
         91,
         107,
         -14
      };
   }

   private static void _str_chunk_1() {
      _b_63bf73[4] = new byte[]{
         49,
         44,
         28,
         86,
         119,
         36,
         -72,
         -53,
         109,
         -21,
         -107,
         59,
         33,
         -107,
         109,
         70,
         -108,
         -123,
         79,
         -85,
         -39,
         -48,
         -117,
         -98,
         91,
         -95,
         -23,
         -106,
         86,
         -38,
         -3,
         1,
         -122,
         -18,
         -30,
         -126,
         -59,
         -77,
         -72,
         -58,
         -99,
         -114,
         8,
         59,
         47,
         -107,
         110,
         71,
         -84,
         -123,
         79,
         -86,
         -20,
         -48,
         -123,
         -98,
         81,
         80,
         27,
         34,
         -82,
         -108,
         -76
      };
      _b_63bf73[5] = new byte[]{
         40,
         -116,
         72,
         -52,
         126,
         -109,
         -128,
         103,
         -78,
         27,
         -108,
         -19,
         101,
         119,
         123,
         -109,
         -23,
         121,
         43,
         52,
         -114,
         49,
         -126,
         85,
         18,
         -69,
         53,
         -61,
         -50,
         -101,
         48,
         117,
         30,
         -23,
         66,
         -37,
         114,
         -118,
         -128,
         100,
         -69,
         14,
         -103,
         -31,
         121,
         79,
         87,
         -99,
         -8,
         116,
         110,
         122,
         -102,
         39,
         -42,
         118,
         51,
         -112,
         0,
         -39,
         -104,
         -118,
         48,
         97,
         2,
         -84,
         118,
         -42,
         72,
         -78,
         -55,
         112,
         -9,
         82,
         -64,
         -69
      };
   }

   private static void _str_chunk_2() {
      _b_63bf73[6] = new byte[]{
         -96,
         21,
         13,
         110,
         -3,
         1,
         -38,
         -1,
         11,
         -87,
         -11,
         6,
         -23,
         -18,
         31,
         35,
         123,
         -32,
         2,
         -59,
         10,
         -78,
         -40,
         -22,
         -121,
         32,
         123,
         22,
         90,
         4,
         103,
         -37,
         -116,
         41,
         1,
         94,
         -38,
         60,
         -98,
         -102,
         101,
         -114,
         -33,
         82,
         -19,
         -21,
         16,
         61,
         65,
         -7,
         56,
         -49,
         67,
         -26,
         -33,
         -26,
         -99,
         51,
         97,
         80,
         77,
         55,
         112,
         -61,
         -123,
         46,
         59,
         2,
         -113,
         3,
         -69,
         -6,
         16,
         -72,
         -23,
         14,
         -90,
         -82,
         94,
         101,
         50,
         -78,
         98,
         -97,
         79,
         -119,
         -30,
         -93,
         -86,
         8,
         70,
         120,
         102,
         33,
         69,
         -10,
         -63,
         43,
         50,
         74,
         -42,
         48,
         -120,
         -23,
         48,
         -120,
         -45,
         66,
         -75,
         -94,
         13,
         63,
         106,
         -26,
         52,
         -40,
         8,
         -103,
         -57,
         -26,
         -112,
         110,
         40,
         122,
         101,
         72,
         83,
         -14,
         -83,
         26,
         10,
         110,
         -113,
         6,
         -65,
         -30,
         101,
         -114,
         -33,
         82,
         -19,
         -21,
         16,
         61,
         65,
         -28,
         60,
         -38,
         26,
         -93,
         -116,
         -66,
         -55,
         34,
         112,
         93,
         70,
         29,
         98,
         -57,
         -115,
         117,
         45,
         78,
         -37,
         33,
         -109,
         -40,
         34,
         -94,
         -52,
         71,
         -11,
         -9,
         27
      };
      _b_63bf73[7] = new byte[]{-67, 28, 43, 29, 110, -30, -29, -45, -31, -34, -94, 112, 61, -82, 102, 12, -69, -124, 68, -36, 33, 113};
      _b_63bf73[8] = new byte[]{-51, 96, -51, 10, -56, 123, 98, -101, 46, -99, 36, 6, -25, -88};
      _b_63bf73[9] = new byte[]{49, -84, -105, 120, 111, -90, 103, -27, -99, 31, 98, 123, 93, 125, -73, 25, -120, 98, -127, -27, -75, 37, 99, -36};
      _b_63bf73[10] = new byte[]{29, 34, 78, -59, 24, 62, -4, 90, -20};
      _b_63bf73[11] = new byte[]{43, -11, 16, 55, 34, -10, -73};
      _b_63bf73[12] = new byte[]{-64, -104, -21, -107, -110};
      _b_63bf73[13] = new byte[]{-53, 3, -75, -2, -115, 12};
   }

   private void _native_api_13() {
      if ((2287 * 2288 & 1) != 0) {
         throw null;
      } else {
         File var1 = new File(
            this.plugin.getDataFolder(),
            new String(
               new char[]{
                  (char)('킼' ^ '탏'),
                  (char)(12696 ^ 12797),
                  (char)(9293 ^ 9273),
                  (char)(18113 ^ 18101),
                  (char)(30126 ^ 30151),
                  (char)(22836 ^ 22874),
                  (char)('館' ^ '饏'),
                  (char)(27157 ^ 27238),
                  (char)('\udf93' ^ '\udfbd'),
                  (char)('루' ^ '뢌'),
                  (char)('蹝' ^ '踿')
               }
            )
         );
         File var2 = var1.getParentFile();
         if (var2 != null && !_jvm_bridge_18(var2) && !var2.mkdirs()) {
            Logger var10000 = this.plugin.getLogger();
            String var6 = String.valueOf(var2);
            var10000.warning(
               new String(
                     new char[]{
                        (char)(23281 ^ 24270),
                        (char)('ꦘ' ^ '궨'),
                        (char)(21551 ^ 20496),
                        (char)('\ue294' ^ '\ue6ae'),
                        (char)(26908 ^ 27948),
                        (char)('\ue182' ^ '\ue1a2')
                     }
                  )
                  + var6
                  + new String(
                     new char[]{
                        (char)('뾊' ^ '뾪'),
                        (char)('ꮾ' ^ '꾃'),
                        (char)(4811 ^ 5886),
                        (char)('\ue1cb' ^ '\ue1eb'),
                        (char)(18051 ^ 17090),
                        (char)('\udba1' ^ '\udf9f'),
                        (char)(32298 ^ 31261),
                        (char)('菩' ^ '蟝'),
                        (char)(15570 ^ 14562),
                        (char)('찇' ^ '젺'),
                        (char)(18713 ^ 19753)
                     }
                  )
            );
         }

         try {
            Class.forName(_str_cacd71(0, 979497543));
            String var13 = var1.getAbsolutePath();
            this.connection = _jvm_bridge_19(_str_cacd71(1, -1537821381) + var13);

            try (Statement var3 = this.connection.createStatement()) {
               var3.executeUpdate(_str_cacd71(2, 101688898));
            }
         } catch (ClassNotFoundException var9) {
            String var12 = var9.getMessage();
            throw new ConfigException(_str_cacd71(3, -523728480) + var12);
         } catch (SQLException var10) {
            String var11 = var10.getMessage();
            throw new ConfigException(_str_cacd71(4, 1119673936) + var11);
         }
      }
   }

   private Map<String, Integer> _native_api_14(UUID var1) {
      if ((9177 * 9178 & 1) != 0) {
         throw null;
      } else {
         HashMap var2 = new HashMap();
         synchronized (this) {
            try (PreparedStatement var4 = this.connection.prepareStatement(_str_cacd71(5, 762612426))) {
               var4.setString((160020928 ^ -160020927) + ((160020928 & -160020927) << 1), var1.toString());

               try (ResultSet var5 = var4.executeQuery()) {
                  while (var5.next()) {
                     var2.put(
                        var5.getString((163917876 ^ -163917875) + ((163917876 & -163917875) << 1)),
                        var5.getInt((52297812 ^ -52297810) + ((52297812 & -52297810) << 1))
                     );
                  }
               }
            } catch (SQLException var14) {
               String var9 = String.valueOf(var1);
               throw new IllegalStateException(
                  new String(
                        new char[]{
                           (char)('헎' ^ '퇳'),
                           (char)('실' ^ '웑'),
                           (char)('벛' ^ '벻'),
                           (char)('밄' ^ '렻'),
                           (char)(24427 ^ 23339),
                           (char)('\ueed3' ^ '\ueaed'),
                           (char)(7725 ^ 6762),
                           (char)('騿' ^ '鸇'),
                           (char)(20559 ^ 21517),
                           (char)(10396 ^ 11436),
                           (char)('서' ^ '씡'),
                           (char)(26377 ^ 25410),
                           (char)('\uea48' ^ '\uea68'),
                           (char)('괄' ^ 'ꤹ'),
                           (char)(7702 ^ 6694),
                           (char)(23051 ^ 24138),
                           (char)(26784 ^ 27874),
                           (char)(29317 ^ 30405),
                           (char)('ꗆ' ^ 'ꇸ'),
                           (char)('\ue1c0' ^ '\ue5f9'),
                           (char)('큒' ^ '푨'),
                           (char)('챑' ^ '졩'),
                           (char)('\uddd2' ^ '\uddf2')
                        }
                     )
                     + var9,
                  var14
               );
            }

            return var2;
         }
      }
   }

   private void _native_api_15(UUID var1, String var2, int var3) {
      if ((9468 * 9469 & 1) != 0) {
         throw null;
      } else {
         synchronized (this) {
            try (PreparedStatement var5 = this.connection.prepareStatement(_str_cacd71(6, -1892804520))) {
               var5.setString((35198637 ^ -35198636) + ((35198637 & -35198636) << 1), var1.toString());
               var5.setString(-168466177 + 168466179, var2);
               var5.setInt(-121001097 + 121001100, var3);
               var5.executeUpdate();
            } catch (SQLException var14) {
               Logger var10000 = this.plugin.getLogger();
               String var10002 = String.valueOf(var1);
               String var11 = var14.getMessage();
               String var10 = var10002;
               var10000.severe(
                  new String(
                        new char[]{
                           (char)('苛' ^ '蛬'),
                           (char)('첥' ^ '좕'),
                           (char)('\ue389' ^ '\ue7b6'),
                           (char)(19974 ^ 19006),
                           (char)(21484 ^ 22445),
                           (char)('\uebdd' ^ '\uef91'),
                           (char)(7334 ^ 7302),
                           (char)('蔡' ^ '脜'),
                           (char)(30494 ^ 29486),
                           (char)('점' ^ '챑'),
                           (char)('貤' ^ '裦'),
                           (char)('ꈪ' ^ 'Ꙫ'),
                           (char)('ꒊ' ^ 'ꂴ'),
                           (char)('뭺' ^ '뽃'),
                           (char)(11934 ^ 10916),
                           (char)(26210 ^ 25178),
                           (char)(16736 ^ 16704)
                        }
                     )
                     + var2
                     + new String(
                        new char[]{
                           (char)('켘' ^ '켸'),
                           (char)(15089 ^ 16073),
                           (char)(24148 ^ 23143),
                           (char)(12106 ^ 11018),
                           (char)(11587 ^ 10621),
                           (char)('ꕔ' ^ 'ꅮ'),
                           (char)('뭪' ^ '뽚'),
                           (char)(5861 ^ 5829)
                        }
                     )
                     + var10
                     + _str_cacd71(7, 1776717612)
                     + var11
               );
            }
         }
      }
   }

   private void _native_api_16() {
      if ((997 * 998 & 1) != 0) {
         throw null;
      } else {
         if (this.connection != null) {
            try {
               this.connection.close();
            } catch (SQLException var3) {
               Logger var10000 = this.plugin.getLogger();
               String var2 = var3.getMessage();
               var10000.warning(
                  new String(
                        new char[]{
                           (char)(28565 ^ 27556),
                           (char)('\ude57' ^ '\uda67'),
                           (char)('렋' ^ '밼'),
                           (char)('\ud916' ^ '\udd26'),
                           (char)('Ꝏ' ^ 'Ꝯ'),
                           (char)('\uddaa' ^ '\ud997'),
                           (char)('腌' ^ '蕼'),
                           (char)('蘍' ^ '艌'),
                           (char)(27511 ^ 28469),
                           (char)(28731 ^ 29819),
                           (char)('씅' ^ '섻'),
                           (char)('訶' ^ '踃'),
                           (char)('鎠' ^ '鞚'),
                           (char)(32385 ^ 32417),
                           (char)('쟖' ^ '쏡'),
                           (char)('꾿' ^ 'ꮏ'),
                           (char)(10044 ^ 8966),
                           (char)(32562 ^ 31602),
                           (char)('\ud92c' ^ '\udd67'),
                           (char)('삒' ^ '쒩'),
                           (char)(20849 ^ 21825),
                           (char)('슾' ^ '웿'),
                           (char)(15861 ^ 14777),
                           (char)('馠' ^ '馀'),
                           (char)('\udfd5' ^ '\udb94'),
                           (char)('赍' ^ '赭'),
                           (char)(6937 ^ 7975),
                           (char)('鎩' ^ '韡'),
                           (char)('햿' ^ '톇'),
                           (char)(15754 ^ 14779),
                           (char)('뎫' ^ '랑'),
                           (char)('ꫦ' ^ '께'),
                           (char)('萗' ^ '耮'),
                           (char)(7266 ^ 7256),
                           (char)(27908 ^ 27940)
                        }
                     )
                     + var2
               );
            }
         }
      }
   }

   private static void _native_clinit_17() {
      _c_d1e731 = new String[14];
      _b_63bf73 = new byte[14][];
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _sec_36ed9d();
   }

   private static boolean _jvm_bridge_18(File var0) {
      return SqlFiles.exists(var0);
   }

   private static Connection _jvm_bridge_19(String var0) {
      return SqlStorage.openUrl(var0);
   }
}
