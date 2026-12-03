package t.me.bruhstudio.bruhfunsettings.boot;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.logging.Logger;
import java.util.stream.Stream;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.Plugin;
import t.me.bruhstudio.bruhfunsettings.storage.SqlYamlConfiguration;

public final class WarmupProfileMigration {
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
   private static String[] _c_b0f02c;
   private static byte[][] _b_e5a288;

   private WarmupProfileMigration() {
   }

   public static void apply(Plugin var0) {
      _native_api_17(var0);
   }

   static List<String> migrate(List<String> var0, List<String> var1, List<String> var2) {
      return _native_api_18(var0, var1, var2);
   }

   private static List<String> strings(YamlConfiguration var0, String var1) {
      return _native_api_19(var0, var1);
   }

   private static YamlConfiguration resource(Plugin var0, String var1) throws IOException, InvalidConfigurationException {
      return _native_api_20(var0, var1);
   }

   private static Predicate _lambda_bridge_6(String var0) {
      return _jvm_bridge_22(var0);
   }

   private static Consumer _lambda_bridge_7(ArrayList var0) {
      return _jvm_bridge_23(var0);
   }

   private static Predicate _lambda_bridge_8(Class var0) {
      return _jvm_bridge_24(var0);
   }

   private static Function _lambda_bridge_9(Class var0) {
      return _jvm_bridge_25(var0);
   }

   private static void _sec_8d9ea8() {
   }

   static {
      _native_clinit_26();
   }

