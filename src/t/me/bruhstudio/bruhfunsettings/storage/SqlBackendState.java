package t.me.bruhstudio.bruhfunsettings.storage;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.SQLException;
import java.util.HexFormat;
import java.util.Locale;
import java.util.Properties;

final class SqlBackendState {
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
   private static String[] _c_a447b8;
   private static byte[][] _b_51df13;

   private SqlBackendState() {
   }

   static Path file(SqlSettings var0) {
      return _native_api_12(var0);
   }

   static String value(SqlSettings var0, File var1) {
      return _native_api_13(var0, var1);
   }

   static Properties read(SqlSettings var0) throws IOException {
      return _native_api_14(var0);
   }

   static synchronized void check(SqlSettings var0, File var1) throws SQLException {
      _native_api_15(var0, var1);
   }

   static synchronized void record(SqlSettings var0, File var1) throws SQLException {
      _native_api_16(var0, var1);
   }

   private static void _sec_dd83d3() {
   }

   static {
      _native_clinit_17();
   }

   private static String _str_7c5ed3(int var0, int var1) {
      String var2 = _c_a447b8[var0];
      switch (var2 != null ? -1210922803 : 853119418) {
         case -1210922803:
            return var2;
         case 853119418:
            byte[] var3 = _b_51df13[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -119,
               12,
               32,
               62,
               68,
               -80,
               -98,
               -4,
               18,
               -117,
               82,
               -4,
               -70,
               -83,
               -70,
               19,
               57,
               -79,
               -58,
               -56,
               73,
               100,
               -126,
               82,
               -55,
               107,
               -7,
               -103,
               -62,
               -98,
               6,
               125
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 123705216 : 1422697723) {
                  case 123705216:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1770040817) {
                        case -1770040817:
                           continue;
                        default:
                           throw null;
                     }
                  case 1422697723:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_a447b8[var0] = var7;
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
      _b_51df13[0] = new byte[]{
         -61,
         -28,
         -6,
         32,
         77,
         8,
         107,
         -24,
         2,
         38,
         -21,
         -20,
         -2,
         19,
         70,
         16,
         52,
         31,
         54,
         -36,
         73,
         -116,
         116,
         69,
         -53,
         -49,
         9,
         -122,
         -61,
         118,
         -14,
         101,
         -118,
         -74,
         -40,
         59,
         73,
         23,
         105,
         -83,
         20,
         38,
         -83,
         -30,
         -84,
         0,
         3,
         17,
         42,
         16,
         43,
         -38,
         69,
         -59,
         117,
         68,
         -115,
         -41,
         8,
         -127,
         -43,
         118,
         -21,
         109,
         -97,
         -93,
         -36,
         59,
         27,
         88,
         117,
         -24,
         16,
         54,
         -72,
         -28,
         -80,
         2,
         3,
         22,
         50,
         89,
         45,
         -36,
         76,
         -49,
         111,
         74,
         -37,
         -62,
         20,
         -115,
         -122,
         37,
         -21,
         109,
         -127,
         -95,
         -103,
         32,
         82,
         88,
         98,
         -32,
         6,
         55,
         -78,
         -83,
         -70,
         4,
         87,
         3,
         115
      };
      _b_51df13[1] = new byte[]{
         -52, 124, -2, -65, 45, -43, 14, 97, 113, -5, -122, 51, -17, -19, 70, -36, 75, -63, 4, 64, 42, 1, 18, -48, -86, 14, 40, 18, -91, -5, -41
      };
      _b_51df13[2] = new byte[]{
         89,
         -76,
         -102,
         83,
         -92,
         54,
         6,
         -33,
         -12,
         1,
         -48,
         -40,
         86,
         42,
         108,
         42,
         -37,
         42,
         87,
         -32,
         -66,
         -2,
         84,
         112,
         36,
         -18,
         118,
         -17,
         97,
         25,
         -97,
         16,
         122,
         -119,
         -73,
         10,
         -94,
         43,
         72,
         -43,
         -16,
         22,
         -59,
         -111,
         86,
         54,
         108,
         61,
         -56,
         61,
         84,
         -32,
         -92,
         -7,
         29,
         126,
         38,
         -15
      };
      _b_51df13[3] = new byte[]{
         21, -65, 112, -5, -12, 22, -128, 37, -88, 58, 3, 37, 1, 95, -41, -23, -86, 67, -116, 2, -28, -47, -39, -115, 54, -44, -94, 70, 124, 40, 89, -94, 55
      };
      _b_51df13[4] = new byte[]{-80, 56, 2, 82, 62, -111, -73, -100, 100, -28, 125, -111, -39, -120};
      _b_51df13[5] = new byte[]{80, -85, -39, 49, -123, 19, 51, -13, -53, 57, -70, -3, 127, 2, 67, 12, -82, 17, 42, -57, -110, -41, 125, 81};
      _b_51df13[6] = new byte[]{78, -21, -122, -113, -64, 69, 46, 79, -120};
      _b_51df13[7] = new byte[]{-91, -22, 89, 121, 39, 91, -28};
      _b_51df13[8] = new byte[]{-2, -55, 96, -33, 39};
      _b_51df13[9] = new byte[]{-76, -24, 56, -88, 121, 85};
   }

   private static Path _native_api_12(SqlSettings var0) {
      switch ((6488 * 6489 & 1) != 0 ? -532173352 : -2119973664) {
         case -2119973664:
            return _jvm_bridge_18(var0)
               .resolve(
                  new String(
                     new char[]{
                        (char)(31562 ^ 31588),
                        (char)('랪' ^ '럙'),
                        (char)('較' ^ '轲'),
                        (char)('ꜘ' ^ 'ꝴ'),
                        (char)('슿' ^ '슒'),
                        (char)('\ue974' ^ '\ue916'),
                        (char)('뉒' ^ '눳'),
                        (char)('ꇙ' ^ 'ꆺ'),
                        (char)(29173 ^ 29086),
                        (char)('鎋' ^ '鏮'),
                        (char)(8600 ^ 8694),
                        (char)('칕' ^ '츱'),
                        (char)(19554 ^ 19535),
                        (char)('ꤸ' ^ 'ꥋ'),
                        (char)(22440 ^ 22492),
                        (char)(8345 ^ 8440),
                        (char)(21423 ^ 21467),
                        (char)(13839 ^ 13930),
                        (char)('髅' ^ '髫'),
                        (char)(21326 ^ 21310),
                        (char)('\uec51' ^ '\uec23'),
                        (char)('麺' ^ '黕'),
                        (char)('Ꞣ' ^ '\ua7d2'),
                        (char)(16306 ^ 16343),
                        (char)(25786 ^ 25800),
                        (char)(25504 ^ 25556),
                        (char)(26872 ^ 26769),
                        (char)('컇' ^ '캢'),
                        (char)('芌' ^ '苿')
                     }
                  )
               );
         case -532173352:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_13(SqlSettings var0, File var1) {
      if ((9846 * 9847 & 1) != 0) {
         throw null;
      } else {
         Path var2 = _jvm_bridge_19(var0, var1).toAbsolutePath().normalize();
         String var3 = (var2.startsWith(_jvm_bridge_20(var0)) ? _jvm_bridge_21(var0).relativize(var2) : var2)
            .toString()
            .replace((char)(-41322602 + 41322694), (char)(-160879530 + 160879577))
            .toLowerCase(Locale.ROOT);
         String var13;
         if (_jvm_bridge_22(var0)) {
            var13 = _jvm_bridge_23(var0).toLowerCase(Locale.ROOT);
            int var10001 = _jvm_bridge_24(var0);
            String var9 = _jvm_bridge_26(var0);
            String var8 = _jvm_bridge_25(var0);
            int var7 = var10001;
            String var6 = var13;
            var13 = var6
               + new String(new char[]{(char)('슾' ^ '슄')})
               + var7
               + new String(new char[]{(char)('臊' ^ '臥')})
               + var8
               + new String(new char[]{(char)(8147 ^ 8188)})
               + var9;
         } else {
            var13 = var3;
         }

         String var4 = var13;

         try {
            var13 = _jvm_bridge_27(var0);
            String var12 = HexFormat.of()
               .formatHex(
                  MessageDigest.getInstance(
                        new String(
                           new char[]{
                              (char)(22632 ^ 22587),
                              (char)('꿬' ^ '꾤'),
                              (char)('붱' ^ '뷰'),
                              (char)('벫' ^ '벆'),
                              (char)('ꕶ' ^ 'ꕄ'),
                              (char)(31656 ^ 31645),
                              (char)('뵽' ^ '뵋')
                           }
                        )
                     )
                     .digest(var4.getBytes(StandardCharsets.UTF_8))
               );
            String var11 = var13;
            return var11 + new String(new char[]{(char)(11764 ^ 11726)}) + var12;
         } catch (NoSuchAlgorithmException var10) {
            throw new AssertionError(var10);
         }
      }
   }

   private static Properties _native_api_14(SqlSettings var0) {
      if ((6920 * 6921 & 1) != 0) {
         throw null;
      } else {
         Properties var1 = new Properties();
         Path var2 = _jvm_bridge_28(var0);
         if (Files.isRegularFile(var2)) {
            try (BufferedReader var3 = Files.newBufferedReader(var2, StandardCharsets.UTF_8)) {
               var1.load(var3);
            }
         }

         return var1;
      }
   }

   private static void _native_api_15(SqlSettings var0, File var1) {
      if ((3238 * 3239 & 1) != 0) {
         throw null;
      } else {
         try {
            String var2 = _jvm_bridge_29(var0).getProperty(_jvm_bridge_30(var0, var1));
            String var3 = _jvm_bridge_31(var0, var1);
            if (var2 != null && !var2.equals(var3)) {
               if (!var2.startsWith(
                     new String(
                        new char[]{
                           (char)(23326 ^ 23405),
                           (char)(14461 ^ 14348),
                           (char)('칷' ^ '츛'),
                           (char)('豱' ^ '谘'),
                           (char)('죶' ^ '좂'),
                           (char)(23975 ^ 24002),
                           (char)(24664 ^ 24674)
                        }
                     )
                  )
                  || !_jvm_bridge_32(var0)) {
                  String var4 = _jvm_bridge_33(var0, var1);
                  throw new SQLException(
                     new String(
                           new char[]{
                              (char)(24470 ^ 24517),
                              (char)(29387 ^ 29338),
                              (char)('\ue9ee' ^ '\ue9a2'),
                              (char)(17769 ^ 17737),
                              (char)(16857 ^ 16813),
                              (char)(21722 ^ 21691),
                              (char)('뭯' ^ '묝'),
                              (char)('궅' ^ '귢'),
                              (char)('鏢' ^ '鎇'),
                              (char)(11717 ^ 11697),
                              (char)('샳' ^ '샓'),
                              (char)('ꥯ' ^ 'ꤌ'),
                              (char)(10096 ^ 10008),
                              (char)(19804 ^ 19773),
                              (char)(5635 ^ 5741),
                              (char)('ꎑ' ^ 'ꏶ'),
                              (char)(4826 ^ 4799),
                              (char)('뮧' ^ '믃'),
                              (char)(31263 ^ 31295),
                              (char)('꾳' ^ '꿕'),
                              (char)('鿠' ^ '龏'),
                              (char)(10763 ^ 10873),
                              (char)(22750 ^ 22782),
                              (char)(27808 ^ 27844),
                              (char)('詅' ^ '訤'),
                              (char)(23524 ^ 23440),
                              (char)('낤' ^ '냅'),
                              (char)(20800 ^ 20787),
                              (char)(25898 ^ 25935),
                              (char)('\ue7c0' ^ '\ue7b4'),
                              (char)('ꧾ' ^ '꧞')
                           }
                        )
                        + var4
                        + _str_7c5ed3(0, 1905903716)
                  );
               }
            }
         } catch (IOException var5) {
            throw new SQLException(_str_7c5ed3(1, -273673978), var5);
         }
      }
   }

   private static void _native_api_16(SqlSettings var0, File var1) {
      if ((5560 * 5561 & 1) != 0) {
         throw null;
      } else {
         try {
            Properties var2 = _jvm_bridge_34(var0);
            String var3 = _jvm_bridge_35(var0, var1);
            String var4 = _jvm_bridge_36(var0, var1);
            if (!var4.equals(var2.getProperty(var3))) {
               var2.setProperty(var3, var4);
               Files.createDirectories(_jvm_bridge_37(var0));
               Path var5 = _jvm_bridge_38(var0)
                  .resolveSibling(
                     new String(
                        new char[]{
                           (char)('颴' ^ '颚'),
                           (char)('\ue361' ^ '\ue312'),
                           (char)('숉' ^ '쉸'),
                           (char)('ꃆ' ^ 'ꂪ'),
                           (char)('\ue830' ^ '\ue81d'),
                           (char)(9971 ^ 9873),
                           (char)('뫴' ^ '몕'),
                           (char)('뚊' ^ '뛩'),
                           (char)(22537 ^ 22626),
                           (char)('\uda87' ^ '\udae2'),
                           (char)('趾' ^ '跐'),
                           (char)(32073 ^ 32045),
                           (char)(26952 ^ 26981),
                           (char)('蓢' ^ '蒑'),
                           (char)('\uda73' ^ '\uda07'),
                           (char)(28308 ^ 28405),
                           (char)('쏤' ^ '쎐'),
                           (char)('ꦃ' ^ 'ꧦ'),
                           (char)(12019 ^ 11997),
                           (char)(17547 ^ 17659),
                           (char)('턨' ^ '텚'),
                           (char)('魮' ^ '鬁'),
                           (char)('蹃' ^ '踳'),
                           (char)('蕇' ^ '蔢'),
                           (char)('蹔' ^ '踦'),
                           (char)('땷' ^ '딃'),
                           (char)(15671 ^ 15710),
                           (char)('騫' ^ '驎'),
                           (char)(21455 ^ 21436),
                           (char)(21382 ^ 21416),
                           (char)(4462 ^ 4378),
                           (char)('돧' ^ '뎊'),
                           (char)('ꑬ' ^ 'ꐜ')
                        }
                     )
                  );

               try (BufferedWriter var6 = Files.newBufferedWriter(var5, StandardCharsets.UTF_8)) {
                  var2.store(var6, _str_7c5ed3(2, 1308027267));
               }

               try {
                  Path var13 = _jvm_bridge_39(var0);
                  CopyOption[] var14 = new CopyOption[1084411476 ^ 1084411478];
                  var14[-67451257 + 67451257] = StandardCopyOption.ATOMIC_MOVE;
                  var14[-132190832 + 132190833] = StandardCopyOption.REPLACE_EXISTING;
                  Files.move(var5, var13, var14);
               } catch (AtomicMoveNotSupportedException var10) {
                  Path var10001 = _jvm_bridge_40(var0);
                  CopyOption[] var10002 = new CopyOption[(33488160 ^ -33488159) + ((33488160 & -33488159) << 1)];
                  var10002[583192169 ^ 583192169] = StandardCopyOption.REPLACE_EXISTING;
                  Files.move(var5, var10001, var10002);
               }
            }
         } catch (IOException var12) {
            throw new SQLException(_str_7c5ed3(3, -1421946145), var12);
         }
      }
   }

   private static void _native_clinit_17() {
      _c_a447b8 = new String[10];
      _b_51df13 = new byte[10][];
      _str_chunk_0();
      _sec_dd83d3();
   }

   private static Path _jvm_bridge_18(SqlSettings var0) {
      return var0.root();
   }

   private static Path _jvm_bridge_19(SqlSettings var0, File var1) {
      return var0.sqliteFile(var1);
   }

   private static Path _jvm_bridge_20(SqlSettings var0) {
      return var0.root();
   }

   private static Path _jvm_bridge_21(SqlSettings var0) {
      return var0.root();
   }

   private static boolean _jvm_bridge_22(SqlSettings var0) {
      return var0.mysql();
   }

   private static String _jvm_bridge_23(SqlSettings var0) {
      return var0.host();
   }

   private static int _jvm_bridge_24(SqlSettings var0) {
      return var0.port();
   }

   private static String _jvm_bridge_25(SqlSettings var0) {
      return var0.database();
   }

   private static String _jvm_bridge_26(SqlSettings var0) {
      return var0.tablePrefix();
   }

   private static String _jvm_bridge_27(SqlSettings var0) {
      return var0.backend();
   }

   private static Path _jvm_bridge_28(SqlSettings var0) {
      return file(var0);
   }

   private static Properties _jvm_bridge_29(SqlSettings var0) {
      return read(var0);
   }

   private static String _jvm_bridge_30(SqlSettings var0, File var1) {
      return var0.dataset(var1);
   }

   private static String _jvm_bridge_31(SqlSettings var0, File var1) {
      return value(var0, var1);
   }

   private static boolean _jvm_bridge_32(SqlSettings var0) {
      return var0.mysql();
   }

   private static String _jvm_bridge_33(SqlSettings var0, File var1) {
      return var0.dataset(var1);
   }

   private static Properties _jvm_bridge_34(SqlSettings var0) {
      return read(var0);
   }

   private static String _jvm_bridge_35(SqlSettings var0, File var1) {
      return var0.dataset(var1);
   }

   private static String _jvm_bridge_36(SqlSettings var0, File var1) {
      return value(var0, var1);
   }

   private static Path _jvm_bridge_37(SqlSettings var0) {
      return var0.root();
   }

   private static Path _jvm_bridge_38(SqlSettings var0) {
      return file(var0);
   }

   private static Path _jvm_bridge_39(SqlSettings var0) {
      return file(var0);
   }

   private static Path _jvm_bridge_40(SqlSettings var0) {
      return file(var0);
   }
}
