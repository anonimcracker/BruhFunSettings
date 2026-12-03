package t.me.bruhstudio.bruhfunsettings.storage;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.CopyOption;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.FileAttribute;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;

public final class SqlFiles {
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
   private static String[] _c_fab328;
   private static byte[][] _b_bf2801;

   private SqlFiles() {
   }

   public static boolean exists(File var0) {
      return _native_api_34(var0);
   }

   public static boolean isFile(File var0) {
      return _native_api_35(var0);
   }

   public static boolean delete(File var0) {
      return _native_api_36(var0);
   }

   public static boolean createNewFile(File var0) throws IOException {
      return _native_api_37(var0);
   }

   public static File[] listFiles(File var0) {
      return _native_api_38(var0);
   }

   public static File[] listFiles(File var0, FileFilter var1) {
      return _native_api_39(var0, var1);
   }

   public static File[] listFiles(File var0, FilenameFilter var1) {
      return _native_api_40(var0, var1);
   }

   public static boolean exists(Path var0, LinkOption... var1) {
      return _native_api_41(var0, var1);
   }

   public static boolean isRegularFile(Path var0, LinkOption... var1) {
      return _native_api_42(var0, var1);
   }

   public static Path createDirectories(Path var0, FileAttribute<?>... var1) throws IOException {
      return _native_api_43(var0, var1);
   }

   public static boolean deleteIfExists(Path var0) throws IOException {
      return _native_api_44(var0);
   }

   public static void delete(Path var0) throws IOException {
      _native_api_45(var0);
   }

   public static byte[] readAllBytes(Path var0) throws IOException {
      return _native_api_46(var0);
   }

   public static String readString(Path var0, Charset var1) throws IOException {
      return _native_api_47(var0, var1);
   }

   public static String readString(Path var0) throws IOException {
      return _native_api_48(var0);
   }

   public static List<String> readAllLines(Path var0, Charset var1) throws IOException {
      return _native_api_49(var0, var1);
   }

   public static List<String> readAllLines(Path var0) throws IOException {
      return _native_api_50(var0);
   }

   public static Path write(Path var0, byte[] var1, OpenOption... var2) throws IOException {
      return _native_api_51(var0, var1, var2);
   }

   public static Path write(Path var0, Iterable<? extends CharSequence> var1, Charset var2, OpenOption... var3) throws IOException {
      return _native_api_52(var0, var1, var2, var3);
   }

   public static Path writeString(Path var0, CharSequence var1, Charset var2, OpenOption... var3) throws IOException {
      return _native_api_53(var0, var1, var2, var3);
   }

   public static Path writeString(Path var0, CharSequence var1, OpenOption... var2) throws IOException {
      return _native_api_54(var0, var1, var2);
   }

   public static InputStream newInputStream(Path var0, OpenOption... var1) throws IOException {
      return _native_api_55(var0, var1);
   }

   public static OutputStream newOutputStream(Path var0, OpenOption... var1) throws IOException {
      return _native_api_56(var0, var1);
   }

   public static Path move(Path var0, Path var1, CopyOption... var2) throws IOException {
      return _native_api_57(var0, var1, var2);
   }

   public static long copy(InputStream var0, Path var1, CopyOption... var2) throws IOException {
      return _native_api_58(var0, var1, var2);
   }

   private static Predicate _lambda_bridge_31(FileFilter var0) {
      return _jvm_bridge_64(var0);
   }

   private static IntFunction _lambda_bridge_32() {
      return _jvm_bridge_65();
   }

   private static Predicate _lambda_bridge_33(FilenameFilter var0, File var1) {
      switch ((7172 * 7173 & 1) != 0 ? -281315022 : -168444556) {
         case -281315022:
            throw null;
         case -168444556:
            return _jvm_bridge_66(var0, var1);
         default:
            throw null;
      }
   }

   private static IntFunction _lambda_bridge_34() {
      return _jvm_bridge_67();
   }

   private static UnaryOperator _lambda_bridge_35(byte[] var0) {
      return _jvm_bridge_68(var0);
   }

   private static void _sec_cd3544() {
   }

   static {
      _native_clinit_69();
   }

