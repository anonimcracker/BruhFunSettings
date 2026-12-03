package t.me.bruhstudio.bruhfunsettings.storage;

import java.io.File;
import java.io.PrintWriter;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.SQLException;
import java.sql.SQLTimeoutException;
import java.sql.Statement;
import java.util.HexFormat;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.logging.Logger;
import javax.sql.DataSource;
import org.bukkit.plugin.java.JavaPlugin;
import t.me.bruhstudio.sqlopt.SqlPragmaHelper;

public final class SqlStorage {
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
   private static volatile SqlSettings settings;
   private static final ConcurrentMap<String, SqlStorage.Pool> pools = new ConcurrentHashMap<>();
   private static final ConcurrentMap<String, SqlDialect> dialects = new ConcurrentHashMap<>();
   private static final int MAX_CACHED_DATASETS = 128;
   private static final LinkedHashMap<SqlStorage.DatasetKey, String> datasetIds = new LinkedHashMap<>(16, 0.75F, true);
   private static String[] _c_55bc92 = new String[37];
   private static byte[][] _b_5b12d5 = new byte[37][];

   private static String datasetId(SqlSettings var0, File var1) {
      return _native_api_49(var0, var1);
   }

   private SqlStorage() {
   }

   public static SqlSettings settings() {
      return _native_api_50();
   }

   public static synchronized void install(SqlSettings var0) {
      _native_api_51(var0);
   }

   public static File file(String var0) {
      return _native_api_52(var0);
   }

   public static Connection open(File var0) throws SQLException {
      return SqlPragmaHelper.tune(_native_api_53(var0));
   }

   public static Connection open(String var0) throws SQLException {
      return SqlPragmaHelper.tune(_native_api_54(var0));
   }

   public static Connection openUrl(String var0) throws SQLException {
      return SqlPragmaHelper.tune(_native_api_55(var0));
   }

   public static boolean mysql() {
      return _native_api_56();
   }

   public static String url(File var0) {
      return _native_api_57(var0);
   }

   public static String driver() {
      return _native_api_58();
   }

   public static String username() {
      return _native_api_59();
   }

   public static String password() {
      return _native_api_60();
   }

   static SqlDialect dialect(SqlSettings var0, File var1) {
      return _native_api_61(var0, var1);
   }

   public static Connection wrap(Connection var0, String var1) {
      return _native_api_62(var0, var1);
   }

   public static Connection wrap(Connection var0, File var1) {
      return _native_api_63(var0, var1);
   }

   public static File legacyFile(String var0) {
      return _native_api_64(var0);
   }

   public static <T> T configure(T var0) {
      return _native_api_65((T)var0);
   }

   static void set(Object var0, String var1, Class<?> var2, Object var3) throws Exception {
      _native_api_66(var0, var1, var2, var3);
   }

   static Throwable unwrap(Throwable var0) {
      return _native_api_67(var0);
   }

   public static DataSource source(File var0) {
      return _native_api_68(var0);
   }

   public static void close() {
      _native_api_69();
   }

   static Connection raw(SqlSettings var0, File var1) throws SQLException {
      return SqlPragmaHelper.tune(_native_api_70(var0, var1));
   }

   static {
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _sec_8e92fc();
   }

