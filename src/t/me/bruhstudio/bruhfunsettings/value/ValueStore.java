package t.me.bruhstudio.bruhfunsettings.value;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunsettings.config.helper.Yaml;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.YamlDocument;

public final class ValueStore {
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
   private static final String FOLDER = "Values";
   private static final String SUFFIX = ".yml";
   private static final Pattern FILE_NAME = Pattern.compile(_str_e1cfef(13, 1449821104));
   private final Plugin plugin;
   private final Logger log;
   private final Path root;
   private final Map<String, ValueStore.Default> defaults = new HashMap<>();
   private final Set<String> reported = ConcurrentHashMap.newKeySet();
   private volatile Map<String, ValueStore.Entry> entries = Map.of();
   private static String[] _c_fc2837 = new String[20];
   private static byte[][] _b_58b5f7 = new byte[20][];

   public ValueStore(Plugin var1) {
      this.plugin = var1;
      this.log = var1.getLogger();
      this.root = var1.getDataFolder()
         .toPath()
         .resolve(
            new String(new char[]{(char)(17881 ^ 17807), (char)('제' ^ '졽'), (char)(15619 ^ 15727), (char)(22874 ^ 22831), (char)('賍' ^ '貨'), (char)('뀒' ^ '끡')})
         );
   }

   public synchronized void register(Plugin var1, String var2, String var3) {
      this._native_api_22(var1, var2, var3);
   }

   public synchronized void load() {
      this._native_api_23();
   }

   @Nullable
   public String raw(String var1, int var2) {
      return this._native_api_24(var1, var2);
   }

   private void create(String var1, ValueStore.Default var2) {
      this._native_api_25(var1, var2);
   }

   private void read(Path var1, Map<String, ValueStore.Entry> var2) {
      this._native_api_26(var1, var2);
   }

   @Nullable
   private ValueStore.Entry entry(@Nullable Object var1) {
      return this._native_api_27(var1);
   }

   static {
      _str_chunk_0();
      _str_chunk_1();
      _sec_244de8();
   }

   private static BiConsumer _lambda_bridge_11(ValueStore var0) {
      return _jvm_bridge_31(var0);
   }

   private static Predicate _lambda_bridge_12() {
      return _jvm_bridge_32();
   }