   private static String _str_ff3b0(int var0, int var1) {
      String var2 = _c_fab328[var0];
      switch (var2 != null ? 770725179 : 36408315) {
         case 36408315:
            byte[] var3 = _b_bf2801[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               102,
               -1,
               91,
               -103,
               109,
               -6,
               -17,
               34,
               -68,
               -6,
               68,
               116,
               -87,
               -93,
               -93,
               -35,
               55,
               2,
               118,
               61,
               95,
               -30,
               -64,
               89,
               -46,
               122,
               -16,
               -47,
               70,
               -18,
               60,
               -102
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 803060547 : -338087949) {
                  case -338087949:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_fab328[var0] = var7;
                     return var7;
                  case 803060547:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (755647548) {
                        case 755647548:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 770725179:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_bf2801[0] = new byte[]{
         -99,
         -32,
         -44,
         -114,
         -70,
         -16,
         46,
         54,
         107,
         -14,
         -64,
         45,
         118,
         -68,
         47,
         -63,
         -1,
         16,
         -10,
         61,
         -57,
         -8,
         64,
         84,
         11,
         36,
         120,
         -58,
         -118,
         -1,
         -3,
         -128,
         -79,
         -17,
         -36,
         -119,
         -78,
         -15,
         124,
         58,
         112,
         -19,
         -54,
         99,
         49,
         -82,
         54,
         -53,
         -3,
         29,
         -16,
         33
      };
      _b_bf2801[1] = new byte[]{50, 86, -21, 27, 122, 70, 84, -84, -89, 8, -7, -9, -89, 27};
      _b_bf2801[2] = new byte[]{118, 49, -95, -75, 101, 48, 65, 14, -84, 33, -81, 86, -91, 101, 89, -31, 105, -53, -103, 17, 77, 56, 60, 121};
      _b_bf2801[3] = new byte[]{99, 123, 111, 79, 43, 108, -51, -10, -28};
      _b_bf2801[4] = new byte[]{61, -49, 1, -3, 121, -57, -74};
      _b_bf2801[5] = new byte[]{-92, -26, -50, -106, -69};
      _b_bf2801[6] = new byte[]{85, -20, -126, 61, 94, -24};
   }

   private static boolean _native_api_34(File var0) {
      switch ((4564 * 4565 & 1) != 0 ? 1082956724 : 988397339) {
         case 988397339:
            return switch (_jvm_bridge_70(var0) ? -1267448278 : 1288310926) {
               case -1267448278 -> {
                  yield _jvm_bridge_71(var0);
                  switch (1626796239) {
                     case 1626796239:
                     default:
                        throw null;
                  }
               }
               case 1288310926 -> var0.exists();
               default -> throw null;
            };
         case 1082956724:
            throw null;
         default:
            throw null;
      }
   }

   private static boolean _native_api_35(File var0) {
      switch ((8118 * 8119 & 1) != 0 ? -935690056 : -779232129) {
         case -935690056:
            throw null;
         case -779232129:
            return switch (_jvm_bridge_72(var0) ? 689523493 : 711269299) {
               case 689523493 -> {
                  yield _jvm_bridge_73(var0);
                  switch (1518021545) {
                     case 1518021545:
                     default:
                        throw null;
                  }
               }
               case 711269299 -> var0.isFile();
               default -> throw null;
            };
         default:
            throw null;
      }
   }

   private static boolean _native_api_36(File var0) {
      switch ((6350 * 6351 & 1) != 0 ? -1324992478 : 1461612992) {
         case -1324992478:
            throw null;
         case 1461612992:
            switch (!_jvm_bridge_74(var0) ? -622759104 : 1181443904) {
               case -622759104:
                  return var0.delete();
               case 1181443904:
                  boolean var1 = _jvm_bridge_75(var0);
                  _jvm_bridge_77(_jvm_bridge_76(var0));
                  return var1;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static boolean _native_api_37(File var0) {
      switch ((3112 * 3113 & 1) != 0 ? -719766345 : -960230907) {
         case -960230907:
            switch (!_jvm_bridge_78(var0) ? -599474928 : 973834615) {
               case -599474928:
                  return var0.createNewFile();
               case 973834615:
                  switch (_jvm_bridge_79(var0) ? 1401986423 : 602907570) {
                     case 602907570:
                        _jvm_bridge_80(var0, new byte[(222589154 ^ -222589154) + ((222589154 & -222589154) << 1)]);
                        return ((-235628431 + 235628432) != 0);
                     case 1401986423:
                        return (((237264919 ^ -237264919) + ((237264919 & -237264919) << 1)) != 0);
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case -719766345:
            throw null;
         default:
            throw null;
      }
   }

   private static File[] _native_api_38(File var0) {
      switch ((9523 * 9524 & 1) != 0 ? -113020307 : 765070459) {
         case -113020307:
            throw null;
         case 765070459:
            return _jvm_bridge_81(var0, (FilenameFilter)null);
         default:
            throw null;
      }
   }

   private static File[] _native_api_39(File var0, FileFilter var1) {
      switch ((5928 * 5929 & 1) != 0 ? 862350008 : 470336090) {
         case 470336090:
            return Arrays.stream(_jvm_bridge_82(var0)).filter(_jvm_bridge_83(var1)).toArray(_jvm_bridge_84());
         case 862350008:
            throw null;
         default:
            throw null;
      }
   }

   private static File[] _native_api_40(File var0, FilenameFilter var1) {
      if ((1094 * 1095 & 1) != 0) {
         throw null;
      } else {
         TreeMap var2 = new TreeMap();
         File[] var3 = var0.listFiles();
         if (var3 != null) {
            File[] var4 = var3;
            int var5 = var3.length;

            for (int var6 = (54141452 ^ -54141452) + ((54141452 & -54141452) << 1); var6 < var5; var6++) {
               File var7 = var4[var6];
               if (!_jvm_bridge_85(var7) || _jvm_bridge_86(var7)) {
                  var2.put(var7.getName(), var7);
               }
            }
         }

         try {
            String var8 = _jvm_bridge_87(var0);
            String var10 = var8 + new String(new char[]{(char)('诂' ^ '语')});

            for (String var12 : _jvm_bridge_88(var10)) {
               String var13 = var12.substring(var10.length());
               if (!var13.contains(new String(new char[]{(char)(30203 ^ 30164)}))) {
                  var2.put(var13, new File(var0, var13));
               }
            }
         } catch (IllegalArgumentException var9) {
         }

         return var2.values().stream().filter(_jvm_bridge_89(var1, var0)).toArray(_jvm_bridge_90());
      }
   }

   private static boolean _native_api_41(Path var0, LinkOption[] var1) {
      switch ((4602 * 4603 & 1) != 0 ? -1503695919 : 1419738086) {
         case -1503695919:
            throw null;
         case 1419738086:
            return _jvm_bridge_91(var0.toFile());
         default:
            throw null;
      }
   }

   private static boolean _native_api_42(Path var0, LinkOption[] var1) {
      switch ((8580 * 8581 & 1) != 0 ? -1680888799 : 295364920) {
         case -1680888799:
            throw null;
         case 295364920:
            return _jvm_bridge_92(var0.toFile());
         default:
            throw null;
      }
   }

   private static Path _native_api_43(Path var0, FileAttribute<?>[] var1) {
      switch ((2546 * 2547 & 1) != 0 ? 403729593 : 940648509) {
         case 403729593:
            throw null;
         case 940648509:
            return Files.createDirectories(var0, var1);
         default:
            throw null;
      }
   }

   private static boolean _native_api_44(Path var0) {
      switch ((5874 * 5875 & 1) != 0 ? -127961915 : -2063462543) {
         case -2063462543:
            switch (!_jvm_bridge_93(var0.toFile()) ? 1255183687 : -622988923) {
               case -622988923:
                  return _jvm_bridge_94(var0.toFile());
               case 1255183687:
                  return Files.deleteIfExists(var0);
               default:
                  throw null;
            }
         case -127961915:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_45(Path var0) {
      switch ((7755 * 7756 & 1) != 0 ? 587424288 : 278210956) {
         case 278210956:
            switch (!_jvm_bridge_95(var0) ? -378985859 : -878431368) {
               case -878431368:
                  return;
               case -378985859:
                  throw new NoSuchFileException(var0.toString());
               default:
                  throw null;
            }
         case 587424288:
            throw null;
         default:
            throw null;
      }
   }

   private static byte[] _native_api_46(Path var0) {
      switch ((7129 * 7130 & 1) != 0 ? 1657058536 : -1091794959) {
         case -1091794959:
            switch (!_jvm_bridge_96(var0.toFile()) ? 457812211 : 296104087) {
               case 296104087:
                  byte[] var1 = _jvm_bridge_97(var0.toFile());
                  switch (var1 == null ? 1894287917 : -391467244) {
                     case -391467244:
                        return var1;
                     case 1894287917:
                        throw new NoSuchFileException(var0.toString());
                     default:
                        throw null;
                  }
               case 457812211:
                  return Files.readAllBytes(var0);
               default:
                  throw null;
            }
         case 1657058536:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_47(Path var0, Charset var1) {
      switch ((4629 * 4630 & 1) != 0 ? -777999206 : -1050545270) {
         case -1050545270:
            return new String(_jvm_bridge_98(var0), var1);
         case -777999206:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_48(Path var0) {
      switch ((8877 * 8878 & 1) != 0 ? 2005336874 : 1912357217) {
         case 1912357217:
            return _jvm_bridge_99(var0, StandardCharsets.UTF_8);
         case 2005336874:
            throw null;
         default:
            throw null;
      }
   }

   private static List<String> _native_api_49(Path var0, Charset var1) {
      switch ((3903 * 3904 & 1) != 0 ? 1973127281 : -179582082) {
         case -179582082:
            return _jvm_bridge_100(var0, var1).lines().toList();
         case 1973127281:
            throw null;
         default:
            throw null;
      }
   }

   private static List<String> _native_api_50(Path var0) {
      switch ((9770 * 9771 & 1) != 0 ? -2027272883 : 788864622) {
         case -2027272883:
            throw null;
         case 788864622:
            return _jvm_bridge_101(var0, StandardCharsets.UTF_8);
         default:
            throw null;
      }
   }

   private static Path _native_api_51(Path var0, byte[] var1, OpenOption[] var2) {
      switch ((5657 * 5658 & 1) != 0 ? 1959725206 : -1029611702) {
         case -1029611702:
            switch (!_jvm_bridge_102(var0.toFile()) ? -1373615594 : 44299334) {
               case -1373615594:
                  return Files.write(var0, var1, var2);
               case 44299334:
                  HashSet var3 = new HashSet<>(Arrays.asList(var2));
                  switch (var3.contains(StandardOpenOption.CREATE_NEW) ? 1544534265 : -1420415955) {
                     case 1544534265:
                        switch (_jvm_bridge_103(var0, new LinkOption[146877044 ^ 146877044]) ? 1045419161 : 1644718905) {
                           case 1045419161:
                              throw new FileAlreadyExistsException(var0.toString());
                           case 1644718905:
                              break;
                           default:
                              throw null;
                        }
                     case -1420415955:
                        switch (var3.contains(StandardOpenOption.APPEND) ? -584039135 : 1079354820) {
                           case -584039135:
                              _jvm_bridge_104(var0.toFile());
                              _jvm_bridge_107(_jvm_bridge_105(var0.toFile()), _jvm_bridge_106(var1));
                              switch (215700958) {
                                 case 215700958:
                                    return var0;
                                 default:
                                    throw null;
                              }
                           case 1079354820:
                              _jvm_bridge_108(var0.toFile(), var1);
                              return var0;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 1959725206:
            throw null;
         default:
            throw null;
      }
   }

   private static Path _native_api_52(Path var0, Iterable<? extends CharSequence> var1, Charset var2, OpenOption[] var3) {
      switch ((1396 * 1397 & 1) != 0 ? 706071928 : 1918764189) {
         case 706071928:
            throw null;
         case 1918764189:
            StringBuilder var4 = new StringBuilder();
            Iterator var5 = var1.iterator();

            while (true) {
               switch (var5.hasNext() ? 163925253 : -1673549547) {
                  case -1673549547:
                     return _jvm_bridge_109(var0, var4.toString().getBytes(var2), var3);
                  case 163925253:
                     CharSequence var6 = (CharSequence)var5.next();
                     var4.append(var6).append(System.lineSeparator());
                     switch (1135694380) {
                        case 1135694380:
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

   private static Path _native_api_53(Path var0, CharSequence var1, Charset var2, OpenOption[] var3) {
      switch ((7316 * 7317 & 1) != 0 ? 795252543 : 470038803) {
         case 470038803:
            return _jvm_bridge_110(var0, var1.toString().getBytes(var2), var3);
         case 795252543:
            throw null;
         default:
            throw null;
      }
   }

   private static Path _native_api_54(Path var0, CharSequence var1, OpenOption[] var2) {
      switch ((9858 * 9859 & 1) != 0 ? 1116894904 : -684494952) {
         case -684494952:
            return _jvm_bridge_111(var0, var1, StandardCharsets.UTF_8, var2);
         case 1116894904:
            throw null;
         default:
            throw null;
      }
   }

   private static InputStream _native_api_55(Path var0, OpenOption[] var1) {
      switch ((6096 * 6097 & 1) != 0 ? 151407140 : -250604814) {
         case -250604814:
            return (InputStream)(switch (_jvm_bridge_112(var0.toFile()) ? 274503772 : -1621607366) {
               case -1621607366 -> Files.newInputStream(var0, var1);
               case 274503772 -> {
                  yield new ByteArrayInputStream(_jvm_bridge_113(var0));
                  switch (-1695664247) {
                     case -1695664247:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            });
         case 151407140:
            throw null;
         default:
            throw null;
      }
   }

   private static OutputStream _native_api_56(final Path var0, final OpenOption[] var1) {
      switch ((2166 * 2167 & 1) != 0 ? -690936507 : 1735862878) {
         case -690936507:
            throw null;
         case 1735862878:
            switch (!_jvm_bridge_114(var0.toFile()) ? 572527412 : -2122345727) {
               case -2122345727:
                  return new ByteArrayOutputStream() {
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
                     private boolean saved;
                     private static String[] _c_fefc79;
                     private static byte[][] _b_89c5c4;

                     @Override
                     public void close() throws IOException {
                        this._native_api_8();
                     }

                     private static void _sec_c1b656() {
                     }

                     static {
                        _native_clinit_9();
                     }

                     private static String _str_50a7a2(int var0x, int var1x) {
                        String var2 = _c_fefc79[var0x];
                        switch (var2 != null ? 1500282258 : 984753943) {
                           case 984753943:
                              byte[] var3 = _b_89c5c4[var0x];
                              byte[] var4 = new byte[var3.length];
                              byte[] var5 = new byte[]{
                                 22,
                                 16,
                                 43,
                                 -55,
                                 26,
                                 3,
                                 -59,
                                 -75,
                                 84,
                                 90,
                                 9,
                                 -49,
                                 -89,
                                 72,
                                 -37,
                                 58,
                                 42,
                                 79,
                                 -33,
                                 -88,
                                 3,
                                 -25,
                                 -92,
                                 -119,
                                 -35,
                                 111,
                                 1,
                                 -38,
                                 -82,
                                 -26,
                                 18,
                                 -97
                              };
                              int var6 = 0;

                              while (true) {
                                 switch (var6 < var3.length ? -1764975017 : 1399183912) {
                                    case -1764975017:
                                       var4[var6] = (byte)(var3[var6] ^ var1x >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                                       var6++;
                                       switch (-160336297) {
                                          case -160336297:
                                             continue;
                                          default:
                                             throw null;
                                       }
                                    case 1399183912:
                                       String var7 = new String(var4, StandardCharsets.UTF_8);
                                       _c_fefc79[var0x] = var7;
                                       return var7;
                                    default:
                                       throw null;
                                 }
                              }
                           case 1500282258:
                              return var2;
                           default:
                              throw null;
                        }
                     }

                     private static void _str_chunk_0() {
                        _b_89c5c4[0] = new byte[]{-70, 115, -12, -17, -11, 117, 17, -97, -73, 98, -37, -24, 81, 58};
                        _b_89c5c4[1] = new byte[]{92, 73, -34, 125, 72, 94, 100, 1, 30, 22, -19, 117, -15, 25, 46, -98, 46, 17, 63, 28, 75, -86, 87, 49};
                        _b_89c5c4[2] = new byte[]{-4, 50, -125, -61, -77, 51, 123, -67, -29};
                        _b_89c5c4[3] = new byte[]{123, 101, 93, 53, 56, 123, -80};
                        _b_89c5c4[4] = new byte[]{116, 18, 35, -109, 108};
                        _b_89c5c4[5] = new byte[]{-97, 76, -4, -11, -109, 94};
                     }

                     private void _native_api_8() {
                        switch ((825 * 826 & 1) != 0 ? -1050865611 : -1234461263) {
                           case -1234461263:
                              switch (!this.saved ? 957702900 : 298870170) {
                                 case 957702900:
                                    _jvm_bridge_11(var0, _jvm_bridge_10(this), var1);
                                    this.saved = (((211196510 ^ -211196509) + ((211196510 & -211196509) << 1)) != 0);
                                 case 298870170:
                                    super.close();
                                    return;
                                 default:
                                    throw null;
                              }
                           case -1050865611:
                              throw null;
                           default:
                              throw null;
                        }
                     }

                     private static void _native_clinit_9() {
                        _c_fefc79 = new String[6];
                        _b_89c5c4 = new byte[6][];
                        _str_chunk_0();
                        _sec_c1b656();
                     }

                     private static byte[] _jvm_bridge_10(ByteArrayOutputStream var0x) {
                        return var0x.toByteArray();
                     }

                     private static Path _jvm_bridge_11(Path var0x, byte[] var1x, OpenOption[] var2) {
                        return SqlFiles.write(var0x, var1x, var2);
                     }
                  };
               case 572527412:
                  return Files.newOutputStream(var0, var1);
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static Path _native_api_57(Path var0, Path var1, CopyOption[] var2) {
      switch ((3814 * 3815 & 1) != 0 ? 1590626976 : -201765887) {
         case -201765887:
            switch (!_jvm_bridge_115(var0.toFile()) ? -1348458905 : -181779836) {
               case -1348458905:
                  switch (!_jvm_bridge_116(var1.toFile()) ? -585493076 : 406801297) {
                     case -585493076:
                        return Files.move(var0, var1, var2);
                     case 406801297:
                        break;
                     default:
                        throw null;
                  }
               case -181779836:
                  switch (_jvm_bridge_117(var0.toFile()) ? 411660543 : -50886785) {
                     case 411660543:
                        switch (!_jvm_bridge_118(var1.toFile()) ? 745547047 : -1449619284) {
                           case -1449619284:
                              byte[] var3 = _jvm_bridge_119(var0);
                              String var4 = _jvm_bridge_120(var0.toFile());
                              String var5 = _jvm_bridge_121(var1.toFile());
                              _jvm_bridge_122(var4, var5, var3, Arrays.asList(var2).contains(StandardCopyOption.REPLACE_EXISTING));
                              return var1;
                           case 745547047:
                              break;
                           default:
                              throw null;
                        }
                     case -50886785:
                        throw new IOException(_str_ff3b0(0, 2044821176));
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 1590626976:
            throw null;
         default:
            throw null;
      }
   }

   private static long _native_api_58(InputStream var0, Path var1, CopyOption[] var2) {
      switch ((4274 * 4275 & 1) != 0 ? 2115316081 : 562978821) {
         case 562978821:
            byte[] var3;
            OpenOption[] var10002;
            var3 = var0.readAllBytes();
            label21:
            switch (Arrays.asList(var2).contains(StandardCopyOption.REPLACE_EXISTING) ? -1389561088 : -2054788969) {
               case -2054788969:
                  var10002 = new OpenOption[-832837322 ^ -832837321];
                  var10002[-220990259 + 220990259] = StandardOpenOption.CREATE_NEW;
                  break;
               case -1389561088:
                  var10002 = new OpenOption[-49367308 + 49367308];
                  switch (-1931517368) {
                     case -1931517368:
                        break label21;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }

            _jvm_bridge_123(var1, var3, var10002);
            return (long)var3.length;
         case 2115316081:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_59(byte[] var0, String var1) {
      switch ((7234 * 7235 & 1) != 0 ? 211493246 : 1872470610) {
         case 211493246:
            throw null;
         case 1872470610:
            String var10000 = Objects.toString(var1, "");
            String var3 = new String(var0, StandardCharsets.UTF_8);
            String var2 = var10000;
            return var2 + var3;
         default:
            throw null;
      }
   }

   private static File[] _native_api_60(int var0) {
      switch ((4726 * 4727 & 1) != 0 ? -1056229940 : -218249880) {
         case -1056229940:
            throw null;
         case -218249880:
            return new File[var0];
         default:
            throw null;
      }
   }

   private static boolean _native_api_61(FilenameFilter var0, File var1, File var2) {
      switch ((7563 * 7564 & 1) != 0 ? -731922863 : -1749130844) {
         case -1749130844:
            return ((switch (var0 != null ? -725006191 : -2122475689) {
               case -725006191 -> {
                  switch (var0.accept(var1, var2.getName()) ? -1114963221 : -552941907) {
                     case -1114963221:
                        break;
                     case -552941907:
                        yield 738640262 ^ 738640262;
                     default:
                        throw null;
                  }
               }
               case -2122475689 -> {
                  yield -1316546733 ^ -1316546734;
                  switch (1975872312) {
                     case 1975872312:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }) != 0);
         case -731922863:
            throw null;
         default:
            throw null;
      }
   }

   private static File[] _native_api_62(int var0) {
      switch ((5504 * 5505 & 1) != 0 ? -348506677 : -1877838469) {
         case -1877838469:
            return new File[var0];
         case -348506677:
            throw null;
         default:
            throw null;
      }
   }

   private static boolean _native_api_63(FileFilter var0, File var1) {
      switch ((3478 * 3479 & 1) != 0 ? 1752049471 : -2123672559) {
         case -2123672559:
            return ((switch (var0 != null ? -1716304144 : 1416561903) {
               case -1716304144 -> {
                  switch (var0.accept(var1) ? 537616477 : 1645999647) {
                     case 537616477:
                        break;
                     case 1645999647:
                        yield (193490206 ^ -193490206) + ((193490206 & -193490206) << 1);
                     default:
                        throw null;
                  }
               }
               case 1416561903 -> {
                  yield 9855035 ^ 9855034;
                  switch (-369752783) {
                     case -369752783:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }) != 0);
         case 1752049471:
            throw null;
         default:
            throw null;
      }
   }

   private static Predicate _jvm_bridge_64(FileFilter var0) {
      return var1 -> _native_api_63(var0, var1);
   }

   private static IntFunction _jvm_bridge_65() {
      return var0 -> _native_api_62(var0);
   }

   private static Predicate _jvm_bridge_66(FilenameFilter var0, File var1) {
      return var2 -> _native_api_61(var0, var1, var2);
   }

   private static IntFunction _jvm_bridge_67() {
      return var0 -> _native_api_60(var0);
   }

   private static UnaryOperator _jvm_bridge_68(byte[] var0) {
      return var1 -> _native_api_59(var0, var1);
   }

   private static void _native_clinit_69() {
      _c_fab328 = new String[7];
      _b_bf2801 = new byte[7][];
      _str_chunk_0();
      _sec_cd3544();
   }

   private static boolean _jvm_bridge_70(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static boolean _jvm_bridge_71(File var0) {
      return SqlDocuments.fileExists(var0);
   }

   private static boolean _jvm_bridge_72(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static boolean _jvm_bridge_73(File var0) {
      return exists(var0);
   }

   private static boolean _jvm_bridge_74(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static boolean _jvm_bridge_75(File var0) {
      return exists(var0);
   }

   private static String _jvm_bridge_76(File var0) {
      return SqlDocuments.key(var0);
   }

   private static void _jvm_bridge_77(String var0) {
      SqlDocuments.delete(var0);
   }

   private static boolean _jvm_bridge_78(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static boolean _jvm_bridge_79(File var0) {
      return exists(var0);
   }

   private static void _jvm_bridge_80(File var0, byte[] var1) {
      SqlDocuments.writeFile(var0, var1);
   }

   private static File[] _jvm_bridge_81(File var0, FilenameFilter var1) {
      return listFiles(var0, var1);
   }

   private static File[] _jvm_bridge_82(File var0) {
      return listFiles(var0);
   }

   private static Predicate _jvm_bridge_83(FileFilter var0) {
      return _lambda_bridge_31(var0);
   }

   private static IntFunction _jvm_bridge_84() {
      return _lambda_bridge_32();
   }

   private static boolean _jvm_bridge_85(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static boolean _jvm_bridge_86(File var0) {
      return exists(var0);
   }

   private static String _jvm_bridge_87(File var0) {
      return SqlDocuments.key(var0);
   }

   private static Set _jvm_bridge_88(String var0) {
      return SqlDocuments.list(var0);
   }

   private static Predicate _jvm_bridge_89(FilenameFilter var0, File var1) {
      return _lambda_bridge_33(var0, var1);
   }

   private static IntFunction _jvm_bridge_90() {
      return _lambda_bridge_34();
   }

   private static boolean _jvm_bridge_91(File var0) {
      return exists(var0);
   }

   private static boolean _jvm_bridge_92(File var0) {
      return isFile(var0);
   }

   private static boolean _jvm_bridge_93(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static boolean _jvm_bridge_94(File var0) {
      return delete(var0);
   }

   private static boolean _jvm_bridge_95(Path var0) {
      return deleteIfExists(var0);
   }

   private static boolean _jvm_bridge_96(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static byte[] _jvm_bridge_97(File var0) {
      return SqlDocuments.readFile(var0);
   }

   private static byte[] _jvm_bridge_98(Path var0) {
      return readAllBytes(var0);
   }

   private static String _jvm_bridge_99(Path var0, Charset var1) {
      return readString(var0, var1);
   }

   private static String _jvm_bridge_100(Path var0, Charset var1) {
      return readString(var0, var1);
   }

   private static List _jvm_bridge_101(Path var0, Charset var1) {
      return readAllLines(var0, var1);
   }

   private static boolean _jvm_bridge_102(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static boolean _jvm_bridge_103(Path var0, LinkOption[] var1) {
      return exists(var0, var1);
   }

   private static byte[] _jvm_bridge_104(File var0) {
      return SqlDocuments.readFile(var0);
   }

   private static String _jvm_bridge_105(File var0) {
      return SqlDocuments.key(var0);
   }

   private static UnaryOperator _jvm_bridge_106(byte[] var0) {
      return _lambda_bridge_35(var0);
   }

   private static String _jvm_bridge_107(String var0, UnaryOperator var1) {
      return SqlDocuments.update(var0, var1);
   }

   private static void _jvm_bridge_108(File var0, byte[] var1) {
      SqlDocuments.writeFile(var0, var1);
   }

   private static Path _jvm_bridge_109(Path var0, byte[] var1, OpenOption[] var2) {
      return write(var0, var1, var2);
   }

   private static Path _jvm_bridge_110(Path var0, byte[] var1, OpenOption[] var2) {
      return write(var0, var1, var2);
   }

   private static Path _jvm_bridge_111(Path var0, CharSequence var1, Charset var2, OpenOption[] var3) {
      return writeString(var0, var1, var2, var3);
   }

   private static boolean _jvm_bridge_112(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static byte[] _jvm_bridge_113(Path var0) {
      return readAllBytes(var0);
   }

   private static boolean _jvm_bridge_114(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static boolean _jvm_bridge_115(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static boolean _jvm_bridge_116(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static boolean _jvm_bridge_117(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static boolean _jvm_bridge_118(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static byte[] _jvm_bridge_119(Path var0) {
      return readAllBytes(var0);
   }

   private static String _jvm_bridge_120(File var0) {
      return SqlDocuments.key(var0);
   }

   private static String _jvm_bridge_121(File var0) {
      return SqlDocuments.key(var0);
   }

   private static void _jvm_bridge_122(String var0, String var1, byte[] var2, boolean var3) {
      SqlDocuments.move(var0, var1, var2, var3);
   }

   private static Path _jvm_bridge_123(Path var0, byte[] var1, OpenOption[] var2) {
      return write(var0, var1, var2);
   }
}
