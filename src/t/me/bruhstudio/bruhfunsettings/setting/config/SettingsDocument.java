package t.me.bruhstudio.bruhfunsettings.setting.config;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.Plugin;

final class SettingsDocument {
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
   private final Plugin owner;
   private final SettingsSource source;
   private final List<Runnable> subscribers = new ArrayList<>();
   private volatile YamlConfiguration data;
   private static String[] _c_cbfaa9;
   private static byte[][] _b_d16fd3;

   SettingsDocument(Plugin var1, Plugin var2, String var3, File var4) {
      this.owner = var2;
      this.source = new SettingsSource(var1, var2, var3, var4);
   }

   Plugin owner() {
      return this._native_api_23();
   }

   synchronized YamlConfiguration prepare() {
      return this._native_api_24();
   }

   synchronized YamlConfiguration snapshot() {
      return this._native_api_25();
   }

   synchronized void replace(YamlConfiguration var1) {
      this._native_api_26(var1);
   }

   synchronized void notifyReload() {
      this._native_api_27();
   }

   synchronized void reload() {
      this._native_api_28();
   }

   synchronized AutoCloseable subscribe(Runnable var1) {
      return this._native_api_29(var1);
   }

   private synchronized void unsubscribe(Runnable var1) {
      this._native_api_30(var1);
   }

   synchronized void clear() {
      this._native_api_31();
   }

   Object require(String var1) {
      return this._native_api_32(var1);
   }

   boolean contains(String var1) {
      return this._native_api_33(var1);
   }

   IllegalArgumentException error(String var1, String var2) {
      return this._native_api_34(var1, var2);
   }

   private static Consumer _lambda_bridge_14() {
      return _jvm_bridge_36();
   }

   private static Consumer _lambda_bridge_15() {
      return _jvm_bridge_37();
   }

   private static AutoCloseable _lambda_bridge_16(SettingsDocument var0, Runnable var1) {
      switch ((187 * 188 & 1) != 0 ? 369228404 : -533910773) {
         case -533910773:
            return _jvm_bridge_38(var0, var1);
         case 369228404:
            throw null;
         default:
            throw null;
      }
   }

   private static void _sec_538f73() {
   }

   static {
      _native_clinit_39();
   }

