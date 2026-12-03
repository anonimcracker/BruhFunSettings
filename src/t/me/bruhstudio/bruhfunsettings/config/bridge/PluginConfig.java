package t.me.bruhstudio.bruhfunsettings.config.bridge;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.function.Function;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;
import t.me.bruhstudio.bruhfunsettings.config.api.ConfigApi;

public final class PluginConfig {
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
   private final JavaPlugin owner;
   private final Function<File, YamlConfiguration> loader;
   private FileConfiguration configuration;
   private static String[] _c_dda38;
   private static byte[][] _b_3cdf2d;

   public PluginConfig(JavaPlugin var1) {
      this(var1, _lambda_bridge_7());
   }

   public PluginConfig(JavaPlugin var1, Function<File, YamlConfiguration> var2) {
      this.owner = Objects.requireNonNull(
         var1, new String(new char[]{(char)('쯌' ^ '쮣'), (char)('郴' ^ '邃'), (char)('鷇' ^ '鶩'), (char)('ꋤ' ^ 'ꊁ'), (char)(22900 ^ 22790)})
      );
      this.loader = Objects.requireNonNull(
         var2,
         new String(
            new char[]{(char)(28646 ^ 28554), (char)('\ueabf' ^ '\uead0'), (char)('넻' ^ '녚'), (char)('鴻' ^ '鵟'), (char)(15787 ^ 15822), (char)('귇' ^ '궵')}
         )
      );
   }

   public synchronized FileConfiguration getConfig() {
      return this._native_api_13();
   }

   public synchronized void reloadConfig() {
      this._native_api_14();
   }

   public void saveConfig() {
      this._native_api_15();
   }

   public synchronized void saveDefaultConfig() {
      this._native_api_16();
   }

   private File file() {
      return this._native_api_17();
   }

   private static Function _lambda_bridge_7() {
      return _jvm_bridge_18();
   }

   private static void _sec_c70035() {
   }

   static {
      _native_clinit_19();
   }

