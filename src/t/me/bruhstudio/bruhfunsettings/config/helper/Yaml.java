package t.me.bruhstudio.bruhfunsettings.config.helper;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.logging.Logger;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunsettings.config.api.ConfigApi;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.YamlDocument;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.settings.Settings;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.settings.dumper.DumperSettings;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.settings.general.GeneralSettings;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.settings.loader.LoaderSettings;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.settings.updater.UpdaterSettings;

public final class Yaml {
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
   private static final GeneralSettings GENERAL = GeneralSettings.builder().setUseDefaults(false).build();
   private static final UpdaterSettings UPDATER = UpdaterSettings.builder().setKeepAll(true).setAutoSave(false).build();
   private final Plugin plugin;
   private final String name;
   private YamlDocument document;
   private static String[] _c_bf0077 = new String[7];
   private static byte[][] _b_2e98b2 = new byte[7][];

   public Yaml(Plugin var1, String var2) {
      this.plugin = var1;
      this.name = var2;
   }

   public Yaml load() {
      return this._native_api_15();
   }

   public YamlDocument config() {
      return this._native_api_16();
   }

   public Values values() {
      return this._native_api_17();
   }

   public static Yaml.Opened open(Plugin var0, File var1, String var2, @Nullable InputStream var3) throws IOException {
      return _native_api_18(var0, var1, var2, var3);
   }

   static {
      _str_chunk_0();
      _sec_d688c3();
   }

   private static void _sec_d688c3() {
   }

   private static GeneralSettings _f_66e4b0() {
      return GENERAL;
   }

   private static UpdaterSettings _f_71b35() {
      return UPDATER;
   }

   private static GeneralSettings _f_831ee8() {
      return GENERAL;
   }

   private static UpdaterSettings _f_ec03() {
      return UPDATER;
   }

