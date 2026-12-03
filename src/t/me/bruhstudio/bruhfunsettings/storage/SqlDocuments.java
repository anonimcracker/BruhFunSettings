package t.me.bruhstudio.bruhfunsettings.storage;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HexFormat;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import java.util.function.UnaryOperator;

public final class SqlDocuments {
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
   private static final Object schemaLock = new Object();
   private static volatile boolean ready;
   private static final String TABLE = "sql_documents";
   private static String[] _c_565bd7 = new String[32];
   private static byte[][] _b_7da1e5 = new byte[32][];

   private SqlDocuments() {
   }

   static void reset() {
      _native_api_41();
   }

   static Connection connection() throws SQLException {
      return _native_api_42();
   }

   static String hash(String var0) {
      return _native_api_43(var0);
   }

   public static String read(String var0) {
      return _native_api_44(var0);
   }

   public static byte[] readBytes(String var0) {
      return _native_api_45(var0);
   }

   static Boolean state(String var0) {
      return _native_api_46(var0);
   }

   public static boolean exists(String var0) {
      return _native_api_47(var0);
   }

   public static boolean known(String var0) {
      return _native_api_48(var0);
   }

   public static void write(String var0, String var1) {
      _native_api_49(var0, var1);
   }

   public static void writeBytes(String var0, byte[] var1) {
      _native_api_50(var0, var1);
   }

   static boolean writeRecord(String var0, byte[] var1, boolean var2, boolean var3) {
      return _native_api_51(var0, var1, var2, var3);
   }

   public static boolean importBytes(String var0, byte[] var1) {
      return _native_api_52(var0, var1);
   }

   public static void delete(String var0) {
      _native_api_53(var0);
   }

   public static void move(String var0, String var1, byte[] var2, boolean var3) {
      _native_api_54(var0, var1, var2, var3);
   }

   public static Set<String> list(String var0) {
      return _native_api_55(var0);
   }

   public static String update(String var0, UnaryOperator<String> var1) {
      return _native_api_56(var0, var1);
   }

   public static String key(File var0) {
      return _native_api_57(var0);
   }

   public static boolean fileExists(File var0) {
      return _native_api_58(var0);
   }

   public static byte[] readFile(File var0) throws IOException {
      return _native_api_59(var0);
   }

   public static String readText(File var0) throws IOException {
      return _native_api_60(var0);
   }

   public static void writeFile(File var0, byte[] var1) {
      _native_api_61(var0, var1);
   }

   public static void writeText(File var0, String var1) {
      _native_api_62(var0, var1);
   }

   public static void appendText(File var0, String var1) throws IOException {
      _native_api_63(var0, var1);
   }

   static {
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _str_chunk_3();
      _str_chunk_4();
      _sec_76710e();
   }

   private static UnaryOperator _lambda_bridge_26(String var0) {
      return _jvm_bridge_65(var0);
   }

   private static void _sec_76710e() {
   }

   private static boolean _f_808822() {
      return ready;
   }

   private static Object _f_46e713() {
      return schemaLock;
   }

   private static boolean _f_60b2e7() {
      return ready;
   }

   private static Object _f_57b5a0() {
      return lock;
   }

   private static Object _f_bc6aa() {
      return lock;
   }