   private static String _str_9db293(int var0, int var1) {
      String var2 = _c_dda38[var0];
      switch (var2 != null ? -668698021 : -209170655) {
         case -668698021:
            return var2;
         case -209170655:
            byte[] var3 = _b_3cdf2d[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -5, -115, 86, 96, -123, 104, 32, 6, -72, 107, -65, 33, -44, 83, 120, 8, 52, -15, -79, 80, 78, 49, 65, 93, 113, -49, -85, -5, 86, -65, 97, -58
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 816430039 : -1948311198) {
                  case -1948311198:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_dda38[var0] = var7;
                     return var7;
                  case 816430039:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1359574944) {
                        case -1359574944:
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
      _b_3cdf2d[0] = new byte[]{109, 82, -79, 34, 80, -94, -52, 72, 97, -17, 85, 98, 24, -99};
      _b_3cdf2d[1] = new byte[]{-97, 2, -107, -80, -7, -29, -73, -42, -36, -15, 109, -1, -84, -44, -69, -56, 30, 121, 103, -128, 40, -86, -124, -127};
      _b_3cdf2d[2] = new byte[]{121, -114, -53, 14, 68, 121, -85, 106, 103};
      _b_3cdf2d[3] = new byte[]{99, 33, 20, -8, 82, -55, 97};
      _b_3cdf2d[4] = new byte[]{91, -124, 107, 94, 49};
      _b_3cdf2d[5] = new byte[]{-10, -14, -76, 56, -120, 22};
   }

   private FileConfiguration _native_api_13() {
      switch ((6346 * 6347 & 1) != 0 ? 2047628894 : 106418435) {
         case 106418435:
            switch (this.configuration == null ? -1566488891 : -106324782) {
               case -1566488891:
                  _jvm_bridge_20(this);
               case -106324782:
                  return this.configuration;
               default:
                  throw null;
            }
         case 2047628894:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_14() {
      if ((1781 * 1782 & 1) != 0) {
         throw null;
      } else {
         YamlConfiguration var1 = this.loader.apply(_jvm_bridge_21(this));

         try (InputStream var2 = this.owner
               .getResource(
                  new String(
                     new char[]{
                        (char)(10942 ^ 10973),
                        (char)(15640 ^ 15735),
                        (char)('윺' ^ '읔'),
                        (char)(21053 ^ 21083),
                        (char)(14810 ^ 14771),
                        (char)(22183 ^ 22208),
                        (char)('鏨' ^ '鏆'),
                        (char)(17116 ^ 17061),
                        (char)(10100 ^ 10009),
                        (char)(14526 ^ 14546)
                     }
                  )
               )) {
            if (var2 != null) {
               var1.setDefaults(_jvm_bridge_22(new InputStreamReader(var2, StandardCharsets.UTF_8)));
            }
         } catch (IOException var8) {
            String var5 = this.owner.getName();
            throw new IllegalStateException(
               new String(
                     new char[]{
                        (char)(17916 ^ 17855),
                        (char)(13894 ^ 13863),
                        (char)(13629 ^ 13651),
                        (char)(13028 ^ 12938),
                        (char)('꾠' ^ '꿏'),
                        (char)('誀' ^ '諴'),
                        (char)(8647 ^ 8679),
                        (char)(16575 ^ 16604),
                        (char)(11943 ^ 11979),
                        (char)('驎' ^ '騡'),
                        (char)('꜇' ^ 'ꝴ'),
                        (char)('频' ^ '飴'),
                        (char)(26971 ^ 27003),
                        (char)(10127 ^ 10219),
                        (char)(20257 ^ 20292),
                        (char)('픋' ^ '항'),
                        (char)(13483 ^ 13514),
                        (char)(31972 ^ 31889),
                        (char)(22221 ^ 22177),
                        (char)('ꖧ' ^ 'ꗓ'),
                        (char)('쫲' ^ '쫒'),
                        (char)(29009 ^ 28978),
                        (char)('\ue236' ^ '\ue259'),
                        (char)('评' ^ '讪'),
                        (char)(29527 ^ 29489),
                        (char)(17257 ^ 17152),
                        (char)(19966 ^ 19865),
                        (char)('뫪' ^ '뫊'),
                        (char)(8103 ^ 8149),
                        (char)(15235 ^ 15334),
                        (char)(20413 ^ 20430),
                        (char)('싌' ^ '슣'),
                        (char)(24443 ^ 24334),
                        (char)(15740 ^ 15630),
                        (char)(24343 ^ 24436),
                        (char)(31661 ^ 31688),
                        (char)('鈏' ^ '鈯'),
                        (char)(14816 ^ 14726),
                        (char)(32469 ^ 32442),
                        (char)(10388 ^ 10470),
                        (char)('ꐏ' ^ 'ꐯ')
                     }
                  )
                  + var5,
               var8
            );
         }

         this.configuration = var1;
      }
   }

   private void _native_api_15() {
      if ((468 * 469 & 1) != 0) {
         throw null;
      } else {
         FileConfiguration var1 = this.owner.getConfig();
         synchronized (this) {
            try {
               var1.save(_jvm_bridge_23(this));
            } catch (IOException var6) {
               Logger var10000 = this.owner.getLogger();
               Level var10001 = Level.SEVERE;
               String var5 = String.valueOf(_jvm_bridge_24(this));
               var10000.log(
                  var10001,
                  new String(
                        new char[]{
                           (char)('팘' ^ '퍛'),
                           (char)(31464 ^ 31367),
                           (char)(32637 ^ 32520),
                           (char)('飺' ^ '颖'),
                           (char)('齇' ^ '鼣'),
                           (char)(19891 ^ 19859),
                           (char)('\ue0e2' ^ '\ue08c'),
                           (char)(12463 ^ 12480),
                           (char)('躩' ^ '軝'),
                           (char)('鮂' ^ '鮢'),
                           (char)(12540 ^ 12431),
                           (char)('틹' ^ '튘'),
                           (char)(29540 ^ 29458),
                           (char)(19681 ^ 19588),
                           (char)(30374 ^ 30342),
                           (char)('Ɡ' ^ '\ua7cf'),
                           (char)('걡' ^ '갎'),
                           (char)(8334 ^ 8416),
                           (char)(8781 ^ 8747),
                           (char)('쵋' ^ '촢'),
                           (char)(22424 ^ 22527),
                           (char)(8050 ^ 8018),
                           (char)(21331 ^ 21287),
                           (char)('\ud93a' ^ '\ud955'),
                           (char)(9205 ^ 9173)
                        }
                     )
                     + var5,
                  (Throwable)var6
               );
            }
         }
      }
   }

   private void _native_api_16() {
      switch ((7941 * 7942 & 1) != 0 ? -1142157581 : -1626362691) {
         case -1626362691:
            switch (!_jvm_bridge_25(this).exists() ? -68827236 : -1891511233) {
               case -68827236:
                  this.owner
                     .saveResource(
                        new String(
                           new char[]{
                              (char)('醣' ^ '釀'),
                              (char)(13794 ^ 13709),
                              (char)(6772 ^ 6682),
                              (char)('왏' ^ '옩'),
                              (char)(25938 ^ 25915),
                              (char)('阕' ^ '陲'),
                              (char)('눤' ^ '눊'),
                              (char)(30934 ^ 30895),
                              (char)('黿' ^ '麒'),
                              (char)('\ue135' ^ '\ue159')
                           }
                        ),
                        (((160162753 ^ -160162753) + ((160162753 & -160162753) << 1)) != 0)
                     );
               case -1891511233:
                  return;
               default:
                  throw null;
            }
         case -1142157581:
            throw null;
         default:
            throw null;
      }
   }

   private File _native_api_17() {
      switch ((3260 * 3261 & 1) != 0 ? -1948863414 : -743558934) {
         case -1948863414:
            throw null;
         case -743558934:
            return new File(
               this.owner.getDataFolder(),
               new String(
                  new char[]{
                     (char)(25344 ^ 25443),
                     (char)(18574 ^ 18657),
                     (char)('닲' ^ '늜'),
                     (char)(10658 ^ 10692),
                     (char)('踢' ^ '蹋'),
                     (char)('Ꟃ' ^ 'ꞥ'),
                     (char)(16863 ^ 16881),
                     (char)('셸' ^ '섁'),
                     (char)(10432 ^ 10413),
                     (char)(16812 ^ 16832)
                  }
               )
            );
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_18() {
      return ConfigApi::loadConfiguration;
   }

   private static void _native_clinit_19() {
      _c_dda38 = new String[6];
      _b_3cdf2d = new byte[6][];
      _str_chunk_0();
      _sec_c70035();
   }

   private static void _jvm_bridge_20(PluginConfig var0) {
      var0.reloadConfig();
   }

   private static File _jvm_bridge_21(PluginConfig var0) {
      return var0.file();
   }

   private static YamlConfiguration _jvm_bridge_22(Reader var0) {
      return ConfigApi.loadConfiguration(var0);
   }

   private static File _jvm_bridge_23(PluginConfig var0) {
      return var0.file();
   }

   private static File _jvm_bridge_24(PluginConfig var0) {
      return var0.file();
   }

   private static File _jvm_bridge_25(PluginConfig var0) {
      return var0.file();
   }
}