   private static String _str_112f84(int var0, int var1) {
      String var2 = _c_bf0077[var0];
      switch (var2 != null ? 723092573 : -1550833625) {
         case -1550833625:
            byte[] var3 = _b_2e98b2[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -127,
               2,
               -11,
               109,
               -76,
               -22,
               93,
               -20,
               -20,
               -119,
               -24,
               -39,
               25,
               78,
               -46,
               -113,
               -5,
               81,
               0,
               -41,
               107,
               -126,
               -110,
               -35,
               103,
               -49,
               71,
               -72,
               87,
               -19,
               33,
               -114
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 452314206 : 1267895925) {
                  case 452314206:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (269586688) {
                        case 269586688:
                           continue;
                        default:
                           throw null;
                     }
                  case 1267895925:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_bf0077[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 723092573:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_2e98b2[0] = new byte[]{85, -5, 34, -13, -11, -29, -25, 29, -55, 32, 82, 41, 60, -32, 104, 121, -34, -6, -70, 41, 79, 22, -62, -77};
      _b_2e98b2[1] = new byte[]{98, -58, -49, -40, 20, 59, 108, 85, 64, 22, -33, 109, -96, -101};
      _b_2e98b2[2] = new byte[]{-101, -15, -124, 118, -74, 29, 120, -9, -10, 111, -120, -52, 31, -75, -93, -124, -81, -91, 100, -52, 115, 101, -27, -54};
      _b_2e98b2[3] = new byte[]{-11, 31, 74, -116, -125, -27, -12, 15, -59};
      _b_2e98b2[4] = new byte[]{34, -41, 41, 62, 88, 50, -126};
      _b_2e98b2[5] = new byte[]{14, -102, -23, 85, 47};
      _b_2e98b2[6] = new byte[]{4, 118, -90, -2, 49, -97};
   }

   private Yaml _native_api_15() {
      if ((8956 * 8957 & 1) != 0) {
         throw null;
      } else {
         try {
            Yaml var2;
            try (InputStream var1 = this.plugin.getResource(this.name)) {
               if (var1 == null) {
                  String var9 = this.name;
                  throw new ConfigException(
                     new String(
                           new char[]{
                              (char)(11733 ^ 10645),
                              (char)('셡' ^ '암'),
                              (char)('順' ^ '鱇'),
                              (char)(26526 ^ 25565),
                              (char)(15987 ^ 14899),
                              (char)(25948 ^ 24861),
                              (char)(14599 ^ 14631)
                           }
                        )
                        + var9
                        + new String(
                           new char[]{
                              (char)(20884 ^ 20916),
                              (char)(4294 ^ 5368),
                              (char)('꾫' ^ 'ꯩ'),
                              (char)('霐' ^ '鍑'),
                              (char)(25498 ^ 26585),
                              (char)(15325 ^ 16287),
                              (char)(32119 ^ 31030),
                              (char)('ꍬ' ^ 'Ꜯ'),
                              (char)(12896 ^ 13906),
                              (char)(20965 ^ 21926),
                              (char)(23417 ^ 24396),
                              (char)('죟' ^ '첝'),
                              (char)('ꥑ' ^ 'ꥱ'),
                              (char)(14793 ^ 15867),
                              (char)('芕' ^ '芵'),
                              (char)('萞' ^ '葴'),
                              (char)('쪉' ^ '쫨'),
                              (char)(13066 ^ 13176)
                           }
                        )
                  );
               }

               this.document = _jvm_bridge_20(_jvm_bridge_19(this.plugin, new File(this.plugin.getDataFolder(), this.name), this.name, var1));
               var2 = this;
            }

            return var2;
         } catch (IOException var8) {
            String var10002 = this.name;
            String var5 = var8.getMessage();
            String var4 = var10002;
            throw new ConfigException(var4 + _str_112f84(0, 1315580404) + var5);
         }
      }
   }

   private YamlDocument _native_api_16() {
      switch ((9756 * 9757 & 1) != 0 ? 1518552439 : -533873435) {
         case -533873435:
            switch (this.document == null ? 401790381 : 1725337210) {
               case 401790381:
                  String var1 = this.name;
                  throw new ConfigException(
                     var1
                        + new String(
                           new char[]{
                              (char)('쥶' ^ '쥖'),
                              (char)('谪' ^ '蠗'),
                              (char)(14034 ^ 13031),
                              (char)(17859 ^ 17891),
                              (char)(8500 ^ 9475),
                              (char)('꿌' ^ '\uabfc'),
                              (char)('ꮬ' ^ '꾟'),
                              (char)(32634 ^ 31546),
                              (char)(31287 ^ 32372),
                              (char)(25204 ^ 26178),
                              (char)('ꩦ' ^ '깓'),
                              (char)(24309 ^ 23240)
                           }
                        )
                  );
               case 1725337210:
                  return this.document;
               default:
                  throw null;
            }
         case 1518552439:
            throw null;
         default:
            throw null;
      }
   }

   private Values _native_api_17() {
      switch ((6908 * 6909 & 1) != 0 ? 136082669 : -1111135851) {
         case -1111135851:
            return new Values(_jvm_bridge_21(this), this.plugin.getLogger(), this.name);
         case 136082669:
            throw null;
         default:
            throw null;
      }
   }

   private static Yaml.Opened _native_api_18(Plugin var0, File var1, String var2, InputStream var3) {
      switch ((9343 * 9344 & 1) != 0 ? -746825048 : 126812393) {
         case -746825048:
            throw null;
         case 126812393:
            switch (var3 == null ? -736376299 : -1593698189) {
               case -1593698189:
                  Settings[] var10002 = new Settings[-203325928 + 203325932];
                  var10002[(87393796 ^ -87393796) + ((87393796 & -87393796) << 1)] = _jvm_bridge_25();
                  var10002[-648538060 ^ -648538059] = LoaderSettings.DEFAULT;
                  var10002[(194299076 ^ -194299074) + ((194299076 & -194299074) << 1)] = DumperSettings.DEFAULT;
                  var10002[-158825598 + 158825601] = _jvm_bridge_26();
                  YamlDocument var4 = _jvm_bridge_27(var1, var3, var10002);
                  LinkedHashSet var5 = new LinkedHashSet(_jvm_bridge_28(var4, ((-228745024 + 228745025) != 0)));
                  _jvm_bridge_29(var4);
                  LinkedHashSet var6 = new LinkedHashSet(_jvm_bridge_30(var4, (((161330369 ^ -161330368) + ((161330369 & -161330368) << 1)) != 0)));
                  var6.removeAll(var5);
                  switch (!var6.isEmpty() ? 765530106 : 1446531697) {
                     case 765530106:
                        _jvm_bridge_31(var4);
                        Logger var10000 = var0.getLogger();
                        String var8 = String.join(new String(new char[]{(char)(8591 ^ 8611), (char)('비' ^ '빤')}), var6);
                        var10000.info(
                           var2
                              + new String(
                                 new char[]{
                                    (char)('삮' ^ '삔'),
                                    (char)('聯' ^ '聏'),
                                    (char)(31092 ^ 32064),
                                    (char)('\ude62' ^ '\uda5c'),
                                    (char)('ꤩ' ^ '괘'),
                                    (char)('곝' ^ '꣭'),
                                    (char)(8854 ^ 9892),
                                    (char)('ꂶ' ^ '\ua48d'),
                                    (char)('肯' ^ '蒚'),
                                    (char)('\ue0ee' ^ '\ue4d3'),
                                    (char)(25798 ^ 24717),
                                    (char)(25060 ^ 25028),
                                    (char)(19863 ^ 18858),
                                    (char)(24321 ^ 23348),
                                    (char)(18407 ^ 17363),
                                    (char)(24405 ^ 23403),
                                    (char)('\ue0ec' ^ '\ue4ad'),
                                    (char)('냎' ^ '뒌'),
                                    (char)(16245 ^ 15173),
                                    (char)(21798 ^ 20840),
                                    (char)(21783 ^ 20830),
                                    (char)(13535 ^ 12519),
                                    (char)(13442 ^ 12471),
                                    (char)('ꔔ' ^ 'ꔴ'),
                                    (char)('鼼' ^ '鬆'),
                                    (char)('詟' ^ '蹤'),
                                    (char)(28070 ^ 27112),
                                    (char)('\ue542' ^ '\ue105'),
                                    (char)(6688 ^ 7704),
                                    (char)(29522 ^ 29554),
                                    (char)(16483 ^ 17499),
                                    (char)(10394 ^ 11437),
                                    (char)('\ue8eb' ^ '\ue8cb'),
                                    (char)('쏭' ^ '쎇'),
                                    (char)('\udc08' ^ '\udc69'),
                                    (char)(14459 ^ 14345),
                                    (char)('Ꝋ' ^ 'ꝰ'),
                                    (char)(12307 ^ 12339)
                                 }
                              )
                              + var8
                        );
                     case 1446531697:
                        return new Yaml.Opened(var4, var6);
                     default:
                        throw null;
                  }
               case -736376299:
                  InputStream var10003 = (InputStream)null;
                  Settings[] var10004 = new Settings[(216709983 ^ -216709979) + ((216709983 & -216709979) << 1)];
                  var10004[(171013896 ^ -171013896) + ((171013896 & -171013896) << 1)] = _jvm_bridge_22();
                  var10004[(167731178 ^ -167731177) + ((167731178 & -167731177) << 1)] = LoaderSettings.DEFAULT;
                  var10004[-18434994 + 18434996] = DumperSettings.DEFAULT;
                  var10004[-102337139 + 102337142] = _jvm_bridge_23();
                  return new Yaml.Opened(_jvm_bridge_24(var1, var10003, var10004), Set.of());
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static Yaml.Opened _jvm_bridge_19(Plugin var0, File var1, String var2, InputStream var3) {
      return open(var0, var1, var2, var3);
   }

   private static YamlDocument _jvm_bridge_20(Yaml.Opened var0) {
      return var0.document();
   }

   private static YamlDocument _jvm_bridge_21(Yaml var0) {
      return var0.config();
   }

   private static GeneralSettings _jvm_bridge_22() {
      return _f_66e4b0();
   }

   private static UpdaterSettings _jvm_bridge_23() {
      return _f_71b35();
   }

   private static YamlDocument _jvm_bridge_24(File var0, InputStream var1, Settings[] var2) {
      return ConfigApi.boostedDocument(var0, var1, var2);
   }

   private static GeneralSettings _jvm_bridge_25() {
      return _f_831ee8();
   }

   private static UpdaterSettings _jvm_bridge_26() {
      return _f_ec03();
   }

   private static YamlDocument _jvm_bridge_27(File var0, InputStream var1, Settings[] var2) {
      return ConfigApi.boostedDocument(var0, var1, var2);
   }

   private static Set _jvm_bridge_28(YamlDocument var0, boolean var1) {
      return var0.getRoutesAsStrings(var1);
   }

   private static boolean _jvm_bridge_29(YamlDocument var0) {
      return var0.update();
   }

   private static Set _jvm_bridge_30(YamlDocument var0, boolean var1) {
      return var0.getRoutesAsStrings(var1);
   }

   private static boolean _jvm_bridge_31(YamlDocument var0) {
      return var0.save();
   }

   public static record Opened(YamlDocument document, Set<String> added) {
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
      private static String[] _c_cc0fdc;
      private static byte[][] _b_dd4a43;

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

      public YamlDocument document() {
         return this._native_api_13();
      }

      public Set<String> added() {
         return this._native_api_14();
      }

      private static void _sec_706b9d() {
      }

      static {
         _native_clinit_15();
      }

      private static String _str_a12d58(int var0, int var1) {
         String var2 = _c_cc0fdc[var0];
         switch (var2 != null ? 1920261986 : 1408522924) {
            case 1408522924:
               byte[] var3 = _b_dd4a43[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -22,
                  -40,
                  92,
                  -26,
                  15,
                  52,
                  115,
                  -105,
                  125,
                  37,
                  75,
                  -128,
                  93,
                  102,
                  41,
                  -30,
                  -26,
                  58,
                  -3,
                  56,
                  -51,
                  60,
                  69,
                  91,
                  -52,
                  -71,
                  -114,
                  -29,
                  85,
                  54,
                  -91,
                  -100
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 1396075390 : -1104089983) {
                     case -1104089983:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_cc0fdc[var0] = var7;
                        return var7;
                     case 1396075390:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-145847128) {
                           case -145847128:
                              continue;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
            case 1920261986:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_dd4a43[0] = new byte[]{-38, 89, -16, -72, 124, -96, -44, -59, 2, -1, -22, -33, 55, -10};
         _b_dd4a43[1] = new byte[]{113, 103, -44, 42, -116, -113, -81, 91, -26, -113, -46, 66, -38, -47, -95, 62, 51, -126, 96, -12, 84, -105, -53, -101};
         _b_dd4a43[2] = new byte[]{-1, -114, -117, -108, 89, 112, -78, -25, 53};
         _b_dd4a43[3] = new byte[]{32, 68, 85, 98, -118, -91, 121};
         _b_dd4a43[4] = new byte[]{123, -107, 40, -60, -118};
         _b_dd4a43[5] = new byte[]{72, 87, -10, -94, -83, -70};
      }

      private String _native_api_10() {
         switch ((7424 * 7425 & 1) != 0 ? -896427205 : 1652155028) {
            case -896427205:
               throw null;
            case 1652155028:
               return _jvm_bridge_16(this);
            default:
               throw null;
         }
      }

      private int _native_api_11() {
         switch ((1988 * 1989 & 1) != 0 ? -422246762 : 966664653) {
            case -422246762:
               throw null;
            case 966664653:
               return _jvm_bridge_17(this);
            default:
               throw null;
         }
      }

      private boolean _native_api_12(Object var1) {
         switch ((9809 * 9810 & 1) != 0 ? 10402832 : -145531458) {
            case -145531458:
               return _jvm_bridge_18(this, var1);
            case 10402832:
               throw null;
            default:
               throw null;
         }
      }

      private YamlDocument _native_api_13() {
         switch ((1260 * 1261 & 1) != 0 ? -1416410161 : -429312139) {
            case -1416410161:
               throw null;
            case -429312139:
               return this.document;
            default:
               throw null;
         }
      }

      private Set<String> _native_api_14() {
         switch ((3542 * 3543 & 1) != 0 ? -419332971 : -1464875065) {
            case -1464875065:
               return this.added;
            case -419332971:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_15() {
         _c_cc0fdc = new String[6];
         _b_dd4a43 = new byte[6][];
         _str_chunk_0();
         _sec_706b9d();
      }

      private static String _jvm_bridge_16(Yaml.Opened var0) {
         return ("Yaml.Opened[document=" + (var0).document() + ", added=" + (var0).added() + "]");
      }

      private static int _jvm_bridge_17(Yaml.Opened var0) {
         return java.util.Objects.hash((var0).document(), (var0).added());
      }

      private static boolean _jvm_bridge_18(Yaml.Opened var0, Object var1) {
         return ((var1) instanceof Yaml.Opened _o && java.util.Objects.equals((var0).document(), _o.document()) && java.util.Objects.equals((var0).added(), _o.added()));
      }
   }
}