   private static String _str_11949d(int var0, int var1) {
      String var2 = _c_b0f02c[var0];
      switch (var2 != null ? 369406425 : 1761483392) {
         case 369406425:
            return var2;
         case 1761483392:
            byte[] var3 = _b_e5a288[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               37, 103, -70, 84, -50, 57, 10, 71, -59, -2, 115, 25, -24, 62, -73, 18, 26, -52, 19, -2, -33, 84, 63, 91, 65, 110, -73, 123, -20, 90, 117, 113
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1730494833 : 175669756) {
                  case 175669756:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_b0f02c[var0] = var7;
                     return var7;
                  case 1730494833:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (701474807) {
                        case 701474807:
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
      _b_e5a288[0] = new byte[]{36, -92, -13, 50, -11, -15, 80, 38, -71, 33, 35, 103};
      _b_e5a288[1] = new byte[]{-31, 101, -62, -75, 8, 42, 46, -69, 4, -14, 31, -4, 55, 56, -112, -24, -52, -35, 106, 27, 3, 89};
      _b_e5a288[2] = new byte[]{
         37,
         26,
         62,
         -49,
         -50,
         75,
         -114,
         -36,
         -60,
         -66,
         -9,
         -118,
         -24,
         78,
         50,
         -77,
         -22,
         -36,
         -11,
         0,
         -70,
         69,
         -21,
         -92,
         16,
         126,
         91,
         -124,
         -77,
         -70,
         -15,
         -32,
         36,
         39,
         62,
         -60,
         -49,
         125,
         -114,
         -47,
         -59,
         -123,
         -10,
         -72,
         24,
         46,
         92,
         -19,
         74,
         -36,
         -7,
         0,
         -68,
         69,
         -21,
         -91,
         36,
         126,
         81,
         -123,
         -116
      };
      _b_e5a288[3] = new byte[]{88, -13, 83, -15, -79, -68, -65, -20, -93, 106, -101, -94, -121, -72};
      _b_e5a288[4] = new byte[]{-66, 11, 41, 83, 119, 68, -60, 97, 108, -108, -13, 16, 93, 29, 47, 21, -70};
      _b_e5a288[5] = new byte[]{62, 0, -14, 34, -59, 87, 80};
      _b_e5a288[6] = new byte[]{
         -58, 74, -68, -121, 23, 31, 31, -109, 91, -49, 108, -46, 118, 20, -96, -45, -59, -10, 4, 116, 24, 125, 63, -111, -124, 86, -24, -86, 110
      };
      _b_e5a288[7] = new byte[]{-51, 42, 116, 97, 28, 127, -41, 117, 80, -81, -92, 52, 125, 97, 108, 33, -52, -111, -39, -111, 20, 25, -21, 126, -109, 40, 106};
   }

   private static void _str_chunk_1() {
      _b_e5a288[8] = new byte[]{
         101,
         -2,
         -20,
         55,
         -114,
         -95,
         92,
         32,
         -123,
         96,
         36,
         65,
         -87,
         -108,
         16,
         33,
         53,
         59,
         20,
         -51,
         -15,
         -94,
         11,
         105,
         81,
         -104,
         -123,
         72,
         -50,
         -84,
         66,
         -78,
         101,
         -1,
         -19,
         6,
         -114,
         -94,
         93,
         26,
         -123,
         106,
         36,
         65,
         -87,
         -119,
         -32,
         76,
         -86,
         58,
         32,
         -51,
         -15,
         82,
         104,
         10,
         1,
         -3,
         -31,
         24,
         -83,
         -3,
         34,
         42,
         101,
         -7,
         29,
         -123,
         114,
         63,
         93,
         27,
         -124,
         88,
         36,
         79,
         -88,
         -82,
         -32,
         76,
         90,
         82,
         68,
         -88,
         111,
         -94,
         5,
         104,
         97,
         -103,
         -79,
         73,
         -2,
         -83,
         114,
         66,
         11,
         -111,
         -124,
         103,
         -28,
         -49,
         53,
         -124,
         -124,
         89,
         36,
         68,
         -87,
         -99,
         -31,
         113,
         90,
         90,
         68,
         -96,
         -97,
         -57,
         104,
         5,
         0,
         -61,
         16,
         72,
         -50,
         92
      };
      _b_e5a288[9] = new byte[]{
         12,
         4,
         -92,
         124,
         23,
         55,
         122,
         10,
         -115,
         -16,
         0,
         84,
         -81,
         48,
         -53,
         95,
         88,
         -61,
         76,
         -77,
         -101,
         -86,
         33,
         121,
         105,
         48,
         -87,
         88,
         -60,
         0,
         107,
         84,
         12,
         2,
         -91,
         69,
         23,
         55,
         123,
         11,
         -68,
         -16,
         3,
         84,
         -94,
         49,
         -7,
         95,
         86,
         -62,
         111,
         -77,
         -106
      };
      _b_e5a288[10] = new byte[]{67, 28, -59, 13, -21, 87, 126, 18, -20, -34, 1, 65, -44, 84};
      _b_e5a288[11] = new byte[]{55, 64, -111, -29, -60, 26, 117, -16, -41, -52, 73, -96, -26, 17, -100, -75, 70, -20, 45, 73, -49, 103, 18, -32};
      _b_e5a288[12] = new byte[]{-71, 116, 109, 89, 17, 56, -53, 72, 4};
      _b_e5a288[13] = new byte[]{120, -125, 50, 43, -36, -48, -127};
      _b_e5a288[14] = new byte[]{90, 33, -17, -128, -91};
      _b_e5a288[15] = new byte[]{-90, -6, -77, 107, 77, -91};
   }

   private static void _native_api_17(Plugin var0) {
      if ((6707 * 6708 & 1) != 0) {
         throw null;
      } else {
         Path var1 = var0.getDataFolder().toPath().resolve(_str_11949d(0, 306030162));
         if (Files.isRegularFile(var1)) {
            try {
               SqlYamlConfiguration var2 = new SqlYamlConfiguration();
               var2.load(var1.toFile());
               Object var3 = var2.get(_str_11949d(1, -1945476173));
               if (var3 instanceof Number var4 && var4.intValue() >= (1835787273 ^ 1835787275)) {
                  return;
               }

               if (var3 != null && !(var3 instanceof Number)) {
                  throw new IllegalArgumentException(_str_11949d(2, 777306320));
               }

               if (var2.contains(_str_11949d(3, -929303286))) {
                  List var5 = _jvm_bridge_27(var2, _str_11949d(3, -929303286));
                  List var6 = _jvm_bridge_29(_jvm_bridge_28(var0, _str_11949d(4, 1793134028)), _str_11949d(5, 86575992));
                  List var7 = _jvm_bridge_31(_jvm_bridge_30(var0, _str_11949d(0, 306030162)), _str_11949d(3, -929303286));
                  var2.set(_str_11949d(3, -929303286), _jvm_bridge_32(var5, var6, var7));
                  var2.set(_str_11949d(1, -1945476173), -265955715 + 265955717);
                  Path var8 = var1.resolveSibling(_str_11949d(6, -1485682512));
                  if (!Files.exists(var8)) {
                     Files.copy(var1, var8);
                  }

                  Path var9 = var1.resolveSibling(_str_11949d(7, 1102719163));
                  var2.save(var9.toFile());

                  try {
                     CopyOption[] var14 = new CopyOption[(51646428 ^ -51646426) + ((51646428 & -51646426) << 1)];
                     var14[-1184937511 ^ -1184937511] = StandardCopyOption.ATOMIC_MOVE;
                     var14[-88284858 + 88284859] = StandardCopyOption.REPLACE_EXISTING;
                     Files.move(var9, var1, var14);
                  } catch (AtomicMoveNotSupportedException var12) {
                     CopyOption[] var10002 = new CopyOption[(175966897 ^ -175966896) + ((175966897 & -175966896) << 1)];
                     var10002[1180033159 ^ 1180033159] = StandardCopyOption.REPLACE_EXISTING;
                     Files.move(var9, var1, var10002);
                  }

                  Logger var10000 = var0.getLogger();
                  String var11 = String.valueOf(var8.getFileName());
                  var10000.info(_str_11949d(8, -477682032) + var11);
               }
            } catch (InvalidConfigurationException | IOException var13) {
               throw new IllegalStateException(_str_11949d(9, -1647386887), var13);
            }
         }
      }
   }

   private static List<String> _native_api_18(List<String> var0, List<String> var1, List<String> var2) {
      switch ((4364 * 4365 & 1) != 0 ? -199857198 : -821914938) {
         case -821914938:
            ArrayList var3 = new ArrayList();
            Iterator var4 = var0.iterator();

            while (true) {
               switch (var4.hasNext() ? -196278255 : 1624868580) {
                  case -196278255:
                     String var5 = (String)var4.next();
                     label37:
                     switch (!var1.contains(var5) ? 11491090 : 559754710) {
                        case 11491090:
                           var3.add(var5);
                           switch (-441999651) {
                              case -441999651:
                                 break label37;
                              default:
                                 throw null;
                           }
                        case 559754710:
                           String var6 = var5.replace(
                              new String(
                                 new char[]{
                                    (char)('\ud9d9' ^ '\ud9bd'),
                                    (char)(22401 ^ 22500),
                                    (char)(11025 ^ 11071),
                                    (char)('쵻' ^ '촏'),
                                    (char)(8990 ^ 9068),
                                    (char)('鰂' ^ '鰵'),
                                    (char)('똫' ^ '뙑'),
                                    (char)(7246 ^ 7225),
                                    (char)('\ue4fc' ^ '\ue4d2'),
                                    (char)('쬸' ^ '쭛'),
                                    (char)(6170 ^ 6258),
                                    (char)(25231 ^ 25326),
                                    (char)(9047 ^ 9017),
                                    (char)('쵙' ^ '촾'),
                                    (char)('ꆽ' ^ 'ꇘ'),
                                    (char)('쇰' ^ '솝'),
                                    (char)(28898 ^ 28807),
                                    (char)('녩' ^ '녇'),
                                    (char)('쎕' ^ '쏻'),
                                    (char)('\ue718' ^ '\ue77a'),
                                    (char)(27411 ^ 27495),
                                    (char)('襆' ^ '褧'),
                                    (char)('쳎' ^ '첾'),
                                    (char)(32356 ^ 32269),
                                    (char)('\ud7c7' ^ 'ퟩ')
                                 }
                              ),
                              new String(
                                 new char[]{
                                    (char)(12296 ^ 12396),
                                    (char)(22810 ^ 22911),
                                    (char)('赂' ^ '赬'),
                                    (char)(25619 ^ 25703),
                                    (char)('颮' ^ '飜'),
                                    (char)('쓂' ^ '쓵'),
                                    (char)(17059 ^ 17113),
                                    (char)(24587 ^ 24700),
                                    (char)('삓' ^ '삽'),
                                    (char)('\ue71b' ^ '\ue775'),
                                    (char)('듈' ^ '뒪'),
                                    (char)('쌘' ^ '썬'),
                                    (char)('胋' ^ '肪'),
                                    (char)('휔' ^ '흤'),
                                    (char)('\ue9f8' ^ '\ue991'),
                                    (char)('뵚' ^ '뵴')
                                 }
                              )
                           );
                           Optional var10000 = var2.stream().filter(_jvm_bridge_33(var6)).findFirst();
                           Objects.requireNonNull(var3);
                           var10000.ifPresent(_jvm_bridge_34(var3));
                           break;
                        default:
                           throw null;
                     }

                     switch (-1348166314) {
                        case -1348166314:
                           continue;
                        default:
                           throw null;
                     }
                  case 1624868580:
                     return List.copyOf(var3);
                  default:
                     throw null;
               }
            }
         case -199857198:
            throw null;
         default:
            throw null;
      }
   }

   private static List<String> _native_api_19(YamlConfiguration var0, String var1) {
      switch ((2205 * 2206 & 1) != 0 ? -1436888836 : -851297771) {
         case -1436888836:
            throw null;
         case -851297771:
            Object var3 = var0.get(var1);
            switch (var3 instanceof List ? -2007261209 : -1496936731) {
               case -2007261209:
                  List var2 = (List)var3;
                  Stream var10000 = var2.stream();
                  Objects.requireNonNull(String.class);
                  switch (var10000.allMatch(_jvm_bridge_35(String.class)) ? 846819645 : -256623579) {
                     case -256623579:
                        break;
                     case 846819645:
                        var10000 = var2.stream();
                        Objects.requireNonNull(String.class);
                        return var10000.<String>map(_jvm_bridge_36(String.class)).toList();
                     default:
                        throw null;
                  }
               case -1496936731:
                  throw new IllegalArgumentException(
                     new String(
                           new char[]{
                              (char)('\ue503' ^ '\ue13e'),
                              (char)('튽' ^ '횈'),
                              (char)('쎑' ^ '잣'),
                              (char)(5354 ^ 4319),
                              (char)('霡' ^ '鍡'),
                              (char)(26336 ^ 25309),
                              (char)('隚' ^ '鋑'),
                              (char)('ꇅ' ^ 'ꗼ'),
                              (char)('鄍' ^ '鄭'),
                              (char)('\ueef4' ^ '\ueab5'),
                              (char)('髒' ^ '黭'),
                              (char)('葋' ^ '聳'),
                              (char)(27978 ^ 26891),
                              (char)('\udbd1' ^ '\udfef'),
                              (char)('쾵' ^ '쮏'),
                              (char)(9679 ^ 9711),
                              (char)('봋' ^ '뤴'),
                              (char)('腭' ^ '蔭'),
                              (char)(18578 ^ 19628),
                              (char)('쁧' ^ '쑔'),
                              (char)('\uecea' ^ '\ue8aa'),
                              (char)(27653 ^ 26672),
                              (char)('\ua48d' ^ 'ꂿ'),
                              (char)('퓆' ^ '탶'),
                              (char)(24816 ^ 24784)
                           }
                        )
                        + var1
                  );
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static YamlConfiguration _native_api_20(Plugin var0, String var1) {
      if ((4175 * 4176 & 1) != 0) {
         throw null;
      } else {
         SqlYamlConfiguration var4;
         try (InputStream var2 = var0.getResource(var1)) {
            if (var2 == null) {
               throw new IOException(
                  new String(
                        new char[]{
                           (char)(20348 ^ 19265),
                           (char)('뎀' ^ '략'),
                           (char)(26982 ^ 27940),
                           (char)('\ue5f7' ^ '\ue5d7'),
                           (char)('씇' ^ '셇'),
                           (char)('賧' ^ '裒'),
                           (char)(32662 ^ 31703),
                           (char)(11503 ^ 10412),
                           (char)(22588 ^ 23676),
                           (char)('胮' ^ '蒯'),
                           (char)(31372 ^ 32444),
                           (char)('\ue037' ^ '\ue017'),
                           (char)('뚲' ^ '늍'),
                           (char)('붳' ^ '맳'),
                           (char)('툙' ^ '혧'),
                           (char)(16696 ^ 17788),
                           (char)(17784 ^ 16704),
                           (char)(19247 ^ 20244),
                           (char)('읟' ^ '쌐'),
                           (char)('셾' ^ '셞')
                        }
                     )
                     + var1
               );
            }

            SqlYamlConfiguration var3 = new SqlYamlConfiguration();
            var3.load(new InputStreamReader(var2, StandardCharsets.UTF_8));
            var4 = var3;
         }

         return var4;
      }
   }

   private static boolean _native_api_21(String var0, String var1) {
      switch ((8468 * 8469 & 1) != 0 ? -1231924673 : 433875571) {
         case -1231924673:
            throw null;
         case 433875571:
            return var1.endsWith(new String(new char[]{(char)(13732 ^ 13726)}) + var0);
         default:
            throw null;
      }
   }

   private static Predicate _jvm_bridge_22(String var0) {
      return var1 -> _native_api_21(var0, var1);
   }

   private static Consumer _jvm_bridge_23(ArrayList var0) {
      return var0::add;
   }

   private static Predicate _jvm_bridge_24(Class var0) {
      return var0::isInstance;
   }

   private static Function _jvm_bridge_25(Class var0) {
      return var0::cast;
   }

   private static void _native_clinit_26() {
      _c_b0f02c = new String[16];
      _b_e5a288 = new byte[16][];
      _str_chunk_0();
      _str_chunk_1();
      _sec_8d9ea8();
   }

   private static List _jvm_bridge_27(YamlConfiguration var0, String var1) {
      return strings(var0, var1);
   }

   private static YamlConfiguration _jvm_bridge_28(Plugin var0, String var1) {
      return resource(var0, var1);
   }

   private static List _jvm_bridge_29(YamlConfiguration var0, String var1) {
      return strings(var0, var1);
   }

   private static YamlConfiguration _jvm_bridge_30(Plugin var0, String var1) {
      return resource(var0, var1);
   }

   private static List _jvm_bridge_31(YamlConfiguration var0, String var1) {
      return strings(var0, var1);
   }

   private static List _jvm_bridge_32(List var0, List var1, List var2) {
      return migrate(var0, var1, var2);
   }

   private static Predicate _jvm_bridge_33(String var0) {
      return _lambda_bridge_6(var0);
   }

   private static Consumer _jvm_bridge_34(ArrayList var0) {
      return _lambda_bridge_7(var0);
   }

   private static Predicate _jvm_bridge_35(Class var0) {
      return _lambda_bridge_8(var0);
   }

   private static Function _jvm_bridge_36(Class var0) {
      return _lambda_bridge_9(var0);
   }
}