   private static String _str_544b87(int var0, int var1) {
      String var2 = _c_565bd7[var0];
      switch (var2 != null ? -2093020953 : 117724598) {
         case -2093020953:
            return var2;
         case 117724598:
            byte[] var3 = _b_7da1e5[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               101,
               86,
               37,
               -72,
               14,
               102,
               103,
               -54,
               23,
               -116,
               36,
               -115,
               12,
               -68,
               -19,
               28,
               -38,
               -33,
               -123,
               23,
               92,
               -70,
               -109,
               -71,
               31,
               120,
               67,
               5,
               60,
               -79,
               8,
               -111
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1790765697 : 1312433290) {
                  case -1790765697:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (98637098) {
                        case 98637098:
                           continue;
                        default:
                           throw null;
                     }
                  case 1312433290:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_565bd7[var0] = var7;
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
      _b_7da1e5[0] = new byte[]{
         56,
         -113,
         -16,
         -50,
         68,
         -88,
         -41,
         -87,
         72,
         69,
         -8,
         -1,
         50,
         126,
         59,
         11,
         -118,
         27,
         65,
         0,
         7,
         105,
         74,
         -35,
         85,
         -96,
         -13,
         65,
         83,
         86,
         -57,
         -62,
         20,
         -66,
         -64,
         -30,
         117,
         -125,
         -125,
         -114,
         33,
         99,
         -37,
         -39,
         103,
         90,
         24,
         69,
         -80,
         11,
         125,
         65,
         49,
         89,
         35,
         -40,
         64,
         -95,
         -112,
         122,
         99,
         104,
         -80,
         -112,
         79,
         -12,
         -107,
         -63,
         95,
         -71,
         -41,
         -77,
         92,
         75,
         -8,
         -102,
         66,
         101,
         52,
         102,
         -123,
         6,
         76,
         0,
         9,
         116,
         90,
         -94,
         101,
         -100,
         -80,
         71,
         79,
         95,
         -10,
         -46,
         36,
         -74,
         -48,
         -10,
         48,
         -71,
         -78,
         -91,
         93,
         39,
         -6,
         -11,
         70,
         23,
         51,
         126,
         -120,
         24,
         57,
         80,
         35,
         72,
         111,
         -31,
         96,
         -105,
         -13,
         112,
         110,
         117,
         -38,
         -122,
         53,
         -110,
         -31,
         -81,
         94,
         -72,
         -69,
         -79,
         37,
         99,
         -47,
         -42,
         119,
         67,
         24,
         79,
         -28,
         29,
         91,
         116,
         7,
         118,
         70,
         -36,
         33,
         -67,
         -100,
         102,
         2,
         116,
         -51,
         -22,
         55,
         -15,
         -64,
         -1,
         116,
         -116,
         -125,
         -104,
         109,
         88,
         -43,
         -50,
         50,
         117,
         52,
         108,
         -115,
         26,
         65,
         0,
         12,
         126,
         87,
         -82,
         79,
         -90,
         -97,
         126,
         11
      };
      _b_7da1e5[1] = new byte[]{
         -10,
         -101,
         -48,
         84,
         -115,
         -70,
         -2,
         7,
         -72,
         103,
         -24,
         73,
         -87,
         90,
         32,
         -22,
         113,
         50,
         69,
         -110,
         -20,
         83,
         83,
         124,
         -80,
         -111,
         -98,
         -128,
         -104,
         92,
         -35,
         93,
         -47,
         -69,
         -8,
         49,
         -120,
         -68,
         -111,
         46,
         -9,
         119,
         -20,
         72,
         -109,
         80,
         59,
         -42,
         111,
         58,
         89,
         -48,
         -24,
         65,
         10,
         71,
         -105,
         -75,
         -88,
         -23,
         -36,
         93,
         -34,
         91,
         -48,
         -77,
         -7,
         127,
         -70,
         -79,
         -74,
         2,
         -92,
         108,
         -96,
         27
      };
      _b_7da1e5[2] = new byte[]{124, -7, -86, -35, 59, -36, -90, -77, 40, 35, -95, -90, 5, 35, 64, 55, -28, 126, 7, 105, 107, 17, 28, -58, 101};
   }

   private static void _str_chunk_1() {
      _b_7da1e5[3] = new byte[]{
         -13,
         -72,
         67,
         16,
         -120,
         -103,
         109,
         67,
         -67,
         68,
         123,
         13,
         -84,
         121,
         -77,
         -82,
         116,
         17,
         -42,
         -42,
         -3,
         116,
         -43,
         49,
         -82,
         -74,
         13,
         -56,
         -65,
         72,
         109,
         49,
         -128,
         -114,
         126,
         57,
         -108,
         -87,
         34,
         68,
         -89,
         74,
         107,
         14,
         -67,
         100,
         -25,
         -90,
         87,
         49,
         -3,
         -65,
         -71,
         117,
         -42,
         55,
         -81,
         -66,
         12,
         -122,
         -115,
         69,
         74,
         29,
         -45,
         -107,
         50,
         106
      };
      _b_7da1e5[4] = new byte[]{96, 84, 25, -103, 39, 113, 21, -12, 36, -118, 4, -69, 106, -116, -18, 31, -68, -40, -72, 59, 111, -76, -92, -104, 45, 59};
      _b_7da1e5[5] = new byte[]{
         -26,
         101,
         -98,
         -36,
         -105,
         75,
         -80,
         -93,
         -104,
         -80,
         -21,
         -24,
         -32,
         -118,
         51,
         101,
         54,
         -9,
         78,
         115,
         -47,
         -109,
         77,
         -71,
         -73,
         106,
         -69,
         80,
         -99,
         -87,
         -3,
         -59,
         -10,
         67,
         -33,
         -21,
         -86,
         38,
         -104,
         -123,
         -72,
         -124,
         -46,
         -56,
         -82,
         -75,
         41,
         84,
         119,
         -47,
         118
      };
      _b_7da1e5[6] = new byte[]{
         -46,
         -98,
         -75,
         127,
         -94,
         -76,
         -124,
         1,
         -89,
         94,
         -88,
         47,
         -127,
         75,
         66,
         -63,
         64,
         54,
         37,
         -32,
         -49,
         89,
         62,
         79,
         -110,
         -42,
         -28,
         -24,
         -95,
         66,
         -90,
         118,
         -11,
         -92,
         -71,
         82,
         -111,
         -109,
         -52,
         100,
         -115,
         101,
         -124,
         122,
         -97,
         95,
         64,
         -22,
         123,
         50,
         35,
         -20,
         -114,
         76,
         49,
         66,
         -115,
         -111,
         -31,
         -29,
         -18,
         83,
         -82,
         127,
         -2,
         -92,
         -125,
         94,
         -36,
         -107,
         -44,
         44,
         -120,
         126,
         -126,
         107,
         -83,
         91,
         90,
         -73,
         4,
         15,
         7,
         -39,
         -9,
         121,
         3,
         19,
         -34,
         -46,
         -65,
         -85,
         -3,
         27,
         -12,
         63,
         -92,
         -7,
         -58
      };
   }

   private static void _str_chunk_2() {
      _b_7da1e5[7] = new byte[]{
         -58,
         60,
         122,
         -103,
         -74,
         22,
         75,
         -25,
         -77,
         -4,
         103,
         -55,
         -107,
         -23,
         -115,
         39,
         84,
         -108,
         -22,
         6,
         -37,
         -5,
         -15,
         -87,
         -122,
         116,
         43,
         14,
         -75,
         -32,
         105,
         -112,
         -31,
         6,
         118,
         -76,
         -123,
         49,
         3,
         -126,
         -103,
         -57,
         75,
         -100,
         -117,
         -3,
         -113,
         12,
         111,
         -112,
         -20,
         10,
         -102,
         -18,
         -2,
         -92,
         -103,
         51,
         46,
         5,
         -6,
         -15,
         97,
         -103,
         -22,
         6,
         76,
         -72,
         -56,
         55,
         27,
         -54,
         -100,
         -36,
         77,
         -115,
         -71,
         -7,
         -107,
         81,
         16,
         -83,
         -56,
         63,
         -29,
         -37,
         -52,
         -11,
         -54,
         112,
         112,
         77,
         -23,
         -71,
         59,
         -39,
         -80,
         91,
         9,
         -109,
         -86,
         98,
         40,
         -31,
         -77,
         -18,
         100,
         -96,
         -91,
         -52,
         -55,
         28,
         95,
         -104,
         -4,
         30,
         -45,
         -16,
         -21,
         -126,
         -99,
         61,
         60,
         9,
         -1,
         -75,
         64,
         -70,
         -81,
         39,
         121,
         -104,
         -91,
         22,
         46,
         -114,
         -82,
         -19,
         124,
         -55,
         -126,
         -9,
         -126,
         13,
         93,
         -98,
         -25,
         7,
         -23,
         -11,
         -6,
         -92,
         -56,
         57,
         55,
         2,
         -70,
         -32,
         96,
         -112,
         -21,
         92,
         77,
         -77,
         -121,
         55,
         6,
         -53,
         -109,
         -36,
         119,
         -126,
         -125,
         -31,
         -51,
         8,
         81,
         -126,
         -27,
         28,
         -41,
         -6,
         -94,
         -72,
         -115,
         63,
         35,
         20,
         -78,
         -16,
         96,
         -37,
         -1,
         19,
         80,
         -80,
         -117,
         35,
         15,
         -126,
         -103,
         -51,
         68,
         -116,
         -110,
         -3,
         -123,
         69,
         85,
         -125,
         -22,
         31,
         -61,
         -6,
         -6,
         -71,
         -37,
         56,
         42,
         13,
         -77,
         -31,
         97,
         -111,
         -93,
         7,
         89,
         -72,
         -123,
         54,
         14,
         -54,
         -94,
         -55,
         92,
         -44,
         -125,
         -32,
         -126,
         20,
         69,
         -97,
         -20,
         23,
         -104,
         -21,
         -17,
         -71,
         -108,
         40,
         42,
         5,
         -119,
         -12,
         112
      };
      _b_7da1e5[8] = new byte[]{-74, 93, 127, 16, -15, 120, 115, 123, -11, -113, 100, 46, -68, -123, -120, -106, 106, -47, -34, -78, -71, -67, -62, 17, -5, 50};
      _b_7da1e5[9] = new byte[]{-40, 87, 23, 82, -77, 116, 74, 54, -53, -97, 28};
   }

   private static void _str_chunk_3() {
      _b_7da1e5[10] = new byte[]{
         -115,
         127,
         -52,
         -28,
         -10,
         94,
         -30,
         -73,
         -55,
         -116,
         -28,
         -32,
         -46,
         -76,
         104,
         67,
         51,
         -4,
         109,
         46,
         -108,
         -89,
         90,
         -1,
         -64,
         123,
         -123,
         105,
         -22,
         -72,
         -61,
         -4,
         -83,
         26,
         -41,
         -23,
         -16,
         88,
         -121,
         -13,
         -56,
         -113,
         -30,
         -31,
         -38,
         -75,
         38,
         113,
         62,
         -37,
         65,
         125,
         -113,
         -21,
         9
      };
      _b_7da1e5[11] = new byte[]{18, 68, -71, 36, 72, 97, -87, 85, 91, -100, -65, 27, 74, -95, 119, -57, -100, -44, 2, -97, 11, -70};
      _b_7da1e5[12] = new byte[]{
         -18, 18, 92, -117, -87, 55, 80, -6, -80, -33, 86, -16, -105, -56, -74, 97, 118, -101, -26, 43, -76, -5, -21, -121, -94, 48, 49, 54, -128
      };
      _b_7da1e5[13] = new byte[]{
         -27,
         -103,
         54,
         -62,
         -98,
         -72,
         24,
         -111,
         -85,
         101,
         14,
         -33,
         -70,
         88,
         -58,
         124,
         98,
         48,
         -93,
         8,
         -55,
         98,
         -125,
         -53,
         -20,
         -127,
         109,
         86,
         -80,
         95,
         56,
         -51,
         -61,
         -79,
         31,
         -23,
         -87,
         -97,
         24,
         -94,
         -116,
         67,
         41,
         -9,
         -1,
         82,
         -41,
         79,
         108,
         33,
         -65,
         76,
         -78,
         0,
         -20,
         -57,
         -126,
         -74,
         60,
         94,
         -128,
         88,
         34,
         -61,
         -45,
         -78,
         14,
         -40,
         -74,
         -119,
         65,
         -43,
         -120,
         79,
         48,
         -9,
         -1,
         9,
         -110,
         102,
         90,
         22,
         -101,
         120,
         -54,
         16,
         -21,
         -89,
         -21,
         -46,
         83,
         104,
         -85,
         126,
         5,
         -114,
         -12,
         -123,
         90,
         -29,
         -78,
         -113,
         77,
         -104,
         -95,
         104,
         15,
         -19,
         -76,
         83,
         -53
      };
      _b_7da1e5[14] = new byte[]{35};
      _b_7da1e5[15] = new byte[]{-94, 23};
      _b_7da1e5[16] = new byte[]{-40};
      _b_7da1e5[17] = new byte[]{123, 12};
      _b_7da1e5[18] = new byte[]{-87};
      _b_7da1e5[19] = new byte[]{18, -111};
      _b_7da1e5[20] = new byte[]{-5, -22, -111, -67, -68, -49, -99, -51, -93, 34, -118, -58, -126, 48, 123, 87, 99, 109, 60, 9, -20, 2, 39, -90, -79};
      _b_7da1e5[21] = new byte[]{
         -123,
         -84,
         6,
         54,
         -18,
         -100,
         34,
         75,
         -15,
         123,
         115,
         104,
         -57,
         103,
         -115,
         -92,
         24,
         14,
         -24,
         -82,
         -84,
         102,
         -15,
         7,
         -40,
         -27,
         96,
         -116,
         -36,
         37,
         69,
         19,
         -98,
         -86,
         111,
         59,
         -26
      };
   }

   private static void _str_chunk_4() {
      _b_7da1e5[22] = new byte[]{
         -40, -46, 34, 55, -124, -36, 79, 16, -108, 60, 1, 86, -62, 0, -62, -42, 90, 126, -89, -52, -53, 79, -75, 127, -126, -64, 105, -34, -79, 12
      };
      _b_7da1e5[23] = new byte[]{
         -52,
         -32,
         21,
         -8,
         -90,
         -59,
         51,
         -72,
         -102,
         6,
         15,
         -24,
         -97,
         57,
         -20,
         112,
         67,
         87,
         -123,
         101,
         -128,
         15,
         -94,
         -20,
         -61,
         -18,
         86,
         125,
         -84,
         56,
         29,
         -12,
         -92,
         -113,
         125,
         -35,
         -105,
         -20,
         118,
         -65,
         -114,
         14,
         109,
         -77,
         -36,
         47,
         -23,
         121,
         71,
         77,
         -108,
         114,
         -1,
         61,
         -109,
         -123,
         -36,
         -66,
         96,
         76,
         -123,
         5,
         57,
         -80,
         -3,
         -33,
         50,
         -52,
         -97,
         -27,
         125,
         -65,
         -76,
         2,
         49,
         -1,
         -104,
         103,
         -90
      };
      _b_7da1e5[24] = new byte[]{-107, 56, -10, 52, -46, 29, -6, 93, -44, -25, -8, 27, -38, -109, 3, -81, 37, -16, 92, -102, -116, -64, 67, 62, -62, 3, -34};
      _b_7da1e5[25] = new byte[]{-82, 12, -81, -103, -48, 122};
      _b_7da1e5[26] = new byte[]{56, 46, 108, -5, 16, 11, 37, -123, 5, -81, 96, -49, 11, -43};
      _b_7da1e5[27] = new byte[]{64, -20, 7, 73, 51, -40, 17, 59, 50, 35, 23, 114, 53, 14, -49, -3, -79, 98, -78, -26, 123, 20, -73, 68};
      _b_7da1e5[28] = new byte[]{-51, -49, -55, -76, -27, -19, -99, -60, -30};
      _b_7da1e5[29] = new byte[]{19, -33, -122, 6, 55, -30, -57};
      _b_7da1e5[30] = new byte[]{-77, 95, 86, 100, -52};
      _b_7da1e5[31] = new byte[]{-125, -82, 105, -49, -24, -97};
   }

   private static void _native_api_41() {
      switch ((1158 * 1159 & 1) != 0 ? -2082914046 : 1248291231) {
         case -2082914046:
            throw null;
         case 1248291231:
            ready = ((-28505769 + 28505769) != 0);
            return;
         default:
            throw null;
      }
   }

   private static Connection _native_api_42() {
      if ((8358 * 8359 & 1) != 0) {
         throw null;
      } else {
         Connection var0 = _jvm_bridge_66(
            new String(
               new char[]{
                  (char)(25277 ^ 25294),
                  (char)('ꬺ' ^ 'ꭎ'),
                  (char)(7794 ^ 7709),
                  (char)(30942 ^ 30892),
                  (char)('\ueb5e' ^ '\ueb3f'),
                  (char)('鰬' ^ '鱋'),
                  (char)('룇' ^ '뢢'),
                  (char)('\ud7a4' ^ '힉'),
                  (char)(31857 ^ 31765),
                  (char)('ꕽ' ^ 'ꔒ'),
                  (char)(19636 ^ 19671),
                  (char)(30325 ^ 30208),
                  (char)('짭' ^ '즀'),
                  (char)(31630 ^ 31723),
                  (char)('遥' ^ '逋'),
                  (char)(30042 ^ 29998),
                  (char)(22311 ^ 22356),
                  (char)(31553 ^ 31599),
                  (char)('샱' ^ '삕'),
                  (char)(22701 ^ 22735)
               }
            )
         );

         try {
            if (!_jvm_bridge_67()) {
               synchronized (_jvm_bridge_68()) {
                  if (!_jvm_bridge_69()) {
                     try (Statement var2 = var0.createStatement()) {
                        var2.execute(_str_544b87(0, 932219678));
                     }

                     ready = (((20431289 ^ -20431288) + ((20431289 & -20431288) << 1)) != 0);
                  }
               }
            }

            return var0;
         } catch (RuntimeException | Error | SQLException var9) {
            var0.close();
            throw var9;
         }
      }
   }

   private static String _native_api_43(String var0) {
      if ((2222 * 2223 & 1) != 0) {
         throw null;
      } else if (var0 != null && !var0.isEmpty() && var0.length() <= (2004604857 ^ 2004613049) && var0.indexOf(1499413878 ^ 1499413878) < 0) {
         try {
            return HexFormat.of()
               .formatHex(
                  MessageDigest.getInstance(
                        new String(
                           new char[]{
                              (char)('ꕦ' ^ 'ꔵ'),
                              (char)(26006 ^ 26078),
                              (char)(26189 ^ 26124),
                              (char)('\uea24' ^ '\uea09'),
                              (char)('쩍' ^ '쩿'),
                              (char)('쌍' ^ '쌸'),
                              (char)('힄' ^ 'ힲ')
                           }
                        )
                     )
                     .digest(var0.getBytes(StandardCharsets.UTF_8))
               );
         } catch (NoSuchAlgorithmException var2) {
            throw new AssertionError(var2);
         }
      } else {
         throw new IllegalArgumentException(
            new String(
               new char[]{
                  (char)('駻' ^ '馲'),
                  (char)(7415 ^ 7321),
                  (char)('\ue777' ^ '\ue701'),
                  (char)(30182 ^ 30087),
                  (char)(30977 ^ 31085),
                  (char)('馵' ^ '駜'),
                  (char)(28772 ^ 28672),
                  (char)(12782 ^ 12750),
                  (char)(13369 ^ 13418),
                  (char)(29794 ^ 29747),
                  (char)('\ued8e' ^ '\uedc2'),
                  (char)(14340 ^ 14372),
                  (char)(11007 ^ 10907),
                  (char)('耜' ^ '聳'),
                  (char)(30413 ^ 30382),
                  (char)(9218 ^ 9335),
                  (char)('鶄' ^ '鷩'),
                  (char)('퓅' ^ '풠'),
                  (char)(7387 ^ 7349),
                  (char)(17061 ^ 17105),
                  (char)(10219 ^ 10187),
                  (char)('鉹' ^ '鈒'),
                  (char)('鹌' ^ '鸩'),
                  (char)(24032 ^ 23961)
               }
            )
         );
      }
   }

   private static String _native_api_44(String var0) {
      switch ((8968 * 8969 & 1) != 0 ? 2137895 : -787854896) {
         case -787854896:
            byte[] var1 = _jvm_bridge_70(var0);

            return switch (var1 == null ? 512868178 : 1853202449) {
               case 512868178 -> {
                  yield null;
                  switch (-1521060272) {
                     case -1521060272:
                     default:
                        throw null;
                  }
               }
               case 1853202449 -> new String(var1, StandardCharsets.UTF_8);
               default -> throw null;
            };
         case 2137895:
            throw null;
         default:
            throw null;
      }
   }

   private static byte[] _native_api_45(String var0) {
      if ((8953 * 8954 & 1) != 0) {
         throw null;
      } else {
         try {
            Object var4;
            try (
               Connection var1 = _jvm_bridge_71();
               PreparedStatement var2 = var1.prepareStatement(_str_544b87(1, -1447458624));
            ) {
               var2.setString((46696697 ^ -46696696) + ((46696697 & -46696696) << 1), _jvm_bridge_72(var0));

               try (ResultSet var3 = var2.executeQuery()) {
                  if (var3.next() && var3.getInt(-146666428 + 146666431) == 0) {
                     if (!var0.equals(var3.getString(-1833327590 ^ -1833327589))) {
                        throw new SQLException(
                           new String(
                              new char[]{
                                 (char)(5307 ^ 5352),
                                 (char)('숣' ^ '쉲'),
                                 (char)('鋸' ^ '銴'),
                                 (char)(10001 ^ 10033),
                                 (char)('鸾' ^ '鹚'),
                                 (char)('ꀗ' ^ 'ꁸ'),
                                 (char)('\ue3e3' ^ '\ue380'),
                                 (char)(25232 ^ 25317),
                                 (char)(21486 ^ 21379),
                                 (char)('훅' ^ '횠'),
                                 (char)('뭅' ^ '묫'),
                                 (char)('퀪' ^ '큞'),
                                 (char)(28443 ^ 28475),
                                 (char)(32398 ^ 32486),
                                 (char)('걏' ^ '갮'),
                                 (char)('蘠' ^ '虓'),
                                 (char)('骈' ^ '髠'),
                                 (char)('풚' ^ '풺'),
                                 (char)('똬' ^ '뙏'),
                                 (char)(27022 ^ 27105),
                                 (char)('郯' ^ '邃'),
                                 (char)(30005 ^ 30041),
                                 (char)(27124 ^ 27037),
                                 (char)('퇛' ^ '톨'),
                                 (char)('蓀' ^ '蒩'),
                                 (char)(7709 ^ 7794),
                                 (char)('\udc4b' ^ '\udc25')
                              }
                           )
                        );
                     }

                     return var3.getBytes(-43455277 + 43455279);
                  }

                  var4 = null;
               }
            }

            return (byte[])var4;
         } catch (SQLException var13) {
            throw new SqlStorageException(_str_544b87(2, 199347802) + var0, var13);
         }
      }
   }

   private static Boolean _native_api_46(String var0) {
      if ((8626 * 8627 & 1) != 0) {
         throw null;
      } else {
         try {
            Boolean var4;
            try (
               Connection var1 = _jvm_bridge_73();
               PreparedStatement var2 = var1.prepareStatement(_str_544b87(3, -315970619));
            ) {
               var2.setString(-597863283 ^ -597863284, _jvm_bridge_74(var0));

               try (ResultSet var3 = var2.executeQuery()) {
                  if (!var3.next()) {
                     return null;
                  }

                  if (!var0.equals(var3.getString(1390717020 ^ 1390717021))) {
                     throw new SQLException(
                        new String(
                           new char[]{
                              (char)('헼' ^ '햯'),
                              (char)(28292 ^ 28373),
                              (char)('鲪' ^ '鳦'),
                              (char)('칥' ^ '칅'),
                              (char)(25511 ^ 25539),
                              (char)('첛' ^ '쳴'),
                              (char)('\ue102' ^ '\ue161'),
                              (char)('ꎢ' ^ 'ꏗ'),
                              (char)(28909 ^ 28800),
                              (char)('ꋾ' ^ 'ꊛ'),
                              (char)(28822 ^ 28920),
                              (char)(13006 ^ 12986),
                              (char)(9715 ^ 9683),
                              (char)('\ue8ad' ^ '\ue8c5'),
                              (char)(27909 ^ 28004),
                              (char)('꺉' ^ '껺'),
                              (char)(19732 ^ 19836),
                              (char)('輝' ^ '輽'),
                              (char)('ꏇ' ^ 'ꎤ'),
                              (char)(7504 ^ 7487),
                              (char)('\udd0e' ^ '\udd62'),
                              (char)(11281 ^ 11389),
                              (char)(24855 ^ 24958),
                              (char)('\uecb8' ^ '\ueccb'),
                              (char)('ꫥ' ^ 'ꪌ'),
                              (char)(16123 ^ 16020),
                              (char)('覃' ^ '觭')
                           }
                        )
                     );
                  }

                  var4 = Boolean.valueOf(
                     ((var3.getInt((13095442 ^ -13095440) + ((13095442 & -13095440) << 1)) == 0
                        ? -33869038 + 33869039
                        : (190082171 ^ -190082171) + ((190082171 & -190082171) << 1)) != 0)
                  );
               }
            }

            return var4;
         } catch (SQLException var13) {
            throw new SqlStorageException(_str_544b87(4, 1330799430) + var0, var13);
         }
      }
   }

   private static boolean _native_api_47(String var0) {
      switch ((352 * 353 & 1) != 0 ? -81033729 : -157789313) {
         case -157789313:
            return Boolean.TRUE.equals(_jvm_bridge_75(var0));
         case -81033729:
            throw null;
         default:
            throw null;
      }
   }

   private static boolean _native_api_48(String var0) {
      switch ((1206 * 1207 & 1) != 0 ? 1163828499 : -1672450044) {
         case -1672450044:
            return ((switch (_jvm_bridge_76(var0) != null ? 1264230143 : 1180141594) {
               case 1180141594 -> -182995453 + 182995453;
               case 1264230143 -> {
                  yield -215826732 + 215826733;
                  switch (-1253055884) {
                     case -1253055884:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }) != 0);
         case 1163828499:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_49(String var0, String var1) {
      switch ((133 * 134 & 1) != 0 ? -914765122 : -1963352982) {
         case -1963352982:
            switch (var1 == null ? -1363500214 : 892880551) {
               case -1363500214:
                  _jvm_bridge_77(var0);
                  return;
               case 892880551:
                  _jvm_bridge_78(var0, var1.getBytes(StandardCharsets.UTF_8));
                  return;
               default:
                  throw null;
            }
         case -914765122:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_50(String var0, byte[] var1) {
      switch ((9212 * 9213 & 1) != 0 ? -1601632103 : -944190467) {
         case -1601632103:
            throw null;
         case -944190467:
            _jvm_bridge_79(var0, Objects.requireNonNull(var1), ((-140262326 + 140262326) != 0), ((-40423746 + 40423746) != 0));
            return;
         default:
            throw null;
      }
   }

   private static boolean _native_api_51(String var0, byte[] var1, boolean var2, boolean var3) {
      if ((7814 * 7815 & 1) != 0) {
         throw null;
      } else {
         String var10000;
         if (var3) {
            String var9 = _jvm_bridge_80()
               ? _str_544b87(5, 547061196)
               : new String(
                  new char[]{
                     (char)(16032 ^ 16111),
                     (char)(5699 ^ 5645),
                     (char)(21694 ^ 21662),
                     (char)('ꈶ' ^ 'ꉵ'),
                     (char)(16714 ^ 16645),
                     (char)(12385 ^ 12335),
                     (char)(5490 ^ 5428),
                     (char)(15708 ^ 15632),
                     (char)('뷥' ^ '붬'),
                     (char)('薤' ^ '藧'),
                     (char)('\ue323' ^ '\ue377'),
                     (char)(14933 ^ 14973),
                     (char)('\uda37' ^ '\uda53'),
                     (char)('詶' ^ '訙'),
                     (char)('ꠑ' ^ 'ꡲ'),
                     (char)('쉝' ^ '숨'),
                     (char)('鬎' ^ '魣'),
                     (char)(10069 ^ 10032),
                     (char)(23391 ^ 23345),
                     (char)(30362 ^ 30446),
                     (char)(14014 ^ 14049),
                     (char)('酦' ^ '鄎'),
                     (char)(5418 ^ 5451),
                     (char)('팣' ^ '퍐'),
                     (char)('퀃' ^ '큫'),
                     (char)(28055 ^ 28094),
                     (char)('蓌' ^ '蓬'),
                     (char)('閟' ^ '闛'),
                     (char)('齃' ^ '鼌'),
                     (char)(8324 ^ 8356),
                     (char)('끎' ^ '뀀'),
                     (char)('랁' ^ '럎'),
                     (char)(20706 ^ 20662),
                     (char)(13369 ^ 13425),
                     (char)(18830 ^ 18887),
                     (char)(14837 ^ 14779),
                     (char)(10701 ^ 10634)
                  }
               );
            var10000 = _str_544b87(6, -2101115138) + var9;
         } else {
            var10000 = _str_544b87(7, 1678517482);
         }

         String var4 = var10000;

         try {
            int var7;
            try (
               Connection var5 = _jvm_bridge_81();
               PreparedStatement var6 = var5.prepareStatement(var4);
            ) {
               var6.setString((65594168 ^ -65594167) + ((65594168 & -65594167) << 1), _jvm_bridge_82(var0));
               var6.setString((199512689 ^ -199512687) + ((199512689 & -199512687) << 1), var0);
               var6.setBytes((107079686 ^ -107079683) + ((107079686 & -107079683) << 1), var1);
               var6.setInt(
                  -102341441 + 102341445,
                  var2 ? (84194938 ^ -84194937) + ((84194938 & -84194937) << 1) : (176626188 ^ -176626188) + ((176626188 & -176626188) << 1)
               );
               var6.setLong(-1534915 + 1534920, System.currentTimeMillis());
               var7 = var6.executeUpdate() > 0 ? -248464321 + 248464322 : -584701548 ^ -584701548;
            }

            return (boolean)var7;
         } catch (SQLException var14) {
            throw new SqlStorageException(_str_544b87(8, -969643376) + var0, var14);
         }
      }
   }

   private static boolean _native_api_52(String var0, byte[] var1) {
      switch ((5209 * 5210 & 1) != 0 ? 943600083 : -461452414) {
         case -461452414:
            return _jvm_bridge_83(
               var0, Objects.requireNonNull(var1), (((258297360 ^ -258297360) + ((258297360 & -258297360) << 1)) != 0), ((-7611698 + 7611699) != 0)
            );
         case 943600083:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_53(String var0) {
      switch ((4122 * 4123 & 1) != 0 ? 2054398398 : 635302636) {
         case 635302636:
            _jvm_bridge_84(
               var0,
               new byte[(107994522 ^ -107994522) + ((107994522 & -107994522) << 1)],
               (((257406874 ^ -257406873) + ((257406874 & -257406873) << 1)) != 0),
               (((122600250 ^ -122600250) + ((122600250 & -122600250) << 1)) != 0)
            );
            return;
         case 2054398398:
            throw null;
         default:
            throw null;
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void _native_api_54(String var0, String var1, byte[] var2, boolean var3) {
      if ((6178 * 6179 & 1) != 0) {
         throw null;
      } else if (!var0.equals(var1)) {
         synchronized (_jvm_bridge_85()) {
            try (Connection var5 = _jvm_bridge_86()) {
               var5.setAutoCommit((((176790851 ^ -176790851) + ((176790851 & -176790851) << 1)) != 0));
               boolean var26 = false /* VF: Semaphore variable */;

               try {
                  var26 = true;
                  if (!var3) {
                     String var12 = _jvm_bridge_87() ? _str_544b87(9, -1199749219) : "";

                     try (PreparedStatement var6 = var5.prepareStatement(_str_544b87(10, 430271675) + var12)) {
                        var6.setString((123269933 ^ -123269932) + ((123269933 & -123269932) << 1), _jvm_bridge_88(var1));

                        try (ResultSet var7 = var6.executeQuery()) {
                           if (var7.next() && var7.getInt(-113958356 + 113958357) == 0) {
                              throw new SQLException(_str_544b87(11, -68259037));
                           }
                        }
                     }
                  }

                  String var40 = _str_544b87(7, 1678517482);

                  try (PreparedStatement var41 = var5.prepareStatement(var40)) {
                     var41.setString(-100516822 + 100516823, _jvm_bridge_89(var1));
                     var41.setString(1350135010 ^ 1350135008, var1);
                     var41.setBytes(1299432162 ^ 1299432161, var2);
                     var41.setInt((111629474 ^ -111629470) + ((111629474 & -111629470) << 1), (61837372 ^ -61837372) + ((61837372 & -61837372) << 1));
                     var41.setLong((264993023 ^ -264993018) + ((264993023 & -264993018) << 1), System.currentTimeMillis());
                     var41.executeUpdate();
                     var41.setString((178648952 ^ -178648951) + ((178648952 & -178648951) << 1), _jvm_bridge_90(var0));
                     var41.setString(2056228380 ^ 2056228382, var0);
                     var41.setBytes(-238676898 + 238676901, new byte[(110324025 ^ -110324025) + ((110324025 & -110324025) << 1)]);
                     var41.setInt((43395907 ^ -43395903) + ((43395907 & -43395903) << 1), (164633143 ^ -164633142) + ((164633143 & -164633142) << 1));
                     var41.setLong(-33890337 + 33890342, System.currentTimeMillis());
                     var41.executeUpdate();
                  }

                  var5.commit();
                  var26 = false;
               } catch (RuntimeException | Error | SQLException var35) {
                  try {
                     var5.rollback();
                  } catch (SQLException var28) {
                     var35.addSuppressed(var28);
                  }

                  throw var35;
               } finally {
                  if (var26) {
                     var5.setAutoCommit(((-137025099 + 137025100) != 0));
                  }
               }

               var5.setAutoCommit(((-131445700 + 131445701) != 0));
            } catch (SQLException var38) {
               throw new SqlStorageException(_str_544b87(12, 1561798088), var38);
            }
         }
      }
   }

   private static Set<String> _native_api_55(String var0) {
      if ((7960 * 7961 & 1) != 0) {
         throw null;
      } else {
         Objects.requireNonNull(var0);
         LinkedHashSet var1 = new LinkedHashSet();

         try {
            LinkedHashSet var15;
            try (
               Connection var2 = _jvm_bridge_91();
               PreparedStatement var3 = var2.prepareStatement(_str_544b87(13, 1063226067));
            ) {
               int var10001 = 1339338049 ^ 1339338048;
               String var7 = var0.replace(_str_544b87(14, -1870169497), _str_544b87(15, 1926258918))
                  .replace(_str_544b87(16, -721907560), _str_544b87(17, -1239318721))
                  .replace(_str_544b87(18, 678042771), _str_544b87(19, -1986881450));
               var3.setString(var10001, var7 + _str_544b87(16, -721907560));

               try (ResultSet var4 = var3.executeQuery()) {
                  while (var4.next()) {
                     var1.add(var4.getString((229385847 ^ -229385846) + ((229385847 & -229385846) << 1)));
                  }
               }

               var15 = var1;
            }

            return var15;
         } catch (SQLException var14) {
            throw new SqlStorageException(_str_544b87(20, 1809505757), var14);
         }
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String _native_api_56(String var0, UnaryOperator<String> var1) {
      if ((767 * 768 & 1) != 0) {
         throw null;
      } else {
         Objects.requireNonNull(var1);
         String var2 = _jvm_bridge_92(var0);
         synchronized (_jvm_bridge_93()) {
            String var47;
            try (Connection var4 = _jvm_bridge_94()) {
               var4.setAutoCommit(((220482920 ^ 220482920) != 0));
               boolean var28 = false /* VF: Semaphore variable */;

               try {
                  var28 = true;
                  String var12 = _jvm_bridge_95() ? _str_544b87(5, 547061196) : _str_544b87(21, -855395153);

                  try (PreparedStatement var5 = var4.prepareStatement(_str_544b87(6, -2101115138) + var12)) {
                     var5.setString((177210595 ^ -177210594) + ((177210595 & -177210594) << 1), var2);
                     var5.setString(-1932766863 ^ -1932766861, var0);
                     var5.setBytes((183089338 ^ -183089335) + ((183089338 & -183089335) << 1), new byte[-102837426 + 102837426]);
                     var5.setInt(1097890568 ^ 1097890572, -1797859419 ^ -1797859420);
                     var5.setLong(-1431531996 ^ -1431531999, 0L);
                     var5.executeUpdate();
                  }

                  var12 = _jvm_bridge_96() ? _str_544b87(9, -1199749219) : "";

                  String var44;
                  try (PreparedStatement var6 = var4.prepareStatement(_str_544b87(1, -1447458624) + var12)) {
                     var6.setString(-137685850 + 137685851, var2);

                     try (ResultSet var7 = var6.executeQuery()) {
                        if (!var7.next() || !var0.equals(var7.getString(-182036531 + 182036532))) {
                           throw new SQLException(_str_544b87(22, -1353984530));
                        }

                        var44 = var7.getInt(-152480972 + 152480975) != 0 ? null : new String(var7.getBytes(-202841314 + 202841316), StandardCharsets.UTF_8);
                     }
                  }

                  String var45 = var1.apply(var44);

                  try (PreparedStatement var46 = var4.prepareStatement(_str_544b87(23, 24438524))) {
                     var46.setBytes(
                        (191969209 ^ -191969208) + ((191969209 & -191969208) << 1),
                        var45 == null ? new byte[56147403 ^ 56147403] : var45.getBytes(StandardCharsets.UTF_8)
                     );
                     var46.setInt(-137220446 + 137220448, var45 == null ? -17756633 + 17756634 : (64991878 ^ -64991878) + ((64991878 & -64991878) << 1));
                     var46.setLong(-1374252427 ^ -1374252426, System.currentTimeMillis());
                     var46.setString((171921522 ^ -171921518) + ((171921522 & -171921518) << 1), var2);
                     var46.executeUpdate();
                  }

                  var4.commit();
                  var47 = var45;
                  var28 = false;
               } catch (RuntimeException | Error | SQLException var39) {
                  try {
                     var4.rollback();
                  } catch (SQLException var30) {
                     var39.addSuppressed(var30);
                  }

                  throw var39;
               } finally {
                  if (var28) {
                     var4.setAutoCommit((((257056875 ^ -257056874) + ((257056875 & -257056874) << 1)) != 0));
                  }
               }

               var4.setAutoCommit((((76377792 ^ -76377791) + ((76377792 & -76377791) << 1)) != 0));
            } catch (SQLException var42) {
               throw new SqlStorageException(_str_544b87(24, -490926157) + var0, var42);
            }

            return var47;
         }
      }
   }

   private static String _native_api_57(File var0) {
      switch ((93 * 94 & 1) != 0 ? 1960286913 : -644190314) {
         case -644190314:
            Path var1 = _jvm_bridge_98(_jvm_bridge_97());
            Path var2 = var0.toPath().toAbsolutePath().normalize();
            switch (!var2.startsWith(var1) ? -1080136370 : -2019735408) {
               case -2019735408:
                  String var3 = var1.relativize(var2)
                     .toString()
                     .replace(
                        (char)((18408295 ^ -18408203) + ((18408295 & -18408203) << 1)), (char)((230935587 ^ -230935540) + ((230935587 & -230935540) << 1))
                     );
                  return _str_544b87(25, 1155937197) + var3;
               case -1080136370:
                  throw new IllegalArgumentException(
                     new String(
                        new char[]{
                           (char)('\ud81d' ^ '\ud859'),
                           (char)('\udf55' ^ '\udf34'),
                           (char)(18241 ^ 18229),
                           (char)('턽' ^ '템'),
                           (char)('ꅌ' ^ 'ꅬ'),
                           (char)(17370 ^ 17342),
                           (char)(6363 ^ 6324),
                           (char)('鳖' ^ '鲵'),
                           (char)('谪' ^ '豟'),
                           (char)(13438 ^ 13331),
                           (char)(8704 ^ 8805),
                           (char)(8031 ^ 7985),
                           (char)('\uea39' ^ '\uea4d'),
                           (char)(17217 ^ 17249),
                           (char)('뺽' ^ '뻐'),
                           (char)(20359 ^ 20466),
                           (char)('\ueeb5' ^ '\ueec6'),
                           (char)(20995 ^ 21111),
                           (char)('됓' ^ '됳'),
                           (char)('쎄' ^ '쏷'),
                           (char)(20228 ^ 20336),
                           (char)(5278 ^ 5375),
                           (char)('ꈆ' ^ 'ꉿ'),
                           (char)('쎡' ^ '쎁'),
                           (char)(29019 ^ 28978),
                           (char)('鷪' ^ '鶄'),
                           (char)(24404 ^ 24359),
                           (char)(5473 ^ 5384),
                           (char)(30565 ^ 30465),
                           (char)(9302 ^ 9267),
                           (char)(32510 ^ 32478),
                           (char)(29520 ^ 29472),
                           (char)('ꪾ' ^ '\uaad2'),
                           (char)('腉' ^ '脼'),
                           (char)('\uefe1' ^ '\uef86'),
                           (char)(22992 ^ 22969),
                           (char)('\ue3f4' ^ '\ue39a'),
                           (char)(5721 ^ 5753),
                           (char)('놉' ^ '뇯'),
                           (char)('臬' ^ '膃'),
                           (char)('览' ^ '覤'),
                           (char)('쀺' ^ '쁞'),
                           (char)('蘹' ^ '虜'),
                           (char)('貳' ^ '賁')
                        }
                     )
                  );
               default:
                  throw null;
            }
         case 1960286913:
            throw null;
         default:
            throw null;
      }
   }

   private static boolean _native_api_58(File var0) {
      switch ((2436 * 2437 & 1) != 0 ? 977143499 : 281883728) {
         case 281883728:
            Boolean var1 = _jvm_bridge_100(_jvm_bridge_99(var0));

            return ((switch (var1 != null ? 686539686 : 839503128) {
               case 686539686 -> {
                  yield var1;
                  switch (45010267) {
                     case 45010267:
                     default:
                        throw null;
                  }
               }
               case 839503128 -> {
                  switch (_jvm_bridge_102(_jvm_bridge_101()) ? -1034071330 : -713516600) {
                     case -1034071330:
                        switch (var0.isFile() ? 983992499 : 251288648) {
                           case 251288648:
                              break;
                           case 983992499:
                              yield 825678096 ^ 825678097;
                              switch (1691263400) {
                                 case 1691263400:
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case -713516600:
                        yield 2061067432 ^ 2061067432;
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }) != 0);
         case 977143499:
            throw null;
         default:
            throw null;
      }
   }

   private static byte[] _native_api_59(File var0) {
      switch ((4552 * 4553 & 1) != 0 ? -1353155001 : 1344197934) {
         case -1353155001:
            throw null;
         case 1344197934:
            String var1 = _jvm_bridge_103(var0);
            byte[] var2 = _jvm_bridge_104(var1);
            switch (var2 == null ? -1968779392 : 546403710) {
               case -1968779392:
                  switch (_jvm_bridge_105(var1) == null ? 1010351760 : -2013091812) {
                     case -2013091812:
                        break;
                     case 1010351760:
                        switch (_jvm_bridge_107(_jvm_bridge_106()) ? -1769453106 : -749538032) {
                           case -1769453106:
                              switch (var0.isFile() ? 226930072 : 964102599) {
                                 case 226930072:
                                    var2 = Files.readAllBytes(var0.toPath());
                                    _jvm_bridge_108(var1, var2);
                                    var2 = _jvm_bridge_109(var1);
                                    return var2;
                                 case 964102599:
                                    return var2;
                                 default:
                                    throw null;
                              }
                           case -749538032:
                              return var2;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 546403710:
                  return var2;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static String _native_api_60(File var0) {
      switch ((9108 * 9109 & 1) != 0 ? -611897359 : -1423222179) {
         case -1423222179:
            byte[] var1 = _jvm_bridge_110(var0);

            return switch (var1 == null ? 152166471 : -103015751) {
               case -103015751 -> new String(var1, StandardCharsets.UTF_8);
               case 152166471 -> {
                  yield null;
                  switch (-1636708947) {
                     case -1636708947:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
         case -611897359:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_61(File var0, byte[] var1) {
      switch ((6662 * 6663 & 1) != 0 ? -1984761096 : 255497703) {
         case -1984761096:
            throw null;
         case 255497703:
            _jvm_bridge_112(_jvm_bridge_111(var0), var1);
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_62(File var0, String var1) {
      switch ((6628 * 6629 & 1) != 0 ? 601125970 : -1620827458) {
         case -1620827458:
            _jvm_bridge_114(_jvm_bridge_113(var0), var1);
            return;
         case 601125970:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_63(File var0, String var1) {
      switch ((2105 * 2106 & 1) != 0 ? -722720474 : 1605936015) {
         case -722720474:
            throw null;
         case 1605936015:
            _jvm_bridge_115(var0);
            _jvm_bridge_118(_jvm_bridge_116(var0), _jvm_bridge_117(var1));
            return;
         default:
            throw null;
      }
   }

   private static String _native_api_64(String var0, String var1) {
      switch ((7784 * 7785 & 1) != 0 ? 1619742813 : -141096616) {
         case -141096616:
            String var2 = Objects.toString(var1, "");
            return var2 + var0;
         case 1619742813:
            throw null;
         default:
            throw null;
      }
   }

   private static UnaryOperator _jvm_bridge_65(String var0) {
      return var1 -> _native_api_64(var0, var1);
   }

   private static Connection _jvm_bridge_66(String var0) {
      return SqlStorage.open(var0);
   }

   private static boolean _jvm_bridge_67() {
      return _f_808822();
   }

   private static Object _jvm_bridge_68() {
      return _f_46e713();
   }

   private static boolean _jvm_bridge_69() {
      return _f_60b2e7();
   }

   private static byte[] _jvm_bridge_70(String var0) {
      return readBytes(var0);
   }

   private static Connection _jvm_bridge_71() {
      return connection();
   }

   private static String _jvm_bridge_72(String var0) {
      return hash(var0);
   }

   private static Connection _jvm_bridge_73() {
      return connection();
   }

   private static String _jvm_bridge_74(String var0) {
      return hash(var0);
   }

   private static Boolean _jvm_bridge_75(String var0) {
      return state(var0);
   }

   private static Boolean _jvm_bridge_76(String var0) {
      return state(var0);
   }

   private static void _jvm_bridge_77(String var0) {
      delete(var0);
   }

   private static void _jvm_bridge_78(String var0, byte[] var1) {
      writeBytes(var0, var1);
   }

   private static boolean _jvm_bridge_79(String var0, byte[] var1, boolean var2, boolean var3) {
      return writeRecord(var0, var1, var2, var3);
   }

   private static boolean _jvm_bridge_80() {
      return SqlStorage.mysql();
   }

   private static Connection _jvm_bridge_81() {
      return connection();
   }

   private static String _jvm_bridge_82(String var0) {
      return hash(var0);
   }

   private static boolean _jvm_bridge_83(String var0, byte[] var1, boolean var2, boolean var3) {
      return writeRecord(var0, var1, var2, var3);
   }

   private static boolean _jvm_bridge_84(String var0, byte[] var1, boolean var2, boolean var3) {
      return writeRecord(var0, var1, var2, var3);
   }

   private static Object _jvm_bridge_85() {
      return _f_57b5a0();
   }

   private static Connection _jvm_bridge_86() {
      return connection();
   }

   private static boolean _jvm_bridge_87() {
      return SqlStorage.mysql();
   }

   private static String _jvm_bridge_88(String var0) {
      return hash(var0);
   }

   private static String _jvm_bridge_89(String var0) {
      return hash(var0);
   }

   private static String _jvm_bridge_90(String var0) {
      return hash(var0);
   }

   private static Connection _jvm_bridge_91() {
      return connection();
   }

   private static String _jvm_bridge_92(String var0) {
      return hash(var0);
   }

   private static Object _jvm_bridge_93() {
      return _f_bc6aa();
   }

   private static Connection _jvm_bridge_94() {
      return connection();
   }

   private static boolean _jvm_bridge_95() {
      return SqlStorage.mysql();
   }

   private static boolean _jvm_bridge_96() {
      return SqlStorage.mysql();
   }

   private static SqlSettings _jvm_bridge_97() {
      return SqlStorage.settings();
   }

   private static Path _jvm_bridge_98(SqlSettings var0) {
      return var0.root();
   }

   private static String _jvm_bridge_99(File var0) {
      return key(var0);
   }

   private static Boolean _jvm_bridge_100(String var0) {
      return state(var0);
   }

   private static SqlSettings _jvm_bridge_101() {
      return SqlStorage.settings();
   }

   private static boolean _jvm_bridge_102(SqlSettings var0) {
      return var0.importLegacy();
   }

   private static String _jvm_bridge_103(File var0) {
      return key(var0);
   }

   private static byte[] _jvm_bridge_104(String var0) {
      return readBytes(var0);
   }

   private static Boolean _jvm_bridge_105(String var0) {
      return state(var0);
   }

   private static SqlSettings _jvm_bridge_106() {
      return SqlStorage.settings();
   }

   private static boolean _jvm_bridge_107(SqlSettings var0) {
      return var0.importLegacy();
   }

   private static boolean _jvm_bridge_108(String var0, byte[] var1) {
      return importBytes(var0, var1);
   }

   private static byte[] _jvm_bridge_109(String var0) {
      return readBytes(var0);
   }

   private static byte[] _jvm_bridge_110(File var0) {
      return readFile(var0);
   }

   private static String _jvm_bridge_111(File var0) {
      return key(var0);
   }

   private static void _jvm_bridge_112(String var0, byte[] var1) {
      writeBytes(var0, var1);
   }

   private static String _jvm_bridge_113(File var0) {
      return key(var0);
   }

   private static void _jvm_bridge_114(String var0, String var1) {
      write(var0, var1);
   }

   private static byte[] _jvm_bridge_115(File var0) {
      return readFile(var0);
   }

   private static String _jvm_bridge_116(File var0) {
      return key(var0);
   }

   private static UnaryOperator _jvm_bridge_117(String var0) {
      return _lambda_bridge_26(var0);
   }

   private static String _jvm_bridge_118(String var0, UnaryOperator var1) {
      return update(var0, var1);
   }
}
