package t.me.bruhstudio.bruhfunsettings.storage;

import java.io.File;
import java.io.IOException;
import java.lang.runtime.ObjectMethods;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.Driver;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;
import java.util.TreeMap;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

public final class SqlMigration {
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
   private static final Object lock = new Object();
   private static final Map<String, SqlMigration.H2Source> h2Sources = new ConcurrentHashMap<>();
   private static String[] _c_c268b = new String[120];
   private static byte[][] _b_f7fb92 = new byte[120][];

   private SqlMigration() {
   }

   public static void registerH2(File var0, File var1) {
      _native_api_35(var0, var1);
   }

   public static void registerH2(File var0, File var1, String var2, String var3) {
      _native_api_36(var0, var1, var2, var3);
   }

   static void ensure(SqlSettings var0, File var1, Connection var2) throws SQLException {
      _native_api_37(var0, var1, var2);
   }

   static Connection driver(String var0, String var1) throws SQLException {
      return _native_api_38(var0, var1);
   }

   static Connection driver(String var0, String var1, Properties var2) throws SQLException {
      return _native_api_39(var0, var1, var2);
   }

   static String hex(byte[] var0) {
      return _native_api_40(var0);
   }

   static String quote(String var0) {
      return _native_api_41(var0);
   }

   static long copyTables(Connection var0, Connection var1, boolean var2) throws SQLException {
      return _native_api_42(var0, var1, var2);
   }

   static String type(SqlMigration.Column var0, boolean var1, boolean var2) {
      return _native_api_43(var0, var1, var2);
   }

   static String portableDefault(String var0, boolean var1, boolean var2) throws SQLException {
      return _native_api_44(var0, var1, var2);
   }

   static Object value(ResultSet var0, int var1, SqlMigration.Column var2) throws SQLException {
      return _native_api_45(var0, var1, var2);
   }

   static byte[] rowHash(ResultSet var0, List<SqlMigration.Column> var1) throws SQLException {
      return _native_api_46(var0, var1);
   }

   static void accumulate(byte[] var0, byte[] var1) {
      _native_api_47(var0, var1);
   }

   static {
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _str_chunk_3();
      _str_chunk_4();
      _str_chunk_5();
      _str_chunk_6();
      _str_chunk_7();
      _str_chunk_8();
      _sec_ce4b6c();
   }

   private static Function _lambda_bridge_17() {
      return _jvm_bridge_50();
   }

   private static Function _lambda_bridge_18() {
      return _jvm_bridge_51();
   }

   private static Function _lambda_bridge_19() {
      return _jvm_bridge_52();
   }

   private static Function _lambda_bridge_20() {
      return _jvm_bridge_53();
   }

   private static void _sec_ce4b6c() {
   }

   private static Map _f_ffcf13() {
      return h2Sources;
   }

   private static Map _f_c90b84() {
      return h2Sources;
   }

   private static Object _f_73569c() {
      return lock;
   }