   private static String _str_b329d6(int var0, int var1) {
      String var2 = _c_cbfaa9[var0];
      switch (var2 != null ? -1922239185 : -440726562) {
         case -1922239185:
            return var2;
         case -440726562:
            byte[] var3 = _b_d16fd3[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -24,
               65,
               122,
               58,
               108,
               -34,
               32,
               77,
               -63,
               18,
               -89,
               -108,
               -128,
               74,
               -93,
               -109,
               -2,
               112,
               -94,
               73,
               76,
               -56,
               -50,
               -118,
               20,
               -114,
               -92,
               9,
               117,
               -103,
               62,
               114
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 402651598 : -520763305) {
                  case -520763305:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_cbfaa9[var0] = var7;
                     return var7;
                  case 402651598:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (2086820189) {
                        case 2086820189:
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
      _b_d16fd3[0] = new byte[]{60, -45, 41, 36, -5, 89, 120, 95, 90, -37, -7, -117, 14, -55};
      _b_d16fd3[1] = new byte[]{126, 98, 10, -74, -30, -7, 4, -63, 87, 36, -58, 22, 10, 97, -45, 15, 38, 84, -57, -59, -40, -1, -72, 10};
      _b_d16fd3[2] = new byte[]{121, -28, 83, 8, -66, 105, 31, 125, 13};
      _b_d16fd3[3] = new byte[]{-3, 126, -115, -2, 54, -20, -44};
      _b_d16fd3[4] = new byte[]{-28, -69, -13, 88, 116};
      _b_d16fd3[5] = new byte[]{-69, -64, 47, 62, 63, 94};
   }

   private Plugin _native_api_23() {
      switch ((7270 * 7271 & 1) != 0 ? 1179426574 : -2075846072) {
         case -2075846072:
            return this.owner;
         case 1179426574:
            throw null;
         default:
            throw null;
      }
   }

   private YamlConfiguration _native_api_24() {
      switch ((3061 * 3062 & 1) != 0 ? 2071603960 : 1308974672) {
         case 1308974672:
            return _jvm_bridge_40(this.source);
         case 2071603960:
            throw null;
         default:
            throw null;
      }
   }

   private YamlConfiguration _native_api_25() {
      switch ((622 * 623 & 1) != 0 ? -954655846 : 509605756) {
         case -954655846:
            throw null;
         case 509605756:
            return this.data;
         default:
            throw null;
      }
   }

   private void _native_api_26(YamlConfiguration var1) {
      switch ((2168 * 2169 & 1) != 0 ? -962463447 : 259772100) {
         case -962463447:
            throw null;
         case 259772100:
            this.data = var1;
            return;
         default:
            throw null;
      }
   }

   private void _native_api_27() {
      switch ((1957 * 1958 & 1) != 0 ? -113000866 : -1857722893) {
         case -1857722893:
            List.copyOf(this.subscribers).forEach(_jvm_bridge_41());
            return;
         case -113000866:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_28() {
      if ((9609 * 9610 & 1) != 0) {
         throw null;
      } else {
         YamlConfiguration var1 = this.data;
         this.data = _jvm_bridge_42(this.source);
         List var2 = List.copyOf(this.subscribers);

         try {
            var2.forEach(_jvm_bridge_43());
         } catch (RuntimeException var9) {
            RuntimeException var3 = var9;
            this.data = var1;
            if (var1 != null) {
               for (Runnable var5 : var2) {
                  try {
                     var5.run();
                  } catch (RuntimeException var8) {
                     var3.addSuppressed(var8);
                  }
               }
            }

            String var7 = _jvm_bridge_44(this.source);
            throw new IllegalArgumentException(
               var7
                  + new String(
                     new char[]{
                        (char)(31330 ^ 31320),
                        (char)(18958 ^ 18990),
                        (char)('ꝋ' ^ 'ꍴ'),
                        (char)('믾' ^ '뿋'),
                        (char)(12104 ^ 11016),
                        (char)(16669 ^ 17704),
                        (char)('쯲' ^ '쿅'),
                        (char)('슗' ^ '욧'),
                        (char)('킜' ^ '풯'),
                        (char)('늝' ^ '뛝'),
                        (char)(26361 ^ 25274),
                        (char)('튱' ^ '횆'),
                        (char)(22054 ^ 21020),
                        (char)(31372 ^ 32444),
                        (char)(7004 ^ 7036),
                        (char)('莖' ^ '螨'),
                        (char)('鷯' ^ '馭'),
                        (char)(15376 ^ 14380),
                        (char)('鋫' ^ '雞'),
                        (char)('雺' ^ '鋇'),
                        (char)('꼵' ^ '\uab00'),
                        (char)('몫' ^ '뺖'),
                        (char)(11673 ^ 10665)
                     }
                  ),
               var3
            );
         }
      }
   }

   private AutoCloseable _native_api_29(Runnable var1) {
      switch ((6151 * 6152 & 1) != 0 ? -781132120 : 653740919) {
         case -781132120:
            throw null;
         case 653740919:
            switch (var1 == null ? 884943671 : -415787385) {
               case -415787385:
                  this.subscribers.add(var1);
                  return _jvm_bridge_45(this, var1);
               case 884943671:
                  throw new IllegalArgumentException(
                     new String(
                        new char[]{
                           (char)('\uee10' ^ '\uea2e'),
                           (char)(13022 ^ 14063),
                           (char)('욫' ^ '싫'),
                           (char)(11015 ^ 12087),
                           (char)('\ue485' ^ '\ue0b4'),
                           (char)('ꮗ' ^ '꾩'),
                           (char)('霯' ^ '鍭'),
                           (char)(21180 ^ 22267),
                           (char)('\udd26' ^ '\ud91e'),
                           (char)('봐' ^ '뤪'),
                           (char)(20665 ^ 20633),
                           (char)(19845 ^ 18874),
                           (char)(22574 ^ 23579),
                           (char)('踎' ^ '詎'),
                           (char)('興' ^ '蘽'),
                           (char)(30700 ^ 29659),
                           (char)(24797 ^ 25837),
                           (char)(26606 ^ 25565),
                           (char)(13292 ^ 14252),
                           (char)('넰' ^ '땳'),
                           (char)(27039 ^ 28072),
                           (char)('貿' ^ '袅'),
                           (char)(14685 ^ 15717),
                           (char)('\ue570' ^ '\ue550'),
                           (char)(22583 ^ 23562),
                           (char)(17832 ^ 16797),
                           (char)(8940 ^ 8908),
                           (char)('鉸' ^ '阻'),
                           (char)(8518 ^ 9596),
                           (char)(21734 ^ 20694),
                           (char)(7704 ^ 6703),
                           (char)(26960 ^ 28000),
                           (char)(31699 ^ 32750)
                        }
                     )
                  );
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_30(Runnable var1) {
      switch ((4137 * 4138 & 1) != 0 ? 1561566336 : -1973913443) {
         case -1973913443:
            this.subscribers.remove(var1);
            return;
         case 1561566336:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_31() {
      switch ((3648 * 3649 & 1) != 0 ? -780115854 : -438415522) {
         case -780115854:
            throw null;
         case -438415522:
            this.subscribers.clear();
            return;
         default:
            throw null;
      }
   }

   private Object _native_api_32(String var1) {
      switch ((504 * 505 & 1) != 0 ? 78442390 : -1126537050) {
         case -1126537050:
            switch (var1.isEmpty() ? 1235745669 : 940484451) {
               case 940484451:
                  Object var2 = this.data.get(var1);
                  switch (var2 == null ? 1235083787 : -2116868969) {
                     case -2116868969:
                        return var2;
                     case 1235083787:
                        throw _jvm_bridge_46(
                           this,
                           var1,
                           new String(
                              new char[]{
                                 (char)(5565 ^ 4480),
                                 (char)('\ue34c' ^ '\ue779'),
                                 (char)('\ud883' ^ '\udcc1'),
                                 (char)('ꡅ' ^ 'ꡥ'),
                                 (char)('诤' ^ '迓'),
                                 (char)('\udd98' ^ '\ud9a5'),
                                 (char)(6622 ^ 7662),
                                 (char)('ꊡ' ^ 'ꛦ'),
                                 (char)(20920 ^ 21901),
                                 (char)(12153 ^ 11076),
                                 (char)(10350 ^ 11350),
                                 (char)(29157 ^ 30122)
                              }
                           )
                        );
                     default:
                        throw null;
                  }
               case 1235745669:
                  return this.data;
               default:
                  throw null;
            }
         case 78442390:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_33(String var1) {
      switch ((6672 * 6673 & 1) != 0 ? 1218650353 : 2038155250) {
         case 1218650353:
            throw null;
         case 2038155250:
            return ((switch (!var1.isEmpty() ? -521995620 : -847178839) {
               case -521995620 -> {
                  switch (this.data.contains(var1) ? 1532409350 : 1054481392) {
                     case 1054481392:
                        yield -78927224 + 78927224;
                     case 1532409350:
                        break;
                     default:
                        throw null;
                  }
               }
               case -847178839 -> {
                  yield -108458273 + 108458274;
                  switch (2013966869) {
                     case 2013966869:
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

   private IllegalArgumentException _native_api_34(String var1, String var2) {
      switch ((475 * 476 & 1) != 0 ? -149979076 : 1370295778) {
         case -149979076:
            throw null;
         case 1370295778:
            String var3 = _jvm_bridge_47(this.source);
            return new IllegalArgumentException(
               var3
                  + new String(new char[]{(char)(28740 ^ 28798), (char)('죿' ^ '죟')})
                  + var1
                  + new String(new char[]{(char)(27307 ^ 27271), (char)('蘽' ^ '蘝')})
                  + var2
            );
         default:
            throw null;
      }
   }

   private void _native_api_35(Runnable var1) {
      switch ((7888 * 7889 & 1) != 0 ? -148513962 : -892154199) {
         case -892154199:
            _jvm_bridge_48(this, var1);
            return;
         case -148513962:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _jvm_bridge_36() {
      return Runnable::run;
   }

   private static Consumer _jvm_bridge_37() {
      return Runnable::run;
   }

   private static AutoCloseable _jvm_bridge_38(SettingsDocument var0, Runnable var1) {
      return () -> this._native_api_35(var1);
   }

   private static void _native_clinit_39() {
      _c_cbfaa9 = new String[6];
      _b_d16fd3 = new byte[6][];
      _str_chunk_0();
      _sec_538f73();
   }

   private static YamlConfiguration _jvm_bridge_40(SettingsSource var0) {
      return var0.load();
   }

   private static Consumer _jvm_bridge_41() {
      return _lambda_bridge_14();
   }

   private static YamlConfiguration _jvm_bridge_42(SettingsSource var0) {
      return var0.load();
   }

   private static Consumer _jvm_bridge_43() {
      return _lambda_bridge_15();
   }

   private static String _jvm_bridge_44(SettingsSource var0) {
      return var0.shown();
   }

   private static AutoCloseable _jvm_bridge_45(SettingsDocument var0, Runnable var1) {
      return _lambda_bridge_16(var0, var1);
   }

   private static IllegalArgumentException _jvm_bridge_46(SettingsDocument var0, String var1, String var2) {
      return var0.error(var1, var2);
   }

   private static String _jvm_bridge_47(SettingsSource var0) {
      return var0.shown();
   }

   private static void _jvm_bridge_48(SettingsDocument var0, Runnable var1) {
      var0.unsubscribe(var1);
   }
}
