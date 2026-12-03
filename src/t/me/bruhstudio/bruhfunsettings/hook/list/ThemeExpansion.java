package t.me.bruhstudio.bruhfunsettings.hook.list;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;
import java.util.function.Predicate;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import me.clip.placeholderapi.expansion.Relational;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunsettings.setting.SettingsKeeper;
import t.me.bruhstudio.bruhfunsettings.storage.PlayerPreferenceStore;
import t.me.bruhstudio.bruhfunsettings.theme.ThemePlaceholders;

public final class ThemeExpansion extends PlaceholderExpansion implements Relational {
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
   private static final String SETTING_PREFIX = "setting_";
   private static final String RESOURCE_PACK_KEY = "resourcepack";
   private static final String PACK_PRESENT = "1";
   private static final String PACK_ABSENT = "2";
   private final JavaPlugin plugin;
   private final ThemePlaceholders themes;
   private final WorldColors worldColors;
   private final SettingsKeeper keeper;
   private final PlayerPreferenceStore preferences;
   private final Predicate<Player> resourcePack;
   private static String[] _c_6d83e;
   private static byte[][] _b_c6c334;

   public ThemeExpansion(JavaPlugin var1, ThemePlaceholders var2, SettingsKeeper var3, PlayerPreferenceStore var4, Predicate<Player> var5) {
      this.plugin = var1;
      this.themes = var2;
      this.worldColors = new WorldColors(var2);
      this.keeper = var3;
      this.preferences = var4;
      this.resourcePack = var5;
   }

   @NotNull
   public String getIdentifier() {
      return this._native_api_16();
   }

   @NotNull
   public String getAuthor() {
      return this._native_api_17();
   }

   @NotNull
   public String getVersion() {
      return this._native_api_18();
   }

   public boolean persist() {
      return this._native_api_19();
   }

   @Nullable
   public String onRequest(OfflinePlayer var1, @NotNull String var2) {
      return this._native_api_20(var1, var2);
   }

   @Nullable
   public String onPlaceholderRequest(Player var1, Player var2, String var3) {
      return this._native_api_21(var1, var2, var3);
   }

   @Nullable
   private String resolve(Player var1, String var2) {
      return this._native_api_22(var1, var2);
   }

   @Nullable
   private String stored(Player var1, String var2) {
      return this._native_api_23(var1, var2);
   }

   @Nullable
   private String setting(Player var1, String var2) {
      return this._native_api_24(var1, var2);
   }

   private static void _sec_e1f347() {
   }

   static {
      _native_clinit_25();
   }