   private static String _str_b5c8bd(int var0, int var1) {
      String var2 = _c_c268b[var0];
      switch (var2 != null ? -799390181 : -2058388916) {
         case -2058388916:
            byte[] var3 = _b_f7fb92[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               12,
               49,
               105,
               -28,
               11,
               12,
               -23,
               -117,
               -44,
               -119,
               -53,
               52,
               0,
               26,
               94,
               46,
               -79,
               -70,
               -92,
               -17,
               82,
               92,
               96,
               124,
               76,
               -30,
               -113,
               -60,
               38,
               -100,
               52,
               51
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 477876420 : -1757084269) {
                  case -1757084269:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_c268b[var0] = var7;
                     return var7;
                  case 477876420:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-632380920) {
                        case -632380920:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case -799390181:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_f7fb92[0] = new byte[]{108, -48, -89, -11, 31, -4, 102, -116, -90, 36, 29, 96, 33, -80, -100, 106, -99, 6, 42, -13};
      _b_f7fb92[1] = new byte[]{104, -119, -113, 108, 37, -69};
      _b_f7fb92[2] = new byte[]{114, 85, -49, -65, 111, 116, 83, -32, -85, -24, 94, 90, 98, 122, -26, 68, -35, -61};
      _b_f7fb92[3] = new byte[]{61, -77, 45, 71, 45, -103, -56, 61, -25, 27, -122, -109, 82, -125, 25, -20, -115, 37, -15, 45, 101, -44, 40, -51, 106, 97, -82};
      _b_f7fb92[4] = new byte[]{
         99,
         10,
         125,
         -47,
         62,
         39,
         -9,
         -108,
         -6,
         -91,
         -112,
         34,
         6,
         0,
         102,
         38,
         -73,
         -96,
         -9,
         -103,
         33,
         61,
         59,
         108,
         89,
         -29,
         -71,
         -59,
         51,
         -115,
         111,
         56,
         14,
         32,
         62,
         -41,
         35,
         49,
         -32,
         -88,
         -10,
         -98,
         -40,
         21,
         52,
         58,
         5,
         56,
         -73,
         -96,
         -100,
         -25,
         84,
         70,
         51,
         10,
         63,
         -125,
         -44,
         -54,
         46,
         -128,
         111,
         61,
         30,
         53,
         94,
         -120,
         62,
         43,
         -27,
         -72,
         -52,
         -88,
         -35,
         4,
         40,
         32,
         81,
         11,
         -110,
         -46,
         -99,
         -26,
         82,
         93,
         85,
         104,
         43,
         -28,
         -69,
         -48,
         65,
         -102,
         26,
         63,
         7,
         85,
         113,
         -53,
         33,
         52,
         -2,
         -82,
         -25,
         -92,
         -44,
         43,
         38,
         38,
         5,
         44,
         -65,
         -75,
         -106,
         -31,
         65,
         52,
         85,
         115,
         95,
         -118,
         -70,
         -47,
         45,
         -104,
         102
      };
      _b_f7fb92[5] = new byte[]{26, -94};
      _b_f7fb92[6] = new byte[]{-77, -27, -23, 0, -77, -52};
      _b_f7fb92[7] = new byte[]{16};
      _b_f7fb92[8] = new byte[]{116, -27, 56, 104, 99, -55, -44, 49, -112, 109, -92, -98, 78, -44, 42, -125, -70, 109, -21, 105, 52, -19};
      _b_f7fb92[9] = new byte[]{-29, -32, 117, 22, -106, -49, -99, 79, 116, 122, -19, -32, -86, -61, 99, -3, 94, 117, -66, 120, -75, -27, 24, -12, -86};
      _b_f7fb92[10] = new byte[]{20, -109, -73, -73, 8, -76, 68, -44, -53, 49, 9, 2};
   }

   private static void _str_chunk_1() {
      _b_f7fb92[11] = new byte[]{
         -40,
         119,
         -64,
         101,
         -123,
         90,
         74,
         32,
         65,
         -40,
         33,
         -77,
         -109,
         90,
         -22,
         -71,
         40,
         -48,
         10,
         122,
         -35,
         1,
         -118,
         -6,
         -33,
         -96,
         58,
         111,
         -77,
         -60,
         -126,
         -88,
         -126,
         112,
         -54,
         116,
         -37,
         90,
         64,
         18,
         88,
         -48,
         104,
         -76,
         -103,
         75,
         -57,
         -69,
         57,
         -90,
         66,
         72,
         -21,
         37,
         -29,
         -53,
         -28,
         -9,
         118,
         28,
         -87,
         -58,
         -121,
         -75,
         -109,
         97,
         -16,
         120,
         -106,
         74,
         71,
         83,
         90,
         -45,
         122,
         -77,
         -93,
         70,
         -11,
         -86,
         34,
         -3,
         22,
         126,
         -54,
         69,
         -59,
         -25,
         -35,
         -89,
         37,
         85,
         -82,
         -52,
         -106,
         -104,
         -111,
         112,
         -113,
         86,
         -91,
         118,
         98,
         95
      };
      _b_f7fb92[12] = new byte[]{83, 121, 30, -13, 38, 86, -10, -86, -60, -29, -122, 5, 26, 90, 8, 24, -13, -102};
      _b_f7fb92[13] = new byte[]{
         -121,
         3,
         120,
         -75,
         -81,
         34,
         -65,
         -24,
         66,
         -110,
         -99,
         96,
         -90,
         57,
         73,
         62,
         19,
         -107,
         -69,
         -84,
         -31,
         120,
         45,
         108,
         -26,
         -36,
         -98,
         -122,
         -128,
         -65,
         43,
         108,
         -91,
         72,
         118,
         -71,
         -68,
         52,
         -19,
         -49,
         62,
         -78,
         -40,
         99,
         -90,
         46,
         81,
         35,
         16,
         -116,
         -66,
         -84,
         -16,
         37,
         54,
         30,
         -18,
         -45,
         -116,
         -121,
         -120,
         -91,
         37,
         35,
         -65,
         9,
         63,
         -67,
         -94,
         50,
         -21,
         -46,
         114,
         -78,
         -44,
         126,
         -94,
         109,
         73,
         112,
         86,
         -120,
         -65,
         -81,
         -31,
         114,
         54,
         62,
         -18,
         -59,
         -107,
         -107,
         -126,
         -82,
         47,
         102,
         -91,
         18,
         63,
         -80,
         -83,
         47,
         -2,
         -56,
         118,
         -86,
         -109
      };
      _b_f7fb92[14] = new byte[]{7, 7, -88, 23, 3, 32, 52, 100, -98, -66, 15};
      _b_f7fb92[15] = new byte[]{-15, -29, -20};
      _b_f7fb92[16] = new byte[]{-70, 112, -33, 17, -95, 78, 84, 57, 121, -33, 52, -91, -99, 107, -52};
      _b_f7fb92[17] = new byte[]{-43, -99, 3, 62, -126, -73, -112, 94, 14, 53, -90, -73, -43, -69, 58, -14, 56};
      _b_f7fb92[18] = new byte[]{108, 44, 68, -89, 49, 65, -39, -61};
      _b_f7fb92[19] = new byte[]{105};
      _b_f7fb92[20] = new byte[]{-105, 90};
      _b_f7fb92[21] = new byte[]{34, 64, 6, 115, 38, 113, -27, 0, -30, -19, -88, -42, 95};
   }

   private static void _str_chunk_2() {
      _b_f7fb92[22] = new byte[]{-94, -83, 103, 50, -91, -112, -18, 73, 2};
      _b_f7fb92[23] = new byte[]{1, -61, 87, -119, 86, -14, -121, -65, -43, 118, -5, 95, 93};
      _b_f7fb92[24] = new byte[]{
         40,
         24,
         -66,
         74,
         81,
         55,
         46,
         57,
         -122,
         -82,
         27,
         -100,
         64,
         54,
         -117,
         -105,
         -17,
         -17,
         66,
         57,
         4,
         114,
         -79,
         -55,
         26,
         -39,
         79,
         122,
         4,
         -96,
         -14,
         -117,
         86,
         98,
         -71,
         72,
         64,
         37,
         63,
         39,
         -104,
         -92,
         0,
         -115,
         80,
         45,
         -97,
         -109,
         -2,
         -105,
         98,
         63,
         43,
         85,
         -104,
         -30,
         54
      };
      _b_f7fb92[25] = new byte[]{4, -68, -63, -35};
      _b_f7fb92[26] = new byte[]{-36, 72, 28, -66, -36, 123, -99, -58};
      _b_f7fb92[27] = new byte[]{-65, 122, 113, 93, -65, 7, -72, 88, 122, -39, -62, -58, -82};
      _b_f7fb92[28] = new byte[]{
         42,
         -112,
         -80,
         -25,
         119,
         -67,
         58,
         -94,
         -77,
         63,
         81,
         49,
         97,
         -67,
         -102,
         59,
         -38,
         55,
         122,
         -8,
         47,
         -26,
         -6,
         120,
         45,
         71,
         74,
         -19,
         65,
         35,
         -14,
         42,
         112,
         -105,
         -70,
         -10,
         41,
         -67,
         48,
         -112,
         -86,
         55,
         24,
         54,
         107,
         -84,
         -73,
         57,
         -53,
         65,
         50,
         -49,
         29,
         -62,
         -125,
         79,
         17,
         24,
         6,
         -98,
         23,
         98,
         -67,
         105,
         61,
         -54
      };
      _b_f7fb92[29] = new byte[]{
         6,
         73,
         -9,
         94,
         45,
         97,
         57,
         60,
         -17,
         -11,
         90,
         -108,
         44,
         35,
         -34,
         -120,
         -111,
         -43,
         53,
         79,
         126,
         101,
         -4,
         -51,
         98,
         -102,
         28,
         105,
         79,
         -42,
         -107,
         -85,
         101,
         65,
         -12,
         64,
         45,
         103,
         109,
         127,
         -2,
         -1,
         75,
         -103
      };
      _b_f7fb92[30] = new byte[]{69};
      _b_f7fb92[31] = new byte[]{50, -27, 58, -72, 36};
      _b_f7fb92[32] = new byte[]{-120, 23, 99, 86, -98, 52, -14, 54, 76, -85, -50};
      _b_f7fb92[33] = new byte[]{-83, 74, -87, -11, -69, 105, 37, -105, 108, -10};
      _b_f7fb92[34] = new byte[]{98, 22, -42, -112, 126, 40, 81, -28, -70, -81, 124, 80, 116, 48, -17, 80, -37, -110};
      _b_f7fb92[35] = new byte[]{81, -66, 8};
      _b_f7fb92[36] = new byte[]{-67, -35, 111, -118, -67, -12, -36};
   }

   private static void _str_chunk_3() {
      _b_f7fb92[37] = new byte[]{94, -125, -108, 93, 65, -66, 28};
      _b_f7fb92[38] = new byte[]{-84, -88, -66, -11, -91, -108, 45, -127, 118, 18, 21};
      _b_f7fb92[39] = new byte[]{-50, 42};
      _b_f7fb92[40] = new byte[]{
         -24,
         82,
         40,
         33,
         -1,
         126,
         -60,
         72,
         44,
         -29,
         -109,
         -7,
         -7,
         99,
         29,
         -17,
         75,
         -39,
         -123,
         44,
         -86,
         54,
         56,
         -79,
         -75,
         -101,
         -51,
         10,
         -50,
         -17,
         105,
         -9,
         -6,
         67,
         33,
         68,
         -6,
         120,
         -85,
         70,
         67,
         -26,
         -120,
         -14,
         -8,
         110,
         30,
         -17,
         82,
         -43,
         -26,
         33,
         -70,
         41,
         46,
         -76,
         -66,
         -119,
         -61,
         106,
         -46,
         -11,
         117,
         -26,
         -10,
         89,
         55,
         68,
         -21,
         98,
         -95,
         89,
         38,
         -113,
         -110,
         -11,
         -11,
         112,
         22,
         -15,
         85,
         -33,
         -31,
         42,
         -88,
         59,
         80,
         -61,
         -37,
         -123,
         -52,
         0,
         -79,
         -18,
         120,
         -15,
         -9,
         82,
         59,
         42,
         -3,
         103,
         -95,
         54,
         92
      };
      _b_f7fb92[41] = new byte[]{-17, -3, 120, -53, -13, -43, -11, -75, 54};
      _b_f7fb92[42] = new byte[]{-106, -22, -122, 108, -102, -64, 23, 11, 95};
      _b_f7fb92[43] = new byte[]{-97, -42, -48, 13};
      _b_f7fb92[44] = new byte[]{83, -31, 8, -84, 68, -52, -26, -50, -120, 66, -93, 120, 61, -52, 51, 109, -23, 96, -33};
      _b_f7fb92[45] = new byte[]{45, 68, 92, 81, 53, 118, -49, 46, -6};
      _b_f7fb92[46] = new byte[]{-48, 101, 118, -16, -57, 72, -104, -120, 11, -58, -61, 40, -48, 64};
      _b_f7fb92[47] = new byte[]{-60, 58, -81, -111, -45, 23};
      _b_f7fb92[48] = new byte[]{-21, -86, -25, 52};
      _b_f7fb92[49] = new byte[]{-18, 93, 8, -64};
      _b_f7fb92[50] = new byte[]{85, -48, 87, 111, 92, -20, -60, 6, -121, 125, -4};
      _b_f7fb92[51] = new byte[]{75, 13, -128, 16, 69, 52, 15, 105, -109, -71, 38, -64, 87, 48};
   }

   private static void _str_chunk_4() {
      _b_f7fb92[52] = new byte[]{101, 13, -63, -77, 109, 39, 65, -43};
      _b_f7fb92[53] = new byte[]{87, -12, -31};
      _b_f7fb92[54] = new byte[]{-118, -53, 35, -62, -111, -15, -77, -91, 85, 99, -116, 22, -126, -10, 5, 29};
      _b_f7fb92[55] = new byte[]{-8, -116, 105, 116, -15, -80, -6, 10, 38, 61};
      _b_f7fb92[56] = new byte[]{-85, 115, -85, 5, -67, 95, 33, 110, 119, -64};
      _b_f7fb92[57] = new byte[]{104, -117, -48, -81, 110, -91, 88, -42, -81, 46, 101, 127, 127, -69, -20, 98};
      _b_f7fb92[58] = new byte[]{-63, 70, 16, 91, -35, 122, -105, 58, 2, -12};
      _b_f7fb92[59] = new byte[]{14, -22, 64, -29, 5, -54, -89, -124, -63, 79, -22, 37, 9, -58, 115, 50, -76, 101, -113, -17, 70};
      _b_f7fb92[60] = new byte[]{
         -85,
         -41,
         -107,
         -116,
         -94,
         -31,
         19,
         -122,
         106,
         115,
         42,
         84,
         -81,
         -32,
         -81,
         35,
         20,
         87,
         85,
         -30,
         -3,
         -95,
         -100,
         30,
         -21,
         4,
         100,
         -69,
         -115,
         121,
         -39,
         80,
         -74
      };
      _b_f7fb92[61] = new byte[]{15, -76, -71, 59, 8, -119, 35, 76, -69};
      _b_f7fb92[62] = new byte[]{59};
      _b_f7fb92[63] = new byte[]{122};
      _b_f7fb92[64] = new byte[]{41, -34, 89, 28, 63, -29, -55, 30, -22, 113, -21, -87};
      _b_f7fb92[65] = new byte[]{101};
      _b_f7fb92[66] = new byte[]{-83};
   }

   private static void _str_chunk_5() {
      _b_f7fb92[67] = new byte[]{-123, 97, 1, -15, -110, 77, -19, -104, 65, -55, -95, 48, -14, 37, 83, 94, 45, -3, -49, -14, -88};
      _b_f7fb92[68] = new byte[]{
         82,
         -112,
         21,
         -69,
         122,
         -79,
         -46,
         -36,
         -85,
         61,
         -65,
         120,
         102,
         -2,
         49,
         113,
         -47,
         25,
         -38,
         -91,
         96,
         -15,
         8,
         98,
         48,
         73,
         -32,
         -38,
         81,
         53,
         95,
         121,
         103,
         -49,
         82
      };
      _b_f7fb92[69] = new byte[]{
         93,
         32,
         113,
         25,
         26,
         72,
         -35,
         123,
         -117,
         -43,
         -5,
         -38,
         24,
         78,
         43,
         -37,
         -67,
         -85,
         -125,
         22,
         92,
         24,
         92,
         -110,
         86,
         -73,
         -31,
         120,
         55,
         -62,
         65,
         -35,
         28,
         119,
         79,
         88,
         27,
         75,
         -39,
         101,
         -36,
         -54,
         -9,
         -36,
         11,
         78,
         101,
         -100
      };
      _b_f7fb92[70] = new byte[]{-5, -76, -107, -64};
      _b_f7fb92[71] = new byte[]{19, 116, -26, 108, 20, 66, 15};
      _b_f7fb92[72] = new byte[]{-93, -73, 17, -30, -77, -99, -12};
      _b_f7fb92[73] = new byte[]{-96, -17, 90, -124, -74, -68, -41, -24, 17, 87, -13, 69, -59, -49, 113, 66, 7, 126, -128, -22};
      _b_f7fb92[74] = new byte[]{-66, 108, -120, 64};
      _b_f7fb92[75] = new byte[]{
         -10, 28, -26, -25, -34, 61, 33, -128, 12, -91, 70, 46, -106, 59, -37, 60, 104, -128, 56, -83, -126, 117, -31, 114, -97, -50, 93, -122
      };
      _b_f7fb92[76] = new byte[]{39, 55, -87};
      _b_f7fb92[77] = new byte[]{92, -40, 44, 15, 75, -12, -64};
      _b_f7fb92[78] = new byte[]{54, 90, 122, -89, 92, 1};
      _b_f7fb92[79] = new byte[]{-15};
      _b_f7fb92[80] = new byte[]{88, -115, -50, -20, 58, -59, 93, -111, -127};
      _b_f7fb92[81] = new byte[]{
         -93,
         -59,
         37,
         -78,
         -117,
         -28,
         -30,
         -43,
         90,
         104,
         -113,
         113,
         -105,
         -85,
         3,
         120,
         62,
         66,
         -21,
         -71,
         -59,
         -92,
         36,
         37,
         -113,
         21,
         -59,
         -102,
         -87,
         104,
         123,
         36,
         -119,
         -49,
         48,
         -13
      };
   }

   private static void _str_chunk_6() {
      _b_f7fb92[82] = new byte[]{
         -93, -33, 105, 30, -21, -84, -2, 49, 55, 38, -60, -44, -16, -12, 94, -45, 65, 23, -84, 9, -78, -1, 35, -124, -80, 95, -127, 48, -57, 49, 63
      };
      _b_f7fb92[83] = new byte[]{31, -116, 125, -37, 31, -65, -4};
      _b_f7fb92[84] = new byte[]{65, 13, -88, 115, 72, 59, 46};
      _b_f7fb92[85] = new byte[]{2, -112, -30, 29, 9, -80};
      _b_f7fb92[86] = new byte[]{-21, 65, 58, -72, -28, 118};
      _b_f7fb92[87] = new byte[]{-29, 32, 87, 81, -19, 25, -40, 95};
      _b_f7fb92[88] = new byte[]{-78, 36, -116, -3, -86, 22, 31, -126, 101, -11};
      _b_f7fb92[89] = new byte[]{-6, -122, -43, -97, -30, -76, 70, -32, 45, 87, 20, 52, -111, -59};
      _b_f7fb92[90] = new byte[]{27, -38, 0, 4, 18, -28, -127, 110};
      _b_f7fb92[91] = new byte[]{46, 112, 29, -92};
      _b_f7fb92[92] = new byte[]{-108, 30, 109, 66, -17, 92, -119};
      _b_f7fb92[93] = new byte[]{-79, 83, -91, -29};
      _b_f7fb92[94] = new byte[]{58, 54, -57, -127, 45, 3, 94, -18, -114, -7, 24};
      _b_f7fb92[95] = new byte[]{-47, 105, 22, 47, -47, 73, -102, 72, 13};
      _b_f7fb92[96] = new byte[]{-42, 80, 80, -53, -49, 109, -48, -49};
   }

   private static void _str_chunk_7() {
      _b_f7fb92[97] = new byte[]{-25, 66, -104, 108, -2, 127, 24, 104, 88, -126, 89, -42};
      _b_f7fb92[98] = new byte[]{-72, 102, -69, 10, -89, 81, 45, 118};
      _b_f7fb92[99] = new byte[]{
         -42,
         -87,
         -45,
         -38,
         -70,
         -2,
         104,
         -50,
         99,
         96,
         76,
         124,
         -90,
         -12,
         -64,
         124,
         16,
         73,
         54,
         -75,
         -16,
         -45,
         -116,
         81,
         -30,
         54,
         118,
         -113,
         -4,
         103,
         -108,
         14,
         -94,
         -14,
         -112,
         -81,
         -118,
         -127,
         102,
         -75,
         15,
         17
      };
      _b_f7fb92[100] = new byte[]{
         96,
         23,
         23,
         100,
         66,
         52,
         -117,
         12,
         -103,
         -92,
         -94,
         -31,
         90,
         61,
         62,
         -85,
         -3,
         -122,
         -52,
         126,
         75,
         91,
         35,
         -87,
         32,
         -6,
         -58,
         112,
         75,
         -111,
         25,
         -93,
         77,
         9,
         22,
         116,
         65,
         55,
         -115,
         17,
         -125,
         -31,
         -81,
         -81,
         25,
         62,
         54,
         -68,
         -23,
         -111,
         -48,
         58,
         24,
         119,
         5,
         -20,
         24,
         -53
      };
      _b_f7fb92[101] = new byte[]{81, -22, 99, -105, 35, -56, -23, -103, -3, 88, -81};
      _b_f7fb92[102] = new byte[]{7, 33, -122, -124, 6, 7, 0, -26, -56, -123, 59, 67, 27, 11, -94, 81, -87};
      _b_f7fb92[103] = new byte[]{-127, 21, -37, 50, -25, 57, 82, 79, 89};
      _b_f7fb92[104] = new byte[]{-23, 106, 46, -77, -123, 61, -107, -89, 92, -93, -79, 21, -27, 65, 74, 20, 61, -118, -49, -19, -53, 113, 3, 71, -88};
      _b_f7fb92[105] = new byte[]{23, -68, 103, 17, 118, -21, -62, 27, -101, 111, -2, -67, 118, -44, 127, -77, -50, 91, -122};
      _b_f7fb92[106] = new byte[]{
         51,
         -41,
         27,
         3,
         80,
         -23,
         -119,
         11,
         -20,
         32,
         -65,
         -90,
         91,
         -19,
         93,
         -70,
         -119,
         19,
         -47,
         124,
         9,
         -19,
         99,
         -24,
         116,
         75,
         -5,
         87,
         106,
         110,
         81,
         -46,
         13,
         -71,
         107,
         5,
         68,
         -20,
         -21,
         14,
         -20,
         32,
         -65,
         -89,
         91
      };
      _b_f7fb92[107] = new byte[]{-55, 79, -33, -57, -50, 125, 28, -55, 104, -8, 31, 4, -56, 107};
      _b_f7fb92[108] = new byte[]{117, -109, -106, 89, 114, -92, 85, 87, -47, 33, 86, -102, 113, -78};
      _b_f7fb92[109] = new byte[]{18, -55};
      _b_f7fb92[110] = new byte[]{-119};
      _b_f7fb92[111] = new byte[]{84, -73, -122, 0, 50, -101, 15, 125, -116, 108};
   }

   private static void _str_chunk_8() {
      _b_f7fb92[112] = new byte[]{-84, 50, -30, -51, -37, 23, 80, -69, 113, -116, 72, 25, -18, 123, -106, 9};
      _b_f7fb92[113] = new byte[]{
         3,
         -84,
         -63,
         127,
         33,
         -113,
         93,
         23,
         -6,
         31,
         116,
         -6,
         57,
         -122,
         -24,
         -80,
         -98,
         61,
         26,
         101,
         40,
         -53,
         -34,
         -12,
         119,
         100,
         56,
         94,
         92,
         6,
         -127,
         -3,
         58,
         -89,
         -43,
         107,
         50,
         -122,
         18,
         22,
         -19,
         18,
         117,
         -73,
         59,
         -46,
         -91,
         -82,
         -124,
         105,
         27,
         96,
         124,
         -50,
         -101,
         -5,
         123,
         97,
         59,
         88,
         8,
         10,
         -117
      };
      _b_f7fb92[114] = new byte[]{29, -36, 29, -51, 89, -12, -106, -82, -118, 63, -78, 28, 75, -26};
      _b_f7fb92[115] = new byte[]{-61, -50, 80, -89, -36, -9, -124, -56, 27, 99, -29, 121, -45, -19, 103, 125, 48, 66, -120, -84, -97, -73, 95, 51};
      _b_f7fb92[116] = new byte[]{70, -59, -97, 24, 2, -22, 9, 117, -61};
      _b_f7fb92[117] = new byte[]{-32, 114, -13, -10, -88, 66, 112};
      _b_f7fb92[118] = new byte[]{-66, -23, 63, 80, -83};
      _b_f7fb92[119] = new byte[]{120, -61, 114, 63, 127, -1};
   }

   private static void _native_api_35(File var0, File var1) {
      switch ((5700 * 5701 & 1) != 0 ? -459111083 : -948646418) {
         case -948646418:
            _jvm_bridge_54(var0, var1, "", "");
            return;
         case -459111083:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_36(File var0, File var1, String var2, String var3) {
      switch ((7405 * 7406 & 1) != 0 ? -2023496258 : 1546634102) {
         case -2023496258:
            throw null;
         case 1546634102:
            _jvm_bridge_55()
               .put(
                  var0.toPath().toAbsolutePath().normalize().toString(),
                  new SqlMigration.H2Source(var1, Objects.toString(var2, ""), Objects.toString(var3, ""))
               );
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_37(SqlSettings var0, File var1, Connection var2) {
      if ((4452 * 4453 & 1) != 0) {
         throw null;
      } else {
         Path var3 = _jvm_bridge_56(var0, var1);
         SqlMigration.H2Source var4 = (SqlMigration.H2Source)_jvm_bridge_57().get(var1.toPath().toAbsolutePath().normalize().toString());
         File var5 = var4 == null ? null : _jvm_bridge_58(var4);
         if (var5 == null) {
            String var6 = var1.getName();
            File var10002 = var1.getParentFile();
            String var28 = var6.replaceFirst(_str_b5c8bd(0, 950525512), "");
            var5 = new File(var10002, var28 + _str_b5c8bd(1, -1500457654));
         }

         Path var50 = _jvm_bridge_59(var0) && Files.isRegularFile(var3) ? var3 : var5.toPath();
         if (Files.isRegularFile(var50) && (_jvm_bridge_60(var0) || !var50.equals(var3))) {
            synchronized (_jvm_bridge_61()) {
               SqlDialect var8 = _jvm_bridge_62(var0, var1);
               Connection var9 = _jvm_bridge_63(var8, var2);
               String var10 = _str_b5c8bd(2, 80352525);

               try (Statement var11 = var9.createStatement()) {
                  var11.execute(_str_b5c8bd(3, -503197582) + var10 + _str_b5c8bd(4, 1081821255));
               }

               String var10000 = _jvm_bridge_64(var0, var1);
               String var29 = var50.getFileName().toString().endsWith(_str_b5c8bd(1, -1500457654)) ? _str_b5c8bd(5, 800235902) : _str_b5c8bd(6, -1913870900);
               String var57 = var10000;
               String var51 = var57 + _str_b5c8bd(7, 1797481267) + var29;
               String var12 = _jvm_bridge_65(var51.getBytes(StandardCharsets.UTF_8));
               String var13 = _jvm_bridge_66(
                  var50.toAbsolutePath()
                     .normalize()
                     .toString()
                     .replace((char)(-301572034 ^ -301571998), (char)(-126324427 ^ -126324454))
                     .getBytes(StandardCharsets.UTF_8)
               );
               int var14 = (110301697 ^ -110301697) + ((110301697 & -110301697) << 1);

               try (PreparedStatement var15 = var9.prepareStatement(_str_b5c8bd(8, -920809173) + var10 + _str_b5c8bd(9, -1219197233))) {
                  var15.setString((106159664 ^ -106159663) + ((106159664 & -106159663) << 1), var12);
                  var15.setString(-75976574 + 75976576, var13);

                  try (ResultSet var16 = var15.executeQuery()) {
                     while (var16.next()) {
                        if (var12.equals(var16.getString((240915810 ^ -240915809) + ((240915810 & -240915809) << 1)))) {
                           return;
                        }

                        var14 = -34643270 + 34643271;
                     }
                  }
               }

               if (var14 != 0) {
                  try (PreparedStatement var53 = var9.prepareStatement(
                        _str_b5c8bd(10, 378399825) + var10 + _str_b5c8bd(11, -188336644) + var10 + _str_b5c8bd(12, 1379868543)
                     )) {
                     var53.setString(-1026772973 ^ -1026772974, var12);
                     var53.setString(1256833338 ^ 1256833336, var13);
                     var53.executeUpdate();
                  }
               } else if (!_jvm_bridge_67(var0)) {
                  throw new SQLException(_str_b5c8bd(13, 813062087));
               } else {
                  try {
                     Path var52 = _jvm_bridge_68(var0).resolve(_str_b5c8bd(14, -1615837915));
                     Files.createDirectories(var52);
                     boolean var54 = var50.getFileName().toString().endsWith(_str_b5c8bd(1, -1500457654));
                     String var10001 = var12.substring(
                        (107092876 ^ -107092876) + ((107092876 & -107092876) << 1), (166914602 ^ -166914586) + ((166914602 & -166914586) << 1)
                     );
                     var29 = var54 ? _str_b5c8bd(1, -1500457654) : _str_b5c8bd(15, 2112337619);
                     var57 = var10001;
                     Path var17 = var52.resolve(var57 + var29);
                     Files.deleteIfExists(var17);
                     if (var54) {
                        Files.copy(var50, var17);
                     } else {
                        var10000 = _str_b5c8bd(16, -607046695);
                        var57 = var50.toAbsolutePath().toString().replace((char)(-167677297 + 167677389), (char)(781312746 ^ 781312709));

                        try (
                           Connection var18 = _jvm_bridge_69(var10000, _str_b5c8bd(17, -1190606669) + var57 + _str_b5c8bd(18, 658665567));
                           Statement var19 = var18.createStatement();
                        ) {
                           var57 = var17.toAbsolutePath()
                              .toString()
                              .replace((char)((112476361 ^ -112476269) + ((112476361 & -112476269) << 1)), (char)(462184179 ^ 462184156))
                              .replace(_str_b5c8bd(19, -2034625726), _str_b5c8bd(20, 1693666492));
                           var19.execute(_str_b5c8bd(21, -1037291400) + var57 + _str_b5c8bd(19, -2034625726));
                        }
                     }

                     String var55 = _jvm_bridge_70(Files.readAllBytes(var17));
                     if (var54) {
                        var57 = var17.toAbsolutePath()
                           .toString()
                           .replace((char)(633596115 ^ 633596047), (char)((75443961 ^ -75443914) + ((75443961 & -75443914) << 1)))
                           .replaceFirst(_str_b5c8bd(22, -1604078862), "");
                        var10000 = _str_b5c8bd(23, 240948839) + var57 + _str_b5c8bd(24, -309041121);
                     } else {
                        var57 = var17.toAbsolutePath()
                           .toString()
                           .replace((char)(-348986535 ^ -348986619), (char)((243984696 ^ -243984649) + ((243984696 & -243984649) << 1)));
                        var10000 = _str_b5c8bd(17, -1190606669) + var57 + _str_b5c8bd(18, 658665567);
                     }

                     String var56 = var10000;
                     Properties var20 = new Properties();
                     if (var54 && var4 != null) {
                        var20.setProperty(_str_b5c8bd(25, 1271791229), _jvm_bridge_71(var4));
                        var20.setProperty(_str_b5c8bd(26, 688265376), _jvm_bridge_72(var4));
                     }

                     try (Connection var21 = _jvm_bridge_73(var54 ? _str_b5c8bd(27, -1753269796) : _str_b5c8bd(16, -607046695), var56, var20)) {
                        long var22 = _jvm_bridge_75(var21, var9, _jvm_bridge_74(var0));

                        try (PreparedStatement var24 = var9.prepareStatement(_str_b5c8bd(10, 378399825) + var10 + _str_b5c8bd(28, 1991692814))) {
                           var24.setString(-161626334 + 161626335, var12);
                           var24.setString(-625311017 ^ -625311019, var55);
                           var24.setLong(1538322983 ^ 1538322980, var22);
                           var24.setLong(-1391518290 ^ -1391518294, System.currentTimeMillis());
                           var24.executeUpdate();
                        }

                        var9.commit();
                        var9.setAutoCommit((((12302249 ^ -12302248) + ((12302249 & -12302248) << 1)) != 0));
                     } catch (RuntimeException | SQLException var45) {
                        try {
                           var9.rollback();
                           var9.setAutoCommit(((-1234083885 ^ -1234083886) != 0));
                        } catch (SQLException var30) {
                           var45.addSuppressed(var30);
                        }

                        throw var45;
                     }
                  } catch (IOException var46) {
                     throw new SQLException(_str_b5c8bd(29, -722462391), var46);
                  }
               }
            }
         }
      }
   }

   private static Connection _native_api_38(String var0, String var1) {
      switch ((1073 * 1074 & 1) != 0 ? -522509413 : -1520887241) {
         case -1520887241:
            return _jvm_bridge_76(var0, var1, new Properties());
         case -522509413:
            throw null;
         default:
            throw null;
      }
   }

   private static Connection _native_api_39(String var0, String var1, Properties var2) {
      if ((2965 * 2966 & 1) != 0) {
         throw null;
      } else {
         try {
            Driver var3 = (Driver)Class.forName(var0, ((-170198251 + 170198252) != 0), SqlMigration.class.getClassLoader())
               .getDeclaredConstructor()
               .newInstance();
            Connection var4 = var3.connect(var1, var2);
            if (var4 == null) {
               throw new SQLException(
                  new String(
                     new char[]{
                        (char)('莭' ^ '菤'),
                        (char)(28290 ^ 28399),
                        (char)(30061 ^ 29981),
                        (char)(12747 ^ 12708),
                        (char)(10453 ^ 10407),
                        (char)('쫭' ^ '쪙'),
                        (char)('봹' ^ '봙'),
                        (char)(30506 ^ 30542),
                        (char)(7350 ^ 7364),
                        (char)('\ue9c7' ^ '\ue9ae'),
                        (char)('\ude4f' ^ '\ude39'),
                        (char)('藲' ^ '薗'),
                        (char)(6986 ^ 6968),
                        (char)(16397 ^ 16429),
                        (char)(19505 ^ 19523),
                        (char)(29231 ^ 29258),
                        (char)(22926 ^ 23012),
                        (char)('쨠' ^ '쩅'),
                        (char)('艮' ^ '舍'),
                        (char)('퓁' ^ '풵'),
                        (char)(24253 ^ 24280),
                        (char)('鸛' ^ '鹿'),
                        (char)('쓣' ^ '쓃'),
                        (char)(7590 ^ 7667),
                        (char)('\uddb9' ^ '\uddeb'),
                        (char)('\ue562' ^ '\ue52e')
                     }
                  )
               );
            } else {
               return var4;
            }
         } catch (SQLException var6) {
            throw var6;
         } catch (Exception var7) {
            throw new SQLException(
               new String(
                     new char[]{
                        (char)('튿' ^ '틳'),
                        (char)('\ue67f' ^ '\ue61a'),
                        (char)(10359 ^ 10256),
                        (char)('\ue387' ^ '\ue3e6'),
                        (char)(27358 ^ 27325),
                        (char)(25596 ^ 25477),
                        (char)('퀡' ^ '퀁'),
                        (char)(23685 ^ 23788),
                        (char)('샀' ^ '삭'),
                        (char)('\ue4f2' ^ '\ue482'),
                        (char)(27978 ^ 27941),
                        (char)(28087 ^ 28101),
                        (char)(16124 ^ 16008),
                        (char)(31495 ^ 31527),
                        (char)(31435 ^ 31417),
                        (char)(19100 ^ 19193),
                        (char)('샊' ^ '삻'),
                        (char)(26063 ^ 26042),
                        (char)(30623 ^ 30710),
                        (char)(12617 ^ 12603),
                        (char)(29556 ^ 29457),
                        (char)(12357 ^ 12342),
                        (char)('\ue86d' ^ '\ue84d'),
                        (char)('黕' ^ '麟'),
                        (char)('茕' ^ '荑'),
                        (char)('\udeca' ^ '\ude88'),
                        (char)(24215 ^ 24276),
                        (char)(14256 ^ 14224),
                        (char)('蜥' ^ '蝁'),
                        (char)('錚' ^ '鍨'),
                        (char)('ꭠ' ^ 'ꬉ'),
                        (char)('팺' ^ '퍌'),
                        (char)('\ue27b' ^ '\ue21e'),
                        (char)(14070 ^ 13956),
                        (char)('豟' ^ '豿')
                     }
                  )
                  + var0,
               var7
            );
         }
      }
   }

   private static String _native_api_40(byte[] var0) {
      if ((4124 * 4125 & 1) != 0) {
         throw null;
      } else {
         try {
            return HexFormat.of()
               .formatHex(
                  MessageDigest.getInstance(
                        new String(
                           new char[]{
                              (char)(16309 ^ 16358),
                              (char)(28845 ^ 28901),
                              (char)('\ue546' ^ '\ue507'),
                              (char)('왛' ^ '왶'),
                              (char)(28393 ^ 28379),
                              (char)(31086 ^ 31067),
                              (char)(28369 ^ 28391)
                           }
                        )
                     )
                     .digest(var0)
               );
         } catch (NoSuchAlgorithmException var2) {
            throw new AssertionError(var2);
         }
      }
   }

   private static String _native_api_41(String var0) {
      switch ((9042 * 9043 & 1) != 0 ? 1750202033 : 1340175602) {
         case 1340175602:
            String var1 = var0.replace(new String(new char[]{(char)('\uece7' ^ '\uec87')}), new String(new char[]{(char)(20023 ^ 20055), (char)('蔠' ^ '蕀')}));
            return new String(new char[]{(char)(6799 ^ 6895)}) + var1 + new String(new char[]{(char)(6392 ^ 6296)});
         case 1750202033:
            throw null;
         default:
            throw null;
      }
   }

   private static long _native_api_42(Connection var0, Connection var1, boolean var2) {
      if ((3672 * 3673 & 1) != 0) {
         throw null;
      } else {
         DatabaseMetaData var3 = var0.getMetaData();
         ArrayList var4 = new ArrayList();
         String var10003 = _str_b5c8bd(30, -1306006164);
         String[] var10004 = new String[(231482907 ^ -231482906) + ((231482907 & -231482906) << 1)];
         var10004[(174437249 ^ -174437249) + ((174437249 & -174437249) << 1)] = _str_b5c8bd(31, 269587818);

         try (ResultSet var5 = var3.getTables(null, null, var10003, var10004)) {
            while (var5.next()) {
               String var6 = var5.getString(_str_b5c8bd(32, -28809264));
               String var7 = var5.getString(_str_b5c8bd(33, 1568815861));
               if ((var6 == null || !var6.equalsIgnoreCase(_str_b5c8bd(34, 1006201127)) && !var6.equalsIgnoreCase(_str_b5c8bd(35, -1724721650)))
                  && !var7.startsWith(_str_b5c8bd(36, 124427714))
                  && !var7.equalsIgnoreCase(_str_b5c8bd(2, 80352525))) {
                  ArrayList var8 = new ArrayList();
                  ArrayList var9 = new ArrayList();

                  try (ResultSet var10 = var3.getPrimaryKeys(null, var6, var7)) {
                     TreeMap var11 = new TreeMap();

                     while (var10.next()) {
                        var11.put(var10.getShort(_str_b5c8bd(37, -425396455)), var10.getString(_str_b5c8bd(38, 1151063779)));
                     }

                     var9.addAll(var11.values());
                  }

                  HashMap var66 = new HashMap();
                  if (var3.getDatabaseProductName().equalsIgnoreCase(_str_b5c8bd(39, 584395146))) {
                     try (PreparedStatement var72 = var0.prepareStatement(_str_b5c8bd(40, -2146621769))) {
                        var72.setString((25180711 ^ -25180710) + ((25180711 & -25180710) << 1), var6);
                        var72.setString(-1911253832 ^ -1911253830, var7);

                        try (ResultSet var12 = var72.executeQuery()) {
                           while (var12.next()) {
                              var66.put(
                                 var12.getString((6947920 ^ -6947919) + ((6947920 & -6947919) << 1)),
                                 var12.getString((215325646 ^ -215325644) + ((215325646 & -215325644) << 1))
                              );
                           }
                        }
                     }
                  }

                  try (ResultSet var73 = var3.getColumns(null, var6, var7, _str_b5c8bd(30, -1306006164))) {
                     while (var73.next()) {
                        int var80 = var73.getInt(_str_b5c8bd(41, 1850052007));
                        String var13 = Objects.toString(var73.getString(_str_b5c8bd(42, -843087154)), "").toUpperCase(Locale.ROOT);
                        if (var13.contains(_str_b5c8bd(43, -1409897519)) || var13.contains(_str_b5c8bd(44, 154114333))) {
                           var80 = (267557442 ^ -267555438) + ((267557442 & -267555438) << 1);
                        } else if (var13.startsWith(_str_b5c8bd(45, -144231305)) || var13.startsWith(_str_b5c8bd(46, 1431379358))) {
                           var80 = (169715748 ^ -169715751) + ((169715748 & -169715751) << 1);
                        } else if (var13.startsWith(_str_b5c8bd(47, 881345162))) {
                           var80 = -108740070 + 108740068;
                        } else if (var13.contains(_str_b5c8bd(48, -1832790108)) || var13.equals(_str_b5c8bd(49, 1882794422))) {
                           var80 = -123482495 + 123484500;
                        }

                        var8.add(
                           new SqlMigration.Column(
                              var73.getString(_str_b5c8bd(38, 1151063779)),
                              var80,
                              var73.getInt(_str_b5c8bd(50, -562909670)),
                              var73.getInt(_str_b5c8bd(51, -1112901373)),
                              ((var73.getInt(_str_b5c8bd(52, 467953959)) != 0
                                 ? (11200487 ^ -11200486) + ((11200487 & -11200486) << 1)
                                 : -1979324878 ^ -1979324878) != 0),
                              _str_b5c8bd(53, -103055358).equalsIgnoreCase(var73.getString(_str_b5c8bd(54, 1729472975))),
                              var73.getString(_str_b5c8bd(55, -984812873)),
                              (String)var66.get(var73.getString(_str_b5c8bd(38, 1151063779)))
                           )
                        );
                     }
                  }

                  LinkedHashMap var74 = new LinkedHashMap();
                  HashMap var81 = new HashMap();

                  try (ResultSet var85 = var3.getIndexInfo(
                        null, var6, var7, ((266764916 ^ 266764916) != 0), (((49982131 ^ -49982131) + ((49982131 & -49982131) << 1)) != 0)
                     )) {
                     while (var85.next()) {
                        String var14 = var85.getString(_str_b5c8bd(56, -1534718738));
                        String var15 = var85.getString(_str_b5c8bd(38, 1151063779));
                        if (var14 != null && var15 != null) {
                           ((TreeMap)var74.computeIfAbsent(var14, _jvm_bridge_77())).put(var85.getShort(_str_b5c8bd(57, 50194475)), var15);
                           var81.put(
                              var14,
                              Boolean.valueOf(
                                 ((!var85.getBoolean(_str_b5c8bd(58, -533251965))
                                    ? (121013596 ^ -121013595) + ((121013596 & -121013595) << 1)
                                    : (235948473 ^ -235948473) + ((235948473 & -235948473) << 1)) != 0)
                              )
                           );
                        }
                     }
                  }

                  ArrayList var86 = new ArrayList();

                  for (Entry var93 : var74.entrySet()) {
                     List var16 = List.copyOf(((TreeMap)var93.getValue()).values());
                     boolean var17 = (Boolean)var81.get(var93.getKey());
                     if (!var17 || !var16.equals(var9)) {
                        var86.add(new SqlMigration.Index((String)var93.getKey(), var16, var17));
                     }
                  }

                  var4.add(new SqlMigration.Table(var6, var7, var8, var9, var86));
               }
            }
         }

         for (SqlMigration.Table var59 : var4) {
            ArrayList var60 = new ArrayList();
            int var62 = (103238087 ^ -103238087) + ((103238087 & -103238087) << 1);
            HashSet var64 = new HashSet(_jvm_bridge_78(var59));

            for (SqlMigration.Index var75 : _jvm_bridge_79(var59)) {
               var64.addAll(_jvm_bridge_80(var75));
            }

            for (SqlMigration.Column var76 : _jvm_bridge_81(var59)) {
               int var82 = _jvm_bridge_82(var76)
                     && _jvm_bridge_83(var59).size() == -262311793 + 262311794
                     && _jvm_bridge_84(var59).contains(_jvm_bridge_85(var76))
                  ? (221968255 ^ -221968254) + ((221968255 & -221968254) << 1)
                  : -778585155 ^ -778585155;
               String var87 = _jvm_bridge_87(var76, var2, var64.contains(_jvm_bridge_86(var76)));
               if (var82 != 0) {
                  var87 = var2 ? _str_b5c8bd(59, 1315869248) : _str_b5c8bd(60, 766028014);
                  var62 = !var2 ? -17451681 + 17451682 : (111970031 ^ -111970031) + ((111970031 & -111970031) << 1);
               }

               String var90 = var82 != 0 ? "" : _jvm_bridge_89(_jvm_bridge_88(var76), var2, ((703738296 ^ 703738296) != 0));
               String var94 = _jvm_bridge_90(var76) == null ? "" : _jvm_bridge_92(_jvm_bridge_91(var76), var2, ((670783256 ^ 670783257) != 0));
               String var10001 = _jvm_bridge_94(_jvm_bridge_93(var76));
               String var25 = _jvm_bridge_95(var76) ? "" : _str_b5c8bd(61, -1952462045);
               String var23 = var10001;
               var60.add(var23 + _str_b5c8bd(62, 1774768663) + var87 + var25 + var90 + var94);
            }

            if (var62 == 0 && !_jvm_bridge_96(var59).isEmpty()) {
               String var102 = String.join(_str_b5c8bd(63, -687745446), _jvm_bridge_97(var59).stream().map(_jvm_bridge_98()).toList());
               var60.add(_str_b5c8bd(64, -1250312843) + var102 + _str_b5c8bd(65, 347281728));
            }

            try (Statement var69 = var1.createStatement()) {
               String var120 = _jvm_bridge_100(_jvm_bridge_99(var59));
               String var24 = String.join(_str_b5c8bd(63, -687745446), var60);
               String var103 = var120;
               var69.execute(_str_b5c8bd(3, -503197582) + var103 + _str_b5c8bd(66, -219522167) + var24 + _str_b5c8bd(65, 347281728));
               var103 = _jvm_bridge_102(_jvm_bridge_101(var59));

               try (ResultSet var77 = var69.executeQuery(_str_b5c8bd(67, 1344542170) + var103)) {
                  if (var77.next() && var77.getLong(99183535 ^ 99183534) != 0L) {
                     var103 = _jvm_bridge_103(var59);
                     throw new SQLException(_str_b5c8bd(68, 1042007058) + var103 + _str_b5c8bd(69, -1672138369));
                  }
               }
            }

            for (SqlMigration.Index var78 : _jvm_bridge_104(var59)) {
               String var10000 = _jvm_bridge_105(var59);
               String var112 = _jvm_bridge_106(var78);
               String var105 = var10000;
               var105 = _jvm_bridge_107((var105 + _str_b5c8bd(7, 1797481267) + var112).getBytes(StandardCharsets.UTF_8))
                  .substring(1543094564 ^ 1543094564, (151679319 ^ -151679295) + ((151679319 & -151679295) << 1));
               String var83 = _str_b5c8bd(70, 2072832158) + var105;
               var10000 = _jvm_bridge_108(var78) ? _str_b5c8bd(71, -641332406) : "";
               String var121 = _jvm_bridge_109(var83);
               String var10002 = _jvm_bridge_111(_jvm_bridge_110(var59));
               String var26 = String.join(_str_b5c8bd(63, -687745446), _jvm_bridge_112(var78).stream().map(_jvm_bridge_113()).toList());
               String var116 = var10002;
               var112 = var121;
               var105 = var10000;
               String var88 = _str_b5c8bd(72, 1195234540)
                  + var105
                  + _str_b5c8bd(73, 628592869)
                  + var112
                  + _str_b5c8bd(74, -2068901230)
                  + var116
                  + _str_b5c8bd(66, -219522167)
                  + var26
                  + _str_b5c8bd(65, 347281728);

               try (Statement var91 = var1.createStatement()) {
                  var91.execute(var88);
               } catch (SQLException var43) {
                  var10002 = _jvm_bridge_114(var59);
                  var116 = String.valueOf(_jvm_bridge_116(var78));
                  var112 = _jvm_bridge_115(var78);
                  var105 = var10002;
                  throw new SQLException(
                     _str_b5c8bd(75, 1659390134) + var105 + _str_b5c8bd(76, -1059051253) + var112 + _str_b5c8bd(76, -1059051253) + var116, var43
                  );
               }
            }
         }

         var1.setAutoCommit((((196846767 ^ -196846767) + ((196846767 & -196846767) << 1)) != 0));
         long var58 = 0L;

         for (SqlMigration.Table var63 : var4) {
            String var65 = String.join(_str_b5c8bd(63, -687745446), _jvm_bridge_117(var63).stream().map(_jvm_bridge_118()).toList());
            String var115 = _jvm_bridge_120(_jvm_bridge_119(var63));
            String var71 = _str_b5c8bd(77, -1375097853) + var65 + _str_b5c8bd(78, 205597978) + var115;
            String var118 = String.join(_str_b5c8bd(63, -687745446), Collections.nCopies(_jvm_bridge_123(var63).size(), _str_b5c8bd(79, -340122174)));
            String var110 = _jvm_bridge_122(_jvm_bridge_121(var63));
            String var79 = _str_b5c8bd(10, 378399825)
               + var110
               + _str_b5c8bd(66, -219522167)
               + var65
               + _str_b5c8bd(80, 1240571005)
               + var118
               + _str_b5c8bd(65, 347281728);
            long var84 = 0L;
            byte[] var92 = new byte[(181566722 ^ -181566690) + ((181566722 & -181566690) << 1)];

            try (
               Statement var95 = var0.createStatement();
               ResultSet var97 = var95.executeQuery(var71);
               PreparedStatement var98 = var1.prepareStatement(var79);
            ) {
               while (var97.next()) {
                  for (int var18 = 747666254 ^ 747666254; var18 < _jvm_bridge_124(var63).size(); var18++) {
                     SqlMigration.Column var19 = (SqlMigration.Column)_jvm_bridge_125(var63).get(var18);
                     Object var20 = _jvm_bridge_126(var97, var18 + (163998764 ^ -163998763) + ((163998764 & -163998763) << 1), var19);
                     if (var20 == null) {
                        var98.setNull(var18 + (119811110 ^ -119811109) + ((119811110 & -119811109) << 1), _jvm_bridge_127(var19));
                     } else if (var20 instanceof byte[] var21) {
                        var98.setBytes(var18 + (473581734 ^ 473581735), var21);
                     } else if (var20 instanceof Timestamp var22) {
                        var98.setString(var18 + -204408596 + 204408597, var22.toString());
                     } else {
                        var98.setObject(var18 + (1251497466 ^ 1251497467), var20);
                     }
                  }

                  var98.executeUpdate();
                  _jvm_bridge_130(var92, _jvm_bridge_129(var97, _jvm_bridge_128(var63)));
                  var84++;
               }
            }

            long var96 = 0L;
            byte[] var99 = new byte[-23511067 + 23511099];

            try (
               Statement var100 = var1.createStatement();
               ResultSet var101 = var100.executeQuery(var71);
            ) {
               while (var101.next()) {
                  _jvm_bridge_133(var99, _jvm_bridge_132(var101, _jvm_bridge_131(var63)));
                  var96++;
               }
            }

            if (var96 != var84 || !Arrays.equals(var92, var99)) {
               var110 = _jvm_bridge_134(var63);
               throw new SQLException(_str_b5c8bd(81, 925602275) + var110 + _str_b5c8bd(82, -1788621163));
            }

            var58 += var84;
         }

         return var58;
      }
   }

   private static String _native_api_43(SqlMigration.Column var0, boolean var1, boolean var2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.StackOverflowError
      //   at java.base/java.lang.ThreadLocal$ThreadLocalMap.getEntry(ThreadLocal.java:504)
      //   at java.base/java.lang.ThreadLocal.get(ThreadLocal.java:187)
      //   at java.base/java.lang.ThreadLocal.get(ThreadLocal.java:172)
      //   at org.jetbrains.java.decompiler.main.DecompilerContext.getCurrentContext(DecompilerContext.java:67)
      //   at org.jetbrains.java.decompiler.main.DecompilerContext.getProperty(DecompilerContext.java:112)
      //   at org.jetbrains.java.decompiler.main.DecompilerContext.getOption(DecompilerContext.java:116)
      //   at org.jetbrains.java.decompiler.main.DecompilerContext.getNewLineSeparator(DecompilerContext.java:128)
      //   at org.jetbrains.java.decompiler.util.TextBuffer.<init>(TextBuffer.java:40)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.toJava(ConstExprent.java:217)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.appendParamList(InvocationExprent.java:1153)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.toJava(InvocationExprent.java:902)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.FunctionExprent.wrapOperandString(FunctionExprent.java:745)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.FunctionExprent.toJava(FunctionExprent.java:587)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.FunctionExprent.wrapOperandString(FunctionExprent.java:745)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.FunctionExprent.toJava(FunctionExprent.java:587)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.YieldExprent.toJava(YieldExprent.java:50)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:110)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //
      // Bytecode:
      // 000: ldc_w 8081
      // 003: ldc_w 8082
      // 006: imul
      // 007: ldc_w 1
      // 00a: iand
      // 00b: ifeq 014
      // 00e: ldc_w -337410898
      // 011: goto 017
      // 014: ldc_w 1795655068
      // 017: lookupswitch 25 2 -337410898 27 1795655068 29
      // 030: aconst_null
      // 031: athrow
      // 032: aconst_null
      // 033: athrow
      // 034: aload 0
      // 035: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._jvm_bridge_135 (Lt/me/bruhstudio/bruhfunsettings/storage/SqlMigration$Column;)I
      // 038: lookupswitch 1826 23 -15 1446 -9 1446 -7 196 -6 230 -5 366 -4 990 -3 570 -2 570 1 1446 2 430 3 430 4 262 5 230 6 398 7 398 8 398 12 1446 16 196 91 1206 92 1238 93 1342 2004 990 2014 1342
      // 0fc: ldc_w 83
      // 0ff: ldc_w 1935405649
      // 102: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._str_b5c8bd (II)Ljava/lang/String;
      // 105: ldc_w -1334141218
      // 108: lookupswitch 20 1 -1334141218 1827
      // 11c: aconst_null
      // 11d: athrow
      // 11e: ldc_w 84
      // 121: ldc_w -761957884
      // 124: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._str_b5c8bd (II)Ljava/lang/String;
      // 127: ldc_w 222811196
      // 12a: lookupswitch 18 1 222811196 1793
      // 13c: aconst_null
      // 13d: athrow
      // 13e: iload 1
      // 13f: ifeq 148
      // 142: ldc_w -1980117063
      // 145: goto 14b
      // 148: ldc_w 1460167926
      // 14b: lookupswitch 25 2 -1980117063 27 1460167926 59
      // 164: aconst_null
      // 165: athrow
      // 166: ldc_w 85
      // 169: ldc_w -1328748468
      // 16c: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._str_b5c8bd (II)Ljava/lang/String;
      // 16f: ldc_w 1600683236
      // 172: lookupswitch 18 1 1600683236 1721
      // 184: aconst_null
      // 185: athrow
      // 186: ldc_w 84
      // 189: ldc_w -761957884
      // 18c: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._str_b5c8bd (II)Ljava/lang/String;
      // 18f: ldc_w -455470273
      // 192: lookupswitch 18 1 -455470273 1689
      // 1a4: aconst_null
      // 1a5: athrow
      // 1a6: ldc_w 85
      // 1a9: ldc_w -1328748468
      // 1ac: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._str_b5c8bd (II)Ljava/lang/String;
      // 1af: ldc_w -795514351
      // 1b2: lookupswitch 18 1 -795514351 1657
      // 1c4: aconst_null
      // 1c5: athrow
      // 1c6: ldc_w 86
      // 1c9: ldc_w 503725987
      // 1cc: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._str_b5c8bd (II)Ljava/lang/String;
      // 1cf: ldc_w 1607182677
      // 1d2: lookupswitch 18 1 1607182677 1625
      // 1e4: aconst_null
      // 1e5: athrow
      // 1e6: ldc_w -166937214
      // 1e9: ldc_w 166937215
      // 1ec: iadd
      // 1ed: ldc_w -176997171
      // 1f0: ldc_w 176997236
      // 1f3: iadd
      // 1f4: aload 0
      // 1f5: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._jvm_bridge_136 (Lt/me/bruhstudio/bruhfunsettings/storage/SqlMigration$Column;)I
      // 1f8: invokestatic java/lang/Math.min (II)I
      // 1fb: invokestatic java/lang/Math.max (II)I
      // 1fe: ldc_w -251870538
      // 201: ldc_w 251870538
      // 204: iadd
      // 205: ldc_w 92615853
      // 208: ldc_w -92615823
      // 20b: ixor
      // 20c: ldc_w 92615853
      // 20f: ldc_w -92615823
      // 212: iand
      // 213: ldc_w 1
      // 216: ishl
      // 217: iadd
      // 218: aload 0
      // 219: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._jvm_bridge_137 (Lt/me/bruhstudio/bruhfunsettings/storage/SqlMigration$Column;)I
      // 21c: invokestatic java/lang/Math.min (II)I
      // 21f: invokestatic java/lang/Math.max (II)I
      // 222: istore 4
      // 224: istore 3
      // 225: new java/lang/StringBuilder
      // 228: dup
      // 229: invokespecial java/lang/StringBuilder.<init> ()V
      // 22c: ldc_w 87
      // 22f: ldc_w -58895189
      // 232: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._str_b5c8bd (II)Ljava/lang/String;
      // 235: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 238: iload 3
      // 239: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 23c: ldc_w 63
      // 23f: ldc_w -687745446
      // 242: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._str_b5c8bd (II)Ljava/lang/String;
      // 245: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 248: iload 4
      // 24a: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 24d: ldc_w 65
      // 250: ldc_w 347281728
      // 253: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._str_b5c8bd (II)Ljava/lang/String;
      // 256: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 259: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 25c: ldc_w -654211090
      // 25f: lookupswitch 17 1 -654211090 1484
      // 270: aconst_null
      // 271: athrow
      // 272: iload 1
      // 273: ifeq 27c
      // 276: ldc_w 1610974574
      // 279: goto 27f
      // 27c: ldc_w -1600751650
      // 27f: lookupswitch 25 2 -1600751650 191 1610974574 27
      // 298: aconst_null
      // 299: athrow
      // 29a: aload 0
      // 29b: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._jvm_bridge_138 (Lt/me/bruhstudio/bruhfunsettings/storage/SqlMigration$Column;)I
      // 29e: ifle 2a7
      // 2a1: ldc_w -1263440426
      // 2a4: goto 2aa
      // 2a7: ldc_w -1252193776
      // 2aa: lookupswitch 26 2 -1263440426 28 -1252193776 148
      // 2c4: aconst_null
      // 2c5: athrow
      // 2c6: aload 0
      // 2c7: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._jvm_bridge_139 (Lt/me/bruhstudio/bruhfunsettings/storage/SqlMigration$Column;)I
      // 2ca: ldc_w -55511639
      // 2cd: ldc_w 55528022
      // 2d0: iadd
      // 2d1: if_icmpgt 2da
      // 2d4: ldc_w -2058926119
      // 2d7: goto 2dd
      // 2da: ldc_w -1665967647
      // 2dd: lookupswitch 27 2 -2058926119 29 -1665967647 97
      // 2f8: aconst_null
      // 2f9: athrow
      // 2fa: aload 0
      // 2fb: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._jvm_bridge_140 (Lt/me/bruhstudio/bruhfunsettings/storage/SqlMigration$Column;)I
      // 2fe: istore 3
      // 2ff: new java/lang/StringBuilder
      // 302: dup
      // 303: invokespecial java/lang/StringBuilder.<init> ()V
      // 306: ldc_w 88
      // 309: ldc_w 1538741480
      // 30c: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._str_b5c8bd (II)Ljava/lang/String;
      // 30f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 312: iload 3
      // 313: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 316: ldc_w 65
      // 319: ldc_w 347281728
      // 31c: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._str_b5c8bd (II)Ljava/lang/String;
      // 31f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 322: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 325: ldc_w 809814458
      // 328: lookupswitch 20 1 809814458 1283
      // 33c: aconst_null
      // 33d: athrow
      // 33e: iload 1
      // 33f: ifeq 348
      // 342: ldc_w -2065202314
      // 345: goto 34b
      // 348: ldc_w -406746621
      // 34b: lookupswitch 25 2 -2065202314 27 -406746621 99
      // 364: aconst_null
      // 365: athrow
      // 366: iload 2
      // 367: ifeq 370
      // 36a: ldc_w 995008846
      // 36d: goto 373
      // 370: ldc_w 2053515641
      // 373: lookupswitch 25 2 995008846 27 2053515641 59
      // 38c: aconst_null
      // 38d: athrow
      // 38e: ldc_w 89
      // 391: ldc_w 971962016
      // 394: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._str_b5c8bd (II)Ljava/lang/String;
      // 397: ldc_w 1727830421
      // 39a: lookupswitch 18 1 1727830421 1169
      // 3ac: aconst_null
      // 3ad: athrow
      // 3ae: iload 1
      // 3af: ifeq 3b8
      // 3b2: ldc_w -2075742475
      // 3b5: goto 3bb
      // 3b8: ldc_w -2122945807
      // 3bb: lookupswitch 25 2 -2122945807 59 -2075742475 27
      // 3d4: aconst_null
      // 3d5: athrow
      // 3d6: ldc_w 90
      // 3d9: ldc_w -1490574245
      // 3dc: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._str_b5c8bd (II)Ljava/lang/String;
      // 3df: ldc_w 1778943959
      // 3e2: lookupswitch 18 1 1778943959 1097
      // 3f4: aconst_null
      // 3f5: athrow
      // 3f6: ldc_w 43
      // 3f9: ldc_w -1409897519
      // 3fc: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._str_b5c8bd (II)Ljava/lang/String;
      // 3ff: ldc_w 1802627310
      // 402: lookupswitch 18 1 1802627310 1065
      // 414: aconst_null
      // 415: athrow
      // 416: iload 1
      // 417: ifeq 420
      // 41a: ldc_w -1850601916
      // 41d: goto 423
      // 420: ldc_w -1309138863
      // 423: lookupswitch 25 2 -1850601916 27 -1309138863 99
      // 43c: aconst_null
      // 43d: athrow
      // 43e: iload 2
      // 43f: ifeq 448
      // 442: ldc_w 1381984597
      // 445: goto 44b
      // 448: ldc_w 726120932
      // 44b: lookupswitch 25 2 726120932 59 1381984597 27
      // 464: aconst_null
      // 465: athrow
      // 466: ldc_w 89
      // 469: ldc_w 971962016
      // 46c: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._str_b5c8bd (II)Ljava/lang/String;
      // 46f: ldc_w 76134596
      // 472: lookupswitch 18 1 76134596 953
      // 484: aconst_null
      // 485: athrow
      // 486: iload 1
      // 487: ifeq 490
      // 48a: ldc_w 657300456
      // 48d: goto 493
      // 490: ldc_w 2049392634
      // 493: lookupswitch 25 2 657300456 27 2049392634 59
      // 4ac: aconst_null
      // 4ad: athrow
      // 4ae: ldc_w 90
      // 4b1: ldc_w -1490574245
      // 4b4: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._str_b5c8bd (II)Ljava/lang/String;
      // 4b7: ldc_w 1155211595
      // 4ba: lookupswitch 18 1 1155211595 881
      // 4cc: aconst_null
      // 4cd: athrow
      // 4ce: ldc_w 43
      // 4d1: ldc_w -1409897519
      // 4d4: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._str_b5c8bd (II)Ljava/lang/String;
      // 4d7: ldc_w 888023284
      // 4da: lookupswitch 18 1 888023284 849
      // 4ec: aconst_null
      // 4ed: athrow
      // 4ee: ldc_w 91
      // 4f1: ldc_w 85983334
      // 4f4: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._str_b5c8bd (II)Ljava/lang/String;
      // 4f7: ldc_w 1076469401
      // 4fa: lookupswitch 18 1 1076469401 817
      // 50c: aconst_null
      // 50d: athrow
      // 50e: iload 1
      // 50f: ifeq 518
      // 512: ldc_w 1231822125
      // 515: goto 51b
      // 518: ldc_w 649111204
      // 51b: lookupswitch 25 2 649111204 59 1231822125 27
      // 534: aconst_null
      // 535: athrow
      // 536: ldc_w 92
      // 539: ldc_w -481728820
      // 53c: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._str_b5c8bd (II)Ljava/lang/String;
      // 53f: ldc_w 1113737231
      // 542: lookupswitch 18 1 1113737231 745
      // 554: aconst_null
      // 555: athrow
      // 556: ldc_w 93
      // 559: ldc_w 1115761641
      // 55c: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._str_b5c8bd (II)Ljava/lang/String;
      // 55f: ldc_w -1527465867
      // 562: lookupswitch 18 1 -1527465867 713
      // 574: aconst_null
      // 575: athrow
      // 576: iload 1
      // 577: ifeq 580
      // 57a: ldc_w 122808248
      // 57d: goto 583
      // 580: ldc_w 1293387532
      // 583: lookupswitch 25 2 122808248 27 1293387532 59
      // 59c: aconst_null
      // 59d: athrow
      // 59e: ldc_w 94
      // 5a1: ldc_w 553272946
      // 5a4: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._str_b5c8bd (II)Ljava/lang/String;
      // 5a7: ldc_w -1994630636
      // 5aa: lookupswitch 18 1 -1994630636 641
      // 5bc: aconst_null
      // 5bd: athrow
      // 5be: ldc_w 95
      // 5c1: ldc_w -1909321335
      // 5c4: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._str_b5c8bd (II)Ljava/lang/String;
      // 5c7: ldc_w -16986165
      // 5ca: lookupswitch 18 1 -16986165 609
      // 5dc: aconst_null
      // 5dd: athrow
      // 5de: iload 1
      // 5df: ifeq 5e8
      // 5e2: ldc_w -713373427
      // 5e5: goto 5eb
      // 5e8: ldc_w 1530823407
      // 5eb: lookupswitch 25 2 -713373427 27 1530823407 191
      // 604: aconst_null
      // 605: athrow
      // 606: aload 0
      // 607: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._jvm_bridge_141 (Lt/me/bruhstudio/bruhfunsettings/storage/SqlMigration$Column;)I
      // 60a: ifle 613
      // 60d: ldc_w 482575197
      // 610: goto 616
      // 613: ldc_w 23427953
      // 616: lookupswitch 26 2 23427953 148 482575197 28
      // 630: aconst_null
      // 631: athrow
      // 632: aload 0
      // 633: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._jvm_bridge_142 (Lt/me/bruhstudio/bruhfunsettings/storage/SqlMigration$Column;)I
      // 636: ldc_w -46522764
      // 639: ldc_w 46539147
      // 63c: iadd
      // 63d: if_icmpgt 646
      // 640: ldc_w -1894797488
      // 643: goto 649
      // 646: ldc_w 914143331
      // 649: lookupswitch 27 2 -1894797488 29 914143331 97
      // 664: aconst_null
      // 665: athrow
      // 666: aload 0
      // 667: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._jvm_bridge_143 (Lt/me/bruhstudio/bruhfunsettings/storage/SqlMigration$Column;)I
      // 66a: istore 3
      // 66b: new java/lang/StringBuilder
      // 66e: dup
      // 66f: invokespecial java/lang/StringBuilder.<init> ()V
      // 672: ldc_w 96
      // 675: ldc_w 1818960012
      // 678: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._str_b5c8bd (II)Ljava/lang/String;
      // 67b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 67e: iload 3
      // 67f: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 682: ldc_w 65
      // 685: ldc_w 347281728
      // 688: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._str_b5c8bd (II)Ljava/lang/String;
      // 68b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 68e: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 691: ldc_w 489413948
      // 694: lookupswitch 20 1 489413948 407
      // 6a8: aconst_null
      // 6a9: athrow
      // 6aa: iload 2
      // 6ab: ifeq 6b4
      // 6ae: ldc_w 1840452631
      // 6b1: goto 6b7
      // 6b4: ldc_w 1006323751
      // 6b7: lookupswitch 25 2 1006323751 59 1840452631 27
      // 6d0: aconst_null
      // 6d1: athrow
      // 6d2: ldc_w 97
      // 6d5: ldc_w -878497091
      // 6d8: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._str_b5c8bd (II)Ljava/lang/String;
      // 6db: ldc_w 1710963613
      // 6de: lookupswitch 18 1 1710963613 333
      // 6f0: aconst_null
      // 6f1: athrow
      // 6f2: iload 1
      // 6f3: ifeq 6fc
      // 6f6: ldc_w 1266843761
      // 6f9: goto 6ff
      // 6fc: ldc_w -1372695570
      // 6ff: lookupswitch 25 2 -1372695570 59 1266843761 27
      // 718: aconst_null
      // 719: athrow
      // 71a: ldc_w 98
      // 71d: ldc_w -1449387784
      // 720: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._str_b5c8bd (II)Ljava/lang/String;
      // 723: ldc_w -969283688
      // 726: lookupswitch 18 1 -969283688 261
      // 738: aconst_null
      // 739: athrow
      // 73a: ldc_w 49
      // 73d: ldc_w 1882794422
      // 740: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._str_b5c8bd (II)Ljava/lang/String;
      // 743: ldc_w -1353288252
      // 746: lookupswitch 18 1 -1353288252 229
      // 758: aconst_null
      // 759: athrow
      // 75a: iload 2
      // 75b: ifeq 764
      // 75e: ldc_w 1470440495
      // 761: goto 767
      // 764: ldc_w 1562151563
      // 767: lookupswitch 25 2 1470440495 27 1562151563 115
      // 780: aconst_null
      // 781: athrow
      // 782: ldc_w 271854850
      // 785: ldc_w 271854851
      // 788: ixor
      // 789: ldc_w -73773810
      // 78c: ldc_w 73774001
      // 78f: iadd
      // 790: aload 0
      // 791: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._jvm_bridge_144 (Lt/me/bruhstudio/bruhfunsettings/storage/SqlMigration$Column;)I
      // 794: invokestatic java/lang/Math.min (II)I
      // 797: invokestatic java/lang/Math.max (II)I
      // 79a: istore 3
      // 79b: new java/lang/StringBuilder
      // 79e: dup
      // 79f: invokespecial java/lang/StringBuilder.<init> ()V
      // 7a2: ldc_w 96
      // 7a5: ldc_w 1818960012
      // 7a8: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._str_b5c8bd (II)Ljava/lang/String;
      // 7ab: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 7ae: iload 3
      // 7af: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 7b2: ldc_w 65
      // 7b5: ldc_w 347281728
      // 7b8: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._str_b5c8bd (II)Ljava/lang/String;
      // 7bb: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 7be: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 7c1: ldc_w 1285878824
      // 7c4: lookupswitch 20 1 1285878824 103
      // 7d8: aconst_null
      // 7d9: athrow
      // 7da: iload 1
      // 7db: ifeq 7e4
      // 7de: ldc_w 1133600613
      // 7e1: goto 7e7
      // 7e4: ldc_w -1526938092
      // 7e7: lookupswitch 25 2 -1526938092 59 1133600613 27
      // 800: aconst_null
      // 801: athrow
      // 802: ldc_w 98
      // 805: ldc_w -1449387784
      // 808: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._str_b5c8bd (II)Ljava/lang/String;
      // 80b: ldc_w -1215791613
      // 80e: lookupswitch 18 1 -1215791613 29
      // 820: aconst_null
      // 821: athrow
      // 822: ldc_w 49
      // 825: ldc_w 1882794422
      // 828: invokestatic t/me/bruhstudio/bruhfunsettings/storage/SqlMigration._str_b5c8bd (II)Ljava/lang/String;
      // 82b: areturn
   }

   private static String _native_api_44(String var0, boolean var1, boolean var2) {
      switch ((5696 * 5697 & 1) != 0 ? -2118930807 : 396117974) {
         case -2118930807:
            throw null;
         case 396117974:
            switch (var0 != null ? 1406840234 : 92850047) {
               case 1406840234:
                  switch (var0.isBlank() ? 360643772 : -1508610135) {
                     case -1508610135:
                        String var3 = var0.trim();

                        while (true) {
                           switch (var3.startsWith(_str_b5c8bd(66, -219522167)) ? 733606176 : -29431899) {
                              case 733606176:
                                 switch (var3.endsWith(_str_b5c8bd(65, 347281728)) ? 110969940 : 748611095) {
                                    case 110969940:
                                       var3 = var3.substring(-1085432676 ^ -1085432675, var3.length() - (-147334302 + 147334303)).trim();
                                       switch (1845227258) {
                                          case 1845227258:
                                             continue;
                                          default:
                                             throw null;
                                       }
                                    case 748611095:
                                       break;
                                    default:
                                       throw null;
                                 }
                              case -29431899:
                                 boolean var4 = var3.matches(_str_b5c8bd(99, 399747058));
                                 switch (var2 ? 303829506 : -630276348) {
                                    case -630276348:
                                       switch (var4 ? -991851868 : 1601202841) {
                                          case -991851868:
                                             String var8 = switch (var1 ? -1762568385 : -1419352007) {
                                                case -1762568385 -> {
                                                   yield var3;
                                                   switch (1251031772) {
                                                      case 1251031772:
                                                      default:
                                                         throw null;
                                                   }
                                                }
                                                case -1419352007 -> _str_b5c8bd(102, 851264840);
                                                default -> throw null;
                                             };
                                             return _str_b5c8bd(103, -1862836051) + var8;
                                          case 1601202841:
                                             switch (var3.matches(_str_b5c8bd(104, 2116969677)) ? -1104023482 : 1253594469) {
                                                case -1104023482:
                                                   String var7 = switch (var1 ? 1507030439 : -2081626871) {
                                                      case -2081626871 -> var3;
                                                      case 1507030439 -> {
                                                         yield _str_b5c8bd(66, -219522167) + var3 + _str_b5c8bd(65, 347281728);
                                                         switch (2120605321) {
                                                            case 2120605321:
                                                            default:
                                                               throw null;
                                                         }
                                                      }
                                                      default -> throw null;
                                                   };
                                                   return _str_b5c8bd(103, -1862836051) + var7;
                                                case 1253594469:
                                                   switch (!var3.matches(_str_b5c8bd(105, -597183949)) ? -1709733670 : 879789233) {
                                                      case -1709733670:
                                                         switch (var3.matches(_str_b5c8bd(106, -1168126620)) ? -591010434 : 1051212213) {
                                                            case -591010434:
                                                               break;
                                                            case 1051212213:
                                                               switch (var3.matches(_str_b5c8bd(107, 428431074)) ? -171212430 : -520189697) {
                                                                  case -520189697:
                                                                     switch (var3.matches(_str_b5c8bd(108, -2017424805)) ? 1654781889 : 2109121089) {
                                                                        case 1654781889:
                                                                           String var6 = var3.substring(
                                                                                 (92172830 ^ -92172829) + ((92172830 & -92172829) << 1),
                                                                                 var3.length() - (-125130908 + 125130909)
                                                                              )
                                                                              .replace(_str_b5c8bd(109, 1698290236), _str_b5c8bd(110, -1015954009))
                                                                              .replace(_str_b5c8bd(19, -2034625726), _str_b5c8bd(20, 1693666492));
                                                                           return _str_b5c8bd(111, -1565867400) + var6 + _str_b5c8bd(19, -2034625726);
                                                                        case 2109121089:
                                                                           switch (var3.matches(_str_b5c8bd(112, 14826632)) ? -1748494836 : 671122576) {
                                                                              case -1748494836:
                                                                                 String var5 = switch (var1 ? 322425682 : -678260144) {
                                                                                    case -678260144 -> var3;
                                                                                    case 322425682 -> {
                                                                                       yield _str_b5c8bd(66, -219522167) + var3 + _str_b5c8bd(65, 347281728);
                                                                                       switch (-2076554531) {
                                                                                          case -2076554531:
                                                                                          default:
                                                                                             throw null;
                                                                                       }
                                                                                    }
                                                                                    default -> throw null;
                                                                                 };
                                                                                 return _str_b5c8bd(103, -1862836051) + var5;
                                                                              case 671122576:
                                                                                 throw new SQLException(_str_b5c8bd(113, -287575206));
                                                                              default:
                                                                                 throw null;
                                                                           }
                                                                        default:
                                                                           throw null;
                                                                     }
                                                                  case -171212430:
                                                                     return _str_b5c8bd(103, -1862836051) + var3;
                                                                  default:
                                                                     throw null;
                                                               }
                                                            default:
                                                               throw null;
                                                         }
                                                      case 879789233:
                                                         return _str_b5c8bd(103, -1862836051) + var3;
                                                      default:
                                                         throw null;
                                                   }
                                                default:
                                                   throw null;
                                             }
                                          default:
                                             throw null;
                                       }
                                    case 303829506:
                                       switch (!var4 ? -629523240 : 393455075) {
                                          case -629523240:
                                             throw new SQLException(_str_b5c8bd(100, -183678919));
                                          case 393455075:
                                             return switch (var1 ? 1304689135 : -2126330125) {
                                                case -2126330125 -> "";
                                                case 1304689135 -> {
                                                   yield _str_b5c8bd(101, 1397003389) + var3;
                                                   switch (-2010949926) {
                                                      case -2010949926:
                                                      default:
                                                         throw null;
                                                   }
                                                }
                                                default -> throw null;
                                             };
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
                     case 360643772:
                        break;
                     default:
                        throw null;
                  }
               case 92850047:
                  return "";
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static Object _native_api_45(ResultSet var0, int var1, SqlMigration.Column var2) {
      if ((2121 * 2122 & 1) != 0) {
         throw null;
      } else if (var0.getObject(var1) == null) {
         return null;
      } else {
         return switch (_jvm_bridge_145(var2)) {
            case -16, -1, 2005, 2011 -> {
               String var11 = var0.getString(var1);
               yield var11;
            }
            case -7, 16 -> {
               Boolean var10 = var0.getBoolean(var1);
               yield var10;
            }
            case -4, -3, -2, 2004 -> {
               byte[] var9 = var0.getBytes(var1);
               yield var9;
            }
            case 6, 7, 8 -> {
               Double var8 = var0.getDouble(var1);
               yield var8;
            }
            case 93, 2014 -> {
               Timestamp var7;
               try {
                  var7 = Timestamp.valueOf(var0.getString(var1).replace((char)(-1407672256 ^ -1407672300), (char)(-2038353030 ^ -2038353062)));
               } catch (IllegalArgumentException var5) {
                  var7 = var0.getTimestamp(var1);
                  yield var7;
               }

               yield var7;
            }
            default -> {
               Object var3 = var0.getObject(var1);
               yield var3;
            }
         };
      }
   }

   private static byte[] _native_api_46(ResultSet var0, List<SqlMigration.Column> var1) {
      if ((8572 * 8573 & 1) != 0) {
         throw null;
      } else {
         try {
            MessageDigest var2 = MessageDigest.getInstance(
               new String(
                  new char[]{
                     (char)('쇳' ^ '솠'), (char)('딏' ^ '땇'), (char)('겟' ^ '곞'), (char)('謸' ^ '謕'), (char)('骥' ^ '骗'), (char)('賤' ^ '賑'), (char)('놇' ^ '놱')
                  }
               )
            );

            for (int var3 = 917659354 ^ 917659354; var3 < var1.size(); var3++) {
               SqlMigration.Column var4 = (SqlMigration.Column)var1.get(var3);
               Object var5 = _jvm_bridge_146(var0, var3 + (120010827 ^ -120010826) + ((120010827 & -120010826) << 1), var4);
               if (var5 == null) {
                  var2.update((byte)((155381483 ^ -155381483) + ((155381483 & -155381483) << 1)));
               } else {
                  var2.update((byte)((120187618 ^ -120187617) + ((120187618 & -120187617) << 1)));
                  byte[] var6;
                  if (var5 instanceof byte[] var7) {
                     var6 = var7;
                  } else if (!(var5 instanceof Number)
                     || _jvm_bridge_147(var4) != -260195187 + 260195193
                        && _jvm_bridge_148(var4) != (-967430873 ^ -967430865)
                        && _jvm_bridge_149(var4) != (31048243 ^ -31048236) + ((31048243 & -31048236) << 1)) {
                     if (var5 instanceof Number) {
                        var6 = var0.getBigDecimal(var3 + -37105244 + 37105245).stripTrailingZeros().toPlainString().getBytes(StandardCharsets.UTF_8);
                     } else {
                        var6 = var5.toString().getBytes(StandardCharsets.UTF_8);
                     }
                  } else {
                     var6 = ByteBuffer.allocate(861256773 ^ 861256781)
                        .putLong(Double.doubleToLongBits(var0.getDouble(var3 + (258283961 ^ -258283960) + ((258283961 & -258283960) << 1))))
                        .array();
                  }

                  var2.update(ByteBuffer.allocate(1570913650 ^ 1570913654).putInt(var6.length).array());
                  var2.update(var6);
               }
            }

            return var2.digest();
         } catch (NoSuchAlgorithmException var8) {
            throw new AssertionError(var8);
         }
      }
   }

   private static void _native_api_47(byte[] var0, byte[] var1) {
      switch ((9060 * 9061 & 1) != 0 ? -1469829392 : -609595323) {
         case -1469829392:
            throw null;
         case -609595323:
            int var2 = 1626528117 ^ 1626528117;
            int var3 = (174288845 ^ -174288845) + ((174288845 & -174288845) << 1);

            while (true) {
               switch (var3 < var0.length ? -1781862169 : -774469402) {
                  case -1781862169:
                     int var4 = (var0[var3] & -175491325 + 175491580) + (var1[var3] & (-1971314140 ^ -1971313957)) + var2;
                     var0[var3] = (byte)var4;
                     var2 = var4 >>> -264209247 + 264209255;
                     var3++;
                     switch (1892116901) {
                        case 1892116901:
                           continue;
                        default:
                           throw null;
                     }
                  case -774469402:
                     return;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private static String _native_api_48(SqlMigration.Column var0) {
      switch ((9566 * 9567 & 1) != 0 ? 1100425236 : -1768573223) {
         case -1768573223:
            return _jvm_bridge_151(_jvm_bridge_150(var0));
         case 1100425236:
            throw null;
         default:
            throw null;
      }
   }

   private static TreeMap _native_api_49(String var0) {
      switch ((9106 * 9107 & 1) != 0 ? 468019665 : -585412769) {
         case -585412769:
            return new TreeMap();
         case 468019665:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_50() {
      return var0 -> _native_api_49(var0);
   }

   private static Function _jvm_bridge_51() {
      return SqlMigration::quote;
   }

   private static Function _jvm_bridge_52() {
      return SqlMigration::quote;
   }

   private static Function _jvm_bridge_53() {
      return var0 -> _native_api_48(var0);
   }

   private static void _jvm_bridge_54(File var0, File var1, String var2, String var3) {
      registerH2(var0, var1, var2, var3);
   }

   private static Map _jvm_bridge_55() {
      return _f_ffcf13();
   }

   private static Path _jvm_bridge_56(SqlSettings var0, File var1) {
      return var0.sqliteFile(var1);
   }

   private static Map _jvm_bridge_57() {
      return _f_c90b84();
   }

   private static File _jvm_bridge_58(SqlMigration.H2Source var0) {
      return var0.file();
   }

   private static boolean _jvm_bridge_59(SqlSettings var0) {
      return var0.mysql();
   }

   private static boolean _jvm_bridge_60(SqlSettings var0) {
      return var0.mysql();
   }

   private static Object _jvm_bridge_61() {
      return _f_73569c();
   }

   private static SqlDialect _jvm_bridge_62(SqlSettings var0, File var1) {
      return SqlStorage.dialect(var0, var1);
   }

   private static Connection _jvm_bridge_63(SqlDialect var0, Connection var1) {
      return var0.wrap(var1);
   }

   private static String _jvm_bridge_64(SqlSettings var0, File var1) {
      return var0.dataset(var1);
   }

   private static String _jvm_bridge_65(byte[] var0) {
      return hex(var0);
   }

   private static String _jvm_bridge_66(byte[] var0) {
      return hex(var0);
   }

   private static boolean _jvm_bridge_67(SqlSettings var0) {
      return var0.importLegacy();
   }

   private static Path _jvm_bridge_68(SqlSettings var0) {
      return var0.root();
   }

   private static Connection _jvm_bridge_69(String var0, String var1) {
      return driver(var0, var1);
   }

   private static String _jvm_bridge_70(byte[] var0) {
      return hex(var0);
   }

   private static String _jvm_bridge_71(SqlMigration.H2Source var0) {
      return var0.username();
   }

   private static String _jvm_bridge_72(SqlMigration.H2Source var0) {
      return var0.password();
   }

   private static Connection _jvm_bridge_73(String var0, String var1, Properties var2) {
      return driver(var0, var1, var2);
   }

   private static boolean _jvm_bridge_74(SqlSettings var0) {
      return var0.mysql();
   }

   private static long _jvm_bridge_75(Connection var0, Connection var1, boolean var2) {
      return copyTables(var0, var1, var2);
   }

   private static Connection _jvm_bridge_76(String var0, String var1, Properties var2) {
      return driver(var0, var1, var2);
   }

   private static Function _jvm_bridge_77() {
      return _lambda_bridge_17();
   }

   private static List _jvm_bridge_78(SqlMigration.Table var0) {
      return var0.primary();
   }

   private static List _jvm_bridge_79(SqlMigration.Table var0) {
      return var0.indexes();
   }

   private static List _jvm_bridge_80(SqlMigration.Index var0) {
      return var0.columns();
   }

   private static List _jvm_bridge_81(SqlMigration.Table var0) {
      return var0.columns();
   }

   private static boolean _jvm_bridge_82(SqlMigration.Column var0) {
      return var0.generated();
   }

   private static List _jvm_bridge_83(SqlMigration.Table var0) {
      return var0.primary();
   }

   private static List _jvm_bridge_84(SqlMigration.Table var0) {
      return var0.primary();
   }

   private static String _jvm_bridge_85(SqlMigration.Column var0) {
      return var0.name();
   }

   private static String _jvm_bridge_86(SqlMigration.Column var0) {
      return var0.name();
   }

   private static String _jvm_bridge_87(SqlMigration.Column var0, boolean var1, boolean var2) {
      return type(var0, var1, var2);
   }

   private static String _jvm_bridge_88(SqlMigration.Column var0) {
      return var0.defaultValue();
   }

   private static String _jvm_bridge_89(String var0, boolean var1, boolean var2) {
      return portableDefault(var0, var1, var2);
   }

   private static String _jvm_bridge_90(SqlMigration.Column var0) {
      return var0.onUpdate();
   }

   private static String _jvm_bridge_91(SqlMigration.Column var0) {
      return var0.onUpdate();
   }

   private static String _jvm_bridge_92(String var0, boolean var1, boolean var2) {
      return portableDefault(var0, var1, var2);
   }

   private static String _jvm_bridge_93(SqlMigration.Column var0) {
      return var0.name();
   }

   private static String _jvm_bridge_94(String var0) {
      return quote(var0);
   }

   private static boolean _jvm_bridge_95(SqlMigration.Column var0) {
      return var0.nullable();
   }

   private static List _jvm_bridge_96(SqlMigration.Table var0) {
      return var0.primary();
   }

   private static List _jvm_bridge_97(SqlMigration.Table var0) {
      return var0.primary();
   }

   private static Function _jvm_bridge_98() {
      return _lambda_bridge_18();
   }

   private static String _jvm_bridge_99(SqlMigration.Table var0) {
      return var0.name();
   }

   private static String _jvm_bridge_100(String var0) {
      return quote(var0);
   }

   private static String _jvm_bridge_101(SqlMigration.Table var0) {
      return var0.name();
   }

   private static String _jvm_bridge_102(String var0) {
      return quote(var0);
   }

   private static String _jvm_bridge_103(SqlMigration.Table var0) {
      return var0.name();
   }

   private static List _jvm_bridge_104(SqlMigration.Table var0) {
      return var0.indexes();
   }

   private static String _jvm_bridge_105(SqlMigration.Table var0) {
      return var0.name();
   }

   private static String _jvm_bridge_106(SqlMigration.Index var0) {
      return var0.name();
   }

   private static String _jvm_bridge_107(byte[] var0) {
      return hex(var0);
   }

   private static boolean _jvm_bridge_108(SqlMigration.Index var0) {
      return var0.unique();
   }

   private static String _jvm_bridge_109(String var0) {
      return quote(var0);
   }

   private static String _jvm_bridge_110(SqlMigration.Table var0) {
      return var0.name();
   }

   private static String _jvm_bridge_111(String var0) {
      return quote(var0);
   }

   private static List _jvm_bridge_112(SqlMigration.Index var0) {
      return var0.columns();
   }

   private static Function _jvm_bridge_113() {
      return _lambda_bridge_19();
   }

   private static String _jvm_bridge_114(SqlMigration.Table var0) {
      return var0.name();
   }

   private static String _jvm_bridge_115(SqlMigration.Index var0) {
      return var0.name();
   }

   private static List _jvm_bridge_116(SqlMigration.Index var0) {
      return var0.columns();
   }

   private static List _jvm_bridge_117(SqlMigration.Table var0) {
      return var0.columns();
   }

   private static Function _jvm_bridge_118() {
      return _lambda_bridge_20();
   }

   private static String _jvm_bridge_119(SqlMigration.Table var0) {
      return var0.name();
   }

   private static String _jvm_bridge_120(String var0) {
      return quote(var0);
   }

   private static String _jvm_bridge_121(SqlMigration.Table var0) {
      return var0.name();
   }

   private static String _jvm_bridge_122(String var0) {
      return quote(var0);
   }

   private static List _jvm_bridge_123(SqlMigration.Table var0) {
      return var0.columns();
   }

   private static List _jvm_bridge_124(SqlMigration.Table var0) {
      return var0.columns();
   }

   private static List _jvm_bridge_125(SqlMigration.Table var0) {
      return var0.columns();
   }

   private static Object _jvm_bridge_126(ResultSet var0, int var1, SqlMigration.Column var2) {
      return value(var0, var1, var2);
   }

   private static int _jvm_bridge_127(SqlMigration.Column var0) {
      return var0.type();
   }

   private static List _jvm_bridge_128(SqlMigration.Table var0) {
      return var0.columns();
   }

   private static byte[] _jvm_bridge_129(ResultSet var0, List var1) {
      return rowHash(var0, var1);
   }

   private static void _jvm_bridge_130(byte[] var0, byte[] var1) {
      accumulate(var0, var1);
   }

   private static List _jvm_bridge_131(SqlMigration.Table var0) {
      return var0.columns();
   }

   private static byte[] _jvm_bridge_132(ResultSet var0, List var1) {
      return rowHash(var0, var1);
   }

   private static void _jvm_bridge_133(byte[] var0, byte[] var1) {
      accumulate(var0, var1);
   }

   private static String _jvm_bridge_134(SqlMigration.Table var0) {
      return var0.name();
   }

   private static int _jvm_bridge_135(SqlMigration.Column var0) {
      return var0.type();
   }

   private static int _jvm_bridge_136(SqlMigration.Column var0) {
      return var0.size();
   }

   private static int _jvm_bridge_137(SqlMigration.Column var0) {
      return var0.scale();
   }

   private static int _jvm_bridge_138(SqlMigration.Column var0) {
      return var0.size();
   }

   private static int _jvm_bridge_139(SqlMigration.Column var0) {
      return var0.size();
   }

   private static int _jvm_bridge_140(SqlMigration.Column var0) {
      return var0.size();
   }

   private static int _jvm_bridge_141(SqlMigration.Column var0) {
      return var0.size();
   }

   private static int _jvm_bridge_142(SqlMigration.Column var0) {
      return var0.size();
   }

   private static int _jvm_bridge_143(SqlMigration.Column var0) {
      return var0.size();
   }

   private static int _jvm_bridge_144(SqlMigration.Column var0) {
      return var0.size();
   }

   private static int _jvm_bridge_145(SqlMigration.Column var0) {
      return var0.type();
   }

   private static Object _jvm_bridge_146(ResultSet var0, int var1, SqlMigration.Column var2) {
      return value(var0, var1, var2);
   }

   private static int _jvm_bridge_147(SqlMigration.Column var0) {
      return var0.type();
   }

   private static int _jvm_bridge_148(SqlMigration.Column var0) {
      return var0.type();
   }

   private static int _jvm_bridge_149(SqlMigration.Column var0) {
      return var0.type();
   }

   private static String _jvm_bridge_150(SqlMigration.Column var0) {
      return var0.name();
   }

   private static String _jvm_bridge_151(String var0) {
      return quote(var0);
   }

   private static record Column(String name, int type, int size, int scale, boolean nullable, boolean generated, String defaultValue, String onUpdate) {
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
      private static String[] _c_9f47b5;
      private static byte[][] _b_481754;

      @Override
      public final String toString() {
         return this._native_api_16();
      }

      @Override
      public final int hashCode() {
         return this._native_api_17();
      }

      @Override
      public final boolean equals(Object var1) {
         return this._native_api_18(var1);
      }

      public String name() {
         return this._native_api_19();
      }

      public int type() {
         return this._native_api_20();
      }

      public int size() {
         return this._native_api_21();
      }

      public int scale() {
         return this._native_api_22();
      }

      public boolean nullable() {
         return this._native_api_23();
      }

      public boolean generated() {
         return this._native_api_24();
      }

      public String defaultValue() {
         return this._native_api_25();
      }

      public String onUpdate() {
         return this._native_api_26();
      }

      private static void _sec_531a6() {
      }

      static {
         _native_clinit_27();
      }

      private static String _str_fa9a60(int var0, int var1) {
         String var2 = _c_9f47b5[var0];
         switch (var2 != null ? -1472702814 : -1336994266) {
            case -1472702814:
               return var2;
            case -1336994266:
               byte[] var3 = _b_481754[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -22,
                  -39,
                  5,
                  72,
                  -64,
                  -6,
                  -28,
                  90,
                  -64,
                  89,
                  67,
                  20,
                  18,
                  -103,
                  -72,
                  -114,
                  113,
                  22,
                  9,
                  -114,
                  -75,
                  -91,
                  118,
                  24,
                  -62,
                  8,
                  114,
                  80,
                  114,
                  49,
                  -11,
                  20
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -1439814931 : -1345470474) {
                     case -1439814931:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-2011021773) {
                           case -2011021773:
                              continue;
                           default:
                              throw null;
                        }
                     case -1345470474:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_9f47b5[var0] = var7;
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
         _b_481754[0] = new byte[]{-33, -44, -3, 77, -74, -30, 23, 83, -70, 15, -74, 16, 125, -123};
         _b_481754[1] = new byte[]{-33, 14, -39, -33, -19, 41, 108, -51, -11, -101, -114, -115, 59, 70, 100, 9, 10, -58, -64, 25, -126, 102, -84, -125};
         _b_481754[2] = new byte[]{67, 43, -123, 97, 42, 26, 114, 113, 52};
         _b_481754[3] = new byte[]{-115, 105, 88, -105, -24, 71, -70};
         _b_481754[4] = new byte[]{-37, -2, 37, 49, -27};
         _b_481754[5] = new byte[]{4, -2, -6, 87, 46, -36};
      }

      private String _native_api_16() {
         switch ((4699 * 4700 & 1) != 0 ? 625526394 : -234497931) {
            case -234497931:
               return _jvm_bridge_28(this);
            case 625526394:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_17() {
         switch ((5305 * 5306 & 1) != 0 ? 338544491 : -146261684) {
            case -146261684:
               return _jvm_bridge_29(this);
            case 338544491:
               throw null;
            default:
               throw null;
         }
      }

      private boolean _native_api_18(Object var1) {
         switch ((8913 * 8914 & 1) != 0 ? -149379576 : 540984495) {
            case -149379576:
               throw null;
            case 540984495:
               return _jvm_bridge_30(this, var1);
            default:
               throw null;
         }
      }

      private String _native_api_19() {
         switch ((3233 * 3234 & 1) != 0 ? -246535357 : 863508063) {
            case -246535357:
               throw null;
            case 863508063:
               return this.name;
            default:
               throw null;
         }
      }

      private int _native_api_20() {
         switch ((7501 * 7502 & 1) != 0 ? 1009168058 : 1801745728) {
            case 1009168058:
               throw null;
            case 1801745728:
               return this.type;
            default:
               throw null;
         }
      }

      private int _native_api_21() {
         switch ((7471 * 7472 & 1) != 0 ? -1338826466 : -241750556) {
            case -1338826466:
               throw null;
            case -241750556:
               return this.size;
            default:
               throw null;
         }
      }

      private int _native_api_22() {
         switch ((2038 * 2039 & 1) != 0 ? -669702741 : 1181607939) {
            case -669702741:
               throw null;
            case 1181607939:
               return this.scale;
            default:
               throw null;
         }
      }

      private boolean _native_api_23() {
         switch ((5196 * 5197 & 1) != 0 ? -1466416260 : 1195048867) {
            case -1466416260:
               throw null;
            case 1195048867:
               return this.nullable;
            default:
               throw null;
         }
      }

      private boolean _native_api_24() {
         switch ((6441 * 6442 & 1) != 0 ? 270669722 : -1277605734) {
            case -1277605734:
               return this.generated;
            case 270669722:
               throw null;
            default:
               throw null;
         }
      }

      private String _native_api_25() {
         switch ((7686 * 7687 & 1) != 0 ? -69602727 : 1315740387) {
            case -69602727:
               throw null;
            case 1315740387:
               return this.defaultValue;
            default:
               throw null;
         }
      }

      private String _native_api_26() {
         switch ((1170 * 1171 & 1) != 0 ? -611772566 : -2103454665) {
            case -2103454665:
               return this.onUpdate;
            case -611772566:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_27() {
         _c_9f47b5 = new String[6];
         _b_481754 = new byte[6][];
         _str_chunk_0();
         _sec_531a6();
      }

      private static String _jvm_bridge_28(SqlMigration.Column var0) {
         return ("SqlMigration.Column[name=" + (var0).name() + ", type=" + (var0).type() + ", size=" + (var0).size() + ", scale=" + (var0).scale() + ", nullable=" + (var0).nullable() + ", generated=" + (var0).generated() + ", defaultValue=" + (var0).defaultValue() + ", onUpdate=" + (var0).onUpdate() + "]");
      }

      private static int _jvm_bridge_29(SqlMigration.Column var0) {
         return java.util.Objects.hash((var0).name(), (var0).type(), (var0).size(), (var0).scale(), (var0).nullable(), (var0).generated(), (var0).defaultValue(), (var0).onUpdate());
      }

      private static boolean _jvm_bridge_30(SqlMigration.Column var0, Object var1) {
         return ((var1) instanceof SqlMigration.Column _o && java.util.Objects.equals((var0).name(), _o.name()) && java.util.Objects.equals((var0).type(), _o.type()) && java.util.Objects.equals((var0).size(), _o.size()) && java.util.Objects.equals((var0).scale(), _o.scale()) && java.util.Objects.equals((var0).nullable(), _o.nullable()) && java.util.Objects.equals((var0).generated(), _o.generated()) && java.util.Objects.equals((var0).defaultValue(), _o.defaultValue()) && java.util.Objects.equals((var0).onUpdate(), _o.onUpdate()));
      }
   }

   private static record H2Source(File file, String username, String password) {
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
      private static String[] _c_2baafd;
      private static byte[][] _b_ed9217;

      @Override
      public final String toString() {
         return this._native_api_11();
      }

      @Override
      public final int hashCode() {
         return this._native_api_12();
      }

      @Override
      public final boolean equals(Object var1) {
         return this._native_api_13(var1);
      }

      public File file() {
         return this._native_api_14();
      }

      public String username() {
         return this._native_api_15();
      }

      public String password() {
         return this._native_api_16();
      }

      private static void _sec_684863() {
      }

      static {
         _native_clinit_17();
      }

      private static String _str_9ce34(int var0, int var1) {
         String var2 = _c_2baafd[var0];
         switch (var2 != null ? 1581049894 : 1380896439) {
            case 1380896439:
               byte[] var3 = _b_ed9217[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  126,
                  65,
                  -66,
                  -92,
                  -114,
                  41,
                  -49,
                  -88,
                  -40,
                  72,
                  118,
                  6,
                  -26,
                  -56,
                  112,
                  -33,
                  -124,
                  -8,
                  -54,
                  -107,
                  33,
                  -16,
                  5,
                  -66,
                  -47,
                  -101,
                  -107,
                  16,
                  -125,
                  -102,
                  84,
                  87
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -1600324634 : -740602006) {
                     case -1600324634:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-71317814) {
                           case -71317814:
                              continue;
                           default:
                              throw null;
                        }
                     case -740602006:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_2baafd[var0] = var7;
                        return var7;
                     default:
                        throw null;
                  }
               }
            case 1581049894:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_ed9217[0] = new byte[]{-20, -95, -51, -47, 95, -36, -73, -47, 5, -13, 8, 114, 46, 57};
         _b_ed9217[1] = new byte[]{49, 72, -23, 67, -39, 36, -52, 79, -105, 84, 48, -17, -75, -55, 39, 40, -123, -10, -120, 114, 108, -19, 84, 85};
         _b_ed9217[2] = new byte[]{87, -64, -74, -3, -28, -70, -47, -13, -84};
         _b_ed9217[3] = new byte[]{-66, -1, 104, 11, 1, -102, 26};
         _b_ed9217[4] = new byte[]{122, 75, 23, -83, -98};
         _b_ed9217[5] = new byte[]{22, -7, -53, -53, -26, -112};
      }

      private String _native_api_11() {
         switch ((7533 * 7534 & 1) != 0 ? -1183938670 : -1782621279) {
            case -1782621279:
               return _jvm_bridge_18(this);
            case -1183938670:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_12() {
         switch ((3032 * 3033 & 1) != 0 ? -1055530919 : -1368863422) {
            case -1368863422:
               return _jvm_bridge_19(this);
            case -1055530919:
               throw null;
            default:
               throw null;
         }
      }

      private boolean _native_api_13(Object var1) {
         switch ((4758 * 4759 & 1) != 0 ? 1667206111 : 396405536) {
            case 396405536:
               return _jvm_bridge_20(this, var1);
            case 1667206111:
               throw null;
            default:
               throw null;
         }
      }

      private File _native_api_14() {
         switch ((8094 * 8095 & 1) != 0 ? 1349382873 : 1649270983) {
            case 1349382873:
               throw null;
            case 1649270983:
               return this.file;
            default:
               throw null;
         }
      }

      private String _native_api_15() {
         switch ((7536 * 7537 & 1) != 0 ? -527269446 : -599506530) {
            case -599506530:
               return this.username;
            case -527269446:
               throw null;
            default:
               throw null;
         }
      }

      private String _native_api_16() {
         switch ((8340 * 8341 & 1) != 0 ? -1060659777 : 2000832301) {
            case -1060659777:
               throw null;
            case 2000832301:
               return this.password;
            default:
               throw null;
         }
      }

      private static void _native_clinit_17() {
         _c_2baafd = new String[6];
         _b_ed9217 = new byte[6][];
         _str_chunk_0();
         _sec_684863();
      }

      private static String _jvm_bridge_18(SqlMigration.H2Source var0) {
         return ("SqlMigration.H2Source[file=" + (var0).file() + ", username=" + (var0).username() + ", password=" + (var0).password() + "]");
      }

      private static int _jvm_bridge_19(SqlMigration.H2Source var0) {
         return java.util.Objects.hash((var0).file(), (var0).username(), (var0).password());
      }

      private static boolean _jvm_bridge_20(SqlMigration.H2Source var0, Object var1) {
         return ((var1) instanceof SqlMigration.H2Source _o && java.util.Objects.equals((var0).file(), _o.file()) && java.util.Objects.equals((var0).username(), _o.username()) && java.util.Objects.equals((var0).password(), _o.password()));
      }
   }

   private static record Index(String name, List<String> columns, boolean unique) {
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
      private static String[] _c_bb702b;
      private static byte[][] _b_2c4e7e;

      @Override
      public final String toString() {
         return this._native_api_11();
      }

      @Override
      public final int hashCode() {
         return this._native_api_12();
      }

      @Override
      public final boolean equals(Object var1) {
         return this._native_api_13(var1);
      }

      public String name() {
         return this._native_api_14();
      }

      public List<String> columns() {
         return this._native_api_15();
      }

      public boolean unique() {
         return this._native_api_16();
      }

      private static void _sec_6946e9() {
      }

      static {
         _native_clinit_17();
      }

      private static String _str_369c84(int var0, int var1) {
         String var2 = _c_bb702b[var0];
         switch (var2 != null ? 19734115 : -1123477791) {
            case -1123477791:
               byte[] var3 = _b_2c4e7e[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -88,
                  -81,
                  -86,
                  -43,
                  -58,
                  114,
                  102,
                  51,
                  -29,
                  125,
                  -33,
                  34,
                  41,
                  -30,
                  -13,
                  -48,
                  50,
                  79,
                  -43,
                  102,
                  95,
                  84,
                  99,
                  107,
                  -54,
                  -127,
                  -84,
                  -120,
                  -21,
                  -123,
                  89,
                  28
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -874331511 : 949335284) {
                     case -874331511:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (620334547) {
                           case 620334547:
                              continue;
                           default:
                              throw null;
                        }
                     case 949335284:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_bb702b[var0] = var7;
                        return var7;
                     default:
                        throw null;
                  }
               }
            case 19734115:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_2c4e7e[0] = new byte[]{-52, -60, 87, -5, -31, 12, -112, 17, -56, 77, 47, 13, 23, -104};
         _b_2c4e7e[1] = new byte[]{103, -10, 113, 105, 17, 47, -23, -113, 44, 49, 21, -112, -6, -77, 40, 124, -77, 17, 27, -38, -110, 25, -66, -37};
         _b_2c4e7e[2] = new byte[]{29, 96, 47, -41, 48, -81, -11, 51, 11};
         _b_2c4e7e[3] = new byte[]{-122, 112, -114, 33, -89, -96, 65};
         _b_2c4e7e[4] = new byte[]{19, 109, -115, -121, 105};
         _b_2c4e7e[5] = new byte[]{-8, 98, 83, -31, -106, -66};
      }

      private String _native_api_11() {
         switch ((969 * 970 & 1) != 0 ? -1065412263 : 684947175) {
            case -1065412263:
               throw null;
            case 684947175:
               return _jvm_bridge_18(this);
            default:
               throw null;
         }
      }

      private int _native_api_12() {
         switch ((753 * 754 & 1) != 0 ? -1842380951 : 1766739182) {
            case -1842380951:
               throw null;
            case 1766739182:
               return _jvm_bridge_19(this);
            default:
               throw null;
         }
      }

      private boolean _native_api_13(Object var1) {
         switch ((6514 * 6515 & 1) != 0 ? 66867806 : 1425183579) {
            case 66867806:
               throw null;
            case 1425183579:
               return _jvm_bridge_20(this, var1);
            default:
               throw null;
         }
      }

      private String _native_api_14() {
         switch ((8696 * 8697 & 1) != 0 ? -656273075 : 131505753) {
            case -656273075:
               throw null;
            case 131505753:
               return this.name;
            default:
               throw null;
         }
      }

      private List<String> _native_api_15() {
         switch ((6140 * 6141 & 1) != 0 ? -1742061990 : -1470782574) {
            case -1742061990:
               throw null;
            case -1470782574:
               return this.columns;
            default:
               throw null;
         }
      }

      private boolean _native_api_16() {
         switch ((1787 * 1788 & 1) != 0 ? 340587451 : -1813521540) {
            case -1813521540:
               return this.unique;
            case 340587451:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_17() {
         _c_bb702b = new String[6];
         _b_2c4e7e = new byte[6][];
         _str_chunk_0();
         _sec_6946e9();
      }

      private static String _jvm_bridge_18(SqlMigration.Index var0) {
         return ("SqlMigration.Index[name=" + (var0).name() + ", columns=" + (var0).columns() + ", unique=" + (var0).unique() + "]");
      }

      private static int _jvm_bridge_19(SqlMigration.Index var0) {
         return java.util.Objects.hash((var0).name(), (var0).columns(), (var0).unique());
      }

      private static boolean _jvm_bridge_20(SqlMigration.Index var0, Object var1) {
         return ((var1) instanceof SqlMigration.Index _o && java.util.Objects.equals((var0).name(), _o.name()) && java.util.Objects.equals((var0).columns(), _o.columns()) && java.util.Objects.equals((var0).unique(), _o.unique()));
      }
   }

   private static record Table(String schema, String name, List<SqlMigration.Column> columns, List<String> primary, List<SqlMigration.Index> indexes) {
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
      private static String[] _c_4e2fba;
      private static byte[][] _b_48bfec;

      @Override
      public final String toString() {
         return this._native_api_13();
      }

      @Override
      public final int hashCode() {
         return this._native_api_14();
      }

      @Override
      public final boolean equals(Object var1) {
         return this._native_api_15(var1);
      }

      public String schema() {
         return this._native_api_16();
      }

      public String name() {
         return this._native_api_17();
      }

      public List<SqlMigration.Column> columns() {
         return this._native_api_18();
      }

      public List<String> primary() {
         return this._native_api_19();
      }

      public List<SqlMigration.Index> indexes() {
         return this._native_api_20();
      }

      private static void _sec_fd63d6() {
      }

      static {
         _native_clinit_21();
      }

      private static String _str_9d1600(int var0, int var1) {
         String var2 = _c_4e2fba[var0];
         switch (var2 != null ? 1301467451 : 1833498454) {
            case 1301467451:
               return var2;
            case 1833498454:
               byte[] var3 = _b_48bfec[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  107,
                  20,
                  -116,
                  25,
                  37,
                  -41,
                  68,
                  32,
                  -122,
                  111,
                  98,
                  -56,
                  14,
                  34,
                  -59,
                  -58,
                  -123,
                  -4,
                  61,
                  37,
                  59,
                  -111,
                  -87,
                  45,
                  -115,
                  7,
                  8,
                  -37,
                  6,
                  85,
                  -1,
                  -122
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -879632610 : -938909452) {
                     case -938909452:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_4e2fba[var0] = var7;
                        return var7;
                     case -879632610:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-905019839) {
                           case -905019839:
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
         _b_48bfec[0] = new byte[]{88, -93, -37, 98, 85, 117, 24, 87, -6, -125, 56, -78, 103, -124};
         _b_48bfec[1] = new byte[]{74, -44, -1, -16, 28, 19, 99, -55, -89, -70, 0, 47, 51, -22, -74, 63, -22, 59, 91, -52, 24, 69, -36, -56};
         _b_48bfec[2] = new byte[]{-109, -6, -95, 78, -98, 43, 127, 117, 35};
         _b_48bfec[3] = new byte[]{-5, -23, 126, -72, -6, 39, -75};
         _b_48bfec[4] = new byte[]{127, -44, 2, 30, 37};
         _b_48bfec[5] = new byte[]{90, 45, -35, 120, 20, -17};
      }

      private String _native_api_13() {
         switch ((1822 * 1823 & 1) != 0 ? 247880231 : -1205463810) {
            case -1205463810:
               return _jvm_bridge_22(this);
            case 247880231:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_14() {
         switch ((1359 * 1360 & 1) != 0 ? 312561884 : -307019655) {
            case -307019655:
               return _jvm_bridge_23(this);
            case 312561884:
               throw null;
            default:
               throw null;
         }
      }

      private boolean _native_api_15(Object var1) {
         switch ((4283 * 4284 & 1) != 0 ? -1824385500 : -1009134059) {
            case -1824385500:
               throw null;
            case -1009134059:
               return _jvm_bridge_24(this, var1);
            default:
               throw null;
         }
      }

      private String _native_api_16() {
         switch ((7779 * 7780 & 1) != 0 ? 1056559596 : -230723130) {
            case -230723130:
               return this.schema;
            case 1056559596:
               throw null;
            default:
               throw null;
         }
      }

      private String _native_api_17() {
         switch ((7273 * 7274 & 1) != 0 ? 1544968530 : 1548274130) {
            case 1544968530:
               throw null;
            case 1548274130:
               return this.name;
            default:
               throw null;
         }
      }

      private List<SqlMigration.Column> _native_api_18() {
         switch ((9694 * 9695 & 1) != 0 ? -536950128 : -1893694312) {
            case -1893694312:
               return this.columns;
            case -536950128:
               throw null;
            default:
               throw null;
         }
      }

      private List<String> _native_api_19() {
         switch ((3429 * 3430 & 1) != 0 ? -402603022 : 2055655409) {
            case -402603022:
               throw null;
            case 2055655409:
               return this.primary;
            default:
               throw null;
         }
      }

      private List<SqlMigration.Index> _native_api_20() {
         switch ((7622 * 7623 & 1) != 0 ? 1004840787 : -1726035796) {
            case -1726035796:
               return this.indexes;
            case 1004840787:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_21() {
         _c_4e2fba = new String[6];
         _b_48bfec = new byte[6][];
         _str_chunk_0();
         _sec_fd63d6();
      }

      private static String _jvm_bridge_22(SqlMigration.Table var0) {
         return ("SqlMigration.Table[schema=" + (var0).schema() + ", name=" + (var0).name() + ", columns=" + (var0).columns() + ", primary=" + (var0).primary() + ", indexes=" + (var0).indexes() + "]");
      }

      private static int _jvm_bridge_23(SqlMigration.Table var0) {
         return java.util.Objects.hash((var0).schema(), (var0).name(), (var0).columns(), (var0).primary(), (var0).indexes());
      }

      private static boolean _jvm_bridge_24(SqlMigration.Table var0, Object var1) {
         return ((var1) instanceof SqlMigration.Table _o && java.util.Objects.equals((var0).schema(), _o.schema()) && java.util.Objects.equals((var0).name(), _o.name()) && java.util.Objects.equals((var0).columns(), _o.columns()) && java.util.Objects.equals((var0).primary(), _o.primary()) && java.util.Objects.equals((var0).indexes(), _o.indexes()));
      }
   }
}