   private static Consumer _lambda_bridge_13(ValueStore var0, LinkedHashMap var1) {
      switch ((307 * 308 & 1) != 0 ? 1081385987 : 715195807) {
         case 715195807:
            return _jvm_bridge_33(var0, var1);
         case 1081385987:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_14() {
      return _jvm_bridge_34();
   }

   private static void _sec_244de8() {
   }

   private static Pattern _f_a230db() {
      return FILE_NAME;
   }

   private static String _str_e1cfef(int var0, int var1) {
      String var2 = _c_fc2837[var0];
      switch (var2 != null ? -122316598 : 2129790487) {
         case -122316598:
            return var2;
         case 2129790487:
            byte[] var3 = _b_58b5f7[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -119,
               46,
               -26,
               -75,
               49,
               -80,
               110,
               -74,
               -20,
               62,
               67,
               -27,
               -26,
               41,
               -56,
               74,
               39,
               -18,
               71,
               81,
               -123,
               122,
               113,
               -90,
               -83,
               -53,
               43,
               -22,
               -90,
               86,
               69,
               83
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -994363158 : -1233920375) {
                  case -1233920375:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_fc2837[var0] = var7;
                     return var7;
                  case -994363158:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (846832460) {
                        case 846832460:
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
      _b_58b5f7[0] = new byte[]{
         121,
         1,
         -114,
         87,
         -64,
         -88,
         -10,
         57,
         72,
         121,
         75,
         107,
         127,
         110,
         -53,
         -60,
         -73,
         89,
         47,
         -72,
         117,
         80,
         25,
         72,
         92,
         -37,
         67,
         1,
         86,
         124,
         45,
         -75,
         121,
         0,
         126,
         59,
         -91,
         -9,
         104,
         56,
         119,
         121,
         77,
         107,
         123,
         110,
         -50,
         52,
         -42,
         -8,
         47,
         -79,
         116,
         108,
         24,
         122,
         93,
         -30,
         66,
         59,
         87,
         67,
         44,
         -127,
         -119,
         105,
         -26,
         59,
         -90,
         7,
         6,
         83,
         28,
         25,
         42,
         57,
         22,
         6,
         -96,
         -87,
         -42,
         -8,
         47,
         -75,
         117,
         85,
         24,
         125,
         -83,
         -116,
         34,
         101,
         5,
         17,
         71,
         -35,
         27,
         -107,
         126,
         58,
         -105,
         -9,
         110,
         57,
         72,
         120,
         123,
         -101,
         22,
         6,
         80,
         75,
         61,
         89
      };
      _b_58b5f7[1] = new byte[]{
         -70, 114, -56, -92, -96, -19, 127, -89, 124, 99, 81, -12, 116, 116, -38, 90, -122, -77, 84, 65, 35, 39, 99, 70, 110, -11, -101, 64, -44, -88
      };
      _b_58b5f7[2] = new byte[]{
         75,
         -5,
         -32,
         95,
         -13,
         67,
         105,
         101,
         46,
         -49,
         68,
         55,
         -44,
         -78,
         -91,
         -8,
         -117,
         117,
         45,
         -30,
         19,
         -31,
         30,
         20,
         12,
         80,
         76,
         -88,
         -30,
         124,
         -2,
         68,
         -2,
         22,
         30
      };
      _b_58b5f7[3] = new byte[]{
         21,
         -92,
         -107,
         93,
         -71,
         99,
         -95,
         -74,
         -114,
         125,
         -115,
         -40,
         -124,
         97,
         -10,
         30,
         40,
         -51,
         -20,
         -11,
         -26,
         8,
         -65,
         -100,
         -49,
         -113,
         -27,
         -38,
         -60,
         21,
         -117,
         106,
         23,
         -3
      };
      _b_58b5f7[4] = new byte[]{-106, 77, -19, -1};
      _b_58b5f7[5] = new byte[]{39, -113, 36, -119, -84, 3, -17};
      _b_58b5f7[6] = new byte[]{59};
      _b_58b5f7[7] = new byte[]{
         -42, -59, 10, 48, 110, 125, -125, 10, -77, -15, -82, 88, 73, -116, 79, -105, 22, 75, -57, -115, -114, -33, -12, 123, -111, 110, -90, -57
      };
      _b_58b5f7[8] = new byte[]{-120, -102};
      _b_58b5f7[9] = new byte[]{52, 29, 122, -39, 112, 22, -13, -27, 93, -3, -72, -28, -54, -22, 52, 74, 49, 45, -66, 80, -87, -71, -123, -90, -77};
      _b_58b5f7[10] = new byte[]{-105, 48, -91, 127, -45, 53, 44, 72, 15, -121, -16};
   }

   private static void _str_chunk_1() {
      _b_58b5f7[11] = new byte[]{
         -85,
         -87,
         -66,
         -9,
         -123,
         54,
         0,
         4,
         62,
         -33,
         72,
         -57,
         52,
         -62,
         -62,
         87,
         -12,
         58,
         -68,
         19,
         51,
         -3,
         42,
         -27,
         44,
         77,
         67,
         -88,
         28,
         -48,
         34,
         -31,
         91,
         -49,
         -19,
         -102,
         -29,
         86,
         100,
         -93,
         62,
         -35,
         72,
         -54,
         52,
         -57,
         -61,
         109,
         -11,
         4
      };
      _b_58b5f7[12] = new byte[]{
         -91,
         125,
         22,
         5,
         -9,
         115,
         -97,
         59,
         42,
         -10,
         66,
         1,
         77,
         -118,
         92,
         94,
         -31,
         34,
         -73,
         -27,
         67,
         -73,
         -127,
         21,
         107,
         0,
         -37,
         92,
         96,
         -107,
         -76,
         -38,
         -77,
         125
      };
      _b_58b5f7[13] = new byte[]{98, -52, -95, -103, -79, 30, 61, -67, 119, -107, 118, -24, 55, -121, -40, 44, -70, 84, 112, 44, 28, -45};
      _b_58b5f7[14] = new byte[]{95, 6, 49, 41, -92, -115, -78, 38, 117, 77, -103, 120, 106, 16};
      _b_58b5f7[15] = new byte[]{-101, -65, 106, -57, 59, 37, -74, -60, -2, -70, -34, -103, -24, -80, 68, 40, 123, 120, -34, 35, -107, -1, -5, -40};
      _b_58b5f7[16] = new byte[]{-30, 52, 91, 125, 25, -72, -59, 124, -38};
      _b_58b5f7[17] = new byte[]{82, 53, -102, 15, -91, -90, 17};
      _b_58b5f7[18] = new byte[]{106, 60, -37, -107, -58};
      _b_58b5f7[19] = new byte[]{61, -84, 52, 61, -123, 51};
   }

   private void _native_api_22(Plugin var1, String var2, String var3) {
      switch ((7343 * 7344 & 1) != 0 ? -512121833 : -1135818409) {
         case -1135818409:
            String var4 = var3.toLowerCase(Locale.ROOT);
            switch (!_jvm_bridge_35().matcher(var4).matches() ? -1195373154 : 1690055634) {
               case -1195373154:
                  throw new IllegalArgumentException(_str_e1cfef(0, 1589155616) + var3);
               case 1690055634:
                  this.defaults.put(var4, new ValueStore.Default(var1, var2));
                  _jvm_bridge_36(this);
                  return;
               default:
                  throw null;
            }
         case -512121833:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_23() {
      if ((5184 * 5185 & 1) != 0) {
         throw null;
      } else {
         LinkedHashMap var1 = new LinkedHashMap();
         this.defaults.forEach(_jvm_bridge_37(this));
         if (Files.isDirectory(this.root)) {
            try (Stream var2 = Files.walk(this.root)) {
               var2.filter(_jvm_bridge_38()).sorted().forEach(_jvm_bridge_39(this, var1));
            } catch (IOException var8) {
               Logger var10000 = this.log;
               String var5 = var8.getMessage();
               var10000.severe(
                  new String(
                        new char[]{
                           (char)(21782 ^ 20744),
                           (char)(10637 ^ 11717),
                           (char)(17166 ^ 18230),
                           (char)(28611 ^ 27634),
                           (char)('\udd12' ^ '\ud928'),
                           (char)(15709 ^ 14701),
                           (char)('똨' ^ '똈'),
                           (char)(23636 ^ 22638),
                           (char)(18009 ^ 16999),
                           (char)(23502 ^ 24563),
                           (char)(28736 ^ 29700),
                           (char)('숽' ^ '옅'),
                           (char)(22813 ^ 23854),
                           (char)(13018 ^ 14058),
                           (char)(26262 ^ 26294),
                           (char)(29087 ^ 29129),
                           (char)('햟' ^ '헾'),
                           (char)('\ue5c2' ^ '\ue5ae'),
                           (char)(10295 ^ 10306),
                           (char)('ꎼ' ^ 'ꏙ'),
                           (char)(27348 ^ 27303),
                           (char)(29680 ^ 29642),
                           (char)(4748 ^ 4780),
                           (char)(12282 ^ 11205),
                           (char)(25876 ^ 24868),
                           (char)('\ue86f' ^ '\uec50'),
                           (char)(25602 ^ 24632),
                           (char)('骠' ^ '麐'),
                           (char)(25899 ^ 25867),
                           (char)(10234 ^ 9159),
                           (char)(29510 ^ 30579),
                           (char)('豣' ^ '豃'),
                           (char)(28500 ^ 27499),
                           (char)('ꮫ' ^ '꿫'),
                           (char)(13971 ^ 12973),
                           (char)('鮆' ^ '鿁'),
                           (char)(7405 ^ 6357),
                           (char)(21667 ^ 20705),
                           (char)(8737 ^ 9745),
                           (char)(30742 ^ 31787),
                           (char)('酿' ^ '镏'),
                           (char)('贮' ^ '贂'),
                           (char)('삘' ^ '삸')
                        }
                     )
                     + var5
               );
            }
         }

         this.entries = Map.copyOf(var1);
         this.reported.clear();
      }
   }

   private String _native_api_24(String var1, int var2) {
      switch ((7655 * 7656 & 1) != 0 ? -939663020 : -995486792) {
         case -995486792:
            ValueStore.Entry var3 = this.entries.get(var1);
            switch (var3 == null ? 555451930 : 1967163007) {
               case 555451930:
                  return null;
               case 1967163007:
                  switch (!_jvm_bridge_40(var3) ? 2102165412 : -2073696668) {
                     case -2073696668:
                        int var4 = var2 - (-31486667 + 31486668);
                        switch (var4 >= 0 ? -1978309000 : -2106191988) {
                           case -1978309000:
                              switch (var4 < _jvm_bridge_42(var3).size() ? -388152304 : -1889018863) {
                                 case -1889018863:
                                    break;
                                 case -388152304:
                                    return (String)_jvm_bridge_43(var3).get(var4);
                                 default:
                                    throw null;
                              }
                           case -2106191988:
                              switch (this.reported.add(var1 + new String(new char[]{(char)(23109 ^ 23066)}) + var2) ? -141612759 : -2009876861) {
                                 case -141612759:
                                    this.log
                                       .severe(
                                          new String(
                                                new char[]{
                                                   (char)(5918 ^ 4864),
                                                   (char)('鿇' ^ '鮏'),
                                                   (char)('趾' ^ '覆'),
                                                   (char)('鈗' ^ '阦'),
                                                   (char)(19103 ^ 20133),
                                                   (char)(10332 ^ 11372),
                                                   (char)('ꞎ' ^ 'Ɪ'),
                                                   (char)(28627 ^ 27625),
                                                   (char)(18019 ^ 16989),
                                                   (char)(10348 ^ 11345),
                                                   (char)(6117 ^ 5025),
                                                   (char)(18099 ^ 17035),
                                                   (char)(30926 ^ 31997),
                                                   (char)('몂' ^ '뺲'),
                                                   (char)(29556 ^ 29524),
                                                   (char)('蹡' ^ '踷'),
                                                   (char)('贫' ^ '赊'),
                                                   (char)('鷞' ^ '鶲'),
                                                   (char)(31927 ^ 31938),
                                                   (char)('쓟' ^ '쒺'),
                                                   (char)('치' ^ '츫'),
                                                   (char)('꼼' ^ '꼆'),
                                                   (char)(4599 ^ 4567)
                                                }
                                             )
                                             + var1
                                             + new String(
                                                new char[]{
                                                   (char)('슖' ^ '슺'),
                                                   (char)(17946 ^ 17978),
                                                   (char)(8733 ^ 9760),
                                                   (char)(29664 ^ 30677),
                                                   (char)('펅' ^ '\ud7c7'),
                                                   (char)(13101 ^ 13069),
                                                   (char)('떮' ^ '놙'),
                                                   (char)(5332 ^ 4329),
                                                   (char)(29286 ^ 30294),
                                                   (char)('넼' ^ '땻'),
                                                   (char)(25860 ^ 24881),
                                                   (char)(32601 ^ 31588),
                                                   (char)('谼' ^ '蠄'),
                                                   (char)(7704 ^ 6743),
                                                   (char)('쳸' ^ '쳘'),
                                                   (char)(14847 ^ 15819),
                                                   (char)(31829 ^ 30830),
                                                   (char)('둣' ^ '뀬'),
                                                   (char)(28659 ^ 28627),
                                                   (char)(18958 ^ 20044),
                                                   (char)(25060 ^ 26065),
                                                   (char)('\ue0ab' ^ '\ue497'),
                                                   (char)('숿' ^ '왴'),
                                                   (char)(24496 ^ 24464)
                                                }
                                             )
                                             + var2
                                       );
                                 case -2009876861:
                                    return null;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 2102165412:
                        return (String)_jvm_bridge_41(var3).getFirst();
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case -939663020:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_25(String var1, ValueStore.Default var2) {
      if ((3078 * 3079 & 1) != 0) {
         throw null;
      } else {
         Path var3 = this.root.resolve(var1 + new String(new char[]{(char)('郊' ^ '郤'), (char)(16884 ^ 16781), (char)(28279 ^ 28186), (char)(22322 ^ 22366)}));
         if (!Files.isRegularFile(var3)) {
            try (InputStream var4 = _jvm_bridge_44(var2).getResource(_jvm_bridge_45(var2))) {
               if (var4 == null) {
                  String var12 = _jvm_bridge_47(var2).getName();
                  String var7 = _jvm_bridge_46(var2);
                  throw new IOException(
                     new String(
                           new char[]{
                              (char)('얗' ^ '쇗'),
                              (char)(32144 ^ 31141),
                              (char)('顬' ^ '鰭'),
                              (char)('뻓' ^ '몐'),
                              (char)(26172 ^ 25212),
                              (char)(28052 ^ 27093),
                              (char)(23264 ^ 23232)
                           }
                        )
                        + var7
                        + new String(
                           new char[]{
                              (char)(19150 ^ 19182),
                              (char)('\uda7e' ^ '\ude41'),
                              (char)('쬮' ^ '켕'),
                              (char)('螢' ^ '莒'),
                              (char)('쪒' ^ '캡'),
                              (char)('ꘞ' ^ 'ꈦ'),
                              (char)('첑' ^ '좬'),
                              (char)('靴' ^ '鍄'),
                              (char)(17668 ^ 17700)
                           }
                        )
                        + var12
                        + _str_e1cfef(1, -1064268781)
                  );
               }

               Files.createDirectories(this.root);
               Files.copy(var4, var3);
            } catch (IOException var11) {
               Logger var10000 = this.log;
               String var8 = var11.getMessage();
               var10000.severe(_str_e1cfef(2, 1658276626) + var1 + _str_e1cfef(3, -2078346318) + var8);
            }
         }
      }
   }

   private void _native_api_26(Path var1, Map<String, ValueStore.Entry> var2) {
      if ((9309 * 9310 & 1) != 0) {
         throw null;
      } else {
         String var3 = this.root.relativize(var1).toString();
         String var4 = var3.substring(438232154 ^ 438232154, var3.length() - _str_e1cfef(4, 644225585).length())
            .replace(File.separatorChar, (char)(-210363588 + 210363683))
            .toLowerCase(Locale.ROOT);
         String var13 = var3.replace(File.separatorChar, (char)((24818335 ^ -24818288) + ((24818335 & -24818288) << 1)));
         String var5 = _str_e1cfef(5, 1236189432) + var13;
         ValueStore.Default var6 = this.defaults.get(var4);

         try (InputStream var7 = var6 == null ? null : _jvm_bridge_48(var6).getResource(_jvm_bridge_49(var6))) {
            YamlDocument var8 = _jvm_bridge_51(_jvm_bridge_50(this.plugin, var1.toFile(), var5, var7));

            for (String var10 : _jvm_bridge_52(var8, (((111204128 ^ -111204127) + ((111204128 & -111204127) << 1)) != 0))) {
               if (!_jvm_bridge_53(var8, var10)) {
                  String var19 = var10.replace((char)((77469070 ^ -77469024) + ((77469070 & -77469024) << 1)), (char)(-26342230 + 26342325))
                     .toLowerCase(Locale.ROOT);
                  String var11 = var4 + _str_e1cfef(6, -336251411) + var19;
                  ValueStore.Entry var12 = _jvm_bridge_55(this, _jvm_bridge_54(var8, var10));
                  if (var12 == null) {
                     this.log.severe(_str_e1cfef(7, 222131599) + var5 + _str_e1cfef(8, -1358719941) + var10 + _str_e1cfef(9, -783543407));
                  } else if (var2.putIfAbsent(var11, var12) != null) {
                     this.log
                        .severe(
                           _str_e1cfef(7, 222131599)
                              + var5
                              + _str_e1cfef(8, -1358719941)
                              + var10
                              + _str_e1cfef(10, 1888697906)
                              + var11
                              + _str_e1cfef(11, -1831119358)
                        );
                  }
               }
            }
         } catch (IOException var18) {
            Logger var10000 = this.log;
            String var14 = var18.getMessage();
            var10000.severe(_str_e1cfef(7, 222131599) + var5 + _str_e1cfef(12, 874607382) + var14);
         }
      }
   }

   private ValueStore.Entry _native_api_27(Object var1) {
      switch ((3185 * 3186 & 1) != 0 ? 16244110 : 1358384841) {
         case 16244110:
            throw null;
         case 1358384841:
            switch (var1 instanceof List ? -1145161686 : 377242856) {
               case -1145161686:
                  List var2 = (List)var1;

                  return switch (var2.isEmpty() ? 906738818 : -1478894041) {
                     case -1478894041 -> new ValueStore.Entry(
                     var2.stream().<String>map(_jvm_bridge_56()).toList(), (((120598286 ^ -120598285) + ((120598286 & -120598285) << 1)) != 0)
                  );
                     case 906738818 -> {
                        yield null;
                        switch (-1121189156) {
                           case -1121189156:
                           default:
                              throw null;
                        }
                     }
                     default -> throw null;
                  };
               case 377242856:
                  return switch (var1 == null ? 1643386672 : -1126769712) {
                     case -1126769712 -> new ValueStore.Entry(List.of(String.valueOf(var1)), (((20120979 ^ -20120979) + ((20120979 & -20120979) << 1)) != 0));
                     case 1643386672 -> {
                        yield null;
                        switch (-1871290538) {
                           case -1871290538:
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
   }

   private static Object _native_api_28(Object var0) {
      switch ((8181 * 8182 & 1) != 0 ? 913171647 : -354224945) {
         case -354224945:
            return switch (var0 == null ? -275952915 : 2011820038) {
               case -275952915 -> {
                  yield "";
                  switch (-770925401) {
                     case -770925401:
                     default:
                        throw null;
                  }
               }
               case 2011820038 -> String.valueOf(var0);
               default -> throw null;
            };
         case 913171647:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_29(LinkedHashMap var1, Path var2) {
      switch ((221 * 222 & 1) != 0 ? -1663460631 : 1003981886) {
         case -1663460631:
            throw null;
         case 1003981886:
            _jvm_bridge_57(this, var2, var1);
            return;
         default:
            throw null;
      }
   }

   private static boolean _native_api_30(Path var0) {
      switch ((6642 * 6643 & 1) != 0 ? -805042028 : -1701363594) {
         case -1701363594:
            return ((switch (Files.isRegularFile(var0) ? -522525583 : -1604462347) {
               case -522525583 -> {
                  switch (var0.toString()
                        .toLowerCase(Locale.ROOT)
                        .endsWith(new String(new char[]{(char)('顲' ^ '顜'), (char)('폱' ^ '펈'), (char)(28736 ^ 28717), (char)('팙' ^ '퍵')}))
                     ? -1926230908
                     : 140791799) {
                     case -1926230908:
                        yield 694220613 ^ 694220612;
                        switch (-1326757975) {
                           case -1326757975:
                           default:
                              throw null;
                        }
                     case 140791799:
                        break;
                     default:
                        throw null;
                  }
               }
               case -1604462347 -> -114461202 + 114461202;
               default -> throw null;
            }) != 0);
         case -805042028:
            throw null;
         default:
            throw null;
      }
   }

   private static BiConsumer _jvm_bridge_31(ValueStore var0) {
      return var0::create;
   }

   private static Predicate _jvm_bridge_32() {
      return var0 -> _native_api_30(var0);
   }

   private static Consumer _jvm_bridge_33(ValueStore var0, LinkedHashMap var1) {
      return var2 -> this._native_api_29(var1, var2);
   }

   private static Function _jvm_bridge_34() {
      return var0 -> _native_api_28(var0);
   }

   private static Pattern _jvm_bridge_35() {
      return _f_a230db();
   }

   private static void _jvm_bridge_36(ValueStore var0) {
      var0.load();
   }

   private static BiConsumer _jvm_bridge_37(ValueStore var0) {
      return _lambda_bridge_11(var0);
   }

   private static Predicate _jvm_bridge_38() {
      return _lambda_bridge_12();
   }

   private static Consumer _jvm_bridge_39(ValueStore var0, LinkedHashMap var1) {
      return _lambda_bridge_13(var0, var1);
   }

   private static boolean _jvm_bridge_40(ValueStore.Entry var0) {
      return var0.perTheme();
   }

   private static List _jvm_bridge_41(ValueStore.Entry var0) {
      return var0.items();
   }

   private static List _jvm_bridge_42(ValueStore.Entry var0) {
      return var0.items();
   }

   private static List _jvm_bridge_43(ValueStore.Entry var0) {
      return var0.items();
   }

   private static Plugin _jvm_bridge_44(ValueStore.Default var0) {
      return var0.owner();
   }

   private static String _jvm_bridge_45(ValueStore.Default var0) {
      return var0.resource();
   }

   private static String _jvm_bridge_46(ValueStore.Default var0) {
      return var0.resource();
   }

   private static Plugin _jvm_bridge_47(ValueStore.Default var0) {
      return var0.owner();
   }

   private static Plugin _jvm_bridge_48(ValueStore.Default var0) {
      return var0.owner();
   }

   private static String _jvm_bridge_49(ValueStore.Default var0) {
      return var0.resource();
   }

   private static Yaml.Opened _jvm_bridge_50(Plugin var0, File var1, String var2, InputStream var3) {
      return Yaml.open(var0, var1, var2, var3);
   }

   private static YamlDocument _jvm_bridge_51(Yaml.Opened var0) {
      return var0.document();
   }

   private static Set _jvm_bridge_52(YamlDocument var0, boolean var1) {
      return var0.getRoutesAsStrings(var1);
   }

   private static boolean _jvm_bridge_53(YamlDocument var0, String var1) {
      return var0.isSection(var1);
   }

   private static Object _jvm_bridge_54(YamlDocument var0, String var1) {
      return var0.get(var1);
   }

   private static ValueStore.Entry _jvm_bridge_55(ValueStore var0, Object var1) {
      return var0.entry(var1);
   }

   private static Function _jvm_bridge_56() {
      return _lambda_bridge_14();
   }

   private static void _jvm_bridge_57(ValueStore var0, Path var1, Map var2) {
      var0.read(var1, var2);
   }

   private static record Default(Plugin owner, String resource) {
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
      private static String[] _c_a784a9;
      private static byte[][] _b_7f9f46;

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

      public Plugin owner() {
         return this._native_api_13();
      }

      public String resource() {
         return this._native_api_14();
      }

      private static void _sec_2e3cfd() {
      }

      static {
         _native_clinit_15();
      }

      private static String _str_620c9c(int var0, int var1) {
         String var2 = _c_a784a9[var0];
         switch (var2 != null ? -1785963024 : 23636565) {
            case -1785963024:
               return var2;
            case 23636565:
               byte[] var3 = _b_7f9f46[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  4,
                  57,
                  22,
                  102,
                  -33,
                  16,
                  87,
                  100,
                  -55,
                  119,
                  -61,
                  8,
                  -79,
                  -12,
                  42,
                  -113,
                  102,
                  -31,
                  79,
                  -74,
                  -17,
                  119,
                  -66,
                  83,
                  79,
                  124,
                  35,
                  -31,
                  123,
                  14,
                  27,
                  108
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -974497023 : -1326189759) {
                     case -1326189759:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_a784a9[var0] = var7;
                        return var7;
                     case -974497023:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-485518861) {
                           case -485518861:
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
         _b_7f9f46[0] = new byte[]{101, 127, 44, 28, -3, 67, 102, 18, -25, 106, -12, 115, -118, -93};
         _b_7f9f46[1] = new byte[]{114, 124, 14, -114, -79, 81, 27, -116, -65, 39, -54, -18, -37, -71, 50, 119, 94, -93, 66, 94, -101, 38, -96, -73};
         _b_7f9f46[2] = new byte[]{-121, -126, 86, 48, 31, -71, 1, 48, 23};
         _b_7f9f46[3] = new byte[]{48, -32, -120, -58, -92, -60, -54};
         _b_7f9f46[4] = new byte[]{64, -58, -9, 96, -113};
         _b_7f9f46[5] = new byte[]{-98, 96, 43, 6, 69, 72};
      }

      private String _native_api_10() {
         switch ((6113 * 6114 & 1) != 0 ? 694454288 : -1975598506) {
            case -1975598506:
               return _jvm_bridge_16(this);
            case 694454288:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_11() {
         switch ((8304 * 8305 & 1) != 0 ? -1797886760 : 1677852883) {
            case -1797886760:
               throw null;
            case 1677852883:
               return _jvm_bridge_17(this);
            default:
               throw null;
         }
      }

      private boolean _native_api_12(Object var1) {
         switch ((9103 * 9104 & 1) != 0 ? 1038256047 : 359176472) {
            case 359176472:
               return _jvm_bridge_18(this, var1);
            case 1038256047:
               throw null;
            default:
               throw null;
         }
      }

      private Plugin _native_api_13() {
         switch ((7287 * 7288 & 1) != 0 ? 1089290889 : -1737177756) {
            case -1737177756:
               return this.owner;
            case 1089290889:
               throw null;
            default:
               throw null;
         }
      }

      private String _native_api_14() {
         switch ((9958 * 9959 & 1) != 0 ? -1241494691 : 2111755888) {
            case -1241494691:
               throw null;
            case 2111755888:
               return this.resource;
            default:
               throw null;
         }
      }

      private static void _native_clinit_15() {
         _c_a784a9 = new String[6];
         _b_7f9f46 = new byte[6][];
         _str_chunk_0();
         _sec_2e3cfd();
      }

      private static String _jvm_bridge_16(ValueStore.Default var0) {
         return ("ValueStore.Default[owner=" + (var0).owner() + ", resource=" + (var0).resource() + "]");
      }

      private static int _jvm_bridge_17(ValueStore.Default var0) {
         return java.util.Objects.hash((var0).owner(), (var0).resource());
      }

      private static boolean _jvm_bridge_18(ValueStore.Default var0, Object var1) {
         return ((var1) instanceof ValueStore.Default _o && java.util.Objects.equals((var0).owner(), _o.owner()) && java.util.Objects.equals((var0).resource(), _o.resource()));
      }
   }

   private static record Entry(List<String> items, boolean perTheme) {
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
      private static String[] _c_f2d620;
      private static byte[][] _b_3fa565;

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

      public List<String> items() {
         return this._native_api_13();
      }

      public boolean perTheme() {
         return this._native_api_14();
      }

      private static void _sec_df3d6b() {
      }

      static {
         _native_clinit_15();
      }

      private static String _str_496c42(int var0, int var1) {
         String var2 = _c_f2d620[var0];
         switch (var2 != null ? -1149835057 : 1140664014) {
            case -1149835057:
               return var2;
            case 1140664014:
               byte[] var3 = _b_3fa565[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  122,
                  34,
                  108,
                  84,
                  47,
                  8,
                  101,
                  -103,
                  50,
                  -59,
                  121,
                  67,
                  -15,
                  -28,
                  -99,
                  -57,
                  24,
                  -74,
                  -101,
                  81,
                  -120,
                  8,
                  -84,
                  -111,
                  -81,
                  13,
                  -18,
                  105,
                  -26,
                  -46,
                  10,
                  13
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 505653438 : 883473149) {
                     case 505653438:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (256194387) {
                           case 256194387:
                              continue;
                           default:
                              throw null;
                        }
                     case 883473149:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_f2d620[var0] = var7;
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
         _b_3fa565[0] = new byte[]{-78, -29, -116, 125, -92, -36, -114, -68, -75, 95, -108, 107, 99, 52};
         _b_3fa565[1] = new byte[]{24, 21, -87, -17, 85, 59, -12, 34, 80, -25, -83, -10, -113, -37, 88, 108, 52, -122, 75, -22, -24, 43, 111, 38};
         _b_3fa565[2] = new byte[]{116, 87, -12, 81, 98, 111, -21, -98, 97};
         _b_3fa565[3] = new byte[]{-7, 26, 42, -89, -29, 61, 32};
         _b_3fa565[4] = new byte[]{38, 28, 84, 1, 103};
         _b_3fa565[5] = new byte[]{-41, -47, -117, 103, -126, -6};
      }

      private String _native_api_10() {
         switch ((7887 * 7888 & 1) != 0 ? -595061152 : 864087835) {
            case -595061152:
               throw null;
            case 864087835:
               return _jvm_bridge_16(this);
            default:
               throw null;
         }
      }

      private int _native_api_11() {
         switch ((4383 * 4384 & 1) != 0 ? 1519441533 : -782969153) {
            case -782969153:
               return _jvm_bridge_17(this);
            case 1519441533:
               throw null;
            default:
               throw null;
         }
      }

      private boolean _native_api_12(Object var1) {
         switch ((2738 * 2739 & 1) != 0 ? -73967036 : -1763372164) {
            case -1763372164:
               return _jvm_bridge_18(this, var1);
            case -73967036:
               throw null;
            default:
               throw null;
         }
      }

      private List<String> _native_api_13() {
         switch ((3049 * 3050 & 1) != 0 ? -697064514 : 680901652) {
            case -697064514:
               throw null;
            case 680901652:
               return this.items;
            default:
               throw null;
         }
      }

      private boolean _native_api_14() {
         switch ((1137 * 1138 & 1) != 0 ? -1658375031 : 1362045522) {
            case -1658375031:
               throw null;
            case 1362045522:
               return this.perTheme;
            default:
               throw null;
         }
      }

      private static void _native_clinit_15() {
         _c_f2d620 = new String[6];
         _b_3fa565 = new byte[6][];
         _str_chunk_0();
         _sec_df3d6b();
      }

      private static String _jvm_bridge_16(ValueStore.Entry var0) {
         return ("ValueStore.Entry[items=" + (var0).items() + ", perTheme=" + (var0).perTheme() + "]");
      }

      private static int _jvm_bridge_17(ValueStore.Entry var0) {
         return java.util.Objects.hash((var0).items(), (var0).perTheme());
      }

      private static boolean _jvm_bridge_18(ValueStore.Entry var0, Object var1) {
         return ((var1) instanceof ValueStore.Entry _o && java.util.Objects.equals((var0).items(), _o.items()) && java.util.Objects.equals((var0).perTheme(), _o.perTheme()));
      }
   }
}