   private static Function _lambda_bridge_26(SqlSettings var0, File var1) {
      switch ((5927 * 5928 & 1) != 0 ? 1323319998 : -718532722) {
         case -718532722:
            return _jvm_bridge_73(var0, var1);
         case 1323319998:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_27(SqlSettings var0, String var1) {
      switch ((4957 * 4958 & 1) != 0 ? -1945773966 : 2003830335) {
         case -1945773966:
            throw null;
         case 2003830335:
            return _jvm_bridge_74(var0, var1);
         default:
            throw null;
      }
   }

   private static void _sec_8e92fc() {
   }

   private static LinkedHashMap _f_5c0fe2() {
      return datasetIds;
   }

   private static LinkedHashMap _f_32071c() {
      return datasetIds;
   }

   private static LinkedHashMap _f_b96b2d() {
      return datasetIds;
   }

   private static LinkedHashMap _f_2a450f() {
      return datasetIds;
   }

   private static LinkedHashMap _f_1d875c() {
      return datasetIds;
   }

   private static LinkedHashMap _f_19054e() {
      return datasetIds;
   }

   private static SqlSettings _f_1910d2() {
      return settings;
   }

   private static SqlSettings _f_242095() {
      return settings;
   }

   private static SqlSettings _f_a90bf0() {
      return settings;
   }

   private static ConcurrentMap _f_4e5da8() {
      return pools;
   }

   private static ConcurrentMap _f_274130() {
      return dialects;
   }

   private static ConcurrentMap _f_91626e() {
      return pools;
   }

   private static ConcurrentMap _f_5cbd9a() {
      return pools;
   }

   private static ConcurrentMap _f_e6809b() {
      return dialects;
   }

   private static LinkedHashMap _f_970fea() {
      return datasetIds;
   }

   private static LinkedHashMap _f_b45dca() {
      return datasetIds;
   }

   private static String _str_11fd5f(int var0, int var1) {
      String var2 = _c_55bc92[var0];
      switch (var2 != null ? -1983869847 : -468873844) {
         case -1983869847:
            return var2;
         case -468873844:
            byte[] var3 = _b_5b12d5[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               25,
               -117,
               -91,
               96,
               84,
               -34,
               38,
               -44,
               -97,
               22,
               113,
               33,
               105,
               60,
               -10,
               -62,
               -115,
               -108,
               48,
               127,
               26,
               -13,
               70,
               -117,
               110,
               115,
               48,
               -81,
               -38,
               -80,
               -51,
               -115
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1864429881 : 910438215) {
                  case -1864429881:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (528006309) {
                        case 528006309:
                           continue;
                        default:
                           throw null;
                     }
                  case 910438215:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_55bc92[var0] = var7;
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
      _b_5b12d5[0] = new byte[]{27, 98, 84, 21, 6, 32, -60, -82, -98, -17, -121, 13};
      _b_5b12d5[1] = new byte[]{-71, 76, 97, -117, -92, 21, -78, 102};
      _b_5b12d5[2] = new byte[]{-93, -118, 48, 38, -43, -125};
      _b_5b12d5[3] = new byte[]{95};
      _b_5b12d5[4] = new byte[]{-49, 122, -120};
      _b_5b12d5[5] = new byte[]{50, -81, 79, 2, 47, -13, -41, -90, -81, 58, -61};
      _b_5b12d5[6] = new byte[]{-96, 42, 25, -96, -67, 118, -103, 5, 37, -78, -53, -32, -128};
      _b_5b12d5[7] = new byte[]{-92, -26, -99};
      _b_5b12d5[8] = new byte[]{-54, 88, -8, -26, -127, 13, 124, 86, 6, -64, 58};
      _b_5b12d5[9] = new byte[]{64, -59, -4, -92};
      _b_5b12d5[10] = new byte[]{127, -117, 120, 53, 103, -63, -25, -42};
      _b_5b12d5[11] = new byte[]{113, -98, 32, -37, 118, -50, -75};
      _b_5b12d5[12] = new byte[]{
         -42,
         111,
         -62,
         125,
         -67,
         54,
         91,
         -51,
         34,
         -60,
         43,
         17,
         -44,
         -24,
         -81,
         -14,
         48,
         123,
         90,
         110,
         -30,
         1,
         109,
         -106,
         -45,
         -106,
         82,
         -75,
         33,
         84,
         -76,
         -108,
         -22,
         126,
         -114,
         108,
         -91,
         42,
         74,
         -63,
         108,
         -73,
         30,
         60,
         -128,
         -36,
         -35,
         -40,
         127,
         121,
         95,
         102,
         -11
      };
      _b_5b12d5[13] = new byte[]{
         -25,
         -90,
         -115,
         31,
         -116,
         -1,
         20,
         -81,
         19,
         13,
         100,
         115,
         -27,
         33,
         -32,
         -112,
         1,
         -71,
         7,
         2,
         -41,
         -53,
         103,
         -26,
         -30,
         82,
         0,
         -62,
         86,
         -120,
         -27,
         -26,
         -46,
         -86,
         -113,
         94,
         -100,
         -9,
         22,
         -85,
         19,
         56,
         90,
         83,
         -95,
         17,
         -64
      };
      _b_5b12d5[14] = new byte[]{-24, -88, 74, -101, -90, -6, -34, 48, 123, 60};
   }

   private static void _str_chunk_1() {
      _b_5b12d5[15] = new byte[]{-118, -87, 2, 121, -48, -5, -106, -46, 13, 61};
      _b_5b12d5[16] = new byte[]{-122, 36, 52, -47, -54, 125, -75, 68, 1, -97, -8, -75, -10, -123, 93, 86, 12, 59};
      _b_5b12d5[17] = new byte[]{19, -80, -17, -94, 94, -27, 106, 45, -121, 37, 42};
      _b_5b12d5[18] = new byte[]{-117, -117, -91, 57, -44, -56, 33, -86, 17, 1, 97};
      _b_5b12d5[19] = new byte[]{-11, -19, 92, -123, -86, -91, -62, 17, 117, 120, -84, -26, -103, 83, 40, 3, 104, -14};
      _b_5b12d5[20] = new byte[]{18, -33, 25, 103, 69, -127, -121, -13, -110, 74, -16, 15, 125, 104};
      _b_5b12d5[21] = new byte[]{50, -50, -50, -49, 99, -112, 87, 93, -92, 66, 7, -94, 95, 72, -128, 67, -80, -37, 90, -25};
      _b_5b12d5[22] = new byte[]{50, 108, -122, -89, 104, 48, 20, 14, -82, -7, 67, -64, 68, -54};
      _b_5b12d5[23] = new byte[]{35, -26, -69, 13, 124, -82, 0, -99, -80, 123, 111, 104, 77, 81};
      _b_5b12d5[24] = new byte[]{
         -96,
         -28,
         105,
         -51,
         -63,
         -92,
         -92,
         116,
         10,
         118,
         -75,
         -117,
         -12,
         71,
         38,
         100,
         87,
         -55,
         -61,
         -16,
         -64,
         -98,
         -117,
         38,
         -6,
         24,
         -15,
         24,
         73,
         -47,
         1,
         110,
         -109,
         -22,
         104,
         -49
      };
      _b_5b12d5[25] = new byte[]{6, 99, 28, 66, 86, 37, -2, -45, -91, -33, -16, 27, 82, -17, 99, -62, -83, 91, -68, 39, 100, 121, -114, -34, 17};
      _b_5b12d5[26] = new byte[]{-19, 77, -43, 32, -67, 11, 55, -71, 84, -9, 50, 72, -84, -60, -104, -88, 70, 100, 100, 69, -23, 38, 59};
      _b_5b12d5[27] = new byte[]{60, -57, -81, -98, 108, -127, 77, 30, -109, 102, 89, -16, 110, 77, -45, 20, -115, -7, 70, -128, 58, -95, 65};
      _b_5b12d5[28] = new byte[]{-59, 121, 103, 127, -107, 63, -123, -22, 124, -60, -105, 16, -126, -14, 42, -15, 100, 77, -64, 26, -39, 29};
      _b_5b12d5[29] = new byte[]{70, 43, 17, -12, 39, 107, -36, 65, -13, -78, -59, -5, 22, -110, 66, 94, -8, 50, -97, -9, 99, 86, -68};
   }

   private static void _str_chunk_2() {
      _b_5b12d5[30] = new byte[]{11, 58, -42, -120, 7, 105, 85, 59, -56};
      _b_5b12d5[31] = new byte[]{67, 57, -25, 59, 77, 121, 111, -125, -118, -1, 62, 123, 105, -97};
      _b_5b12d5[32] = new byte[]{-33, -50, -81, -39, -118, -97, 120, 109, 89, 70, 106, -106, -77, 113, -4, 107, 5, -42, 47, -58, -34, -94, 74, 62};
      _b_5b12d5[33] = new byte[]{37, 54, 99, 102, 43, 113, -10, -48, -2};
      _b_5b12d5[34] = new byte[]{-93, 52, 12, 16, -95, 108, -116};
      _b_5b12d5[35] = new byte[]{-119, -64, -50, -74, -48};
      _b_5b12d5[36] = new byte[]{-78, -123, -79, 33, -1, -47};
   }

   private static String _native_api_49(SqlSettings var0, File var1) {
      if ((9978 * 9979 & 1) != 0) {
         throw null;
      } else {
         SqlStorage.DatasetKey var2 = new SqlStorage.DatasetKey(_jvm_bridge_75(var0), var1.toPath().toAbsolutePath().normalize());
         synchronized (_jvm_bridge_76()) {
            String var4 = (String)_jvm_bridge_77().get(var2);
            if (var4 != null) {
               return var4;
            }
         }

         String var3 = _jvm_bridge_78(var0, var1);
         synchronized (_jvm_bridge_79()) {
            _jvm_bridge_80().put(var2, var3);
            if (_jvm_bridge_81().size() > -63756864 + 63756992) {
               Iterator var5 = _jvm_bridge_82().keySet().iterator();
               var5.next();
               var5.remove();
            }

            return var3;
         }
      }
   }

   private static SqlSettings _native_api_50() {
      if ((5819 * 5820 & 1) != 0) {
         throw null;
      } else {
         SqlSettings var0 = _jvm_bridge_83();
         if (var0 == null) {
            synchronized (SqlStorage.class) {
               if (_jvm_bridge_84() == null) {
                  settings = _jvm_bridge_85(JavaPlugin.getProvidingPlugin(SqlStorage.class));
               }

               var0 = _jvm_bridge_86();
            }
         }

         return var0;
      }
   }

   private static void _native_api_51(SqlSettings var0) {
      switch ((1431 * 1432 & 1) != 0 ? -661326763 : 2112749200) {
         case -661326763:
            throw null;
         case 2112749200:
            _jvm_bridge_87();
            settings = Objects.requireNonNull(var0);
            return;
         default:
            throw null;
      }
   }

   private static File _native_api_52(String var0) {
      switch ((6513 * 6514 & 1) != 0 ? -1556078756 : -1206289644) {
         case -1556078756:
            throw null;
         case -1206289644:
            return _jvm_bridge_89(_jvm_bridge_88()).resolve(var0).toFile();
         default:
            throw null;
      }
   }

   private static Connection _native_api_53(File var0) {
      if ((1194 * 1195 & 1) != 0) {
         throw null;
      } else {
         SqlSettings var1 = _jvm_bridge_90();
         String var2 = _jvm_bridge_91(var1, var0);

         try {
            return _jvm_bridge_94((SqlStorage.Pool)_jvm_bridge_92().computeIfAbsent(var2, _jvm_bridge_93(var1, var0)));
         } catch (SqlStorageException var6) {
            if (_jvm_bridge_95(var6) instanceof SQLException var4) {
               throw var4;
            } else {
               throw var6;
            }
         }
      }
   }

   private static Connection _native_api_54(String var0) {
      switch ((4026 * 4027 & 1) != 0 ? 776988516 : 916746096) {
         case 776988516:
            throw null;
         case 916746096:
            return _jvm_bridge_97(_jvm_bridge_96(var0));
         default:
            throw null;
      }
   }

   private static Connection _native_api_55(String var0) {
      switch ((1088 * 1089 & 1) != 0 ? -796921781 : -1727292814) {
         case -1727292814:
            return _jvm_bridge_99(_jvm_bridge_98(var0));
         case -796921781:
            throw null;
         default:
            throw null;
      }
   }

   private static boolean _native_api_56() {
      switch ((5535 * 5536 & 1) != 0 ? 324124250 : 1565589863) {
         case 324124250:
            throw null;
         case 1565589863:
            return _jvm_bridge_101(_jvm_bridge_100());
         default:
            throw null;
      }
   }

   private static String _native_api_57(File var0) {
      switch ((3101 * 3102 & 1) != 0 ? 584734962 : 947355551) {
         case 584734962:
            throw null;
         case 947355551:
            return _jvm_bridge_103(_jvm_bridge_102(), var0);
         default:
            throw null;
      }
   }

   private static String _native_api_58() {
      switch ((8213 * 8214 & 1) != 0 ? -829381272 : 19895857) {
         case -829381272:
            throw null;
         case 19895857:
            return _jvm_bridge_105(_jvm_bridge_104());
         default:
            throw null;
      }
   }

   private static String _native_api_59() {
      switch ((1180 * 1181 & 1) != 0 ? 277664780 : 1870393494) {
         case 277664780:
            throw null;
         case 1870393494:
            return _jvm_bridge_107(_jvm_bridge_106());
         default:
            throw null;
      }
   }

   private static String _native_api_60() {
      switch ((2205 * 2206 & 1) != 0 ? 1040879309 : -507952730) {
         case -507952730:
            return _jvm_bridge_109(_jvm_bridge_108());
         case 1040879309:
            throw null;
         default:
            throw null;
      }
   }

   private static SqlDialect _native_api_61(SqlSettings var0, File var1) {
      if ((8260 * 8261 & 1) != 0) {
         throw null;
      } else {
         String var2 = _jvm_bridge_110(var0, var1);
         String var5 = _jvm_bridge_111(var0);
         String var3 = var5 + var2 + new String(new char[]{(char)(13427 ^ 13356)});
         if (var3.length() > (187139670 ^ -187139626) + ((187139670 & -187139626) << 1)) {
            try {
               String var10000 = var3.substring((182134575 ^ -182134575) + ((182134575 & -182134575) << 1), 80486426 ^ 80486401);
               String var6 = HexFormat.of()
                  .formatHex(
                     MessageDigest.getInstance(
                           new String(
                              new char[]{
                                 (char)(24766 ^ 24813),
                                 (char)(10561 ^ 10505),
                                 (char)(14510 ^ 14575),
                                 (char)(31523 ^ 31502),
                                 (char)(19333 ^ 19383),
                                 (char)('鈄' ^ '鈱'),
                                 (char)('맅' ^ '맳')
                              }
                           )
                        )
                        .digest(var3.getBytes(StandardCharsets.UTF_8)),
                     -119685380 + 119685380,
                     -168459791 + 168459798
                  );
               var5 = var10000;
               var3 = var5 + new String(new char[]{(char)(16910 ^ 16977)}) + var6 + new String(new char[]{(char)('닲' ^ '늭')});
            } catch (Exception var7) {
               throw new IllegalStateException(var7);
            }
         }

         return (SqlDialect)_jvm_bridge_112().computeIfAbsent(var2, _jvm_bridge_113(var0, var3));
      }
   }

   private static Connection _native_api_62(Connection var0, String var1) {
      switch ((1039 * 1040 & 1) != 0 ? -1352388981 : 1315699131) {
         case -1352388981:
            throw null;
         case 1315699131:
            return _jvm_bridge_117(_jvm_bridge_116(_jvm_bridge_114(), _jvm_bridge_115(var1)), var0);
         default:
            throw null;
      }
   }

   private static Connection _native_api_63(Connection var0, File var1) {
      switch ((4001 * 4002 & 1) != 0 ? -847514469 : 225189067) {
         case -847514469:
            throw null;
         case 225189067:
            return _jvm_bridge_120(_jvm_bridge_119(_jvm_bridge_118(), var1), var0);
         default:
            throw null;
      }
   }

   private static File _native_api_64(String var0) {
      switch ((7588 * 7589 & 1) != 0 ? -367400792 : 884191597) {
         case -367400792:
            throw null;
         case 884191597:
            label248: {
               String var1 = Objects.toString(var0, "");

               var1_1 = switch (var1.startsWith(_str_11fd5f(0, 378768744)) ? 239584850 : 493367715) {
                  case 239584850 -> {
                     yield var1.substring(-186023940 + 186023952);
                     switch (1113417542) {
                        case 1113417542:
                        default:
                           throw null;
                     }
                  }
                  case 493367715 -> {
                     switch (var1.startsWith(_str_11fd5f(1, -2002345014)) ? -1703010010 : -1231682368) {
                        case -1703010010:
                           String var11 = var1.substring(-73835028 + 73835036)
                              .replaceFirst(_str_11fd5f(2, 721184740), "")
                              .split(_str_11fd5f(3, -868908419), (241075737 ^ -241075735) + ((241075737 & -241075735) << 1))[-209368829 + 209368829];
                           yield var11 + _str_11fd5f(4, 1850709496);
                           switch (1320269276) {
                              case 1320269276:
                              default:
                                 throw null;
                           }
                        case -1231682368:
                           switch (!var1.startsWith(_str_11fd5f(5, 25706561)) ? -1558629636 : -1398377782) {
                              case -1558629636:
                                 switch (var1.startsWith(_str_11fd5f(6, -1545681453)) ? -1783282565 : -647440220) {
                                    case -1783282565:
                                       break;
                                    case -647440220:
                                    default:
                                       throw null;
                                 }
                              case -1398377782:
                                 String var10000;
                                 int var2 = var1.indexOf(-182793805 + 182793852, var1.indexOf(_str_11fd5f(7, 1159152263)) + -160437868 + 160437871);
                                 label158:
                                 switch (var2 < 0 ? -119092891 : -2138351076) {
                                    case -2138351076:
                                       String var7 = var1.substring(var2 + (212965465 ^ -212965464) + ((212965465 & -212965464) << 1))
                                          .split(_str_11fd5f(9, -1721601790), (260768549 ^ -260768547) + ((260768549 & -260768547) << 1))[977421651 ^ 977421651];
                                       var10000 = var7 + _str_11fd5f(4, 1850709496);
                                       break;
                                    case -119092891:
                                       var10000 = _str_11fd5f(8, -416697673);
                                       switch (-763819910) {
                                          case -763819910:
                                             break label158;
                                          default:
                                             throw null;
                                       }
                                    default:
                                       throw null;
                                 }

                                 yield var10000;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  }
                  default -> throw null;
               };
               var1 = switch (!var1.isBlank() ? -1589772778 : 1130253277) {
                  case -1589772778 -> {
                     switch (var1.equals(_str_11fd5f(10, 951610716)) ? 1041199117 : -1019976897) {
                        case -1019976897:
                           Path var8 = Path.of(var1).normalize();
                           switch (var8.isAbsolute() ? 763079287 : -1164676205) {
                              case -1164676205:
                                 Path var3 = _jvm_bridge_122(_jvm_bridge_121()).toAbsolutePath().normalize();
                                 Path var4 = Path.of("").toAbsolutePath().normalize();
                                 switch (var3.startsWith(var4) ? 860089556 : -175359854) {
                                    case 860089556:
                                       Path var5 = var4.relativize(var3);
                                       label144:
                                       switch (!var5.toString().isEmpty() ? 1137598176 : -1807405409) {
                                          case -1807405409:
                                             break;
                                          case 1137598176:
                                             switch (var8.startsWith(var5) ? 138701294 : -1851717238) {
                                                case -1851717238:
                                                   break label144;
                                                case 138701294:
                                                   return var3.resolve(var5.relativize(var8)).normalize().toFile();
                                                default:
                                                   throw null;
                                             }
                                          default:
                                             throw null;
                                       }
                                    case -175359854:
                                       Path var9 = var3.getParent();
                                       switch (var9 != null ? -1990459595 : -2143494104) {
                                          case -1990459595:
                                             label133:
                                             switch (var9.getFileName() != null ? 1488604453 : -2036667307) {
                                                case -2036667307:
                                                   break;
                                                case 1488604453:
                                                   switch (var3.getFileName() != null ? 1229208891 : -826590512) {
                                                      case -826590512:
                                                         break label133;
                                                      case 1229208891:
                                                         String var12 = var9.getFileName().toString();
                                                         String[] var10001 = new String[-232768340 ^ -232768339];
                                                         var10001[-161674377 + 161674377] = var3.getFileName().toString();
                                                         Path var6 = Path.of(var12, var10001);
                                                         switch (var8.startsWith(var6) ? -472518484 : -112313857) {
                                                            case -472518484:
                                                               return var3.resolve(var6.relativize(var8)).normalize().toFile();
                                                            case -112313857:
                                                               switch (var8.getNameCount() > (92354501 ^ -92354500) + ((92354501 & -92354500) << 1)
                                                                  ? -107345098
                                                                  : -83748039) {
                                                                  case -107345098:
                                                                     switch (var8.getName(-145919555 + 145919555)
                                                                           .toString()
                                                                           .equalsIgnoreCase(var9.getFileName().toString())
                                                                        ? 1810545095
                                                                        : 3843997) {
                                                                        case 3843997:
                                                                           break label133;
                                                                        case 1810545095:
                                                                           throw new IllegalArgumentException(_str_11fd5f(12, 2081128861));
                                                                        default:
                                                                           throw null;
                                                                     }
                                                                  case -83748039:
                                                                     break label133;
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
                                          case -2143494104:
                                             Path var10 = var3.resolve(var8).normalize();
                                             switch (!var10.startsWith(var3) ? 1455724735 : -1230599702) {
                                                case -1230599702:
                                                   return var10.toFile();
                                                case 1455724735:
                                                   throw new IllegalArgumentException(_str_11fd5f(13, 507791532));
                                                default:
                                                   throw null;
                                             }
                                          default:
                                             throw null;
                                       }
                                    default:
                                       throw null;
                                 }
                              case 763079287:
                                 return var8.toFile();
                              default:
                                 throw null;
                           }
                        case 1041199117:
                           break;
                        default:
                           throw null;
                     }
                  }
                  case 1130253277 -> _str_11fd5f(11, -621710324);
                  default -> throw null;
               };
            }
         default:
            throw null;
      }
   }

   private static <T> T _native_api_65(T var0) {
      if ((9875 * 9876 & 1) != 0) {
         throw null;
      } else {
         try {
            String var1 = (String)var0.getClass().getMethod(_str_11fd5f(14, -1315223914)).invoke(var0);
            File var2 = _jvm_bridge_123(var1);
            SqlSettings var3 = _jvm_bridge_124();
            if (!_jvm_bridge_125(var3)) {
               Files.createDirectories(_jvm_bridge_126(var3, var2).getParent());
            }

            _jvm_bridge_128(var0, _str_11fd5f(15, 1406355424), String.class, _jvm_bridge_127(var3, var2));
            _jvm_bridge_130(var0, _str_11fd5f(16, -169489684), String.class, _jvm_bridge_129(var3));
            _jvm_bridge_133(var0, _str_11fd5f(17, -1757520263), String.class, _jvm_bridge_131(var3) ? _jvm_bridge_132(var3) : "");
            _jvm_bridge_136(var0, _str_11fd5f(18, 158623201), String.class, _jvm_bridge_134(var3) ? _jvm_bridge_135(var3) : "");
            _jvm_bridge_139(
               var0,
               _str_11fd5f(19, -1467153505),
               int.class,
               _jvm_bridge_137(var3) ? _jvm_bridge_138(var3) : (101446154 ^ -101446153) + ((101446154 & -101446153) << 1)
            );
            _jvm_bridge_140(var0, _str_11fd5f(20, 1254633848), int.class, (259650657 ^ -259650656) + ((259650657 & -259650656) << 1));
            _jvm_bridge_142(var0, _str_11fd5f(21, -333504424), long.class, _jvm_bridge_141(var3));
            _jvm_bridge_144(var0, _str_11fd5f(22, -1906867624), long.class, _jvm_bridge_143(var3));
            _jvm_bridge_146(var0, _str_11fd5f(23, 543819849), long.class, _jvm_bridge_145(var3));
            return (T)var0;
         } catch (Exception var4) {
            throw new SqlStorageException(_str_11fd5f(24, -1012789510), _jvm_bridge_147(var4));
         }
      }
   }

   private static void _native_api_66(Object var0, String var1, Class<?> var2, Object var3) {
      switch ((4059 * 4060 & 1) != 0 ? -66781691 : 2108419301) {
         case -66781691:
            throw null;
         case 2108419301:
            Class var10000 = var0.getClass();
            Class[] var10002 = new Class[(177423767 ^ -177423766) + ((177423767 & -177423766) << 1)];
            var10002[-246198069 + 246198069] = var2;
            Method var4 = var10000.getMethod(var1, var10002);
            Object[] var5 = new Object[(254995971 ^ -254995970) + ((254995971 & -254995970) << 1)];
            var5[1387888118 ^ 1387888118] = var3;
            var4.invoke(var0, var5);
            return;
         default:
            throw null;
      }
   }

   private static Throwable _native_api_67(Throwable var0) {
      switch ((6302 * 6303 & 1) != 0 ? -420785730 : -631502383) {
         case -631502383:
            return switch (var0 instanceof InvocationTargetException ? -105969259 : 1951918677) {
               case -105969259 -> {
                  InvocationTargetException var1 = (InvocationTargetException)var0;
                  switch (var1.getCause() != null ? -606112163 : 112900769) {
                     case -606112163:
                        yield var1.getCause();
                        switch (-147175935) {
                           case -147175935:
                           default:
                              throw null;
                        }
                     case 112900769:
                        break;
                     default:
                        throw null;
                  }
               }
               case 1951918677 -> var0;
               default -> throw null;
            };
         case -420785730:
            throw null;
         default:
            throw null;
      }
   }

   private static DataSource _native_api_68(final File var0) {
      switch ((7179 * 7180 & 1) != 0 ? 442725144 : -561373925) {
         case -561373925:
            return new DataSource() {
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
               private static String[] _c_fdc0a4;
               private static byte[][] _b_d2a74c;

               @Override
               public Connection getConnection() throws SQLException {
                  return this._native_api_15();
               }

               @Override
               public Connection getConnection(String var1, String var2) throws SQLException {
                  return this._native_api_16(var1, var2);
               }

               @Override
               public PrintWriter getLogWriter() {
                  return this._native_api_17();
               }

               @Override
               public void setLogWriter(PrintWriter var1) {
                  this._native_api_18(var1);
               }

               @Override
               public void setLoginTimeout(int var1) {
                  this._native_api_19(var1);
               }

               @Override
               public int getLoginTimeout() {
                  return this._native_api_20();
               }

               @Override
               public Logger getParentLogger() {
                  return this._native_api_21();
               }

               @Override
               public <T> T unwrap(Class<T> var1) throws SQLException {
                  return this._native_api_22(var1);
               }

               @Override
               public boolean isWrapperFor(Class<?> var1) {
                  return this._native_api_23(var1);
               }

               private static void _sec_44acec() {
               }

               static {
                  _native_clinit_24();
               }

               private static String _str_3cd4c1(int var0x, int var1) {
                  String var2 = _c_fdc0a4[var0x];
                  switch (var2 != null ? 606194958 : -2037623742) {
                     case -2037623742:
                        byte[] var3 = _b_d2a74c[var0x];
                        byte[] var4 = new byte[var3.length];
                        byte[] var5 = new byte[]{
                           -92,
                           -95,
                           -93,
                           89,
                           -92,
                           -21,
                           103,
                           1,
                           117,
                           -76,
                           -22,
                           -89,
                           -27,
                           78,
                           -126,
                           124,
                           -32,
                           -109,
                           9,
                           -68,
                           88,
                           -20,
                           -20,
                           98,
                           34,
                           103,
                           -68,
                           124,
                           114,
                           68,
                           69,
                           113
                        };
                        int var6 = 0;

                        while (true) {
                           switch (var6 < var3.length ? 730033159 : -511956994) {
                              case -511956994:
                                 String var7 = new String(var4, StandardCharsets.UTF_8);
                                 _c_fdc0a4[var0x] = var7;
                                 return var7;
                              case 730033159:
                                 var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                                 var6++;
                                 switch (-1346524299) {
                                    case -1346524299:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        }
                     case 606194958:
                        return var2;
                     default:
                        throw null;
                  }
               }

               private static void _str_chunk_0() {
                  _b_d2a74c[0] = new byte[]{75, -20, 91, 103, 8, -77, -108, 51, -43, -94, 31, -104, 80, 18};
                  _b_d2a74c[1] = new byte[]{-125, -77, 125, -11, -101, -3, -19, -83, 82, -77, 37, 5, -34, 84, 92, -64, -119, -122, -62, 16, 125, -22, 52, -62};
                  _b_d2a74c[2] = new byte[]{-32, -58, 32, 75, -93, -98, -14, 17, 108};
                  _b_d2a74c[3] = new byte[]{-86, -65, -2, -67, -27, -8, 57};
                  _b_d2a74c[4] = new byte[]{-22, 78, -125, 27, -2};
                  _b_d2a74c[5] = new byte[]{-54, 66, 91, 125, -54, 9};
               }

               private Connection _native_api_15() {
                  switch ((4891 * 4892 & 1) != 0 ? 881353615 : 319109893) {
                     case 319109893:
                        return _jvm_bridge_25(var0);
                     case 881353615:
                        throw null;
                     default:
                        throw null;
                  }
               }

               private Connection _native_api_16(String var1, String var2) {
                  switch ((3045 * 3046 & 1) != 0 ? -2129912734 : 689459753) {
                     case -2129912734:
                        throw null;
                     case 689459753:
                        return _jvm_bridge_26(this);
                     default:
                        throw null;
                  }
               }

               private PrintWriter _native_api_17() {
                  switch ((5431 * 5432 & 1) != 0 ? -659760650 : 1598460220) {
                     case -659760650:
                        throw null;
                     case 1598460220:
                        return null;
                     default:
                        throw null;
                  }
               }

               private void _native_api_18(PrintWriter var1) {
               }

               private void _native_api_19(int var1) {
               }

               private int _native_api_20() {
                  switch ((4874 * 4875 & 1) != 0 ? 1718383541 : 2144764130) {
                     case 1718383541:
                        throw null;
                     case 2144764130:
                        return (int)(_jvm_bridge_28(_jvm_bridge_27()) / (-4967605631339790170L ^ -4967605631339789490L));
                     default:
                        throw null;
                  }
               }

               private Logger _native_api_21() {
                  switch ((4525 * 4526 & 1) != 0 ? -204433467 : -1792106220) {
                     case -1792106220:
                        return Logger.getLogger(
                           new String(
                              new char[]{
                                 (char)(21033 ^ 21099),
                                 (char)('걕' ^ '갧'),
                                 (char)('\ud847' ^ '\ud832'),
                                 (char)('뛥' ^ '뚍'),
                                 (char)('\ue305' ^ '\ue343'),
                                 (char)('袌' ^ '裹'),
                                 (char)('迃' ^ '辭'),
                                 (char)('쬬' ^ '쭿'),
                                 (char)('骆' ^ '髣'),
                                 (char)('\ue224' ^ '\ue250'),
                                 (char)(10485 ^ 10369),
                                 (char)('옂' ^ '왫'),
                                 (char)(28287 ^ 28177),
                                 (char)(15900 ^ 15995),
                                 (char)('쫟' ^ '쪬'),
                                 (char)(15675 ^ 15638),
                                 (char)(19772 ^ 19823),
                                 (char)(29313 ^ 29392),
                                 (char)('\uece4' ^ '\ueca8')
                              }
                           )
                        );
                     case -204433467:
                        throw null;
                     default:
                        throw null;
                  }
               }

               private <T> T _native_api_22(Class<T> var1) {
                  switch ((3153 * 3154 & 1) != 0 ? 1727891187 : 1882620949) {
                     case 1727891187:
                        throw null;
                     case 1882620949:
                        switch (var1.isInstance(this) ? 3977434 : -164332007) {
                           case -164332007:
                              throw new SQLException(
                                 new String(
                                    new char[]{
                                       (char)(22271 ^ 22186),
                                       (char)('묝' ^ '뭳'),
                                       (char)('쥛' ^ '줨'),
                                       (char)('ꀄ' ^ 'ꁱ'),
                                       (char)(8615 ^ 8663),
                                       (char)('\ue7e9' ^ '\ue799'),
                                       (char)('쀄' ^ '쁫'),
                                       (char)('뿹' ^ '뾋'),
                                       (char)(21592 ^ 21548),
                                       (char)('韲' ^ '鞗'),
                                       (char)(32666 ^ 32766),
                                       (char)(16757 ^ 16725),
                                       (char)(8856 ^ 8943),
                                       (char)(20585 ^ 20507),
                                       (char)(31605 ^ 31508),
                                       (char)('\uedc8' ^ '\uedb8'),
                                       (char)(18437 ^ 18549),
                                       (char)('\udf79' ^ '\udf1c'),
                                       (char)('\ue456' ^ '\ue424')
                                    }
                                 )
                              );
                           case 3977434:
                              return (T)var1.cast(this);
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }

               private boolean _native_api_23(Class<?> var1) {
                  switch ((5448 * 5449 & 1) != 0 ? 1103037210 : 1948225309) {
                     case 1103037210:
                        throw null;
                     case 1948225309:
                        return var1.isInstance(this);
                     default:
                        throw null;
                  }
               }

               private static void _native_clinit_24() {
                  _c_fdc0a4 = new String[6];
                  _b_d2a74c = new byte[6][];
                  _str_chunk_0();
                  _sec_44acec();
               }

               private static Connection _jvm_bridge_25(File var0x) {
                  return SqlStorage.open(var0x);
               }

               private static Connection _jvm_bridge_26(DataSource var0x) {
                  return var0x.getConnection();
               }

               private static SqlSettings _jvm_bridge_27() {
                  return SqlStorage.settings();
               }

               private static long _jvm_bridge_28(SqlSettings var0x) {
                  return var0x.connectionTimeout();
               }
            };
         case 442725144:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_69() {
      if ((8644 * 8645 & 1) != 0) {
         throw null;
      } else {
         for (SqlStorage.Pool var1 : _jvm_bridge_148().values()) {
            _jvm_bridge_149(var1);
         }

         _jvm_bridge_150().clear();
         _jvm_bridge_151().clear();
         synchronized (_jvm_bridge_152()) {
            _jvm_bridge_153().clear();
         }

         _jvm_bridge_154();
      }
   }

   private static Connection _native_api_70(SqlSettings var0, File var1) {
      if ((8580 * 8581 & 1) != 0) {
         throw null;
      } else {
         try {
            _jvm_bridge_155(var0, var1);
            if (!_jvm_bridge_156(var0)) {
               Files.createDirectories(_jvm_bridge_157(var0, var1).getParent());
            }

            Driver var2 = (Driver)Class.forName(_jvm_bridge_158(var0), ((-181147872 + 181147873) != 0), SqlStorage.class.getClassLoader())
               .getDeclaredConstructor()
               .newInstance();
            Connection var3 = var2.connect(_jvm_bridge_159(var0, var1), _jvm_bridge_160(var0));
            if (var3 == null) {
               throw new SQLException(
                  new String(
                     new char[]{
                        (char)('씂' ^ '안'),
                        (char)('쟵' ^ '잱'),
                        (char)('헟' ^ '햝'),
                        (char)(17049 ^ 17114),
                        (char)('ꢫ' ^ 'ꢋ'),
                        (char)('\uead0' ^ '\ueab4'),
                        (char)('谑' ^ '豣'),
                        (char)('裬' ^ '袅'),
                        (char)(25754 ^ 25836),
                        (char)(26460 ^ 26425),
                        (char)(15587 ^ 15505),
                        (char)('엁' ^ '엡'),
                        (char)('鉺' ^ '鈈'),
                        (char)(12867 ^ 12838),
                        (char)(24509 ^ 24535),
                        (char)('鉧' ^ '鈂'),
                        (char)('苝' ^ '芾'),
                        (char)(21945 ^ 21965),
                        (char)(15093 ^ 14992),
                        (char)(14647 ^ 14675),
                        (char)('쮈' ^ '쮨'),
                        (char)('뫗' ^ '몴'),
                        (char)(14815 ^ 14768),
                        (char)('슎' ^ '신'),
                        (char)(32579 ^ 32549),
                        (char)(6529 ^ 6632),
                        (char)('\udee2' ^ '\ude85'),
                        (char)('뭭' ^ '묘'),
                        (char)(20109 ^ 20223),
                        (char)(15688 ^ 15661),
                        (char)(15700 ^ 15664),
                        (char)('꺑' ^ '꺱'),
                        (char)(16459 ^ 16425),
                        (char)(22980 ^ 22949),
                        (char)(29958 ^ 30053),
                        (char)('왒' ^ '옹'),
                        (char)(5975 ^ 5938),
                        (char)(28541 ^ 28435),
                        (char)('꜐' ^ 'ꝴ')
                     }
                  )
               );
            } else {
               if (!_jvm_bridge_161(var0)) {
                  try (Statement var4 = var3.createStatement()) {
                     var4.execute(_str_11fd5f(25, 1710799439));
                     var4.execute(_str_11fd5f(26, 120689828));
                     var4.execute(_str_11fd5f(27, -1186259339));
                     var4.execute(_str_11fd5f(28, 1485021324));
                  }
               }

               try {
                  _jvm_bridge_162(var0, var1, var3);
                  _jvm_bridge_163(var0, var1);
               } catch (RuntimeException | Error | SQLException var9) {
                  var3.close();
                  throw var9;
               }

               return var3;
            }
         } catch (SQLException var11) {
            throw var11;
         } catch (Exception var12) {
            String var7 = _jvm_bridge_164(var0);
            throw new SQLException(_str_11fd5f(29, -86327012) + var7 + _str_11fd5f(30, -1676487374), var12);
         }
      }
   }

   private static SqlDialect _native_api_71(SqlSettings var0, String var1, String var2) {
      switch ((9617 * 9618 & 1) != 0 ? 1805764070 : -1058205399) {
         case -1058205399:
            return new SqlDialect(_jvm_bridge_165(var0), var1);
         case 1805764070:
            throw null;
         default:
            throw null;
      }
   }

   private static SqlStorage.Pool _native_api_72(SqlSettings var0, File var1, String var2) {
      switch ((4944 * 4945 & 1) != 0 ? -2078151179 : -1853438268) {
         case -2078151179:
            throw null;
         case -1853438268:
            return new SqlStorage.Pool(var0, var1);
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_73(SqlSettings var0, File var1) {
      return var2 -> _native_api_72(var0, var1, var2);
   }

   private static Function _jvm_bridge_74(SqlSettings var0, String var1) {
      return var2 -> _native_api_71(var0, var1, var2);
   }

   private static Path _jvm_bridge_75(SqlSettings var0) {
      return var0.root();
   }

   private static LinkedHashMap _jvm_bridge_76() {
      return _f_5c0fe2();
   }

   private static LinkedHashMap _jvm_bridge_77() {
      return _f_32071c();
   }

   private static String _jvm_bridge_78(SqlSettings var0, File var1) {
      return var0.dataset(var1);
   }

   private static LinkedHashMap _jvm_bridge_79() {
      return _f_b96b2d();
   }

   private static LinkedHashMap _jvm_bridge_80() {
      return _f_2a450f();
   }

   private static LinkedHashMap _jvm_bridge_81() {
      return _f_1d875c();
   }

   private static LinkedHashMap _jvm_bridge_82() {
      return _f_19054e();
   }

   private static SqlSettings _jvm_bridge_83() {
      return _f_1910d2();
   }

   private static SqlSettings _jvm_bridge_84() {
      return _f_242095();
   }

   private static SqlSettings _jvm_bridge_85(JavaPlugin var0) {
      return SqlSettings.load(var0);
   }

   private static SqlSettings _jvm_bridge_86() {
      return _f_a90bf0();
   }

   private static void _jvm_bridge_87() {
      close();
   }

   private static SqlSettings _jvm_bridge_88() {
      return settings();
   }

   private static Path _jvm_bridge_89(SqlSettings var0) {
      return var0.root();
   }

   private static SqlSettings _jvm_bridge_90() {
      return settings();
   }

   private static String _jvm_bridge_91(SqlSettings var0, File var1) {
      return datasetId(var0, var1);
   }

   private static ConcurrentMap _jvm_bridge_92() {
      return _f_4e5da8();
   }

   private static Function _jvm_bridge_93(SqlSettings var0, File var1) {
      return _lambda_bridge_26(var0, var1);
   }

   private static Connection _jvm_bridge_94(SqlStorage.Pool var0) {
      return var0.borrow();
   }

   private static Throwable _jvm_bridge_95(SqlStorageException var0) {
      return var0.getCause();
   }

   private static File _jvm_bridge_96(String var0) {
      return file(var0);
   }

   private static Connection _jvm_bridge_97(File var0) {
      return open(var0);
   }

   private static File _jvm_bridge_98(String var0) {
      return legacyFile(var0);
   }

   private static Connection _jvm_bridge_99(File var0) {
      return open(var0);
   }

   private static SqlSettings _jvm_bridge_100() {
      return settings();
   }

   private static boolean _jvm_bridge_101(SqlSettings var0) {
      return var0.mysql();
   }

   private static SqlSettings _jvm_bridge_102() {
      return settings();
   }

   private static String _jvm_bridge_103(SqlSettings var0, File var1) {
      return var0.url(var1);
   }

   private static SqlSettings _jvm_bridge_104() {
      return settings();
   }

   private static String _jvm_bridge_105(SqlSettings var0) {
      return var0.driver();
   }

   private static SqlSettings _jvm_bridge_106() {
      return settings();
   }

   private static String _jvm_bridge_107(SqlSettings var0) {
      return var0.username();
   }

   private static SqlSettings _jvm_bridge_108() {
      return settings();
   }

   private static String _jvm_bridge_109(SqlSettings var0) {
      return var0.password();
   }

   private static String _jvm_bridge_110(SqlSettings var0, File var1) {
      return datasetId(var0, var1);
   }

   private static String _jvm_bridge_111(SqlSettings var0) {
      return var0.tablePrefix();
   }

   private static ConcurrentMap _jvm_bridge_112() {
      return _f_274130();
   }

   private static Function _jvm_bridge_113(SqlSettings var0, String var1) {
      return _lambda_bridge_27(var0, var1);
   }

   private static SqlSettings _jvm_bridge_114() {
      return settings();
   }

   private static File _jvm_bridge_115(String var0) {
      return legacyFile(var0);
   }

   private static SqlDialect _jvm_bridge_116(SqlSettings var0, File var1) {
      return dialect(var0, var1);
   }

   private static Connection _jvm_bridge_117(SqlDialect var0, Connection var1) {
      return var0.wrap(var1);
   }

   private static SqlSettings _jvm_bridge_118() {
      return settings();
   }

   private static SqlDialect _jvm_bridge_119(SqlSettings var0, File var1) {
      return dialect(var0, var1);
   }

   private static Connection _jvm_bridge_120(SqlDialect var0, Connection var1) {
      return var0.wrap(var1);
   }

   private static SqlSettings _jvm_bridge_121() {
      return settings();
   }

   private static Path _jvm_bridge_122(SqlSettings var0) {
      return var0.root();
   }

   private static File _jvm_bridge_123(String var0) {
      return legacyFile(var0);
   }

   private static SqlSettings _jvm_bridge_124() {
      return settings();
   }

   private static boolean _jvm_bridge_125(SqlSettings var0) {
      return var0.mysql();
   }

   private static Path _jvm_bridge_126(SqlSettings var0, File var1) {
      return var0.sqliteFile(var1);
   }

   private static String _jvm_bridge_127(SqlSettings var0, File var1) {
      return var0.url(var1);
   }

   private static void _jvm_bridge_128(Object var0, String var1, Class var2, Object var3) {
      set(var0, var1, var2, var3);
   }

   private static String _jvm_bridge_129(SqlSettings var0) {
      return var0.driver();
   }

   private static void _jvm_bridge_130(Object var0, String var1, Class var2, Object var3) {
      set(var0, var1, var2, var3);
   }

   private static boolean _jvm_bridge_131(SqlSettings var0) {
      return var0.mysql();
   }

   private static String _jvm_bridge_132(SqlSettings var0) {
      return var0.username();
   }

   private static void _jvm_bridge_133(Object var0, String var1, Class var2, Object var3) {
      set(var0, var1, var2, var3);
   }

   private static boolean _jvm_bridge_134(SqlSettings var0) {
      return var0.mysql();
   }

   private static String _jvm_bridge_135(SqlSettings var0) {
      return var0.password();
   }

   private static void _jvm_bridge_136(Object var0, String var1, Class var2, Object var3) {
      set(var0, var1, var2, var3);
   }

   private static boolean _jvm_bridge_137(SqlSettings var0) {
      return var0.mysql();
   }

   private static int _jvm_bridge_138(SqlSettings var0) {
      return var0.maximumPoolSize();
   }

   private static void _jvm_bridge_139(Object var0, String var1, Class var2, Object var3) {
      set(var0, var1, var2, var3);
   }

   private static void _jvm_bridge_140(Object var0, String var1, Class var2, Object var3) {
      set(var0, var1, var2, var3);
   }

   private static long _jvm_bridge_141(SqlSettings var0) {
      return var0.connectionTimeout();
   }

   private static void _jvm_bridge_142(Object var0, String var1, Class var2, Object var3) {
      set(var0, var1, var2, var3);
   }

   private static long _jvm_bridge_143(SqlSettings var0) {
      return var0.idleTimeout();
   }

   private static void _jvm_bridge_144(Object var0, String var1, Class var2, Object var3) {
      set(var0, var1, var2, var3);
   }

   private static long _jvm_bridge_145(SqlSettings var0) {
      return var0.maxLifetime();
   }

   private static void _jvm_bridge_146(Object var0, String var1, Class var2, Object var3) {
      set(var0, var1, var2, var3);
   }

   private static Throwable _jvm_bridge_147(Throwable var0) {
      return unwrap(var0);
   }

   private static ConcurrentMap _jvm_bridge_148() {
      return _f_91626e();
   }

   private static void _jvm_bridge_149(SqlStorage.Pool var0) {
      var0.close();
   }

   private static ConcurrentMap _jvm_bridge_150() {
      return _f_5cbd9a();
   }

   private static ConcurrentMap _jvm_bridge_151() {
      return _f_e6809b();
   }

   private static LinkedHashMap _jvm_bridge_152() {
      return _f_970fea();
   }

   private static LinkedHashMap _jvm_bridge_153() {
      return _f_b45dca();
   }

   private static void _jvm_bridge_154() {
      SqlDocuments.reset();
   }

   private static void _jvm_bridge_155(SqlSettings var0, File var1) {
      SqlBackendState.check(var0, var1);
   }

   private static boolean _jvm_bridge_156(SqlSettings var0) {
      return var0.mysql();
   }

   private static Path _jvm_bridge_157(SqlSettings var0, File var1) {
      return var0.sqliteFile(var1);
   }

   private static String _jvm_bridge_158(SqlSettings var0) {
      return var0.driver();
   }

   private static String _jvm_bridge_159(SqlSettings var0, File var1) {
      return var0.url(var1);
   }

   private static Properties _jvm_bridge_160(SqlSettings var0) {
      return var0.properties();
   }

   private static boolean _jvm_bridge_161(SqlSettings var0) {
      return var0.mysql();
   }

   private static void _jvm_bridge_162(SqlSettings var0, File var1, Connection var2) {
      SqlMigration.ensure(var0, var1, var2);
   }

   private static void _jvm_bridge_163(SqlSettings var0, File var1) {
      SqlBackendState.record(var0, var1);
   }

   private static String _jvm_bridge_164(SqlSettings var0) {
      return var0.backend();
   }

   private static boolean _jvm_bridge_165(SqlSettings var0) {
      return var0.mysql();
   }

   private static record DatasetKey(Path root, Path legacy) {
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
      private static String[] _c_b7bbbe;
      private static byte[][] _b_f0a6a0;

      @Override
      public final String toString() {
         return this._native_api_10();
      }

      @Override
      public final int hashCode() {
         return this._native_api_11();
      }

      @Override
      public final boolean equals(Object var1) {
         return this._native_api_12(var1);
      }

      public Path root() {
         return this._native_api_13();
      }

      public Path legacy() {
         return this._native_api_14();
      }

      private static void _sec_e42c63() {
      }

      static {
         _native_clinit_15();
      }

      private static String _str_792e3c(int var0, int var1) {
         String var2 = _c_b7bbbe[var0];
         switch (var2 != null ? 60711410 : -1403835914) {
            case -1403835914:
               byte[] var3 = _b_f0a6a0[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -92,
                  23,
                  17,
                  -58,
                  -20,
                  28,
                  35,
                  -76,
                  -115,
                  4,
                  85,
                  11,
                  -21,
                  -9,
                  -90,
                  -102,
                  -107,
                  11,
                  124,
                  43,
                  2,
                  5,
                  -120,
                  -107,
                  68,
                  -15,
                  -128,
                  49,
                  -111,
                  -115,
                  40,
                  38
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -251402190 : 2142108664) {
                     case -251402190:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-1030035637) {
                           case -1030035637:
                              continue;
                           default:
                              throw null;
                        }
                     case 2142108664:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_b7bbbe[var0] = var7;
                        return var7;
                     default:
                        throw null;
                  }
               }
            case 60711410:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_f0a6a0[0] = new byte[]{79, 80, -97, -122, 68, 78, -90, -8, 41, 24, -42, 74, 90, -95};
         _b_f0a6a0[1] = new byte[]{-87, 89, -70, 20, -7, 86, -36, 102, -128, 95, -17, -41, -6, -79, 13, 88, -42, 66, -62, -7, 13, 95, 37, 75};
         _b_f0a6a0[2] = new byte[]{-2, -99, -27, -86, -11, -124, -63, -38, -118};
         _b_f0a6a0[3] = new byte[]{72, 98, 58, 92, 79, 100, 11};
         _b_f0a6a0[4] = new byte[]{15, 49, 68, -6, 83};
         _b_f0a6a0[5] = new byte[]{36, -51, -104, -100, 108, -57};
      }

      private String _native_api_10() {
         switch ((9226 * 9227 & 1) != 0 ? 1911746052 : 1711169160) {
            case 1711169160:
               return _jvm_bridge_16(this);
            case 1911746052:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_11() {
         switch ((4134 * 4135 & 1) != 0 ? 481143391 : 465096789) {
            case 465096789:
               return _jvm_bridge_17(this);
            case 481143391:
               throw null;
            default:
               throw null;
         }
      }

      private boolean _native_api_12(Object var1) {
         switch ((5254 * 5255 & 1) != 0 ? 1209714043 : -1849722039) {
            case -1849722039:
               return _jvm_bridge_18(this, var1);
            case 1209714043:
               throw null;
            default:
               throw null;
         }
      }

      private Path _native_api_13() {
         switch ((1916 * 1917 & 1) != 0 ? 4007180 : -344513769) {
            case -344513769:
               return this.root;
            case 4007180:
               throw null;
            default:
               throw null;
         }
      }

      private Path _native_api_14() {
         switch ((4739 * 4740 & 1) != 0 ? 1359304578 : -487665707) {
            case -487665707:
               return this.legacy;
            case 1359304578:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_15() {
         _c_b7bbbe = new String[6];
         _b_f0a6a0 = new byte[6][];
         _str_chunk_0();
         _sec_e42c63();
      }

      private static String _jvm_bridge_16(SqlStorage.DatasetKey var0) {
         return ("SqlStorage.DatasetKey[root=" + (var0).root() + ", legacy=" + (var0).legacy() + "]");
      }

      private static int _jvm_bridge_17(SqlStorage.DatasetKey var0) {
         return java.util.Objects.hash((var0).root(), (var0).legacy());
      }

      private static boolean _jvm_bridge_18(SqlStorage.DatasetKey var0, Object var1) {
         return ((var1) instanceof SqlStorage.DatasetKey _o && java.util.Objects.equals((var0).root(), _o.root()) && java.util.Objects.equals((var0).legacy(), _o.legacy()));
      }
   }

   private static record Entry(Connection connection, long created, long returned) {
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
      private static String[] _c_fb858c;
      private static byte[][] _b_ef1b55;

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

      public Connection connection() {
         return this._native_api_14();
      }

      public long created() {
         return this._native_api_15();
      }

      public long returned() {
         return this._native_api_16();
      }

      private static void _sec_e8088f() {
      }

      static {
         _native_clinit_17();
      }

      private static String _str_7c6859(int var0, int var1) {
         String var2 = _c_fb858c[var0];
         switch (var2 != null ? -896111212 : 1463059674) {
            case -896111212:
               return var2;
            case 1463059674:
               byte[] var3 = _b_ef1b55[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -46,
                  -114,
                  -23,
                  -98,
                  48,
                  71,
                  -98,
                  12,
                  70,
                  -116,
                  -125,
                  -26,
                  23,
                  10,
                  12,
                  125,
                  3,
                  8,
                  23,
                  -105,
                  3,
                  4,
                  -79,
                  -97,
                  -89,
                  -77,
                  -112,
                  -9,
                  36,
                  -100,
                  -24,
                  113
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 1196384448 : -929576931) {
                     case -929576931:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_fb858c[var0] = var7;
                        return var7;
                     case 1196384448:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-475188007) {
                           case -475188007:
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
         _b_ef1b55[0] = new byte[]{103, -17, -123, -126, -58, 51, -7, 28, -68, -74, -30, -5, -8, 122};
         _b_ef1b55[1] = new byte[]{-64, 21, -96, 16, 58, -40, -125, -126, 84, 2, -37, 102, 25, -103, 69, -29, 95, -108, 75, 25, 19, -117, -2, 29};
         _b_ef1b55[2] = new byte[]{-48, -91, -2, -82, 113, 126, -97, 62, 25};
         _b_ef1b55[3] = new byte[]{-107, 112, 33, 88, 56, -76, 85};
         _b_ef1b55[4] = new byte[]{105, 93, 93, -2, -97};
         _b_ef1b55[5] = new byte[]{-58, 25, -126, -104, 36, -47};
      }

      private String _native_api_11() {
         switch ((351 * 352 & 1) != 0 ? 470181992 : -532949995) {
            case -532949995:
               return _jvm_bridge_18(this);
            case 470181992:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_12() {
         switch ((1489 * 1490 & 1) != 0 ? 104482154 : -72508310) {
            case -72508310:
               return _jvm_bridge_19(this);
            case 104482154:
               throw null;
            default:
               throw null;
         }
      }

      private boolean _native_api_13(Object var1) {
         switch ((7604 * 7605 & 1) != 0 ? 1645610203 : 53538443) {
            case 53538443:
               return _jvm_bridge_20(this, var1);
            case 1645610203:
               throw null;
            default:
               throw null;
         }
      }

      private Connection _native_api_14() {
         switch ((5625 * 5626 & 1) != 0 ? 69116381 : 1033013472) {
            case 69116381:
               throw null;
            case 1033013472:
               return this.connection;
            default:
               throw null;
         }
      }

      private long _native_api_15() {
         switch ((2598 * 2599 & 1) != 0 ? 1277215765 : 1127189089) {
            case 1127189089:
               return this.created;
            case 1277215765:
               throw null;
            default:
               throw null;
         }
      }

      private long _native_api_16() {
         switch ((9959 * 9960 & 1) != 0 ? 1064991671 : 963657794) {
            case 963657794:
               return this.returned;
            case 1064991671:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_17() {
         _c_fb858c = new String[6];
         _b_ef1b55 = new byte[6][];
         _str_chunk_0();
         _sec_e8088f();
      }

      private static String _jvm_bridge_18(SqlStorage.Entry var0) {
         return ("SqlStorage.Entry[connection=" + (var0).connection() + ", created=" + (var0).created() + ", returned=" + (var0).returned() + "]");
      }

      private static int _jvm_bridge_19(SqlStorage.Entry var0) {
         return java.util.Objects.hash((var0).connection(), (var0).created(), (var0).returned());
      }

      private static boolean _jvm_bridge_20(SqlStorage.Entry var0, Object var1) {
         return ((var1) instanceof SqlStorage.Entry _o && java.util.Objects.equals((var0).connection(), _o.connection()) && java.util.Objects.equals((var0).created(), _o.created()) && java.util.Objects.equals((var0).returned(), _o.returned()));
      }
   }

   private static final class Pool {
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
      final SqlSettings config;
      final File legacy;
      final SqlDialect dialect;
      final int maximum;
      final BlockingQueue<SqlStorage.Entry> idle = new LinkedBlockingQueue<>();
      final Set<Connection> all = ConcurrentHashMap.newKeySet();
      final AtomicInteger count = new AtomicInteger();
      volatile boolean closed;
      private static String[] _c_e705e2;
      private static byte[][] _b_e8cc32;

      Pool(SqlSettings var1, File var2) {
         this.config = var1;
         this.legacy = var2;
         this.dialect = SqlStorage.dialect(var1, var2);
         this.maximum = var1.mysql() ? var1.maximumPoolSize() : 1;
      }

      Connection borrow() throws SQLException {
         return this._native_api_15();
      }

      boolean expired(SqlStorage.Entry var1) {
         return this._native_api_16(var1);
      }

      Connection lease(SqlStorage.Entry var1) {
         return this._native_api_17(var1);
      }

      void release(SqlStorage.Entry var1) {
         this._native_api_18(var1);
      }

      void discard(Connection var1) {
         this._native_api_19(var1);
      }

      void close() {
         this._native_api_20();
      }

      private static InvocationHandler _lambda_bridge_8(SqlStorage.Pool var0, AtomicBoolean var1, SqlStorage.Entry var2, Connection var3) {
         switch ((7413 * 7414 & 1) != 0 ? -153564811 : 303091562) {
            case -153564811:
               throw null;
            case 303091562:
               return _jvm_bridge_22(var0, var1, var2, var3);
            default:
               throw null;
         }
      }

      private static void _sec_becdd0() {
      }

      static {
         _native_clinit_23();
      }

      private static String _str_5dfec0(int var0, int var1) {
         String var2 = _c_e705e2[var0];
         switch (var2 != null ? -2090536344 : 666759747) {
            case -2090536344:
               return var2;
            case 666759747:
               byte[] var3 = _b_e8cc32[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -85,
                  113,
                  21,
                  59,
                  12,
                  -70,
                  -12,
                  48,
                  -93,
                  106,
                  -124,
                  40,
                  50,
                  -105,
                  2,
                  -79,
                  -18,
                  -72,
                  76,
                  17,
                  75,
                  84,
                  86,
                  58,
                  -95,
                  -10,
                  32,
                  26,
                  113,
                  -41,
                  -81,
                  3
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 1201846673 : 2004362772) {
                     case 1201846673:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (433365850) {
                           case 433365850:
                              continue;
                           default:
                              throw null;
                        }
                     case 2004362772:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_e705e2[var0] = var7;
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
         _b_e8cc32[0] = new byte[]{
            -41,
            -10,
            -115,
            37,
            75,
            33,
            109,
            59,
            -30,
            -26,
            12,
            115,
            112,
            31,
            -121,
            -66,
            -78,
            63,
            -57,
            74,
            24,
            -46,
            -56,
            97,
            -57,
            78,
            -128,
            65,
            39,
            81,
            45,
            22,
            -5,
            -5,
            -115,
            41,
            86,
            61
         };
         _b_e8cc32[1] = new byte[]{
            -24, 75, -123, -2, 127, -66, 70, -69, -42, 98, 44, -92, 77, -110, -2, 36, -111, -68, -4, -44, 50, 76, -86, -68, -35, -14, -113, -102, 5
         };
         _b_e8cc32[2] = new byte[]{-17, 10, -15, 25, 11, -44, 27, 30, -88, 74, 109, 11, 44, -3};
         _b_e8cc32[3] = new byte[]{-23, -64, 43, -13, 86, 15, -98, -8, -31, -50, -85, -18, 108, 46, 60, 105, -30, 14, 103, -39, 11, -15, 110, -2};
         _b_e8cc32[4] = new byte[]{-65, -1, 86, 77, 91, 38, -95, 68, -22};
         _b_e8cc32[5] = new byte[]{-36, 45, -117, 50, 52, -21, 105};
         _b_e8cc32[6] = new byte[]{-31, 103, -42, -108, 82};
         _b_e8cc32[7] = new byte[]{82, -4, 9, 123, -11, 54};
      }

      private Connection _native_api_15() {
         if ((717 * 718 & 1) != 0) {
            throw null;
         } else {
            long var1 = System.nanoTime() + TimeUnit.MILLISECONDS.toNanos(_jvm_bridge_24(this.config));

            while (!this.closed) {
               SqlStorage.Entry var3 = this.idle.poll();
               if (var3 != null) {
                  int var13 = -19502875 + 19502875;

                  try {
                     var13 = !_jvm_bridge_25(this, var3) && _jvm_bridge_26(var3).isValid(788637263 ^ 788637261)
                        ? 1503575997 ^ 1503575996
                        : (25411152 ^ -25411152) + ((25411152 & -25411152) << 1);
                  } catch (SQLException var11) {
                  }

                  if (var13 != 0) {
                     return _jvm_bridge_29(this, var3);
                  }

                  _jvm_bridge_28(this, _jvm_bridge_27(var3));
               } else {
                  int var4 = this.count.get();
                  if (var4 < this.maximum && this.count.compareAndSet(var4, var4 + (828128383 ^ 828128382))) {
                     try {
                        Connection var14 = _jvm_bridge_30(this.config, this.legacy);
                        this.all.add(var14);
                        return _jvm_bridge_31(this, new SqlStorage.Entry(var14, System.currentTimeMillis(), System.currentTimeMillis()));
                     } catch (SQLException var9) {
                        this.count.decrementAndGet();
                        throw var9;
                     }
                  }

                  long var5 = var1 - System.nanoTime();
                  if (var5 <= 0L) {
                     String var8 = _jvm_bridge_32(this.config, this.legacy);
                     throw new SQLTimeoutException(
                        new String(
                              new char[]{
                                 (char)(32647 ^ 32724),
                                 (char)('薔' ^ '藅'),
                                 (char)(8565 ^ 8505),
                                 (char)(20970 ^ 20938),
                                 (char)('\ue998' ^ '\ue9fb'),
                                 (char)(18533 ^ 18442),
                                 (char)(29690 ^ 29588),
                                 (char)(27123 ^ 27037),
                                 (char)(22012 ^ 21913),
                                 (char)(14155 ^ 14120),
                                 (char)(6169 ^ 6253),
                                 (char)(23002 ^ 22963),
                                 (char)(20967 ^ 20872),
                                 (char)(19497 ^ 19527),
                                 (char)('貯' ^ '貏'),
                                 (char)('蠐' ^ '衠'),
                                 (char)(29325 ^ 29410),
                                 (char)(25363 ^ 25468),
                                 (char)('鸢' ^ '鹎'),
                                 (char)('쥤' ^ '쥄'),
                                 (char)(22842 ^ 22862),
                                 (char)('\ued81' ^ '\uede8'),
                                 (char)(27119 ^ 27010),
                                 (char)(26663 ^ 26690),
                                 (char)('쁵' ^ '쀑'),
                                 (char)('蔲' ^ '蔒'),
                                 (char)('뗧' ^ '떈'),
                                 (char)(10700 ^ 10681),
                                 (char)('템' ^ '턨'),
                                 (char)(12178 ^ 12210),
                                 (char)('預' ^ '顶'),
                                 (char)('뮢' ^ '믍'),
                                 (char)('ꕨ' ^ 'ꔚ'),
                                 (char)('퓮' ^ '퓎'),
                                 (char)('\udd4e' ^ '\udd2a'),
                                 (char)('쭣' ^ '쬂'),
                                 (char)('쌝' ^ '썩'),
                                 (char)('츊' ^ '칫'),
                                 (char)('\ue2dc' ^ '\ue2af'),
                                 (char)(32005 ^ 32096),
                                 (char)(31279 ^ 31323),
                                 (char)(14822 ^ 14790)
                              }
                           )
                           + var8
                     );
                  }

                  try {
                     var3 = this.idle.poll(var5, TimeUnit.NANOSECONDS);
                  } catch (InterruptedException var10) {
                     Thread.currentThread().interrupt();
                     throw new SQLException(_str_5dfec0(0, 2079123765), var10);
                  }

                  if (var3 != null) {
                     if (!_jvm_bridge_33(this, var3)) {
                        return _jvm_bridge_36(this, var3);
                     }

                     _jvm_bridge_35(this, _jvm_bridge_34(var3));
                  }
               }
            }

            throw new SQLException(_str_5dfec0(1, -438539504));
         }
      }

      private boolean _native_api_16(SqlStorage.Entry var1) {
         switch ((1393 * 1394 & 1) != 0 ? 456037288 : 60981595) {
            case 60981595:
               long var2 = System.currentTimeMillis();

               return ((switch (var2 - _jvm_bridge_37(var1) <= _jvm_bridge_38(this.config) ? 999968758 : -1220946473) {
                  case 999968758 -> {
                     switch (var2 - _jvm_bridge_39(var1) > _jvm_bridge_40(this.config) ? 26159164 : 1167483197) {
                        case 26159164:
                           break;
                        case 1167483197:
                           yield (190094704 ^ -190094704) + ((190094704 & -190094704) << 1);
                        default:
                           throw null;
                     }
                  }
                  case -1220946473 -> {
                     yield -133385230 + 133385231;
                     switch (518463121) {
                        case 518463121:
                        default:
                           throw null;
                     }
                  }
                  default -> throw null;
               }) != 0);
            case 456037288:
               throw null;
            default:
               throw null;
         }
      }

      private Connection _native_api_17(SqlStorage.Entry var1) {
         switch ((6787 * 6788 & 1) != 0 ? -1069234222 : 97183209) {
            case -1069234222:
               throw null;
            case 97183209:
               Connection var2 = _jvm_bridge_42(this.dialect, _jvm_bridge_41(var1));
               AtomicBoolean var3 = new AtomicBoolean();
               ClassLoader var10000 = SqlStorage.class.getClassLoader();
               Class[] var10001 = new Class[-68882108 + 68882109];
               var10001[(23027416 ^ -23027416) + ((23027416 & -23027416) << 1)] = Connection.class;
               return (Connection)Proxy.newProxyInstance(var10000, var10001, _jvm_bridge_43(this, var3, var1, var2));
            default:
               throw null;
         }
      }

      private void _native_api_18(SqlStorage.Entry var1) {
         if ((5087 * 5088 & 1) != 0) {
            throw null;
         } else {
            try {
               Connection var2 = _jvm_bridge_44(var1);
               if (!var2.getAutoCommit()) {
                  var2.rollback();
                  var2.setAutoCommit((((2692299 ^ -2692298) + ((2692299 & -2692298) << 1)) != 0));
               }

               if (var2.isReadOnly()) {
                  var2.setReadOnly(((-4357464 + 4357464) != 0));
               }

               var2.clearWarnings();
               if (!this.closed && !_jvm_bridge_45(this, var1) && !var2.isClosed()) {
                  this.idle.offer(new SqlStorage.Entry(var2, _jvm_bridge_47(var1), System.currentTimeMillis()));
               } else {
                  _jvm_bridge_46(this, var2);
               }
            } catch (SQLException var3) {
               _jvm_bridge_49(this, _jvm_bridge_48(var1));
            }
         }
      }

      private void _native_api_19(Connection var1) {
         if ((6631 * 6632 & 1) != 0) {
            throw null;
         } else {
            if (this.all.remove(var1)) {
               try {
                  var1.close();
               } catch (SQLException var3) {
               }

               this.count.decrementAndGet();
            }
         }
      }

      private void _native_api_20() {
         switch ((1936 * 1937 & 1) != 0 ? -1940950546 : 1183132693) {
            case -1940950546:
               throw null;
            case 1183132693:
               this.closed = ((278388997 ^ 278388996) != 0);
               Iterator var1 = List.copyOf(this.all).iterator();

               while (true) {
                  switch (var1.hasNext() ? -604744239 : 234541667) {
                     case -604744239:
                        Connection var2 = (Connection)var1.next();
                        _jvm_bridge_50(this, var2);
                        switch (-1900039454) {
                           case -1900039454:
                              continue;
                           default:
                              throw null;
                        }
                     case 234541667:
                        this.idle.clear();
                        return;
                     default:
                        throw null;
                  }
               }
            default:
               throw null;
         }
      }

      private Object _native_api_21(AtomicBoolean var1, SqlStorage.Entry var2, Connection var3, Object var4, Method var5, Object[] var6) {
         if ((4509 * 4510 & 1) != 0) {
            throw null;
         } else if (var5.getName()
            .equals(new String(new char[]{(char)('鄅' ^ '酦'), (char)('꾁' ^ '꿭'), (char)('銀' ^ '鋯'), (char)('날' ^ '냓'), (char)(31582 ^ 31547)}))) {
            if (var1.compareAndSet((((228385353 ^ -228385353) + ((228385353 & -228385353) << 1)) != 0), ((-142211777 + 142211778) != 0))) {
               _jvm_bridge_51(this, var2);
            }

            return null;
         } else if (!var5.getName()
            .equals(
               new String(
                  new char[]{
                     (char)(29201 ^ 29304),
                     (char)(5844 ^ 5799),
                     (char)('\udcf6' ^ '\udcb5'),
                     (char)(14705 ^ 14621),
                     (char)(18835 ^ 18940),
                     (char)(18190 ^ 18301),
                     (char)(32490 ^ 32399),
                     (char)(4838 ^ 4738)
                  }
               )
            )) {
            if (var1.get()) {
               throw new SQLException(
                  new String(
                     new char[]{
                        (char)('\uefcf' ^ '\uef8c'),
                        (char)('춅' ^ '췪'),
                        (char)(9634 ^ 9676),
                        (char)('蠤' ^ '衊'),
                        (char)('뫶' ^ '몓'),
                        (char)('\udf03' ^ '\udf60'),
                        (char)(18108 ^ 18120),
                        (char)('\udc30' ^ '\udc59'),
                        (char)(29485 ^ 29506),
                        (char)(25618 ^ 25724),
                        (char)('驨' ^ '驈'),
                        (char)(6051 ^ 6095),
                        (char)('鰇' ^ '鱢'),
                        (char)(10515 ^ 10610),
                        (char)('軟' ^ '躬'),
                        (char)(27956 ^ 27985),
                        (char)('趹' ^ '趙'),
                        (char)('颅' ^ '飬'),
                        (char)(8728 ^ 8811),
                        (char)('ꉵ' ^ 'ꉕ'),
                        (char)(18206 ^ 18301),
                        (char)('蛜' ^ '蚰'),
                        (char)(30807 ^ 30776),
                        (char)('\uedcc' ^ '\uedbf'),
                        (char)('顊' ^ '頯'),
                        (char)('鋰' ^ '銔')
                     }
                  )
               );
            } else {
               try {
                  return var5.invoke(var3, var6);
               } catch (InvocationTargetException var8) {
                  throw var8.getCause();
               }
            }
         } else {
            return Boolean.valueOf(
               ((!var1.get() && !_jvm_bridge_52(var2).isClosed() ? -110202153 + 110202153 : (125235571 ^ -125235570) + ((125235571 & -125235570) << 1)) != 0)
            );
         }
      }

      private static InvocationHandler _jvm_bridge_22(SqlStorage.Pool var0, AtomicBoolean var1, SqlStorage.Entry var2, Connection var3) {
         return (var4, var5, var6) -> this._native_api_21(var1, var2, var3, var4, var5, var6);
      }

      private static void _native_clinit_23() {
         _c_e705e2 = new String[8];
         _b_e8cc32 = new byte[8][];
         _str_chunk_0();
         _sec_becdd0();
      }

      private static long _jvm_bridge_24(SqlSettings var0) {
         return var0.connectionTimeout();
      }

      private static boolean _jvm_bridge_25(SqlStorage.Pool var0, SqlStorage.Entry var1) {
         return var0.expired(var1);
      }

      private static Connection _jvm_bridge_26(SqlStorage.Entry var0) {
         return var0.connection();
      }

      private static Connection _jvm_bridge_27(SqlStorage.Entry var0) {
         return var0.connection();
      }

      private static void _jvm_bridge_28(SqlStorage.Pool var0, Connection var1) {
         var0.discard(var1);
      }

      private static Connection _jvm_bridge_29(SqlStorage.Pool var0, SqlStorage.Entry var1) {
         return var0.lease(var1);
      }

      private static Connection _jvm_bridge_30(SqlSettings var0, File var1) {
         return SqlStorage.raw(var0, var1);
      }

      private static Connection _jvm_bridge_31(SqlStorage.Pool var0, SqlStorage.Entry var1) {
         return var0.lease(var1);
      }

      private static String _jvm_bridge_32(SqlSettings var0, File var1) {
         return var0.dataset(var1);
      }

      private static boolean _jvm_bridge_33(SqlStorage.Pool var0, SqlStorage.Entry var1) {
         return var0.expired(var1);
      }

      private static Connection _jvm_bridge_34(SqlStorage.Entry var0) {
         return var0.connection();
      }

      private static void _jvm_bridge_35(SqlStorage.Pool var0, Connection var1) {
         var0.discard(var1);
      }

      private static Connection _jvm_bridge_36(SqlStorage.Pool var0, SqlStorage.Entry var1) {
         return var0.lease(var1);
      }

      private static long _jvm_bridge_37(SqlStorage.Entry var0) {
         return var0.created();
      }

      private static long _jvm_bridge_38(SqlSettings var0) {
         return var0.maxLifetime();
      }

      private static long _jvm_bridge_39(SqlStorage.Entry var0) {
         return var0.returned();
      }

      private static long _jvm_bridge_40(SqlSettings var0) {
         return var0.idleTimeout();
      }

      private static Connection _jvm_bridge_41(SqlStorage.Entry var0) {
         return var0.connection();
      }

      private static Connection _jvm_bridge_42(SqlDialect var0, Connection var1) {
         return var0.wrap(var1);
      }

      private static InvocationHandler _jvm_bridge_43(SqlStorage.Pool var0, AtomicBoolean var1, SqlStorage.Entry var2, Connection var3) {
         return _lambda_bridge_8(var0, var1, var2, var3);
      }

      private static Connection _jvm_bridge_44(SqlStorage.Entry var0) {
         return var0.connection();
      }

      private static boolean _jvm_bridge_45(SqlStorage.Pool var0, SqlStorage.Entry var1) {
         return var0.expired(var1);
      }

      private static void _jvm_bridge_46(SqlStorage.Pool var0, Connection var1) {
         var0.discard(var1);
      }

      private static long _jvm_bridge_47(SqlStorage.Entry var0) {
         return var0.created();
      }

      private static Connection _jvm_bridge_48(SqlStorage.Entry var0) {
         return var0.connection();
      }

      private static void _jvm_bridge_49(SqlStorage.Pool var0, Connection var1) {
         var0.discard(var1);
      }

      private static void _jvm_bridge_50(SqlStorage.Pool var0, Connection var1) {
         var0.discard(var1);
      }

      private static void _jvm_bridge_51(SqlStorage.Pool var0, SqlStorage.Entry var1) {
         var0.release(var1);
      }

      private static Connection _jvm_bridge_52(SqlStorage.Entry var0) {
         return var0.connection();
      }
   }
}