   private static String _str_4a10a0(int var0, int var1) {
      String var2 = _c_6d83e[var0];
      switch (var2 != null ? -458625134 : -1834490854) {
         case -1834490854:
            byte[] var3 = _b_c6c334[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -120,
               82,
               77,
               -66,
               -39,
               -121,
               -110,
               63,
               25,
               -109,
               59,
               -127,
               39,
               -128,
               10,
               -77,
               88,
               25,
               -27,
               12,
               23,
               5,
               57,
               -65,
               -53,
               127,
               -19,
               22,
               -117,
               40,
               12,
               -8
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1322438384 : -637054995) {
                  case -1322438384:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-394179789) {
                        case -394179789:
                           continue;
                        default:
                           throw null;
                     }
                  case -637054995:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_6d83e[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case -458625134:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_c6c334[0] = new byte[]{34, -59, -116, -102, 98, 39};
      _b_c6c334[1] = new byte[]{-108, 83, -86, 29, -33, -115, 102, -73};
      _b_c6c334[2] = new byte[]{-65, 3, -31, -82, -83, -61, 53, 35, 97, -103, -102, -112, 74, -64};
      _b_c6c334[3] = new byte[]{94, 93, 58, 68, 23, -116, -79, -59, -49, -119, 93, 117, -19, -121, 125, 89, -64, 17, -121, -10, -61, 30, 72, 73};
      _b_c6c334[4] = new byte[]{-122, 36, 69, -6, -108, -29, -116, 121, 74};
      _b_c6c334[5] = new byte[]{-94, -26, -104, -123, -68, 62, 68};
      _b_c6c334[6] = new byte[]{9, 65, -57, 35, 76};
      _b_c6c334[7] = new byte[]{-1, 54, 24, -52, -82, -30};
   }

   private String _native_api_16() {
      switch ((391 * 392 & 1) != 0 ? 654373606 : 631817336) {
         case 631817336:
            return new String(
               new char[]{
                  (char)('鴝' ^ '鵿'),
                  (char)(18024 ^ 17946),
                  (char)('젆' ^ '졳'),
                  (char)(10328 ^ 10288),
                  (char)(27117 ^ 27019),
                  (char)('鏳' ^ '鎆'),
                  (char)(23038 ^ 22928),
                  (char)('랫' ^ '럘'),
                  (char)(16007 ^ 16098),
                  (char)(9407 ^ 9419),
                  (char)(12121 ^ 12077),
                  (char)(12805 ^ 12908),
                  (char)(15230 ^ 15120),
                  (char)(10646 ^ 10737),
                  (char)('\ud84a' ^ '\ud839')
               }
            );
         case 654373606:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_17() {
      switch ((3216 * 3217 & 1) != 0 ? -89906890 : -1329346955) {
         case -1329346955:
            return new String(
               new char[]{
                  (char)(26697 ^ 26629), (char)('\ue7d4' ^ '\ue7b5'), (char)(32382 ^ 32270), (char)('꿔' ^ '꾧'), (char)(22352 ^ 22328), (char)('푬' ^ '퐍')
               }
            );
         case -89906890:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_18() {
      switch ((502 * 503 & 1) != 0 ? -1885933326 : 1891442983) {
         case -1885933326:
            throw null;
         case 1891442983:
            return this.plugin.getPluginMeta().getVersion();
         default:
            throw null;
      }
   }

   private boolean _native_api_19() {
      switch ((1832 * 1833 & 1) != 0 ? -1175036039 : 1261959883) {
         case -1175036039:
            throw null;
         case 1261959883:
            return ((660400483 ^ 660400482) != 0);
         default:
            throw null;
      }
   }

   private String _native_api_20(OfflinePlayer var1, String var2) {
      switch ((159 * 160 & 1) != 0 ? -909779608 : 1261715411) {
         case -909779608:
            throw null;
         case 1261715411:
            switch (var1 != null ? -2109616020 : -109798197) {
               case -2109616020:
                  switch (var1.isOnline() ? -2110676983 : 888620269) {
                     case -2110676983:
                        Player var3 = var1.getPlayer();

                        return switch (var3 == null ? -2143307889 : -578568489) {
                           case -2143307889 -> {
                              yield null;
                              switch (-1417372411) {
                                 case -1417372411:
                                 default:
                                    throw null;
                              }
                           }
                           case -578568489 -> _jvm_bridge_26(this, var3, var2);
                           default -> throw null;
                        };
                     case 888620269:
                        break;
                     default:
                        throw null;
                  }
               case -109798197:
                  return null;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private String _native_api_21(Player var1, Player var2, String var3) {
      switch ((1299 * 1300 & 1) != 0 ? -1157450515 : -2089643735) {
         case -2089643735:
            return switch (var1 != null ? 310176864 : 1369384454) {
               case 310176864 -> {
                  switch (var3 != null ? 2139893085 : -715126271) {
                     case -715126271:
                        break;
                     case 2139893085:
                        yield _jvm_bridge_27(this, var1, var3);
                        switch (730637726) {
                           case 730637726:
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
               case 1369384454 -> "";
               default -> throw null;
            };
         case -1157450515:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_22(Player var1, String var2) {
      switch ((8792 * 8793 & 1) != 0 ? -1004312225 : -1105537814) {
         case -1105537814:
            String var3 = var2.toLowerCase(Locale.ROOT);
            switch (new String(new char[]{(char)('닸' ^ '늋'), (char)('뒽' ^ '듉'), (char)('\ue07b' ^ '\ue002'), (char)(10706 ^ 10686), (char)(5887 ^ 5786)})
                  .equals(var3)
               ? 1871182648
               : 1507102971) {
               case 1507102971:
                  switch (var3.startsWith(
                        new String(
                           new char[]{
                              (char)(5098 ^ 5021),
                              (char)(10257 ^ 10366),
                              (char)(32249 ^ 32139),
                              (char)('麔' ^ '黸'),
                              (char)('頽' ^ '顙'),
                              (char)('\uee76' ^ '\uee15'),
                              (char)(23746 ^ 23725),
                              (char)('뽖' ^ '뼺'),
                              (char)('锷' ^ '镘'),
                              (char)('범' ^ '볦'),
                              (char)('퓷' ^ '풨')
                           }
                        )
                     )
                     ? -225004286
                     : -244105842) {
                     case -244105842:
                        switch (var3.startsWith(_str_4a10a0(0, 1235550174)) ? 2095527032 : 1588927427) {
                           case 1588927427:
                              switch (var3.startsWith(_str_4a10a0(1, -678206353)) ? -1041799012 : -486259900) {
                                 case -1041799012:
                                    return _jvm_bridge_33(this, var1, var3.substring(_str_4a10a0(1, -678206353).length()));
                                 case -486259900:
                                    String var4 = _jvm_bridge_34(this, var1, var2);

                                    return switch (var4 != null ? -166815119 : -1380315705) {
                                       case -1380315705 -> _jvm_bridge_35(this, var1, var3);
                                       case -166815119 -> {
                                          yield var4;
                                          switch (-1270091532) {
                                             case -1270091532:
                                             default:
                                                throw null;
                                          }
                                       }
                                       default -> throw null;
                                    };
                                 default:
                                    throw null;
                              }
                           case 2095527032:
                              return _jvm_bridge_32(this.themes, var3, _jvm_bridge_31(this.preferences, var1));
                           default:
                              throw null;
                        }
                     case -225004286:
                        return _jvm_bridge_30(
                           this.worldColors,
                           var3.substring(
                              new String(
                                    new char[]{
                                       (char)(30555 ^ 30508),
                                       (char)(20814 ^ 20769),
                                       (char)('髮' ^ '骜'),
                                       (char)(27857 ^ 27837),
                                       (char)('ꉬ' ^ 'ꈈ'),
                                       (char)('ꙏ' ^ '\ua62c'),
                                       (char)('ꞅ' ^ '\ua7ea'),
                                       (char)('饄' ^ '館'),
                                       (char)('鞱' ^ '韞'),
                                       (char)(12493 ^ 12479),
                                       (char)(28732 ^ 28771)
                                    }
                                 )
                                 .length()
                           ),
                           _jvm_bridge_29(this.preferences, var1)
                        );
                     default:
                        throw null;
                  }
               case 1871182648:
                  return Integer.toString(_jvm_bridge_28(this.preferences, var1));
               default:
                  throw null;
            }
         case -1004312225:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_23(Player var1, String var2) {
      switch ((7651 * 7652 & 1) != 0 ? 1266950407 : -984967722) {
         case -984967722:
            int var3 = var2.indexOf(-157705856 + 157705914);

            String var4 = (switch (var3 < 0 ? -1248761932 : -2089045613) {
               case -2089045613 -> var2.substring((45707439 ^ -45707439) + ((45707439 & -45707439) << 1), var3);
               case -1248761932 -> {
                  yield var2;
                  switch (1480223517) {
                     case 1480223517:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }).toLowerCase(Locale.ROOT);

            List var5 = switch (var3 < 0 ? 1919325528 : -1376512565) {
               case -1376512565 -> List.of(var2.substring(var3 + -47510997 + 47510998).split(new String(new char[]{(char)('쁕' ^ '쁯')}), -113306372 ^ 113306371));
               case 1919325528 -> {
                  yield List.of();
                  switch (-571117692) {
                     case -571117692:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
            return _jvm_bridge_37(this.themes, var4, _jvm_bridge_36(this.preferences, var1), var5);
         case 1266950407:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_24(Player var1, String var2) {
      switch ((4428 * 4429 & 1) != 0 ? 1779815287 : -1932105800) {
         case -1932105800:
            switch (new String(
                     new char[]{
                        (char)('혍' ^ '홿'),
                        (char)(22683 ^ 22782),
                        (char)('\udefc' ^ '\ude8f'),
                        (char)(11971 ^ 11948),
                        (char)(10963 ^ 10918),
                        (char)(31063 ^ 31013),
                        (char)(10951 ^ 10916),
                        (char)(31707 ^ 31678),
                        (char)('阄' ^ '陴'),
                        (char)('豒' ^ '谳'),
                        (char)(23798 ^ 23701),
                        (char)(16575 ^ 16596)
                     }
                  )
                  .equals(var2)
               ? -1023587396
               : -389172087) {
               case -1023587396:
                  return switch (this.resourcePack.test(var1) ? 603206484 : -1967063909) {
                     case -1967063909 -> new String(new char[]{(char)(10656 ^ 10642)});
                     case 603206484 -> {
                        yield new String(new char[]{(char)('쇉' ^ '쇸')});
                        switch (1208192548) {
                           case 1208192548:
                           default:
                              throw null;
                        }
                     }
                     default -> throw null;
                  };
               case -389172087:
                  Integer var3 = _jvm_bridge_38(this.keeper, var1, var2);

                  return switch (var3 == null ? 1978430558 : 621300634) {
                     case 621300634 -> String.valueOf(var3);
                     case 1978430558 -> {
                        yield null;
                        switch (-166157212) {
                           case -166157212:
                           default:
                              throw null;
                        }
                     }
                     default -> throw null;
                  };
               default:
                  throw null;
            }
         case 1779815287:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_25() {
      _c_6d83e = new String[8];
      _b_c6c334 = new byte[8][];
      _str_chunk_0();
      _sec_e1f347();
   }

   private static String _jvm_bridge_26(ThemeExpansion var0, Player var1, String var2) {
      return var0.resolve(var1, var2);
   }

   private static String _jvm_bridge_27(ThemeExpansion var0, Player var1, String var2) {
      return var0.resolve(var1, var2);
   }

   private static int _jvm_bridge_28(PlayerPreferenceStore var0, Player var1) {
      return var0.style(var1);
   }

   private static int _jvm_bridge_29(PlayerPreferenceStore var0, Player var1) {
      return var0.theme(var1);
   }

   private static String _jvm_bridge_30(WorldColors var0, String var1, int var2) {
      return var0.kolbasa2857694103(var1, var2);
   }

   private static int _jvm_bridge_31(PlayerPreferenceStore var0, Player var1) {
      return var0.theme(var1);
   }

   private static String _jvm_bridge_32(ThemePlaceholders var0, String var1, int var2) {
      return var0.resolve(var1, var2);
   }

   private static String _jvm_bridge_33(ThemeExpansion var0, Player var1, String var2) {
      return var0.setting(var1, var2);
   }

   private static String _jvm_bridge_34(ThemeExpansion var0, Player var1, String var2) {
      return var0.stored(var1, var2);
   }

   private static String _jvm_bridge_35(ThemeExpansion var0, Player var1, String var2) {
      return var0.setting(var1, var2);
   }

   private static int _jvm_bridge_36(PlayerPreferenceStore var0, Player var1) {
      return var0.theme(var1);
   }

   private static String _jvm_bridge_37(ThemePlaceholders var0, String var1, int var2, List var3) {
      return var0.value(var1, var2, var3);
   }

   private static Integer _jvm_bridge_38(SettingsKeeper var0, Player var1, String var2) {
      return var0.value(var1, var2);
   }
}
