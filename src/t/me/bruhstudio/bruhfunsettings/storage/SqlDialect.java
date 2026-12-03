package t.me.bruhstudio.bruhfunsettings.storage;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.HexFormat;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class SqlDialect {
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
   private final boolean mysql;
   private final String prefix;
   private final Map<String, Set<String>> textColumns = new ConcurrentHashMap<>();
   private static final Pattern TABLE = Pattern.compile(_str_b51920(50, -1986303713));
   private static final Pattern INDEX_IF_NOT_EXISTS_PARSE = Pattern.compile(_str_b51920(51, -364743342));
   private static final Pattern MYSQL_DUPLICATE_UPDATE = Pattern.compile(_str_b51920(52, 1275844607));
   private static final Pattern CREATE_INDEX_COLUMNS = Pattern.compile(_str_b51920(53, -1372353452));
   private static final Pattern UPDATE_TABLE = Pattern.compile(_str_b51920(54, 821916669));
   private static final Pattern SQLITE_CONFLICT_UPDATE = Pattern.compile(_str_b51920(55, -1834694648));
   private static final Pattern QUOTED_IDENTIFIER = Pattern.compile(_str_b51920(56, -210888037));
   private static final Pattern SQL_STRING_LITERAL = Pattern.compile(_str_b51920(57, 1427467565));
   private static final Pattern PRAGMA_TABLE_INFO = Pattern.compile(_str_b51920(58, -1210104394));
   private static final Pattern CREATE_TABLE_NAME = Pattern.compile(_str_b51920(59, 428254116));
   private static final Pattern INDEXED_COLUMN_NAMES = Pattern.compile(_str_b51920(60, 2052072976));
   private static final Pattern CREATE_INDEX_IF_NOT_EXISTS = Pattern.compile(_str_b51920(61, -596147123));
   private static final Pattern PRAGMA_TABLE_INFO_PREFIX = Pattern.compile(_str_b51920(62, 1042373650));
   private static final Pattern NOW_FUNCTION = Pattern.compile(_str_b51920(63, -2132119853));
   private static final Pattern FOR_UPDATE_SUFFIX = Pattern.compile(_str_b51920(64, -493754045));
   private static final Pattern LAST_INSERT_ID_FUNCTION = Pattern.compile(_str_b51920(65, 1130024212));
   private static final Pattern VALUES_COLUMN_FUNCTION = Pattern.compile(_str_b51920(66, -1526575394));
   private static final Pattern INSERT_IGNORE = Pattern.compile(_str_b51920(67, 130823390));
   private static final Pattern NOCASE_COLLATION = Pattern.compile(_str_b51920(68, 1777606698));
   private static final Pattern INDEX_IF_NOT_EXISTS_CLAUSE = Pattern.compile(_str_b51920(69, -876781956));
   private static final Pattern CREATE_INDEX = Pattern.compile(_str_b51920(70, 744841527));
   private static final Pattern BEGIN_IMMEDIATE = Pattern.compile(_str_b51920(71, -1909567695));
   private static final Pattern LAST_INSERT_ROWID_FUNCTION = Pattern.compile(_str_b51920(72, 282463168));
   private static final Pattern CONFLICT_SUFFIX = Pattern.compile(_str_b51920(73, 1922996116));
   private static final Pattern CONFLICT_DO_NOTHING = Pattern.compile(_str_b51920(74, -750382058));
   private static final Pattern EXCLUDED_COLUMN = Pattern.compile(_str_b51920(75, 890241048));
   private static final Pattern INSERT_OR_IGNORE = Pattern.compile(_str_b51920(76, -1757950265));
   private static final Pattern MYSQL_TABLE_OPTIONS = Pattern.compile(_str_b51920(77, -102681513));
   private static final Pattern UNSIGNED_TYPE = Pattern.compile(_str_b51920(78, 1537806151));
   private static final Pattern MYSQL_TEXT_OR_JSON_TYPE = Pattern.compile(_str_b51920(79, -1135481868));
   private static final Pattern MYSQL_BINARY_TYPE = Pattern.compile(_str_b51920(80, 504969427));
   private static final Pattern AUTO_INCREMENT_KEYWORD = Pattern.compile(_str_b51920(81, 1623392045));
   private static final Pattern MYSQL_UNIQUE_KEY = Pattern.compile(_str_b51920(82, -1031021074));
   private static final Pattern MYSQL_INDEX_DECLARATION = Pattern.compile(_str_b51920(83, 615747663));
   private static final Pattern CURRENT_TIMESTAMP_PRECISION = Pattern.compile(_str_b51920(84, -2055397354));
   private static final Pattern MYSQL_ON_UPDATE_TIMESTAMP = Pattern.compile(_str_b51920(85, -417009124));
   private static final Pattern INTEGER_TYPE = Pattern.compile(_str_b51920(86, 1240342562));
   private static final Pattern TEXT_DEFAULT_LITERAL = Pattern.compile(_str_b51920(87, -1416212006));
   private static final Pattern BLOB_TYPE = Pattern.compile(_str_b51920(88, 207604501));
   private static final Pattern LONG_TEXT_TYPE = Pattern.compile(_str_b51920(89, 1845969159));
   private static final Pattern CONTAINS_TEXT_TYPE = Pattern.compile(_str_b51920(90, -254755054));
   private static final Pattern INTEGER_COLUMN_TYPE = Pattern.compile(_str_b51920(91, 1391966163));
   private static final Pattern AUTOINCREMENT_KEYWORD = Pattern.compile(_str_b51920(92, -1264479379));
   private static final Pattern TABLE_CONSTRAINT = Pattern.compile(_str_b51920(93, 359146060));
   private static final Pattern WHITESPACE = Pattern.compile(_str_b51920(94, 1997683795));
   private static final Pattern AUTO_INCREMENT_COLUMN = Pattern.compile(_str_b51920(95, -640049375));
   private static final Pattern KEY_CONSTRAINT = Pattern.compile(_str_b51920(96, 998448219));
   private static final Pattern INDEXED_COLUMN = Pattern.compile(_str_b51920(97, -1672809981));
   private static final Pattern INDEX_COLUMN_LENGTH_SUFFIX = Pattern.compile(_str_b51920(98, -25942881));
   private static final Pattern COMMA = Pattern.compile(_str_b51920(21, -1782289389));
   private static final Pattern CREATE_TABLE = Pattern.compile(_str_b51920(99, 1077682267));
   private static final Pattern INSERT_PREFIX = Pattern.compile(_str_b51920(100, -1562046344));
   private static final Pattern INSERT_OR_REPLACE = Pattern.compile(_str_b51920(101, 78418254));
   private static final int MAX_CACHED_SQL = 256;
   private static final int MAX_CACHED_CHARACTERS = 65536;
   private static final int MAX_CACHEABLE_SQL_LENGTH = 8192;
   private final LinkedHashMap<String, String> sqlCache = new LinkedHashMap<>(32, 0.75F, true);
   private int cachedCharacters;
   private static String[] _c_ed429e = new String[108];
   private static byte[][] _b_68d8f9 = new byte[108][];

   public String sql(String var1) {
      return this._native_api_104(var1);
   }

   private static boolean cacheable(String var0) {
      return _native_api_105(var0);
   }

   private static boolean startsKeyword(String var0, int var1, String var2) {
      return _native_api_106(var0, var1, var2);
   }

   public SqlDialect(boolean var1, String var2) {
      this.mysql = var1;
      this.prefix = var1 ? var2 : "";
   }

   public boolean mysql() {
      return this._native_api_107();
   }

   public String table(String var1) {
      return this._native_api_108(var1);
   }

   static List<String> split(String var0) {
      return _native_api_109(var0);
   }

   String create(String var1) {
      return this._native_api_110(var1);
   }

   private String translate(String var1) {
      return this._native_api_111(var1);
   }

   boolean ignore(String var1) {
      return this._native_api_112(var1);
   }

   boolean indexExists(Connection var1, String var2) throws SQLException {
      return this._native_api_113(var1, var2);
   }

   public Connection wrap(Connection var1) {
      return this._native_api_114(var1);
   }

   Object metadata(DatabaseMetaData var1) {
      return this._native_api_115(var1);
   }

   Object statement(Statement var1, Connection var2, String var3) {
      return this._native_api_116(var1, var2, var3);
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
      _str_chunk_9();
      _str_chunk_10();
      _str_chunk_11();
      _sec_e95498();
   }

   private static Function _lambda_bridge_24(List var0) {
      return _jvm_bridge_126(var0);
   }

   private static Function _lambda_bridge_25() {
      return _jvm_bridge_127();
   }

   private static Function _lambda_bridge_26(SqlDialect var0) {
      return _jvm_bridge_128(var0);
   }

   private static Function _lambda_bridge_27(SqlDialect var0) {
      return _jvm_bridge_129(var0);
   }

   private static Function _lambda_bridge_28(SqlDialect var0) {
      return _jvm_bridge_130(var0);
   }

   private static InvocationHandler _lambda_bridge_29(SqlDialect var0, Connection var1) {
      switch ((5425 * 5426 & 1) != 0 ? -1739179581 : -2004145853) {
         case -2004145853:
            return _jvm_bridge_131(var0, var1);
         case -1739179581:
            throw null;
         default:
            throw null;
      }
   }

   private static InvocationHandler _lambda_bridge_30(SqlDialect var0, DatabaseMetaData var1) {
      switch ((9756 * 9757 & 1) != 0 ? 2105722796 : 1636598164) {
         case 1636598164:
            return _jvm_bridge_132(var0, var1);
         case 2105722796:
            throw null;
         default:
            throw null;
      }
   }

   private static InvocationHandler _lambda_bridge_31(SqlDialect var0, String var1, Connection var2, Statement var3) {
      switch ((467 * 468 & 1) != 0 ? 1735977859 : 1019057422) {
         case 1019057422:
            return _jvm_bridge_133(var0, var1, var2, var3);
         case 1735977859:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_32(Set var0) {
      return _jvm_bridge_134(var0);
   }

   private static void _sec_e95498() {
   }

   private static Pattern _f_9a4f34() {
      return CREATE_TABLE;
   }

   private static Pattern _f_82b6c4() {
      return INDEXED_COLUMN_NAMES;
   }

   private static Pattern _f_2bb9d1() {
      return COMMA;
   }

   private static Pattern _f_ca4d2e() {
      return INDEX_COLUMN_LENGTH_SUFFIX;
   }

   private static Pattern _f_b60e09() {
      return INDEXED_COLUMN;
   }

   private static Pattern _f_f88b65() {
      return KEY_CONSTRAINT;
   }

   private static Pattern _f_a84b5e() {
      return WHITESPACE;
   }

   private static Pattern _f_f728f1() {
      return AUTO_INCREMENT_COLUMN;
   }

   private static Pattern _f_4895f() {
      return WHITESPACE;
   }

   private static Pattern _f_6316cb() {
      return WHITESPACE;
   }

   private static Pattern _f_74f5f9() {
      return TABLE_CONSTRAINT;
   }

   private static Pattern _f_56d375() {
      return AUTOINCREMENT_KEYWORD;
   }

   private static Pattern _f_d55ac1() {
      return INTEGER_COLUMN_TYPE;
   }

   private static Pattern _f_8e4d41() {
      return CONTAINS_TEXT_TYPE;
   }

   private static Pattern _f_54fd52() {
      return LONG_TEXT_TYPE;
   }

   private static Pattern _f_97422d() {
      return BLOB_TYPE;
   }

   private static Pattern _f_1d184f() {
      return TEXT_DEFAULT_LITERAL;
   }

   private static Pattern _f_c4993a() {
      return INTEGER_TYPE;
   }

   private static Pattern _f_e39d87() {
      return MYSQL_ON_UPDATE_TIMESTAMP;
   }

   private static Pattern _f_170ce7() {
      return CURRENT_TIMESTAMP_PRECISION;
   }

   private static Pattern _f_9d0aca() {
      return MYSQL_INDEX_DECLARATION;
   }

   private static Pattern _f_e21f27() {
      return MYSQL_UNIQUE_KEY;
   }

   private static Pattern _f_cf2aad() {
      return AUTO_INCREMENT_KEYWORD;
   }

   private static Pattern _f_6dedd4() {
      return MYSQL_BINARY_TYPE;
   }

   private static Pattern _f_5d968f() {
      return MYSQL_TEXT_OR_JSON_TYPE;
   }

   private static Pattern _f_c38af8() {
      return UNSIGNED_TYPE;
   }

   private static Pattern _f_3d4745() {
      return CREATE_TABLE_NAME;
   }

   private static Pattern _f_558985() {
      return MYSQL_TABLE_OPTIONS;
   }

   private static Pattern _f_92a215() {
      return PRAGMA_TABLE_INFO;
   }

   private static Pattern _f_2b1266() {
      return SQL_STRING_LITERAL;
   }

   private static Pattern _f_596ec3() {
      return QUOTED_IDENTIFIER;
   }

   private static Pattern _f_6f50db() {
      return INSERT_OR_IGNORE;
   }

   private static Pattern _f_9feb90() {
      return INSERT_OR_REPLACE;
   }

   private static Pattern _f_d065d2() {
      return SQLITE_CONFLICT_UPDATE;
   }

   private static Pattern _f_e96e07() {
      return EXCLUDED_COLUMN;
   }

   private static Pattern _f_fcbde8() {
      return CONFLICT_DO_NOTHING;
   }

   private static Pattern _f_fddbdc() {
      return CONFLICT_SUFFIX;
   }

   private static Pattern _f_5cbaf7() {
      return INSERT_PREFIX;
   }

   private static Pattern _f_40b846() {
      return LAST_INSERT_ROWID_FUNCTION;
   }

   private static Pattern _f_cd18ef() {
      return BEGIN_IMMEDIATE;
   }

   private static Pattern _f_387066() {
      return TABLE;
   }

   private static Pattern _f_83a8ca() {
      return UPDATE_TABLE;
   }

   private static Pattern _f_4fc4c0() {
      return CREATE_INDEX;
   }

   private static Pattern _f_7ce85e() {
      return INDEX_IF_NOT_EXISTS_CLAUSE;
   }

   private static Pattern _f_e82c2e() {
      return CREATE_INDEX_COLUMNS;
   }

   private static Pattern _f_9d2048() {
      return NOCASE_COLLATION;
   }

   private static Pattern _f_c6df52() {
      return INSERT_IGNORE;
   }

   private static Pattern _f_95eaf3() {
      return MYSQL_DUPLICATE_UPDATE;
   }

   private static Pattern _f_e33feb() {
      return VALUES_COLUMN_FUNCTION;
   }

   private static Pattern _f_3520e8() {
      return LAST_INSERT_ID_FUNCTION;
   }

   private static Pattern _f_95c5f7() {
      return FOR_UPDATE_SUFFIX;
   }

   private static Pattern _f_fcbbca() {
      return NOW_FUNCTION;
   }

   private static Pattern _f_e73a87() {
      return PRAGMA_TABLE_INFO_PREFIX;
   }

   private static Pattern _f_64abb5() {
      return CREATE_INDEX_IF_NOT_EXISTS;
   }

   private static Pattern _f_d4b261() {
      return INDEX_IF_NOT_EXISTS_PARSE;
   }

   private static String _str_b51920(int var0, int var1) {
      String var2 = _c_ed429e[var0];
      switch (var2 != null ? -1586399446 : -1688619440) {
         case -1688619440:
            byte[] var3 = _b_68d8f9[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               113, 113, 75, 85, 60, 45, -4, -119, -48, 31, 112, 20, 83, 55, -66, -17, 86, -96, -79, 23, 34, 40, -29, -92, -109, -55, -35, 123, 19, -6, -57, 9
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1566658429 : 23746920) {
                  case -1566658429:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-518650456) {
                        case -518650456:
                           continue;
                        default:
                           throw null;
                     }
                  case 23746920:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_ed429e[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case -1586399446:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_68d8f9[0] = new byte[]{40, 94, 98, 85, 126, 1, -46, -110, -119, 49, 81, 36, 16, 21, -103, -27, 11, -128};
      _b_68d8f9[1] = new byte[]{106, -44, 65, -62, 56, -97, -23, 25, -43, -68, 109, -70, 75, -108, -82, 123, 80, 1};
      _b_68d8f9[2] = new byte[]{121, 99, 26, 119, 53};
      _b_68d8f9[3] = new byte[]{120, -1, -29, -51, 84, -34, 35};
      _b_68d8f9[4] = new byte[]{29};
      _b_68d8f9[5] = new byte[]{79};
      _b_68d8f9[6] = new byte[]{-15};
      _b_68d8f9[7] = new byte[]{59, -38, -44, 38, 104, -102, 121, -10, -119, -92, -10, 109, 22, -99};
      _b_68d8f9[8] = new byte[]{91, 39, -4, -126, 117, 3, 71, 67};
      _b_68d8f9[9] = new byte[]{-100, 7, -92, -10, -49, 91, 19, 65, 90, 17, -4, -35};
      _b_68d8f9[10] = new byte[]{-118, -44, 96, 83, -33, -126, -63, -100};
      _b_68d8f9[11] = new byte[]{-27, -58, 40, -79, -90, -103, -98, 104};
      _b_68d8f9[12] = new byte[]{-31, -3, -37, 17, -67, -88, 126, -84, 44, -14, -105, 56};
      _b_68d8f9[13] = new byte[]{116, -13, -110, 123, 53, -78};
      _b_68d8f9[14] = new byte[]{92, -15, 94, -49, 23, -74, -17, 30, -22, -125, 122, -103, 110, -74, -72, 106, 104};
   }

   private static void _str_chunk_1() {
      _b_68d8f9[15] = new byte[]{
         68, 76, 50, 12, 8, 127, -66, -22, -128, 92, 50, 103, 18, 70, -123, -114, 14, -5, -3, 78, 21, 118, -37, -46, -3, -31, -106, 49, 44, -91, -24
      };
      _b_68d8f9[16] = new byte[]{69, 118, 80, -124, 108, 22, -74, 47, -29, 81};
      _b_68d8f9[17] = new byte[]{100, -90, -30, -22, 41, -15, 60, 79};
      _b_68d8f9[18] = new byte[]{
         79, 107, -81, 113, 103, 57, 19, -85, -18, 28, -120, 45, 0, 37, 70, -58, 104, -72, 94, 62, 28, 58, 28, -128, -62, -45, 57, 72, 95, -20, 32, 60, 33, 118
      };
      _b_68d8f9[19] = new byte[]{-120, -22, 85, -58};
      _b_68d8f9[20] = new byte[]{-128, -121, 9, 50};
      _b_68d8f9[21] = new byte[]{78};
      _b_68d8f9[22] = new byte[]{15};
   }

   private static void _str_chunk_2() {
      _b_68d8f9[23] = new byte[]{
         -105,
         -52,
         -77,
         73,
         -54,
         -127,
         104,
         -97,
         55,
         -93,
         -115,
         3,
         -89,
         -125,
         85,
         -26,
         -84,
         11,
         76,
         26,
         -34,
         -97,
         25,
         -48,
         23,
         17,
         40,
         113,
         -122,
         97,
         26,
         52,
         -24,
         -54,
         -80,
         64,
         -36,
         -104,
         6,
         -113,
         43,
         -90,
         -119,
         8,
         -58,
         -114,
         89,
         -106,
         -115,
         57,
         104,
         43,
         -69,
         -109,
         24,
         -79,
         115,
         124,
         39,
         125,
         -14,
         91,
         35,
         21,
         -28,
         -56,
         -84,
         44,
         -3,
         -84,
         56,
         -75,
         73,
         -82,
         -126,
         101,
         -81,
         -100,
         85,
         -8,
         -74,
         20,
         73,
         15,
         -43,
         -100,
         18,
         -64,
         1,
         127,
         38,
         5,
         -118,
         51,
         95,
         96,
         -19,
         -87,
         -66,
         95,
         -87,
         -75,
         38,
         -65,
         17,
         -119,
         -79,
         33,
         -118,
         -81,
         38,
         -11,
         -84,
         20,
         80,
         3,
         -39,
         -113,
         19,
         -72,
         96,
         112,
         60,
         110,
         -14,
         34,
         50,
         3,
         -28,
         -19,
         -103,
         96,
         -3,
         -118,
         62,
         -79,
         9,
         -110,
         -95,
         97,
         -81,
         -119,
         34,
         -11,
         -84,
         20,
         80,
         3,
         -39,
         -113,
         28,
         -72,
         127,
         12,
         78,
         114,
         -12,
         75,
         84,
         124,
         -11,
         -91,
         -49,
         37,
         -87,
         -108,
         27,
         -16,
         21,
         -116,
         -28,
         11,
         -76,
         -128,
         71,
         -106,
         -118,
         54,
         99,
         33,
         -27,
         -67,
         54,
         -119,
         79,
         94,
         7,
         125,
         -43,
         97,
         27,
         53,
         -87,
         -24,
         -47,
         79,
         -58,
         -103,
         29,
         -99,
         43,
         -76,
         -28,
         26,
         -82,
         -118,
         88,
         -13,
         -61,
         12,
         68,
         12,
         -37,
         -107,
         8,
         -82,
         101,
         121,
         44,
         111,
         -25,
         63,
         55,
         17,
         -112,
         -56,
         -67,
         77,
         -38,
         -112,
         96,
         -7,
         69,
         -90,
         -118,
         9,
         -58,
         -101,
         75,
         -12,
         -81,
         29,
         90,
         0,
         -42,
         -99,
         18,
         -64,
         1
      };
      _b_68d8f9[24] = new byte[]{
         -37, 68, 121, -67, -11, 125, -45, 19, 31, 83, 45, -31, -116, 102, -118, 27, -102, -7, -109, -3, -32, 110, -41, 74, 87, -109, -18
      };
      _b_68d8f9[25] = new byte[]{-65, 5, 61, 5, -31, 95, -97};
      _b_68d8f9[26] = new byte[]{-90, 96, -10, 110, -16, 38, 50, -66, 9, 14, -47, 56, -120};
   }

   private static void _str_chunk_3() {
      _b_68d8f9[27] = new byte[]{66, 63, -112, -64, 28, 113, 67, 41, -111, 34, -121, -3};
      _b_68d8f9[28] = new byte[]{35, -78, 91, 84, 10, -12, -14, -28, -21, -48, 111, 97, 100, -101, -85, -117, 125, 12, -70, 102, 20, -27, -23, -64, -63};
      _b_68d8f9[29] = new byte[]{-21, 127, 16, -109, -67, 57, -44, 67, 68, 17, 55, -59, -59, 87};
      _b_68d8f9[30] = new byte[]{-113, -110, -41, -28, -47, -58, 125, 63, 39, -17, -21, -82, -88, -47, 89, 35};
      _b_68d8f9[31] = new byte[]{80, -21, -14, 64, 26, -61, 80, -100, -29, -97, -37, 18, 98, -83, 15, -25, 106};
      _b_68d8f9[32] = new byte[]{85, -46, -81, -71, 9, -32};
      _b_68d8f9[33] = new byte[]{-107, -96, 110, 19, -38, -25, -48, -93, 2, -11, 127, 38, -103, -53, -29, -70, -124, 80, -79, 126, -22, -46, -17, -15, 87, 62};
      _b_68d8f9[34] = new byte[]{-94, -101, 9, 124, -12, -35, -51, -86, 24, -101, 40, 63, -121, -36, -3, -58};
      _b_68d8f9[35] = new byte[]{-1, 23, -13, -9, -94, 87, 66, 35, 21, 37, -102, -2, -118, 13, 84};
      _b_68d8f9[36] = new byte[]{74, 49, -24, 70, 7, 109, 57, -107, -19, 82, -89, 100, 99, 118, 29, -22, 114, -22, 115, 19, 19, 6, 51, -79, -77};
      _b_68d8f9[37] = new byte[]{-16, -76, 116, -112, -114, -32, -34, 75, 88, -55, 72, -6, -52, -4, -123, 55, -33, 44, -44};
      _b_68d8f9[38] = new byte[]{67, -75, 107, 23, 29, -23, -61, -45, -23, -63, 81, 70, 114, -13};
      _b_68d8f9[39] = new byte[]{113, -105};
      _b_68d8f9[40] = new byte[]{26, -44, -37, -42, 81, -113, 116, 59, -81};
      _b_68d8f9[41] = new byte[]{2};
   }

   private static void _str_chunk_4() {
      _b_68d8f9[42] = new byte[]{3, 37, 104, -116, 70, 112, -34, 126, -85, 93};
      _b_68d8f9[43] = new byte[]{110, -78, 33, -7, 54, -30, -113, 20, -38, -64, 37, -115, 82, -30};
      _b_68d8f9[44] = new byte[]{-81, -76, -9, 66, -21, -23, 81, -81, 32, -47, -34, 37};
      _b_68d8f9[45] = new byte[]{13, 24, -81, -68, 74, 81, 3, 91, -65, 118, -124, -1, 45, 66, 93};
      _b_68d8f9[46] = new byte[]{63, -33, -122, 18, 109, -106, 42, -7, -115, -79, -83, 93, 31, -123, 116};
      _b_68d8f9[47] = new byte[]{-90, 57, 94, 96, -23, 114, -18, -125, 15, 92, 82, 24, -113, 111, -78, -30, -107};
      _b_68d8f9[48] = new byte[]{47, -89, 4, -32, 115, -5, -77, 15, -97, -41, 54};
      _b_68d8f9[49] = new byte[]{122, -55, -42, 55, 39, -124, 13, -97};
      _b_68d8f9[50] = new byte[]{
         70,
         39,
         -71,
         -11,
         11,
         24,
         5,
         40,
         -16,
         76,
         -83,
         -49,
         3,
         19,
         89,
         44,
         6,
         -128,
         100,
         -30,
         116,
         15,
         44,
         98,
         -16,
         -12,
         7,
         -80,
         64,
         -42,
         32,
         -46,
         43,
         94,
         -107,
         -114,
         102,
         10,
         36,
         69,
         -100,
         95,
         -73,
         -18,
         103,
         118,
         26,
         92,
         0,
         -113,
         118,
         -19,
         22,
         105,
         71,
         23,
         -62,
         -17,
         18,
         -82,
         127,
         -72,
         117,
         -65,
         43,
         64,
         -103,
         -113,
         119,
         23,
         59,
         115,
         -28,
         95,
         -44,
         -76,
         100,
         5,
         69,
         68,
         20,
         -10,
         3,
         -74,
         102,
         32,
         85,
         87,
         -51,
         -115,
         28,
         -83,
         81,
         -56,
         61,
         -83,
         20,
         89,
         -3,
         -122,
         19,
         105,
         94,
         95,
         -110,
         92,
         -62,
         -75,
         23,
         62,
         7,
         59,
         118,
         -32
      };
      _b_68d8f9[51] = new byte[]{
         11,
         59,
         96,
         -106,
         39,
         22,
         -6,
         38,
         -38,
         54,
         65,
         -43,
         72,
         4,
         -96,
         118,
         47,
         -101,
         -68,
         -87,
         44,
         46,
         -118,
         11,
         -103,
         -11,
         -52,
         -59,
         18,
         -45,
         -10,
         -56,
         120,
         100,
         43,
         -30,
         81,
         112,
         -30,
         20,
         -87,
         67,
         105,
         -98,
         35,
         31,
         -61,
         89,
         119,
         -2,
         -68,
         -77,
         44,
         46,
         -118,
         21,
         -95,
         -98,
         -62,
         -82,
         105,
         -45,
         -14,
         -56,
         10
      };
   }

   private static void _str_chunk_5() {
      _b_68d8f9[52] = new byte[]{
         -90,
         -103,
         41,
         48,
         -97,
         -104,
         -72,
         -117,
         115,
         -69,
         80,
         28,
         -7,
         -80,
         -7,
         -22,
         -22,
         54,
         -18,
         30,
         -127,
         -116,
         -61,
         -93,
         41,
         71,
         -118,
         68,
         -57,
         120,
         -100,
         1,
         -49,
         -14,
         5,
         69,
         -95
      };
      _b_68d8f9[53] = new byte[]{
         13,
         -62,
         17,
         -46,
         64,
         -3,
         -83,
         104,
         -54,
         -49,
         48,
         -111,
         46,
         -32,
         -19,
         99,
         95,
         19,
         -86,
         -27,
         1,
         -113,
         -7,
         81,
         -89,
         103,
         -77,
         -22,
         111,
         42,
         -121,
         -115,
         121,
         -43,
         81,
         -45,
         51,
         -1,
         -26,
         122,
         -82,
         -70,
         107,
         -26,
         46,
         -110
      };
      _b_68d8f9[54] = new byte[]{
         -92,
         61,
         -33,
         76,
         -97,
         118,
         93,
         -54,
         7,
         57,
         -35,
         96,
         -17,
         16,
         6,
         -125,
         -40,
         -8,
         101,
         15,
         -124,
         59,
         60,
         -55,
         81,
         -109,
         8,
         23,
         -103,
         -94,
         19,
         17,
         -41,
         98,
         -108,
         56,
         -2,
         119
      };
      _b_68d8f9[55] = new byte[]{
         81,
         -122,
         -122,
         -76,
         29,
         -71,
         43,
         48,
         -105,
         -103,
         -120,
         -11,
         112,
         -68,
         85,
         51,
         24,
         36,
         92,
         -58,
         126,
         -56,
         120,
         12,
         -57,
         114,
         83,
         -75,
         51,
         105,
         61,
         -78,
         36,
         -109,
         -77,
         -18,
         29,
         -38,
         4,
         104,
         -13,
         -109,
         -101,
         -38,
         40,
         -44,
         79,
         45,
         26,
         41,
         65,
         -64,
         118,
         -109,
         108,
         101,
         -34,
         85,
         37,
         -102,
         48,
         26,
         77,
         -80,
         80,
         -99
      };
      _b_68d8f9[56] = new byte[]{-56, 67, 13, -103, -99, 21, -80, 6, 16, 91, 60, -70, -31, 7, -7, 62};
      _b_68d8f9[57] = new byte[]{123, 52, 97, 58, 54, 103, -107, -128, -95, 92, 25, 26, 32, 125, -9, -26, 38, -28, -114, 101};
      _b_68d8f9[58] = new byte[]{
         -17,
         11,
         -3,
         -111,
         -93,
         54,
         115,
         108,
         39,
         29,
         -30,
         -30,
         -71,
         1,
         74,
         44,
         -127,
         -121,
         2,
         -59,
         -53,
         4,
         82,
         117,
         74,
         -48,
         113,
         -26,
         -7,
         -105,
         68,
         -51,
         -19,
         111,
         -12,
         -64,
         -83,
         53,
         28,
         22,
         58,
         45,
         -124,
         -118,
         -66,
         18,
         67,
         127,
         -67,
         -38,
         50,
         -45,
         -66,
         49,
         21,
         79,
         86,
         -90,
         57,
         -13,
         -127
      };
   }

   private static void _str_chunk_6() {
      _b_68d8f9[59] = new byte[]{
         -3,
         -19,
         -92,
         101,
         -37,
         -36,
         63,
         -47,
         32,
         -7,
         -86,
         126,
         -36,
         -64,
         121,
         -76,
         -66,
         70,
         107,
         125,
         -83,
         -93,
         90,
         -121,
         126,
         44,
         7,
         17,
         -100,
         23,
         14,
         68,
         -119,
         -95,
         -26,
         9,
         -64,
         -57,
         41,
         -60,
         39,
         -32,
         -123,
         38,
         -34,
         -85,
         99,
         -106,
         -48,
         94,
         8,
         38,
         -38,
         -4,
         78,
         -108
      };
      _b_68d8f9[60] = new byte[]{
         73,
         104,
         114,
         6,
         4,
         52,
         -106,
         -93,
         -110,
         112,
         109,
         47,
         17,
         72,
         -78,
         -26,
         109,
         -51,
         -92,
         52,
         78,
         91,
         -3,
         -105,
         -46,
         -70,
         -56,
         41,
         60,
         -26,
         -53,
         0,
         74,
         28,
         94,
         118,
         112,
         120,
         -121,
         -81,
         -73,
         18,
         9,
         81,
         63,
         88,
         -96,
         -47,
         3,
         -34,
         -55,
         82,
         8,
         82,
         -64,
         -11,
         -33,
         -104,
         -90,
         40,
         60,
         -11,
         -53,
         0,
         75,
         11,
         51,
         7,
         119,
         85,
         -123,
         -82,
         -21,
         16,
         124,
         71
      };
      _b_68d8f9[61] = new byte[]{
         20,
         -54,
         85,
         -6,
         88,
         -9,
         -41,
         38,
         -73,
         -40,
         85,
         -115,
         95,
         -25,
         -116,
         111,
         104,
         15,
         -18,
         -12,
         85,
         -7,
         -38,
         49,
         -113,
         24,
         -17,
         -5,
         45,
         85,
         -103,
         -22,
         117,
         -69,
         120,
         -52,
         41,
         -11,
         -8,
         126,
         -44,
         -35,
         91,
         -69,
         53,
         -3,
         -122,
         103,
         71,
         87,
         -19,
         -114,
         55,
         -27,
         -57,
         44,
         -115,
         99,
         -128
      };
      _b_68d8f9[62] = new byte[]{
         75, 18, 3, 24, 7, 47, -127, -60, -24, 19, 3, 107, 6, 38, -34, -115, 55, -41, -28, 72, 82, 24, -89, -59, -24, -5, -102, 42, 47, -116
      };
      _b_68d8f9[63] = new byte[]{-118, 32, -56, -4, -77, 33, 88, 70, 84, 45, -23, -66, -36, 113, 8, 28, -81, -110, 114};
      _b_68d8f9[64] = new byte[]{26, -89, -77, -98, 35, -73, 70, 45, -36, -92, -67, -123, 59, -117, 127, 73, 84, 29, 101, -87, 18, -21, 86};
      _b_68d8f9[65] = new byte[]{
         77, -125, 120, 63, 116, -126, -22, -117, -105, -122, 117, 30, 9, -87, -95, -2, 22, 50, -94, 16, 106, -106, -109, -69, -81, 88, -12, 18, 91, 30
      };
   }

   private static void _str_chunk_7() {
      _b_68d8f9[66] = new byte[]{
         -121,
         0,
         32,
         -39,
         -76,
         34,
         -78,
         121,
         75,
         2,
         46,
         -62,
         -89,
         37,
         -108,
         22,
         -5,
         -60,
         -101,
         -23,
         -100,
         68,
         -68,
         62,
         100,
         -81,
         -124,
         -65,
         -32,
         -50,
         -124,
         -127,
         -11,
         96,
         20,
         -84,
         -107,
         73,
         -41,
         112,
         63,
         13,
         1,
         -101,
         -47,
         80
      };
      _b_68d8f9[67] = new byte[]{-121, 122, -18, 123, -66, 123, 121, -64, 93, 110, -18, 71, -47, 112, 89, -95, -49, -38, 50, 66, -71, 64, 77};
      _b_68d8f9[68] = new byte[]{115, 110, -42, 21, 85, 66, 68, -84, -69, 107, -63, 33, 10, 60, 4, -55, 63, -63, 22, 59};
      _b_68d8f9[69] = new byte[]{
         37, 16, -97, -73, 9, 61, 5, 7, -12, 29, -66, -12, 102, 47, 95, 87, 1, -80, 67, -120, 2, 5, 117, 42, -73, -34, 51, -28, 60, -8, 9, -23
      };
      _b_68d8f9[70] = new byte[]{
         110,
         47,
         71,
         10,
         34,
         18,
         -38,
         -9,
         -94,
         63,
         65,
         125,
         56,
         37,
         -16,
         -21,
         94,
         -5,
         -127,
         117,
         92,
         24,
         -45,
         -51,
         -8,
         -37,
         -109,
         126,
         27,
         -46,
         -20,
         97,
         3,
         72,
         0,
         83
      };
      _b_68d8f9[71] = new byte[]{104, 1, 12, -14, 81, 0, -112, 66, -90, 25, 16, -58, 17, 83, -39, 44, 42, -86, -37, -48, 82, 51, -120, 118, -64};
      _b_68d8f9[72] = new byte[]{
         -103,
         69,
         -12,
         108,
         -96,
         68,
         70,
         -8,
         99,
         96,
         -7,
         109,
         -3,
         79,
         13,
         -115,
         -30,
         -12,
         21,
         104,
         -107,
         74,
         81,
         -24,
         32,
         -24,
         87,
         67,
         -113,
         -126,
         59,
         69,
         -104
      };
      _b_68d8f9[73] = new byte[]{-51, -39, -68, 84, -127, -26, 17, -48, 11, -58, -78, 21, -20, -29, 111, -45, -124, 123, 102, 38, -30, -111, 87, -14};
      _b_68d8f9[74] = new byte[]{
         79,
         90,
         100,
         -11,
         3,
         23,
         -112,
         6,
         -75,
         68,
         120,
         -101,
         54,
         8,
         -69,
         115,
         14,
         -14,
         -69,
         -115,
         119,
         104,
         -115,
         72,
         -65,
         -127,
         -24,
         -126,
         89,
         -58,
         -38,
         -124,
         78,
         56,
         39,
         -38,
         3,
         16,
         -123,
         6,
         -75,
         32,
         114,
         -120,
         25,
         80,
         -45,
         114,
         15,
         -32,
         -65,
         -115,
         122,
         123,
         -7,
         4,
         -81,
         -26,
         -92,
         -116
      };
   }

   private static void _str_chunk_8() {
      _b_68d8f9[75] = new byte[]{
         65, 78, 50, 73, 120, 79, -119, -60, -85, 115, 21, 69, 46, 83, -14, -12, 102, -5, -63, 0, 103, 23, -38, -71, -41, -66, -26, 103, 87, -53
      };
      _b_68d8f9[76] = new byte[]{
         -98, -128, 21, -21, -89, -127, -126, 80, 68, -108, 21, -41, -56, -118, -94, 55, -61, 50, -11, -85, -84, -95, -102, 124, 6, 66, -74, -114
      };
      _b_68d8f9[77] = new byte[]{
         14,
         122,
         -61,
         -123,
         55,
         106,
         55,
         88,
         -72,
         17,
         -44,
         -93,
         67,
         74,
         17,
         83,
         125,
         -58,
         31,
         -71,
         42,
         90,
         77,
         15,
         -119,
         -68,
         104,
         -2,
         7,
         -122,
         103,
         -94,
         117,
         0,
         -2,
         -48,
         40,
         81,
         92,
         34,
         -58,
         104,
         -59,
         -88,
         86,
         95,
         44,
         61,
         82,
         -47,
         4,
         -110,
         54,
         83,
         78,
         17,
         -123,
         -87,
         121,
         -85,
         24,
         -67,
         12,
         -51,
         25,
         25,
         -39,
         -122,
         48,
         120,
         48,
         10,
         -58,
         6,
         -53,
         -35,
         41,
         58,
         0,
         75,
         42
      };
      _b_68d8f9[78] = new byte[]{30, 65, -117, 39, 39, 64, 0, -100, -60, 89, -98, 1, 81, 124, 75, -42};
      _b_68d8f9[79] = new byte[]{
         -83, -91, 115, -64, -108, -92, -123, 10, 30, -72, 110, -26, -32, -120, -86, 11, -10, 55, -86, -8, -103, -115, -50, 91, 43, 109, -50, -18, -69, 115
      };
      _b_68d8f9[80] = new byte[]{
         -118,
         118,
         59,
         98,
         -77,
         119,
         -51,
         -88,
         57,
         106,
         44,
         78,
         -55,
         90,
         -22,
         -77,
         -55,
         -41,
         -22,
         117,
         -67,
         95,
         -76,
         -3,
         2,
         -67,
         -117,
         39,
         -68,
         -128,
         -105,
         89,
         -29,
         27,
         11,
         23,
         -100,
         63,
         -71,
         -65,
         95,
         67,
         66,
         86,
         -87,
         115,
         -15,
         -80,
         -41,
         -38,
         -31,
         71,
         -80,
         66,
         -93,
         -26,
         51,
         -37,
         -104,
         77,
         -100,
         -90,
         -11,
         75,
         -117,
         96,
         14,
         41
      };
      _b_68d8f9[81] = new byte[]{116, -79, -32, 28, 77, -80, 127, -68, -87, -81, -19, 61, 48, -117, 46, -54, 54, 26, 61, 35, 83, -75};
   }

   private static void _str_chunk_9() {
      _b_68d8f9[82] = new byte[]{
         -73,
         -109,
         -87,
         -66,
         -116,
         -91,
         57,
         2,
         111,
         -105,
         -66,
         -118,
         -50,
         -63,
         126,
         104,
         -31,
         33,
         73,
         -2,
         -105,
         -107,
         74,
         59,
         66,
         72,
         33,
         -110,
         -90,
         71,
         110,
         -106,
         -96,
         -16,
         -77,
         -67,
         -114,
         -40
      };
      _b_68d8f9[83] = new byte[]{22, -34, -111, 2, 90, -29, 103, -110, -91, -58, -115, 116, 89, -1, 113, -128, 92, 105, 43, 111, 15, -106, 122};
      _b_68d8f9[84] = new byte[]{
         79,
         110,
         95,
         -7,
         118,
         111,
         -62,
         89,
         -108,
         109,
         72,
         -33,
         17,
         72,
         -105,
         35,
         13,
         -59,
         -97,
         -58,
         117,
         69,
         -50,
         125,
         -10,
         -61,
         -4,
         -42,
         89,
         -87,
         -112,
         -48,
         3,
         123,
         106,
         -93,
         0,
         81,
         -88
      };
      _b_68d8f9[85] = new byte[]{
         69,
         -68,
         6,
         -101,
         124,
         -84,
         -13,
         33,
         -126,
         -79,
         39,
         -40,
         26,
         -107,
         -34,
         73,
         30,
         23,
         -55,
         -125,
         21,
         -103,
         -110,
         17,
         -35,
         126,
         -73,
         -56,
         80,
         92,
         -86,
         -93,
         40,
         -48,
         59,
         -13,
         109,
         -113,
         -16,
         81,
         -10,
         -79,
         39,
         -39,
         19,
         -19,
         -58,
         123,
         96,
         14,
         -15,
         -38,
         98,
         -87,
         -19,
         31,
         -90,
         18,
         -58
      };
      _b_68d8f9[86] = new byte[]{123, 110, -52, 53, 66, 111, 58, -1, -56, 118, -48, 9, 52, 80, 21, -12, 8, -55, 17, 10, 41, 84, 111};
      _b_68d8f9[87] = new byte[]{
         -125, 31, -76, -41, -94, 57, 44, 99, 95, 2, -78, -29, -6, 77, 0, 99, -92, -50, 29, -101, -33, 5, 46, 81, 110, -59, 98, -6, -18, -126
      };
      _b_68d8f9[88] = new byte[]{76, -123, 125, 112, 117, -124, -31, -55, -118, -106, 115, 122};
      _b_68d8f9[89] = new byte[]{
         94, 15, 37, 18, 103, 14, -45, -40, -19, 10, 50, 34, 0, 10, -6, -51, 30, -93, -54, 53, 106, 39, -93, -98, -47, -48, -114, 60, 72, -39
      };
      _b_68d8f9[90] = new byte[]{
         75,
         -15,
         -14,
         -42,
         7,
         -68,
         6,
         37,
         -96,
         -120,
         -97,
         -34,
         21,
         -51,
         54,
         75,
         56,
         92,
         45,
         -88,
         114,
         -21,
         127,
         27,
         -49,
         49,
         89,
         -50,
         89,
         17,
         62,
         -91,
         1,
         -32,
         -79
      };
   }

   private static void _str_chunk_10() {
      _b_68d8f9[91] = new byte[]{
         -118,
         -7,
         -43,
         46,
         -79,
         -78,
         35,
         -28,
         57,
         -56,
         -36,
         24,
         -32,
         -35,
         98,
         -35,
         -7,
         53,
         29,
         27,
         -45,
         -62,
         63,
         -44,
         60,
         37,
         75,
         4,
         -70,
         12,
         29,
         1,
         -3,
         -101,
         -32,
         112,
         -59,
         -77,
         87,
         -88,
         40,
         -127,
         -81,
         121,
         -70,
         -55,
         7,
         -23,
         -64,
         80,
         3,
         23,
         -115,
         -42,
         90,
         -94,
         105,
         34,
         72
      };
      _b_68d8f9[92] = new byte[]{52, -35, -125, -56, 13, -36, 28, 104, -23, -61, -104, -18, 125, -10, 90, 22, 126, 125, 68, -1, 45};
      _b_68d8f9[93] = new byte[]{
         21,
         108,
         74,
         51,
         89,
         81,
         -68,
         -93,
         -90,
         109,
         74,
         72,
         82,
         84,
         -124,
         -93,
         102,
         -41,
         -105,
         75,
         63,
         95,
         -50,
         -51,
         -100,
         -92,
         -5,
         61,
         11,
         -118,
         -18,
         85,
         115,
         7,
         95,
         9,
         62,
         75,
         -47,
         -60,
         -32,
         118,
         93,
         88,
         99,
         83,
         -103,
         -88,
         95,
         -53,
         -98,
         76,
         18,
         73,
         -61,
         -12,
         -100,
         -96,
         -100,
         50,
         61,
         -10,
         -123
      };
      _b_68d8f9[94] = new byte[]{126, 62, 114};
      _b_68d8f9[95] = new byte[]{
         120,
         -47,
         -5,
         -1,
         52,
         -100,
         15,
         12,
         -109,
         -88,
         -106,
         -9,
         51,
         -3,
         51,
         121,
         62,
         113,
         43,
         -100,
         70,
         -6,
         127,
         51,
         -26,
         42,
         69,
         -9,
         102,
         42,
         65,
         -103,
         30,
         -83,
         -64,
         -55,
         80,
         -9,
         107,
         4,
         -40,
         -36,
         -53,
         -29,
         88
      };
      _b_68d8f9[96] = new byte[]{
         2,
         82,
         -95,
         29,
         78,
         111,
         87,
         -115,
         -79,
         83,
         -95,
         102,
         69,
         106,
         111,
         -115,
         113,
         -23,
         124,
         101,
         40,
         97,
         37,
         -29,
         -117,
         -102,
         16,
         19,
         28,
         -76,
         5,
         123,
         100,
         57,
         -76,
         39,
         41,
         117,
         58,
         -22,
         -9,
         72,
         -74,
         118,
         33,
         119,
         95,
         -6,
         39
      };
      _b_68d8f9[97] = new byte[]{
         90,
         -68,
         104,
         -70,
         22,
         -15,
         -100,
         73,
         -79,
         -59,
         5,
         -78,
         0,
         -105,
         -67,
         62,
         20,
         0,
         -94,
         -41,
         82,
         -15,
         -30,
         125,
         -55,
         71,
         -62,
         -87,
         89,
         89,
         -40,
         -48,
         91,
         -33,
         99,
         -25,
         21
      };
      _b_68d8f9[98] = new byte[]{-78, 125, 17, -127};
   }

   private static void _str_chunk_11() {
      _b_68d8f9[99] = new byte[]{2, 110, 30, 102, 78, 83, -125, -101, -50, 126, 24, 17, 84, 100, -87, -5, 76, -62, -63, 18, 37, 106, -15, -50};
      _b_68d8f9[100] = new byte[]{33, 94, -57, -34, 26, 116, 87, 120, -19, 93, -63, -22, 88, 12};
      _b_68d8f9[101] = new byte[]{
         23, -33, -114, 120, 46, -34, 25, -61, -51, -53, -114, 68, 65, -43, 57, -92, 74, 109, 110, 56, 62, -4, 31, -20, -100, 27, 52, 35, 63
      };
      _b_68d8f9[102] = new byte[]{127, -114, 121, 85, 113, -57, -59, -123, -111, -69, 79, 21, 7, -39};
      _b_68d8f9[103] = new byte[]{10, 42, 32, -5, 95, 114, -61, 39, -85, 81, 10, -76, 52, 100, -43, 81, 99, -4, -49, -71, 91, 103, -114, 6};
      _b_68d8f9[104] = new byte[]{-60, -67, -1, 9, -54, -13, 94, -41, 56};
      _b_68d8f9[105] = new byte[]{-114, 75, -65, -69, -116, 26, 11};
      _b_68d8f9[106] = new byte[]{-91, -2, -97, -39, -4};
      _b_68d8f9[107] = new byte[]{19, -16, 95, 115, 94, -83};
   }

   private String _native_api_104(String var1) {
      if ((2753 * 2754 & 1) != 0) {
         throw null;
      } else if (!_jvm_bridge_135(var1)) {
         return _jvm_bridge_136(this, var1);
      } else {
         synchronized (this.sqlCache) {
            String var3 = this.sqlCache.get(var1);
            if (var3 != null) {
               return var3;
            }
         }

         String var11 = _jvm_bridge_137(this, var1);
         int var12 = var1.length() + var11.length();
         if (var12 <= -222140588 + 222156972) {
            synchronized (this.sqlCache) {
               String var5 = this.sqlCache.put(var1, var11);
               if (var5 != null) {
                  this.cachedCharacters = this.cachedCharacters - (var1.length() + var5.length());
               }

               this.cachedCharacters += var12;
               Iterator var6 = this.sqlCache.entrySet().iterator();

               while ((this.sqlCache.size() > -222944333 + 222944589 || this.cachedCharacters > -85547929 + 85613465) && var6.hasNext()) {
                  Entry var7 = (Entry)var6.next();
                  this.cachedCharacters = this.cachedCharacters - (((String)var7.getKey()).length() + ((String)var7.getValue()).length());
                  var6.remove();
               }
            }
         }

         return var11;
      }
   }

   private static boolean _native_api_105(String var0) {
      switch ((2189 * 2190 & 1) != 0 ? 1863863600 : -1253271266) {
         case -1253271266:
            switch (var0.length() > -48945685 + 48953877 ? 1050854853 : -981661848) {
               case -981661848:
                  int var1 = 100413247 ^ 100413247;

                  while (true) {
                     switch (var1 < var0.length() ? 294128682 : 1130551962) {
                        case 294128682:
                           switch (var0.charAt(var1) <= -147138974 + 147139006 ? -1470867704 : -1711137125) {
                              case -1711137125:
                                 break;
                              case -1470867704:
                                 var1++;
                                 switch (-2050195240) {
                                    case -2050195240:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        case 1130551962:
                           return ((switch (!_jvm_bridge_138(
                                 var0,
                                 var1,
                                 new String(
                                    new char[]{
                                       (char)(24006 ^ 23957),
                                       (char)(28462 ^ 28523),
                                       (char)(26806 ^ 26874),
                                       (char)('썮' ^ '쌫'),
                                       (char)(7201 ^ 7266),
                                       (char)(27437 ^ 27513)
                                    }
                                 )
                              )
                              ? 809273689
                              : 2082951905) {
                              case 809273689 -> {
                                 label94:
                                 switch (!_jvm_bridge_139(
                                       var0,
                                       var1,
                                       new String(
                                          new char[]{
                                             (char)(25446 ^ 25391),
                                             (char)('뀎' ^ '끀'),
                                             (char)('\ue2b7' ^ '\ue2e4'),
                                             (char)(16695 ^ 16754),
                                             (char)(13733 ^ 13815),
                                             (char)('내' ^ '냠')
                                          }
                                       )
                                    )
                                    ? 1165441157
                                    : 293727654) {
                                    case 293727654:
                                       break;
                                    case 1165441157:
                                       switch (!_jvm_bridge_140(
                                             var0,
                                             var1,
                                             new String(
                                                new char[]{
                                                   (char)('턡' ^ '텴'),
                                                   (char)(29555 ^ 29475),
                                                   (char)(32273 ^ 32341),
                                                   (char)('첖' ^ '쳗'),
                                                   (char)(22534 ^ 22610),
                                                   (char)(24474 ^ 24543)
                                                }
                                             )
                                          )
                                          ? 159232587
                                          : 1165108654) {
                                          case 159232587:
                                             switch (!_jvm_bridge_141(
                                                   var0,
                                                   var1,
                                                   new String(
                                                      new char[]{
                                                         (char)('꿪' ^ '꾮'),
                                                         (char)('즑' ^ '짔'),
                                                         (char)(9077 ^ 9017),
                                                         (char)(29674 ^ 29615),
                                                         (char)(17234 ^ 17158),
                                                         (char)('\uea69' ^ '\uea2c')
                                                      }
                                                   )
                                                )
                                                ? -1018635851
                                                : -1602141949) {
                                                case -1602141949:
                                                   break label94;
                                                case -1018635851:
                                                   switch (_jvm_bridge_142(
                                                         var0,
                                                         var1,
                                                         new String(
                                                            new char[]{
                                                               (char)('\uef00' ^ '\uef52'),
                                                               (char)(27125 ^ 27056),
                                                               (char)(10215 ^ 10167),
                                                               (char)(10349 ^ 10273),
                                                               (char)('눹' ^ '뉸'),
                                                               (char)(7136 ^ 7075),
                                                               (char)('ꙟ' ^ 'ꘚ')
                                                            }
                                                         )
                                                      )
                                                      ? -1022086687
                                                      : 330491186) {
                                                      case -1022086687:
                                                         break label94;
                                                      case 330491186:
                                                         yield 1910693692 ^ 1910693692;
                                                      default:
                                                         throw null;
                                                   }
                                                default:
                                                   throw null;
                                             }
                                          case 1165108654:
                                             break label94;
                                          default:
                                             throw null;
                                       }
                                    default:
                                       throw null;
                                 }
                              }
                              case 2082951905 -> {
                                 yield -104482672 + 104482673;
                                 switch (-1413278193) {
                                    case -1413278193:
                                    default:
                                       throw null;
                                 }
                              }
                              default -> throw null;
                           }) != 0);
                        default:
                           throw null;
                     }
                  }
               case 1050854853:
                  return (((45563907 ^ -45563907) + ((45563907 & -45563907) << 1)) != 0);
               default:
                  throw null;
            }
         case 1863863600:
            throw null;
         default:
            throw null;
      }
   }

   private static boolean _native_api_106(String var0, int var1, String var2) {
      switch ((8829 * 8830 & 1) != 0 ? 1711906658 : 473848574) {
         case 473848574:
            int var3 = var1 + var2.length();

            return ((switch (var3 < var0.length() ? -1454346911 : 1108434680) {
               case -1454346911 -> {
                  label44:
                  switch (var0.charAt(var3) <= (11526888 ^ -11526856) + ((11526888 & -11526856) << 1) ? 1274912299 : -2128619913) {
                     case -2128619913:
                        break;
                     case 1274912299:
                        switch (var0.regionMatches(
                              ((-175630463 + 175630464) != 0), var1, var2, (119598518 ^ -119598518) + ((119598518 & -119598518) << 1), var2.length()
                           )
                           ? 647803592
                           : 407894345) {
                           case 407894345:
                              break label44;
                           case 647803592:
                              yield -24893213 + 24893214;
                              switch (652520222) {
                                 case 652520222:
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
               case 1108434680 -> -207508778 + 207508778;
               default -> throw null;
            }) != 0);
         case 1711906658:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_107() {
      switch ((1119 * 1120 & 1) != 0 ? -359672177 : -876914096) {
         case -876914096:
            return this.mysql;
         case -359672177:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_108(String var1) {
      if ((491 * 492 & 1) != 0) {
         throw null;
      } else if (this.mysql
         && !this.prefix.isEmpty()
         && !var1.startsWith(this.prefix)
         && !Set.of(
               new String(
                  new char[]{
                     (char)('\udfc0' ^ '\udfb3'),
                     (char)(31019 ^ 31066),
                     (char)(24845 ^ 24929),
                     (char)('읣' ^ '윊'),
                     (char)(8601 ^ 8685),
                     (char)('돮' ^ '뎋'),
                     (char)(8797 ^ 8706),
                     (char)('닼' ^ '늑'),
                     (char)(24063 ^ 23966),
                     (char)(19155 ^ 19104),
                     (char)(6481 ^ 6437),
                     (char)('脷' ^ '腒'),
                     (char)(13490 ^ 13504)
                  }
               ),
               new String(
                  new char[]{
                     (char)('퓼' ^ '풏'),
                     (char)(27551 ^ 27630),
                     (char)(7479 ^ 7515),
                     (char)(31701 ^ 31676),
                     (char)(17359 ^ 17339),
                     (char)(22709 ^ 22736),
                     (char)(12020 ^ 11947),
                     (char)(15660 ^ 15711),
                     (char)(7421 ^ 7326),
                     (char)(8489 ^ 8513),
                     (char)(23928 ^ 23837),
                     (char)(18824 ^ 18917),
                     (char)(10032 ^ 10065)
                  }
               ),
               _str_b51920(0, 1867465008),
               _str_b51920(1, -243744661),
               _str_b51920(2, 1394764645)
            )
            .contains(var1.toLowerCase(Locale.ROOT))) {
         String var10000 = this.prefix;
         String var5 = var1.toLowerCase(Locale.ROOT);
         String var4 = var10000;
         String var2 = var4 + var5;
         if (var2.length() <= -266906460 + 266906524) {
            return var2;
         } else {
            try {
               byte[] var3 = MessageDigest.getInstance(_str_b51920(3, -1242970534)).digest(var2.getBytes(StandardCharsets.UTF_8));
               var10000 = var2.substring(-193592342 + 193592342, -1377630486 ^ -1377630523);
               var5 = HexFormat.of().formatHex(var3, -28921088 + 28921088, -1633492062 ^ -1633492054);
               var4 = var10000;
               return var4 + _str_b51920(4, 395557427) + var5;
            } catch (Exception var6) {
               throw new IllegalStateException(var6);
            }
         }
      } else {
         return var1;
      }
   }

   private static List<String> _native_api_109(String var0) {
      switch ((9604 * 9605 & 1) != 0 ? 990824005 : -1169508939) {
         case -1169508939:
            ArrayList var1 = new ArrayList();
            int var2 = (131758139 ^ -131758139) + ((131758139 & -131758139) << 1);
            int var3 = (121768364 ^ -121768364) + ((121768364 & -121768364) << 1);
            int var4 = 999222583 ^ 999222583;
            int var5 = -1191745124 ^ -1191745124;

            while (true) {
               switch (var5 < var0.length() ? 811610681 : -282528880) {
                  case -282528880:
                     var1.add(var0.substring(var3).trim());
                     return var1;
                  case 811610681:
                     char var6 = var0.charAt(var5);
                     label155:
                     switch (var4 != 0 ? 1096217489 : -441654071) {
                        case -441654071:
                           switch (var6 != (-1686666513 ^ -1686666552) ? -907281327 : -541266270) {
                              case -907281327:
                                 label148:
                                 switch (var6 != -255017535 + 255017569 ? 1226693247 : -1102976310) {
                                    case -1102976310:
                                       break;
                                    case 1226693247:
                                       switch (var6 == (202865048 ^ -202864952) + ((202865048 & -202864952) << 1) ? -470953845 : -9646764) {
                                          case -470953845:
                                             break label148;
                                          case -9646764:
                                             switch (var6 == (1600331411 ^ 1600331451) ? -466205385 : 532852158) {
                                                case -466205385:
                                                   var2++;
                                                   switch (-442399163) {
                                                      case -442399163:
                                                         break label155;
                                                      default:
                                                         throw null;
                                                   }
                                                case 532852158:
                                                   switch (var6 == (-1722267506 ^ -1722267481) ? -1220994667 : -1830761843) {
                                                      case -1830761843:
                                                         switch (var6 == (261232580 ^ -261232536) + ((261232580 & -261232536) << 1) ? 313261561 : 251992714) {
                                                            case 251992714:
                                                               break label155;
                                                            case 313261561:
                                                               switch (var2 == 0 ? -1968076894 : 1417604021) {
                                                                  case -1968076894:
                                                                     var1.add(var0.substring(var3, var5).trim());
                                                                     var3 = var5 + (2043130 ^ -2043129) + ((2043130 & -2043129) << 1);
                                                                  case 1417604021:
                                                                     break label155;
                                                                  default:
                                                                     throw null;
                                                               }
                                                            default:
                                                               throw null;
                                                         }
                                                      case -1220994667:
                                                         var2--;
                                                         switch (-1541209329) {
                                                            case -1541209329:
                                                               break label155;
                                                            default:
                                                               throw null;
                                                         }
                                                      default:
                                                         throw null;
                                                   }
                                                default:
                                                   throw null;
                                             }
                                          default:
                                             throw null;
                                       }
                                    default:
                                       throw null;
                                 }
                              case -541266270:
                                 var4 = var6;
                                 switch (1948316307) {
                                    case 1948316307:
                                       break label155;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        case 1096217489:
                           switch (var6 == var4 ? 424795721 : -525044156) {
                              case -525044156:
                                 break label155;
                              case 424795721:
                                 switch (var5 != 0 ? -371104182 : 1876294331) {
                                    case -371104182:
                                       switch (var0.charAt(var5 - (-834915539 ^ -834915540)) != (222301589 ^ 222301641) ? 93754374 : -668680994) {
                                          case -668680994:
                                             break label155;
                                          case 93754374:
                                             break;
                                          default:
                                             throw null;
                                       }
                                    case 1876294331:
                                       var4 = -1557233216 ^ -1557233216;
                                       switch (1166541890) {
                                          case 1166541890:
                                             break label155;
                                          default:
                                             throw null;
                                       }
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }

                     var5++;
                     switch (-648533502) {
                        case -648533502:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 990824005:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_110(String var1) {
      switch ((6963 * 6964 & 1) != 0 ? -1918524794 : 1345189302) {
         case -1918524794:
            throw null;
         case 1345189302:
            switch (!_jvm_bridge_143().matcher(var1.stripLeading()).matches() ? -516309411 : 905821122) {
               case -516309411:
                  return var1;
               case 905821122:
                  int var2 = var1.indexOf(-137913864 + 137913904);
                  int var3 = var1.lastIndexOf(-77549665 + 77549706);
                  switch (var2 >= 0 ? -1845128454 : 506176454) {
                     case -1845128454:
                        switch (var3 < var2 ? -1063501863 : 682548119) {
                           case -1063501863:
                              break;
                           case 682548119:
                              List var4 = _jvm_bridge_144(var1.substring(var2 + (-138781467 ^ -138781468), var3));
                              HashSet var5 = new HashSet();
                              String var6 = null;
                              Iterator var7 = var4.iterator();

                              label322:
                              while (true) {
                                 switch (var7.hasNext() ? 1719693842 : 1089449662) {
                                    case 1089449662:
                                       ArrayList var17 = new ArrayList();
                                       HashSet var18 = new HashSet();
                                       Iterator var19 = var4.iterator();

                                       while (true) {
                                          switch (var19.hasNext() ? 104872582 : 1119577686) {
                                             case 104872582:
                                                String var22 = (String)var19.next();
                                                String var31 = _jvm_bridge_153().split(var22, 776948038 ^ 776948036)[-5446083 + 5446083]
                                                   .replace(_str_b51920(5, 2019213918), "")
                                                   .replace(_str_b51920(6, -637256286), "");

                                                int var35 = switch (!_jvm_bridge_154().matcher(var22).matches() ? -1526255134 : 181342307) {
                                                   case -1526255134 -> {
                                                      yield (199474956 ^ -199474955) + ((199474956 & -199474955) << 1);
                                                      switch (-298826073) {
                                                         case -298826073:
                                                         default:
                                                            throw null;
                                                      }
                                                   }
                                                   case 181342307 -> (235393147 ^ -235393147) + ((235393147 & -235393147) << 1);
                                                   default -> throw null;
                                                };

                                                String var29;
                                                int var32 = var35;
                                                label297:
                                                switch (this.mysql ? -1330878305 : -1318269209) {
                                                   case -1330878305:
                                                      var29 = _jvm_bridge_155().matcher(var22).replaceAll(_str_b51920(7, 1020001803));
                                                      switch (var32 != 0 ? -505623522 : -479276862) {
                                                         case -505623522:
                                                            var29 = _jvm_bridge_156().matcher(var29).replaceFirst(_str_b51920(8, -1628084466));
                                                            boolean var33 = var5.contains(var31.toLowerCase(Locale.ROOT));
                                                            switch (_jvm_bridge_157().matcher(var29).matches() ? 1037612342 : 855749368) {
                                                               case 1037612342:
                                                                  Matcher var36 = _jvm_bridge_158().matcher(var29);
                                                                  String var10001 = switch (var33 ? -1007140165 : 704053734) {
                                                                     case -1007140165 -> {
                                                                        yield _str_b51920(9, -524470341);
                                                                        switch (-2025035405) {
                                                                           case -2025035405:
                                                                           default:
                                                                              throw null;
                                                                        }
                                                                     }
                                                                     case 704053734 -> _str_b51920(10, 1097198263);
                                                                     default -> throw null;
                                                                  };

                                                                  var29 = var36.replaceAll(var10001);
                                                                  switch (!var33 ? -1881130944 : 1519104199) {
                                                                     case -1881130944:
                                                                        var18.add(var31.toLowerCase(Locale.ROOT));
                                                                     case 1519104199:
                                                                        break;
                                                                     default:
                                                                        throw null;
                                                                  }
                                                               case 855749368:
                                                                  var29 = _jvm_bridge_159().matcher(var29).replaceAll(_str_b51920(11, -1557268264));
                                                                  switch (var29.contains(_str_b51920(10, 1097198263)) ? 1931277685 : 765534128) {
                                                                     case 1931277685:
                                                                        var29 = _jvm_bridge_160().matcher(var29).replaceAll(_str_b51920(12, 97962452));
                                                                     case 765534128:
                                                                        switch (var31.equals(var6) ? -1840198960 : 1124805731) {
                                                                           case -1840198960:
                                                                              var29 = _jvm_bridge_161().matcher(var29).replaceAll(_str_b51920(13, 1738459975));
                                                                           case 1124805731:
                                                                              switch (542122502) {
                                                                                 case 542122502:
                                                                                    break label297;
                                                                                 default:
                                                                                    throw null;
                                                                              }
                                                                           default:
                                                                              throw null;
                                                                        }
                                                                     default:
                                                                        throw null;
                                                                  }
                                                               default:
                                                                  throw null;
                                                            }
                                                         case -479276862:
                                                            break label297;
                                                         default:
                                                            throw null;
                                                      }
                                                   case -1318269209:
                                                      var29 = _jvm_bridge_162().matcher(var22).replaceAll("");
                                                      var29 = _jvm_bridge_163().matcher(var29).replaceAll(_str_b51920(14, -934816402));
                                                      switch (var32 == 0 ? -1026090933 : -637563240) {
                                                         case -1026090933:
                                                            switch (var6 != null ? -537844115 : 2127005597) {
                                                               case -537844115:
                                                                  String var34 = Pattern.quote(var6);
                                                                  switch (var29.matches(_str_b51920(15, 705692189) + var34 + _str_b51920(16, -1942395025))
                                                                     ? -746870260
                                                                     : -993940663) {
                                                                     case -993940663:
                                                                        break;
                                                                     case -746870260:
                                                                        switch (-1924601696) {
                                                                           case -1924601696:
                                                                              continue;
                                                                           default:
                                                                              throw null;
                                                                        }
                                                                     default:
                                                                        throw null;
                                                                  }
                                                               case 2127005597:
                                                                  break;
                                                               default:
                                                                  throw null;
                                                            }
                                                         case -637563240:
                                                            switch (_jvm_bridge_164().matcher(var29).matches() ? 1733459065 : 962788752) {
                                                               case 962788752:
                                                                  var29 = _jvm_bridge_165().matcher(var29).replaceAll(_str_b51920(17, -287270592));

                                                                  var29 = _jvm_bridge_167().matcher(switch (var32 != 0 ? -494980134 : -1001677445) {
                                                                     case -494980134 -> {
                                                                        switch (var31.equals(var6) ? -727598935 : -874463841) {
                                                                           case -874463841:
                                                                              break;
                                                                           case -727598935:
                                                                              yield var31 + _str_b51920(18, 1890210590);
                                                                              switch (-462715909) {
                                                                                 case -462715909:
                                                                                 default:
                                                                                    throw null;
                                                                              }
                                                                           default:
                                                                              throw null;
                                                                        }
                                                                     }
                                                                     case -1001677445 -> _jvm_bridge_166().matcher(var29).replaceAll("");
                                                                     default -> throw null;
                                                                  }).replaceAll(_str_b51920(19, -783165509));
                                                                  var29 = _jvm_bridge_168().matcher(var29).replaceAll(_str_b51920(20, 857387941));
                                                                  var29 = _jvm_bridge_169().matcher(var29).replaceAll("");
                                                                  break label297;
                                                               case 1733459065:
                                                                  switch (-1365423395) {
                                                                     case -1365423395:
                                                                        continue;
                                                                     default:
                                                                        throw null;
                                                                  }
                                                               default:
                                                                  throw null;
                                                            }
                                                         default:
                                                            throw null;
                                                      }
                                                   default:
                                                      throw null;
                                                }

                                                var17.add(var29);
                                                switch (844376810) {
                                                   case 844376810:
                                                      continue;
                                                   default:
                                                      throw null;
                                                }
                                             case 1119577686:
                                                switch (this.mysql ? 1921911930 : 450981433) {
                                                   case 1921911930:
                                                      Matcher var20 = _jvm_bridge_170().matcher(var1);
                                                      switch (var20.find() ? -1612405092 : 1011840311) {
                                                         case -1612405092:
                                                            this.textColumns.put(var20.group(-184937305 + 184937306).toLowerCase(Locale.ROOT), var18);
                                                         case 1011840311:
                                                            break;
                                                         default:
                                                            throw null;
                                                      }
                                                   case 450981433:
                                                      String var21 = var1.substring(var3 + (88151627 ^ -88151626) + ((88151627 & -88151626) << 1));
                                                      switch (!this.mysql ? -863703804 : -1760153026) {
                                                         case -863703804:
                                                            var21 = _jvm_bridge_171().matcher(var21).replaceAll("");
                                                         case -1760153026:
                                                            String var10000 = var1.substring(
                                                               -175817915 + 175817915, var2 + (202100952 ^ -202100951) + ((202100952 & -202100951) << 1)
                                                            );
                                                            String var15 = String.join(_str_b51920(21, -1782289389), var17);
                                                            String var14 = var10000;
                                                            return var14 + var15 + _str_b51920(22, -141842345) + var21;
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
                                    case 1719693842:
                                       String var8 = (String)var7.next();
                                       Matcher var9 = _jvm_bridge_145().matcher(var8);

                                       label319:
                                       while (true) {
                                          switch (var9.find() ? -1223267153 : 1504829423) {
                                             case -1223267153:
                                                String[] var10 = _jvm_bridge_146().split(var9.group(-229368283 + 229368284));
                                                int var11 = var10.length;
                                                int var12 = (230596215 ^ -230596215) + ((230596215 & -230596215) << 1);

                                                while (true) {
                                                   switch (var12 < var11 ? -781859026 : -2083892374) {
                                                      case -2083892374:
                                                         switch (58122063) {
                                                            case 58122063:
                                                               continue label319;
                                                            default:
                                                               throw null;
                                                         }
                                                      case -781859026:
                                                         String var13 = var10[var12];
                                                         var5.add(
                                                            _jvm_bridge_147()
                                                               .matcher(
                                                                  var13.trim().replace(_str_b51920(5, 2019213918), "").replace(_str_b51920(6, -637256286), "")
                                                               )
                                                               .replaceAll("")
                                                               .toLowerCase(Locale.ROOT)
                                                         );
                                                         var12++;
                                                         switch (76786170) {
                                                            case 76786170:
                                                               continue;
                                                            default:
                                                               throw null;
                                                         }
                                                      default:
                                                         throw null;
                                                   }
                                                }
                                             case 1504829423:
                                                switch (_jvm_bridge_148().matcher(var8).matches() ? -1464209319 : 450946264) {
                                                   case -1464209319:
                                                      switch (!_jvm_bridge_149().matcher(var8).matches() ? 1547851156 : -1465793618) {
                                                         case -1465793618:
                                                            break;
                                                         case 1547851156:
                                                            var5.add(
                                                               _jvm_bridge_150().split(var8, (247029113 ^ -247029111) + ((247029113 & -247029111) << 1))[-118586946
                                                                     + 118586946]
                                                                  .replace(_str_b51920(5, 2019213918), "")
                                                                  .replace(_str_b51920(6, -637256286), "")
                                                                  .toLowerCase(Locale.ROOT)
                                                            );
                                                            break;
                                                         default:
                                                            throw null;
                                                      }
                                                   case 450946264:
                                                      switch (_jvm_bridge_151().matcher(var8).matches() ? -1945847819 : -1148665944) {
                                                         case -1945847819:
                                                            var6 = _jvm_bridge_152().split(var8, 2136989856 ^ 2136989858)[1302299627 ^ 1302299627]
                                                               .replace(_str_b51920(5, 2019213918), "")
                                                               .replace(_str_b51920(6, -637256286), "");
                                                         case -1148665944:
                                                            switch (1738494363) {
                                                               case 1738494363:
                                                                  continue label322;
                                                               default:
                                                                  throw null;
                                                            }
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
                                    default:
                                       throw null;
                                 }
                              }
                           default:
                              throw null;
                        }
                     case 506176454:
                        return var1;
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

   private String _native_api_111(String var1) {
      switch ((5103 * 5104 & 1) != 0 ? -713841007 : -1576207720) {
         case -1576207720:
            String var2 = var1.trim();
            Matcher var3 = _jvm_bridge_172().matcher(var2);
            switch (this.mysql ? -1348412784 : 486869003) {
               case -1348412784:
                  switch (var3.matches() ? 2050952771 : -1960514408) {
                     case -1960514408:
                        break;
                     case 2050952771:
                        String var7 = _jvm_bridge_173(this, var3.group((130899047 ^ -130899046) + ((130899047 & -130899046) << 1)));
                        return _str_b51920(23, 1505032373) + var7 + _str_b51920(24, -1166207603);
                     default:
                        throw null;
                  }
               case 486869003:
                  ArrayList var4;
                  var2 = _jvm_bridge_174(this, var2);
                  var4 = new ArrayList();
                  var2 = _jvm_bridge_175().matcher(var2).replaceAll(_jvm_bridge_176(var4));
                  label85:
                  switch (this.mysql ? -525334732 : -1644266418) {
                     case -1644266418:
                        var2 = _jvm_bridge_197().matcher(var2).replaceAll(_str_b51920(34, 1813095578));
                        Matcher var22 = _jvm_bridge_198().matcher(var2);
                        switch (var22.find() ? -395196080 : 1161474675) {
                           case -395196080:
                              String var10000 = var2.substring(-1681543804 ^ -1681543804, var22.start());
                              String var8 = _jvm_bridge_199().matcher(var2.substring(var22.end())).replaceAll(_str_b51920(35, -824500501));
                              String var25 = var10000;
                              var2 = var25 + _str_b51920(36, 1350766196) + var8;
                           case 1161474675:
                              var2 = _jvm_bridge_200().matcher(var2).replaceAll(_str_b51920(37, -1320377107));
                              var2 = _jvm_bridge_201().matcher(var2).replaceAll("");
                              var2 = _jvm_bridge_202().matcher(var2).replaceAll(_str_b51920(14, -934816402));
                              break label85;
                           default:
                              throw null;
                        }
                     case -525334732:
                        var2 = _jvm_bridge_177().matcher(var2).replaceAll(_jvm_bridge_178());
                        var2 = _jvm_bridge_179()
                           .matcher(_jvm_bridge_180().matcher(var2).replaceAll(_str_b51920(25, 472265116)))
                           .replaceAll(_str_b51920(26, 2129551262));
                        Matcher var5 = _jvm_bridge_181().matcher(var2);
                        switch (var5.find() ? 2083847106 : 222072951) {
                           case 2083847106:
                              String var6 = _jvm_bridge_182()
                                 .matcher(var5.group((56423668 ^ -56423667) + ((56423668 & -56423667) << 1)))
                                 .replaceAll(_str_b51920(27, -1063841947));
                              String var24 = var2.substring(-1264117623 ^ -1264117623, var5.start());
                              var2 = var24 + _str_b51920(28, 559844466) + var6;
                           case 222072951:
                              switch (_jvm_bridge_183().matcher(var2).matches() ? 1478893359 : 782739000) {
                                 case 1478893359:
                                    var2 = _jvm_bridge_184()
                                       .matcher(_jvm_bridge_185().matcher(var2).replaceFirst(_str_b51920(29, -2096611117)))
                                       .replaceFirst("");
                                 case 782739000:
                                    var2 = _jvm_bridge_186().matcher(var2).replaceAll(_str_b51920(30, -439377230));
                                    var2 = _jvm_bridge_187().matcher(var2).replaceAll(_str_b51920(31, 1207488114));
                                    var2 = _jvm_bridge_188().matcher(var2).replaceAll(_jvm_bridge_189(this));
                                    var2 = _jvm_bridge_190().matcher(var2).replaceFirst(_jvm_bridge_191(this));
                                    switch (_jvm_bridge_192().matcher(var2).matches() ? 617259158 : -803643076) {
                                       case 617259158:
                                          var2 = _jvm_bridge_193().matcher(var2).replaceFirst(_str_b51920(32, -1449071251));
                                          var2 = _jvm_bridge_194().matcher(var2).replaceFirst(_jvm_bridge_195(this));
                                       case -803643076:
                                          var2 = _jvm_bridge_196().matcher(var2).replaceAll(_str_b51920(33, 174694055));
                                          switch (-1409010498) {
                                             case -1409010498:
                                                break label85;
                                             default:
                                                throw null;
                                          }
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }

                  int var23 = -202384446 + 202384446;

                  while (true) {
                     switch (var23 < var4.size() ? 868446619 : 98750693) {
                        case 98750693:
                           return var2;
                        case 868446619:
                           var2 = var2.replace(_str_b51920(38, 326343533) + var23 + _str_b51920(39, 1966913887), (CharSequence)var4.get(var23));
                           var23++;
                           switch (-62196164) {
                              case -62196164:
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
         case -713841007:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_112(String var1) {
      switch ((8853 * 8854 & 1) != 0 ? -1466790684 : 1645960807) {
         case -1466790684:
            throw null;
         case 1645960807:
            return ((switch (this.mysql ? 731796502 : -23862110) {
               case 731796502 -> {
                  label44:
                  switch (var1.stripLeading()
                        .regionMatches(
                           (((25534567 ^ -25534566) + ((25534567 & -25534566) << 1)) != 0),
                           1030794314 ^ 1030794314,
                           new String(
                              new char[]{
                                 (char)('먄' ^ '메'),
                                 (char)(8660 ^ 8582),
                                 (char)(32335 ^ 32270),
                                 (char)(9432 ^ 9375),
                                 (char)('\udc8b' ^ '\udcc6'),
                                 (char)('씸' ^ '앹'),
                                 (char)('雵' ^ '雕')
                              }
                           ),
                           (261430158 ^ -261430158) + ((261430158 & -261430158) << 1),
                           -138575623 + 138575630
                        )
                     ? 1848675900
                     : -1880957956) {
                     case -1880957956:
                        break;
                     case 1848675900:
                        switch (!_jvm_bridge_203().matcher(var1).matches() ? -1037165982 : -704405234) {
                           case -1037165982:
                              yield (202634079 ^ -202634078) + ((202634079 & -202634078) << 1);
                              switch (-539561014) {
                                 case -539561014:
                                 default:
                                    throw null;
                              }
                           case -704405234:
                              break label44;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
               case -23862110 -> -34240497 + 34240497;
               default -> throw null;
            }) != 0);
         default:
            throw null;
      }
   }

   private boolean _native_api_113(Connection var1, String var2) {
      if ((7614 * 7615 & 1) != 0) {
         throw null;
      } else if (this.mysql && _jvm_bridge_204().matcher(var2).matches()) {
         Matcher var3 = _jvm_bridge_205().matcher(var2);
         if (!var3.find()) {
            return ((1709663796 ^ 1709663796) != 0);
         } else {
            try (ResultSet var4 = var1.getMetaData()
                  .getIndexInfo(
                     var1.getCatalog(),
                     null,
                     _jvm_bridge_206(this, var3.group((23644346 ^ -23644344) + ((23644346 & -23644344) << 1))),
                     (((62285824 ^ -62285824) + ((62285824 & -62285824) << 1)) != 0),
                     (((66115596 ^ -66115596) + ((66115596 & -66115596) << 1)) != 0)
                  )) {
               while (var4.next()) {
                  if (var3.group(544891175 ^ 544891174)
                     .equalsIgnoreCase(
                        var4.getString(
                           new String(
                              new char[]{
                                 (char)('鵖' ^ '鴟'),
                                 (char)('ꒄ' ^ '\ua4ca'),
                                 (char)('萸' ^ '葼'),
                                 (char)(16559 ^ 16618),
                                 (char)('\ua9dc' ^ 'ꦄ'),
                                 (char)('쫉' ^ '쪖'),
                                 (char)('콩' ^ '켧'),
                                 (char)(21164 ^ 21229),
                                 (char)(12996 ^ 12937),
                                 (char)(26832 ^ 26773)
                              }
                           )
                        )
                     )) {
                     return ((-1396270808 ^ -1396270807) != 0);
                  }
               }
            }

            return ((-180072528 + 180072528) != 0);
         }
      } else {
         return ((2094105387 ^ 2094105387) != 0);
      }
   }

   private Connection _native_api_114(Connection var1) {
      switch ((6098 * 6099 & 1) != 0 ? -920579191 : -628011970) {
         case -920579191:
            throw null;
         case -628011970:
            ClassLoader var10000 = SqlDialect.class.getClassLoader();
            Class[] var10001 = new Class[814886445 ^ 814886444];
            var10001[-180535348 + 180535348] = Connection.class;
            return (Connection)Proxy.newProxyInstance(var10000, var10001, _jvm_bridge_207(this, var1));
         default:
            throw null;
      }
   }

   private Object _native_api_115(DatabaseMetaData var1) {
      switch ((2481 * 2482 & 1) != 0 ? -1984204610 : 435871419) {
         case -1984204610:
            throw null;
         case 435871419:
            ClassLoader var10000 = SqlDialect.class.getClassLoader();
            Class[] var10001 = new Class[-203931431 + 203931432];
            var10001[(118072525 ^ -118072525) + ((118072525 & -118072525) << 1)] = DatabaseMetaData.class;
            return Proxy.newProxyInstance(var10000, var10001, _jvm_bridge_208(this, var1));
         default:
            throw null;
      }
   }

   private Object _native_api_116(Statement var1, Connection var2, String var3) {
      switch ((8928 * 8929 & 1) != 0 ? -731907522 : -159363315) {
         case -731907522:
            throw null;
         case -159363315:
            Class<CallableStatement> var4 = switch (var1 instanceof CallableStatement ? -629366839 : -1354146094) {
               case -1354146094 -> {
                  switch (var1 instanceof PreparedStatement ? 302175390 : 794221689) {
                     case 302175390:
                        yield PreparedStatement.class;
                        switch (-1239994225) {
                           case -1239994225:
                           default:
                              throw null;
                        }
                     case 794221689:
                        yield Statement.class;
                     default:
                        throw null;
                  }
               }
               case -629366839 -> {
                  yield CallableStatement.class;
                  switch (1942136229) {
                     case 1942136229:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
            ClassLoader var5 = SqlDialect.class.getClassLoader();
            Class[] var10001 = new Class[1699210218 ^ 1699210219];
            var10001[(165757259 ^ -165757259) + ((165757259 & -165757259) << 1)] = var4;
            return Proxy.newProxyInstance(var5, var10001, _jvm_bridge_209(this, var3, var2, var1));
         default:
            throw null;
      }
   }

   private Object _native_api_117(String var1, Connection var2, Statement var3, Object var4, Method var5, Object[] var6) {
      if ((423 * 424 & 1) != 0) {
         throw null;
      } else {
         Object[] var7 = var6 == null ? null : (Object[])var6.clone();
         String var8 = var1;

         try {
            if (var7 != null
               && var7.length > 0
               && var7[(46641510 ^ -46641510) + ((46641510 & -46641510) << 1)] instanceof String var9
               && (
                  var5.getName()
                        .startsWith(
                           new String(
                              new char[]{
                                 (char)('ꜥ' ^ 'Ꝁ'),
                                 (char)('팘' ^ '퍠'),
                                 (char)('ꆼ' ^ 'ꇙ'),
                                 (char)(18838 ^ 18933),
                                 (char)('ꊃ' ^ 'ꋶ'),
                                 (char)(29978 ^ 30062),
                                 (char)(12033 ^ 12132)
                              }
                           )
                        )
                     || var5.getName()
                        .equals(
                           new String(
                              new char[]{
                                 (char)(16237 ^ 16140),
                                 (char)(18444 ^ 18536),
                                 (char)(14598 ^ 14690),
                                 (char)(7090 ^ 7152),
                                 (char)(13026 ^ 12931),
                                 (char)('뎇' ^ '돳'),
                                 (char)(19355 ^ 19448),
                                 (char)('섧' ^ '셏')
                              }
                           )
                        )
               )) {
               var8 = var9;
               var7[(34444374 ^ -34444374) + ((34444374 & -34444374) << 1)] = _jvm_bridge_210(this, var9);
            }

            if (var5.getName()
                  .startsWith(
                     new String(
                        new char[]{
                           (char)(11423 ^ 11514),
                           (char)(5367 ^ 5263),
                           (char)('븈' ^ '빭'),
                           (char)(17938 ^ 18033),
                           (char)('낎' ^ '냻'),
                           (char)('뮃' ^ '믷'),
                           (char)(8231 ^ 8258)
                        }
                     )
                  )
               && var8 != null
               && (_jvm_bridge_211(this, var8) || _jvm_bridge_212(this, var2, var8))) {
               Class var12 = var5.getReturnType();
               if (var12 == boolean.class) {
                  return Boolean.FALSE;
               } else if (var12 == long.class) {
                  return 0L;
               } else {
                  return var12 == int.class ? -131410004 + 131410004 : null;
               }
            } else {
               return var5.invoke(var3, var7);
            }
         } catch (InvocationTargetException var11) {
            throw var11.getCause();
         }
      }
   }

   private Object _native_api_118(DatabaseMetaData var1, Object var2, Method var3, Object[] var4) {
      if ((1565 * 1566 & 1) != 0) {
         throw null;
      } else {
         Object[] var5 = var4 == null ? null : (Object[])var4.clone();
         if (this.mysql
            && var5 != null
            && var5.length >= (33423558 ^ -33423555) + ((33423558 & -33423555) << 1)
            && var3.getName().equals(_str_b51920(40, -672874484))) {
            String var6 = var5[-157932293 + 157932295] instanceof String var7 ? var7 : _str_b51920(41, 967686486);
            int var10001 = 1206111676 ^ 1206111678;
            String var10002;
            if (var6.equals(_str_b51920(41, 967686486))) {
               String var9 = this.prefix;
               var10002 = var9 + _str_b51920(41, 967686486);
            } else {
               var10002 = _jvm_bridge_213(this, var6);
            }

            var5[var10001] = var10002;
         }

         if (this.mysql
            && var5 != null
            && var5.length >= (153461967 ^ -153461964) + ((153461967 & -153461964) << 1)
            && Set.of(
                  _str_b51920(42, -1705561835),
                  _str_b51920(43, -65100168),
                  _str_b51920(44, 1590206649),
                  _str_b51920(45, -1601172453),
                  _str_b51920(46, 45730601),
                  _str_b51920(47, 1667313072)
               )
               .contains(var3.getName())
            && var5[-216938344 + 216938346] instanceof String var11) {
            var5[-1448384834 ^ -1448384836] = _jvm_bridge_214(this, var11);
         }

         try {
            return var3.invoke(var1, var5);
         } catch (InvocationTargetException var10) {
            throw var10.getCause();
         }
      }
   }

   private Object _native_api_119(Connection var1, Object var2, Method var3, Object[] var4) {
      if ((4806 * 4807 & 1) != 0) {
         throw null;
      } else {
         String var5 = var3.getName();

         try {
            if (var5.equals(
                  new String(
                     new char[]{
                        (char)(23367 ^ 23346), (char)(7650 ^ 7564), (char)(22588 ^ 22603), (char)('묕' ^ '뭧'), (char)(10238 ^ 10143), (char)(22146 ^ 22258)
                     }
                  )
               )
               && var4[-122946784 + 122946784] == Connection.class) {
               return var1;
            } else if (var5.equals(
               new String(
                  new char[]{
                     (char)(32262 ^ 32353),
                     (char)('薄' ^ '藡'),
                     (char)(25891 ^ 25943),
                     (char)('\ue513' ^ '\ue55e'),
                     (char)(16265 ^ 16364),
                     (char)('\uda16' ^ '\uda62'),
                     (char)('钃' ^ '铢'),
                     (char)(25003 ^ 25071),
                     (char)('킫' ^ '탊'),
                     (char)('킏' ^ '탻'),
                     (char)(23842 ^ 23875)
                  }
               )
            )) {
               return _jvm_bridge_215(this, var1.getMetaData());
            } else if (!var5.equals(
                  new String(
                     new char[]{
                        (char)(24602 ^ 24682),
                        (char)(10693 ^ 10679),
                        (char)('텁' ^ '턤'),
                        (char)(25084 ^ 24972),
                        (char)(7330 ^ 7363),
                        (char)('갮' ^ '걜'),
                        (char)(5958 ^ 5923),
                        (char)(19447 ^ 19364),
                        (char)(23481 ^ 23501),
                        (char)(27263 ^ 27166),
                        (char)('푏' ^ '퐻'),
                        (char)(14306 ^ 14215),
                        (char)('\udd33' ^ '\udd5e'),
                        (char)(26262 ^ 26355),
                        (char)('즳' ^ '짝'),
                        (char)(13223 ^ 13267)
                     }
                  )
               )
               && !var5.equals(_str_b51920(48, -987061202))) {
               Object var9 = var3.invoke(var1, var4);
               return var9 instanceof Statement var10 ? _jvm_bridge_219(this, var10, var1, null) : var9;
            } else {
               Object[] var6 = (Object[])var4.clone();
               String var7 = (String)var4[(93490420 ^ -93490420) + ((93490420 & -93490420) << 1)];
               var6[-218309286 + 218309286] = _jvm_bridge_216(this, var7) ? _str_b51920(49, 668073304) : _jvm_bridge_217(this, var7);
               return _jvm_bridge_218(this, (Statement)var3.invoke(var1, var6), var1, var7);
            }
         } catch (InvocationTargetException var8) {
            throw var8.getCause();
         }
      }
   }

   private String _native_api_120(MatchResult var1) {
      switch ((1822 * 1823 & 1) != 0 ? -1959832106 : 1064657571) {
         case -1959832106:
            throw null;
         case 1064657571:
            String var2 = _jvm_bridge_220(this, var1.group((253027119 ^ -253027117) + ((253027119 & -253027117) << 1)));
            Set var3 = this.textColumns.getOrDefault(var1.group(-216176713 + 216176715).toLowerCase(Locale.ROOT), Set.of());
            String var4 = String.join(
               new String(new char[]{(char)(18412 ^ 18368)}),
               _jvm_bridge_221(var1.group((249194381 ^ -249194377) + ((249194381 & -249194377) << 1))).stream().map(_jvm_bridge_222(var3)).toList()
            );
            String var10000 = var1.group(-256297171 + 256297172);
            String var10002 = var1.group((196654385 ^ -196654382) + ((196654385 & -196654382) << 1));
            String var9 = var1.group(-29027403 + 29027408);
            String var7 = var10002;
            String var5 = var10000;
            return var5 + new String(new char[]{(char)('ꯒ' ^ 'ꮲ')}) + var2 + new String(new char[]{(char)(32031 ^ 32127)}) + var7 + var4 + var9;
         default:
            throw null;
      }
   }

   private static String _native_api_121(Set var0, String var1) {
      switch ((5275 * 5276 & 1) != 0 ? -465505075 : -725626811) {
         case -725626811:
            return switch (var0.contains(var1.trim().replace(new String(new char[]{(char)('ꩺ' ^ 'ꨚ')}), "").toLowerCase(Locale.ROOT))
               ? -1357488411
               : -1168171108) {
               case -1357488411 -> {
                  yield var1
                     + new String(new char[]{(char)('\ue0a1' ^ '\ue089'), (char)(14992 ^ 15009), (char)('꜊' ^ 'ꜳ'), (char)(7038 ^ 6991), (char)('쌪' ^ '쌃')});
                  switch (560437781) {
                     case 560437781:
                     default:
                        throw null;
                  }
               }
               case -1168171108 -> var1;
               default -> throw null;
            };
         case -465505075:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_122(MatchResult var1) {
      switch ((2876 * 2877 & 1) != 0 ? 1053690467 : 1146608757) {
         case 1053690467:
            throw null;
         case 1146608757:
            String var10000 = var1.group((258841517 ^ -258841516) + ((258841517 & -258841516) << 1));
            String var3 = _jvm_bridge_223(this, var1.group((105480616 ^ -105480613) + ((105480616 & -105480613) << 1)));
            String var2 = var10000;
            return var2 + new String(new char[]{(char)('鈆' ^ '鉦')}) + var3 + new String(new char[]{(char)(12375 ^ 12343)});
         default:
            throw null;
      }
   }

   private String _native_api_123(MatchResult var1) {
      switch ((4491 * 4492 & 1) != 0 ? -1378541430 : 693186438) {
         case -1378541430:
            throw null;
         case 693186438:
            String var2 = var1.group((163956028 ^ -163956025) + ((163956028 & -163956025) << 1));
            String var10000 = var1.group(-1437090426 ^ -1437090425);
            String var4 = _jvm_bridge_224(this, var2);
            String var3 = var10000;
            return Matcher.quoteReplacement(var3 + new String(new char[]{(char)('酎' ^ '鄮')}) + var4 + new String(new char[]{(char)('ꥣ' ^ '꤃')}));
         default:
            throw null;
      }
   }

   private static String _native_api_124(MatchResult var0) {
      switch ((9847 * 9848 & 1) != 0 ? 387077449 : 1839512196) {
         case 387077449:
            throw null;
         case 1839512196:
            String var1 = var0.group((25442406 ^ -25442405) + ((25442406 & -25442405) << 1))
               .replace(new String(new char[]{(char)(17071 ^ 17037), (char)(28675 ^ 28705)}), new String(new char[]{(char)('쟋' ^ '쟩')}))
               .replace(new String(new char[]{(char)(8703 ^ 8607)}), new String(new char[]{(char)('\ue88c' ^ '\ue8ec'), (char)('뷛' ^ '붻')}));
            return Matcher.quoteReplacement(new String(new char[]{(char)('\udd18' ^ '\udd78')}) + var1 + _str_b51920(5, 2019213918));
         default:
            throw null;
      }
   }

   private static String _native_api_125(List var0, MatchResult var1) {
      switch ((7087 * 7088 & 1) != 0 ? -365035864 : -1333208407) {
         case -1333208407:
            var0.add(var1.group());
            int var2 = var0.size() - ((67820285 ^ -67820284) + ((67820285 & -67820284) << 1));
            return new String(
                  new char[]{
                     (char)(24139 ^ 24084),
                     (char)(17377 ^ 17342),
                     (char)(15339 ^ 15288),
                     (char)('뎈' ^ '동'),
                     (char)(15199 ^ 15123),
                     (char)('鶜' ^ '鷃'),
                     (char)(8702 ^ 8626),
                     (char)(20573 ^ 20500),
                     (char)('\uecb2' ^ '\uece6'),
                     (char)('\ue327' ^ '\ue362'),
                     (char)(31085 ^ 31039),
                     (char)('닿' ^ '늾'),
                     (char)('뢭' ^ '룡'),
                     (char)(16252 ^ 16163)
                  }
               )
               + var2
               + new String(new char[]{(char)('ꦓ' ^ '꧌'), (char)('軼' ^ '躣')});
         case -365035864:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_126(List var0) {
      return var1 -> _native_api_125(var0, var1);
   }

   private static Function _jvm_bridge_127() {
      return var0 -> _native_api_124(var0);
   }

   private static Function _jvm_bridge_128(SqlDialect var0) {
      return var1 -> this._native_api_123(var1);
   }

   private static Function _jvm_bridge_129(SqlDialect var0) {
      return var1 -> this._native_api_122(var1);
   }

   private static Function _jvm_bridge_130(SqlDialect var0) {
      return var1 -> this._native_api_120(var1);
   }

   private static InvocationHandler _jvm_bridge_131(SqlDialect var0, Connection var1) {
      return (var2, var3, var4) -> this._native_api_119(var1, var2, var3, var4);
   }

   private static InvocationHandler _jvm_bridge_132(SqlDialect var0, DatabaseMetaData var1) {
      return (var2, var3, var4) -> this._native_api_118(var1, var2, var3, var4);
   }

   private static InvocationHandler _jvm_bridge_133(SqlDialect var0, String var1, Connection var2, Statement var3) {
      return (var4, var5, var6) -> this._native_api_117(var1, var2, var3, var4, var5, var6);
   }

   private static Function _jvm_bridge_134(Set var0) {
      return var1 -> _native_api_121(var0, var1);
   }

   private static boolean _jvm_bridge_135(String var0) {
      return cacheable(var0);
   }

   private static String _jvm_bridge_136(SqlDialect var0, String var1) {
      return var0.translate(var1);
   }

   private static String _jvm_bridge_137(SqlDialect var0, String var1) {
      return var0.translate(var1);
   }

   private static boolean _jvm_bridge_138(String var0, int var1, String var2) {
      return startsKeyword(var0, var1, var2);
   }

   private static boolean _jvm_bridge_139(String var0, int var1, String var2) {
      return startsKeyword(var0, var1, var2);
   }

   private static boolean _jvm_bridge_140(String var0, int var1, String var2) {
      return startsKeyword(var0, var1, var2);
   }

   private static boolean _jvm_bridge_141(String var0, int var1, String var2) {
      return startsKeyword(var0, var1, var2);
   }

   private static boolean _jvm_bridge_142(String var0, int var1, String var2) {
      return startsKeyword(var0, var1, var2);
   }

   private static Pattern _jvm_bridge_143() {
      return _f_9a4f34();
   }

   private static List _jvm_bridge_144(String var0) {
      return split(var0);
   }

   private static Pattern _jvm_bridge_145() {
      return _f_82b6c4();
   }

   private static Pattern _jvm_bridge_146() {
      return _f_2bb9d1();
   }

   private static Pattern _jvm_bridge_147() {
      return _f_ca4d2e();
   }

   private static Pattern _jvm_bridge_148() {
      return _f_b60e09();
   }

   private static Pattern _jvm_bridge_149() {
      return _f_f88b65();
   }

   private static Pattern _jvm_bridge_150() {
      return _f_a84b5e();
   }

   private static Pattern _jvm_bridge_151() {
      return _f_f728f1();
   }

   private static Pattern _jvm_bridge_152() {
      return _f_4895f();
   }

   private static Pattern _jvm_bridge_153() {
      return _f_6316cb();
   }

   private static Pattern _jvm_bridge_154() {
      return _f_74f5f9();
   }

   private static Pattern _jvm_bridge_155() {
      return _f_56d375();
   }

   private static Pattern _jvm_bridge_156() {
      return _f_d55ac1();
   }

   private static Pattern _jvm_bridge_157() {
      return _f_8e4d41();
   }

   private static Pattern _jvm_bridge_158() {
      return _f_54fd52();
   }

   private static Pattern _jvm_bridge_159() {
      return _f_97422d();
   }

   private static Pattern _jvm_bridge_160() {
      return _f_1d184f();
   }

   private static Pattern _jvm_bridge_161() {
      return _f_c4993a();
   }

   private static Pattern _jvm_bridge_162() {
      return _f_e39d87();
   }

   private static Pattern _jvm_bridge_163() {
      return _f_170ce7();
   }

   private static Pattern _jvm_bridge_164() {
      return _f_9d0aca();
   }

   private static Pattern _jvm_bridge_165() {
      return _f_e21f27();
   }

   private static Pattern _jvm_bridge_166() {
      return _f_cf2aad();
   }

   private static Pattern _jvm_bridge_167() {
      return _f_6dedd4();
   }

   private static Pattern _jvm_bridge_168() {
      return _f_5d968f();
   }

   private static Pattern _jvm_bridge_169() {
      return _f_c38af8();
   }

   private static Pattern _jvm_bridge_170() {
      return _f_3d4745();
   }

   private static Pattern _jvm_bridge_171() {
      return _f_558985();
   }

   private static Pattern _jvm_bridge_172() {
      return _f_92a215();
   }

   private static String _jvm_bridge_173(SqlDialect var0, String var1) {
      return var0.table(var1);
   }

   private static String _jvm_bridge_174(SqlDialect var0, String var1) {
      return var0.create(var1);
   }

   private static Pattern _jvm_bridge_175() {
      return _f_2b1266();
   }

   private static Function _jvm_bridge_176(List var0) {
      return _lambda_bridge_24(var0);
   }

   private static Pattern _jvm_bridge_177() {
      return _f_596ec3();
   }

   private static Function _jvm_bridge_178() {
      return _lambda_bridge_25();
   }

   private static Pattern _jvm_bridge_179() {
      return _f_6f50db();
   }

   private static Pattern _jvm_bridge_180() {
      return _f_9feb90();
   }

   private static Pattern _jvm_bridge_181() {
      return _f_d065d2();
   }

   private static Pattern _jvm_bridge_182() {
      return _f_e96e07();
   }

   private static Pattern _jvm_bridge_183() {
      return _f_fcbde8();
   }

   private static Pattern _jvm_bridge_184() {
      return _f_fddbdc();
   }

   private static Pattern _jvm_bridge_185() {
      return _f_5cbaf7();
   }

   private static Pattern _jvm_bridge_186() {
      return _f_40b846();
   }

   private static Pattern _jvm_bridge_187() {
      return _f_cd18ef();
   }

   private static Pattern _jvm_bridge_188() {
      return _f_387066();
   }

   private static Function _jvm_bridge_189(SqlDialect var0) {
      return _lambda_bridge_26(var0);
   }

   private static Pattern _jvm_bridge_190() {
      return _f_83a8ca();
   }

   private static Function _jvm_bridge_191(SqlDialect var0) {
      return _lambda_bridge_27(var0);
   }

   private static Pattern _jvm_bridge_192() {
      return _f_4fc4c0();
   }

   private static Pattern _jvm_bridge_193() {
      return _f_7ce85e();
   }

   private static Pattern _jvm_bridge_194() {
      return _f_e82c2e();
   }

   private static Function _jvm_bridge_195(SqlDialect var0) {
      return _lambda_bridge_28(var0);
   }

   private static Pattern _jvm_bridge_196() {
      return _f_9d2048();
   }

   private static Pattern _jvm_bridge_197() {
      return _f_c6df52();
   }

   private static Pattern _jvm_bridge_198() {
      return _f_95eaf3();
   }

   private static Pattern _jvm_bridge_199() {
      return _f_e33feb();
   }

   private static Pattern _jvm_bridge_200() {
      return _f_3520e8();
   }

   private static Pattern _jvm_bridge_201() {
      return _f_95c5f7();
   }

   private static Pattern _jvm_bridge_202() {
      return _f_fcbbca();
   }

   private static Pattern _jvm_bridge_203() {
      return _f_e73a87();
   }

   private static Pattern _jvm_bridge_204() {
      return _f_64abb5();
   }

   private static Pattern _jvm_bridge_205() {
      return _f_d4b261();
   }

   private static String _jvm_bridge_206(SqlDialect var0, String var1) {
      return var0.table(var1);
   }

   private static InvocationHandler _jvm_bridge_207(SqlDialect var0, Connection var1) {
      return _lambda_bridge_29(var0, var1);
   }

   private static InvocationHandler _jvm_bridge_208(SqlDialect var0, DatabaseMetaData var1) {
      return _lambda_bridge_30(var0, var1);
   }

   private static InvocationHandler _jvm_bridge_209(SqlDialect var0, String var1, Connection var2, Statement var3) {
      return _lambda_bridge_31(var0, var1, var2, var3);
   }

   private static String _jvm_bridge_210(SqlDialect var0, String var1) {
      return var0.sql(var1);
   }

   private static boolean _jvm_bridge_211(SqlDialect var0, String var1) {
      return var0.ignore(var1);
   }

   private static boolean _jvm_bridge_212(SqlDialect var0, Connection var1, String var2) {
      return var0.indexExists(var1, var2);
   }

   private static String _jvm_bridge_213(SqlDialect var0, String var1) {
      return var0.table(var1);
   }

   private static String _jvm_bridge_214(SqlDialect var0, String var1) {
      return var0.table(var1);
   }

   private static Object _jvm_bridge_215(SqlDialect var0, DatabaseMetaData var1) {
      return var0.metadata(var1);
   }

   private static boolean _jvm_bridge_216(SqlDialect var0, String var1) {
      return var0.ignore(var1);
   }

   private static String _jvm_bridge_217(SqlDialect var0, String var1) {
      return var0.sql(var1);
   }

   private static Object _jvm_bridge_218(SqlDialect var0, Statement var1, Connection var2, String var3) {
      return var0.statement(var1, var2, var3);
   }

   private static Object _jvm_bridge_219(SqlDialect var0, Statement var1, Connection var2, String var3) {
      return var0.statement(var1, var2, var3);
   }

   private static String _jvm_bridge_220(SqlDialect var0, String var1) {
      return var0.table(var1);
   }

   private static List _jvm_bridge_221(String var0) {
      return split(var0);
   }

   private static Function _jvm_bridge_222(Set var0) {
      return _lambda_bridge_32(var0);
   }

   private static String _jvm_bridge_223(SqlDialect var0, String var1) {
      return var0.table(var1);
   }

   private static String _jvm_bridge_224(SqlDialect var0, String var1) {
      return var0.table(var1);
   }
}
