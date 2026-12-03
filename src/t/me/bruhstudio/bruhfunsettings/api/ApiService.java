package t.me.bruhstudio.bruhfunsettings.api;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.logging.Logger;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunsettings.hook.list.PlaceholderHook;
import t.me.bruhstudio.bruhfunsettings.setting.config.SettingsRegistry;
import t.me.bruhstudio.bruhfunsettings.storage.PlayerPreferenceStore;
import t.me.bruhstudio.bruhfunsettings.theme.ExplicitParameters;
import t.me.bruhstudio.bruhfunsettings.theme.ThemePlaceholders;
import t.me.bruhstudio.bruhfunsettings.value.ValueStore;

public final class ApiService implements BruhFunSettingsApi {
   private final Logger log;
   private final ValueStore store;
   private final ThemePlaceholders themes;
   private final PlayerPreferenceStore themeStore;
   private final PlaceholderHook placeholders;
   private final Runnable reload;
   private final ApiRendering rendering;
   private SettingsRegistry settings;
   private static String[] _c_48b9b2;
   private static byte[][] _b_bb1dfa;

   public ApiService(Logger var1, ValueStore var2, ThemePlaceholders var3, PlayerPreferenceStore var4, PlaceholderHook var5, Runnable var6) {
      this.log = var1;
      this.store = var2;
      this.themes = var3;
      this.themeStore = var4;
      this.placeholders = var5;
      this.reload = var6;
      this.rendering = new ApiRendering(var3, var4, var5);
   }

   @Nullable
   @Override
   public String value(@Nullable Player var1, String var2) {
      return this._native_api_19(var1, var2);
   }

   @Override
   public String text(@Nullable Player var1, String var2, Map<String, String> var3) {
      return this._native_api_20(var1, var2, var3);
   }

   @Override
   public String fragment(@Nullable Player var1, String var2, Map<String, String> var3) {
      return this._native_api_21(var1, var2, var3);
   }

   @Override
   public ValueScope scope(Plugin var1, String var2, String var3) {
      return this._native_api_22(var1, var2, var3);
   }

   @Override
   public Set<String> fillMissing(Plugin var1, String var2) {
      return this._native_api_23(var1, var2);
   }

   @Override
   public void reload() {
      this._native_api_24();
   }

   private int number(@Nullable Player var1) {
      return this._native_api_25(var1);
   }

   public void settings(Plugin var1) {
      this._native_api_26(var1);
   }

   @Override
   public SettingsScope settings(Plugin var1, String var2, String var3) {
      return this._native_api_27(var1, var2, var3);
   }

   @Override
   public SettingsScope settings(Plugin var1, String var2, String var3, File var4) {
      return this._native_api_28(var1, var2, var3, var4);
   }

   public void reloadSettings() {
      this._native_api_29();
   }

   public void closeSettings() {
      this._native_api_30();
   }

   private SettingsRegistry registry() {
      return this._native_api_31();
   }

   private static SettingsRegistry.Renderer _lambda_bridge_14(ApiRendering var0) {
      return _jvm_bridge_32(var0);
   }

   private static void _sec_491883() {
   }

   static {
      _native_clinit_33();
   }

   private static String _str_fb6af3(int var0, int var1) {
      String var2 = _c_48b9b2[var0];
      switch (var2 != null ? 632031222 : -980163362) {
         case -980163362:
            byte[] var3 = _b_bb1dfa[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -126,
               40,
               -109,
               103,
               -33,
               -9,
               -110,
               45,
               80,
               -54,
               49,
               -78,
               -14,
               12,
               -121,
               -116,
               -87,
               66,
               76,
               -46,
               18,
               99,
               43,
               -104,
               8,
               57,
               -12,
               -61,
               -57,
               86,
               79,
               26
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 2049770444 : 1213414181) {
                  case 1213414181:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_48b9b2[var0] = var7;
                     return var7;
                  case 2049770444:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1580150230) {
                        case 1580150230:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 632031222:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_bb1dfa[0] = new byte[]{-1, 50, -78, 42, -31, -8, -72, 108, 98, -117, 29, -2, -43, 7};
      _b_bb1dfa[1] = new byte[]{109, -45, -106, -72, 40, 8, -61, -14, -65, 36, 37, 99, 1, -1, -126, 67, 8, -66, 92, 13, -1, -116, 40, 75};
      _b_bb1dfa[2] = new byte[]{-57, 91, -56, 6, -39, -106, -33, 78, 72};
      _b_bb1dfa[3] = new byte[]{-45, -10, 23, -16, -63, 36, 21};
      _b_bb1dfa[4] = new byte[]{-87, -7, 107, 86, -32};
      _b_bb1dfa[5] = new byte[]{-81, 13, -76, 48, -14, -45};
   }

   private String _native_api_19(Player var1, String var2) {
      switch ((3710 * 3711 & 1) != 0 ? -1470095977 : -884989756) {
         case -1470095977:
            throw null;
         case -884989756:
            String var3 = var2.toLowerCase(Locale.ROOT);
            int var4 = _jvm_bridge_34(this, var1);
            switch (var3.startsWith(
                  new String(new char[]{(char)('ꍴ' ^ 'ꌀ'), (char)('鶴' ^ '鷜'), (char)('裚' ^ '袿'), (char)('驉' ^ '騤'), (char)('틬' ^ '튉'), (char)(4510 ^ 4545)})
               )
               ? 2019861150
               : -1097234127) {
               case -1097234127:
                  String var5 = _jvm_bridge_36(this.store, var3, var4);

                  return switch (var5 == null ? 875189240 : -904302152) {
                     case -904302152 -> _jvm_bridge_37(this.themes, var5, var4, null);
                     case 875189240 -> {
                        yield null;
                        switch (471492276) {
                           case 471492276:
                           default:
                              throw null;
                        }
                     }
                     default -> throw null;
                  };
               case 2019861150:
                  return _jvm_bridge_35(this.themes, var3, var4);
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private String _native_api_20(Player var1, String var2, Map<String, String> var3) {
      switch ((5043 * 5044 & 1) != 0 ? 164533900 : 578688697) {
         case 164533900:
            throw null;
         case 578688697:
            String var4 = var2.toLowerCase(Locale.ROOT);
            int var5 = _jvm_bridge_38(this, var1);
            String var6 = _jvm_bridge_39(this.store, var4, var5);
            switch (var6 == null ? 1521385303 : 259079684) {
               case 259079684:
                  String var7 = _jvm_bridge_40(this.themes, var6, var5, new ExplicitParameters(var3));

                  return switch (var1 == null ? -75493918 : 172545063) {
                     case -75493918 -> {
                        yield var7;
                        switch (1222453225) {
                           case 1222453225:
                           default:
                              throw null;
                        }
                     }
                     case 172545063 -> _jvm_bridge_41(this.placeholders, var1, var7);
                     default -> throw null;
                  };
               case 1521385303:
                  throw new IllegalArgumentException(
                     new String(
                           new char[]{
                              (char)(14333 ^ 13248),
                              (char)(9178 ^ 10223),
                              (char)('휔' ^ '퍖'),
                              (char)(28552 ^ 28584),
                              (char)(8628 ^ 9603),
                              (char)(15025 ^ 16012),
                              (char)(18503 ^ 19575),
                              (char)('鵮' ^ '餩'),
                              (char)('莈' ^ '螽'),
                              (char)('馅' ^ '鶸'),
                              (char)('\ue47e' ^ '\ue046'),
                              (char)(16720 ^ 17695),
                              (char)(24311 ^ 24279),
                              (char)('볥' ^ '벳'),
                              (char)('혓' ^ '홲'),
                              (char)(28564 ^ 28664),
                              (char)(9735 ^ 9842),
                              (char)('\uec2e' ^ '\uec4b'),
                              (char)('铡' ^ '钒'),
                              (char)(10339 ^ 10329),
                              (char)('ꍆ' ^ 'ꍦ')
                           }
                        )
                        + var4
                  );
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private String _native_api_21(Player var1, String var2, Map<String, String> var3) {
      switch ((9797 * 9798 & 1) != 0 ? -1543575894 : 378787236) {
         case -1543575894:
            throw null;
         case 378787236:
            return _jvm_bridge_42(
               this,
               var1,
               new String(
                     new char[]{
                        (char)('\udf8a' ^ '\udfec'),
                        (char)('앝' ^ '씯'),
                        (char)(7939 ^ 8034),
                        (char)('햭' ^ '헊'),
                        (char)(17015 ^ 16922),
                        (char)('죻' ^ '좞'),
                        (char)('駢' ^ '馌'),
                        (char)('\ue6ed' ^ '\ue699'),
                        (char)('\ue1be' ^ '\ue1e1')
                     }
                  )
                  + var2,
               var3
            );
         default:
            throw null;
      }
   }

   private ValueScope _native_api_22(Plugin var1, String var2, String var3) {
      switch ((4547 * 4548 & 1) != 0 ? -370871705 : -1957993848) {
         case -1957993848:
            _jvm_bridge_43(this.store, var1, var2, var3);
            String var4 = var3.toLowerCase(Locale.ROOT);
            return new ValueNamespace(this, var4 + new String(new char[]{(char)('锿' ^ '镠')}));
         case -370871705:
            throw null;
         default:
            throw null;
      }
   }

   private Set<String> _native_api_23(Plugin var1, String var2) {
      switch ((5314 * 5315 & 1) != 0 ? 125989370 : 1953503249) {
         case 125989370:
            throw null;
         case 1953503249:
            return _jvm_bridge_44(var1, var2);
         default:
            throw null;
      }
   }

   private void _native_api_24() {
      switch ((5635 * 5636 & 1) != 0 ? -51259650 : -2138547804) {
         case -2138547804:
            this.reload.run();
            return;
         case -51259650:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_25(Player var1) {
      switch ((1358 * 1359 & 1) != 0 ? 1333475932 : -694359985) {
         case -694359985:
            return switch (var1 == null ? 252829777 : 752012863) {
               case 252829777 -> {
                  yield -268293601 + 268293602;
                  switch (-562375249) {
                     case -562375249:
                     default:
                        throw null;
                  }
               }
               case 752012863 -> _jvm_bridge_45(this.themeStore, var1);
               default -> throw null;
            };
         case 1333475932:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_26(Plugin var1) {
      switch ((9502 * 9503 & 1) != 0 ? 1285704409 : 1498050146) {
         case 1285704409:
            throw null;
         case 1498050146:
            switch (this.settings != null ? -1466721706 : -1031213391) {
               case -1466721706:
                  throw new IllegalStateException(
                     new String(
                        new char[]{
                           (char)(16818 ^ 17807),
                           (char)('뮤' ^ '뾔'),
                           (char)('뀡' ^ '둠'),
                           (char)('\ue56a' ^ '\ue128'),
                           (char)(23477 ^ 24565),
                           (char)('\ue342' ^ '\ue77c'),
                           (char)(20157 ^ 19076),
                           (char)(23142 ^ 24156),
                           (char)('荲' ^ '蝊'),
                           (char)(32199 ^ 32231),
                           (char)(10134 ^ 10199),
                           (char)('铴' ^ '钤'),
                           (char)('ꮘ' ^ 'ꯑ'),
                           (char)('龥' ^ '龅'),
                           (char)(10068 ^ 8983),
                           (char)('뇶' ^ '뗀'),
                           (char)(27300 ^ 28305),
                           (char)('\ue8b1' ^ '\ue891'),
                           (char)('좠' ^ '첗'),
                           (char)(21117 ^ 22093),
                           (char)(17274 ^ 18234),
                           (char)(4698 ^ 5743),
                           (char)('褱' ^ '贂'),
                           (char)('ꕟ' ^ 'ꅧ'),
                           (char)(25669 ^ 24580),
                           (char)(8691 ^ 9649),
                           (char)(30773 ^ 31861),
                           (char)(9969 ^ 8905),
                           (char)(10803 ^ 11891),
                           (char)(5788 ^ 4770),
                           (char)('쨓' ^ '측'),
                           (char)('놇' ^ '떷'),
                           (char)('\ua8dd' ^ '고'),
                           (char)(27237 ^ 28206)
                        }
                     )
                  );
               case -1031213391:
                  ApiRendering var10004 = this.rendering;
                  Objects.requireNonNull(this.rendering);
                  this.settings = new SettingsRegistry(var1, _jvm_bridge_46(var10004));
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private SettingsScope _native_api_27(Plugin var1, String var2, String var3) {
      switch ((6820 * 6821 & 1) != 0 ? 1135635845 : -1546017516) {
         case -1546017516:
            return _jvm_bridge_48(_jvm_bridge_47(this), var1, var2, var3);
         case 1135635845:
            throw null;
         default:
            throw null;
      }
   }

   private SettingsScope _native_api_28(Plugin var1, String var2, String var3, File var4) {
      switch ((7553 * 7554 & 1) != 0 ? 886532813 : 1615720738) {
         case 886532813:
            throw null;
         case 1615720738:
            switch (var4 == null ? 674768394 : -2028101648) {
               case -2028101648:
                  return _jvm_bridge_50(_jvm_bridge_49(this), var1, var2, var3, var4);
               case 674768394:
                  throw new IllegalArgumentException(
                     new String(
                        new char[]{
                           (char)(22556 ^ 23585),
                           (char)('\uec54' ^ '\ue861'),
                           (char)('ꝕ' ^ 'ꝵ'),
                           (char)('괱' ^ 'ꥲ'),
                           (char)(27478 ^ 28524),
                           (char)('톂' ^ '햲'),
                           (char)(19908 ^ 18931),
                           (char)('맒' ^ '뷢'),
                           (char)(29044 ^ 30025),
                           (char)(17614 ^ 17646),
                           (char)('髾' ^ '黆'),
                           (char)(14939 ^ 15898),
                           (char)(15378 ^ 14423),
                           (char)('섔' ^ '씪'),
                           (char)(18354 ^ 17286),
                           (char)('\ud8df' ^ '\udce2'),
                           (char)('\uefd7' ^ '\ueb9c'),
                           (char)(17042 ^ 18091),
                           (char)(15630 ^ 15662),
                           (char)('覘' ^ '跜'),
                           (char)('鸝' ^ '騭'),
                           (char)('貞' ^ '袧'),
                           (char)(8785 ^ 9834),
                           (char)('鼋' ^ '鼫'),
                           (char)('鍺' ^ '靇'),
                           (char)(29035 ^ 30043),
                           (char)('횠' ^ '틡'),
                           (char)('껂' ^ 'ꪀ'),
                           (char)('\ue2e5' ^ '\ue6a5'),
                           (char)('숯' ^ '옑'),
                           (char)(21049 ^ 22028),
                           (char)(24877 ^ 25879)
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

   private void _native_api_29() {
      switch ((9231 * 9232 & 1) != 0 ? 665436552 : 1234484987) {
         case 665436552:
            throw null;
         case 1234484987:
            _jvm_bridge_52(_jvm_bridge_51(this));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_30() {
      switch ((9400 * 9401 & 1) != 0 ? 1517408244 : -1725519033) {
         case -1725519033:
            switch (this.settings != null ? 939824441 : -870627513) {
               case 939824441:
                  _jvm_bridge_53(this.settings);
               case -870627513:
                  return;
               default:
                  throw null;
            }
         case 1517408244:
            throw null;
         default:
            throw null;
      }
   }

   private SettingsRegistry _native_api_31() {
      switch ((6907 * 6908 & 1) != 0 ? -1846731175 : 919510731) {
         case -1846731175:
            throw null;
         case 919510731:
            switch (this.settings == null ? -1381977095 : -1602406215) {
               case -1602406215:
                  return this.settings;
               case -1381977095:
                  throw new IllegalStateException(
                     new String(
                        new char[]{
                           (char)(9127 ^ 10213),
                           (char)('\udc77' ^ '\ud84f'),
                           (char)('茺' ^ '蜅'),
                           (char)('腥' ^ '蕝'),
                           (char)(31942 ^ 30961),
                           (char)('볾' ^ '룆'),
                           (char)(13589 ^ 12629),
                           (char)(7927 ^ 6857),
                           (char)('\udc7e' ^ '\ud84c'),
                           (char)('읝' ^ '썭'),
                           (char)(10215 ^ 9178),
                           (char)(27671 ^ 26666),
                           (char)('\ue9c2' ^ '\ued89'),
                           (char)(19128 ^ 20109),
                           (char)('솢' ^ '솂'),
                           (char)('蒾' ^ '肃'),
                           (char)('銭' ^ '隝'),
                           (char)(32260 ^ 31301),
                           (char)('닶' ^ '뚴'),
                           (char)('듯' ^ '낯'),
                           (char)('\ueff9' ^ '\uebc7'),
                           (char)('蓐' ^ '胩'),
                           (char)('뀃' ^ '됹'),
                           (char)(21414 ^ 22430),
                           (char)(28407 ^ 28375),
                           (char)(18767 ^ 18702),
                           (char)(6509 ^ 6461),
                           (char)(28083 ^ 28154),
                           (char)(11333 ^ 11365),
                           (char)(32622 ^ 31571),
                           (char)('\udea8' ^ '\uda9d'),
                           (char)(22839 ^ 22807),
                           (char)('퀔' ^ '퐣'),
                           (char)('鋕' ^ '雥'),
                           (char)(14117 ^ 13157),
                           (char)('쉶' ^ '왃'),
                           (char)(10897 ^ 11938),
                           (char)(24408 ^ 23392),
                           (char)('脬' ^ '蕭'),
                           (char)(9774 ^ 8812),
                           (char)('ꇘ' ^ 'ꖘ'),
                           (char)(31112 ^ 32176),
                           (char)('뺠' ^ '뫠'),
                           (char)('젙' ^ '찧'),
                           (char)(12202 ^ 11160),
                           (char)('\ue668' ^ '\ue258'),
                           (char)(22072 ^ 20997),
                           (char)(14468 ^ 15567)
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

   private static SettingsRegistry.Renderer _jvm_bridge_32(ApiRendering var0) {
      return var0::render;
   }

   private static void _native_clinit_33() {
      _c_48b9b2 = new String[6];
      _b_bb1dfa = new byte[6][];
      _str_chunk_0();
      _sec_491883();
   }

   private static int _jvm_bridge_34(ApiService var0, Player var1) {
      return var0.number(var1);
   }

   private static String _jvm_bridge_35(ThemePlaceholders var0, String var1, int var2) {
      return var0.resolve(var1, var2);
   }

   private static String _jvm_bridge_36(ValueStore var0, String var1, int var2) {
      return var0.raw(var1, var2);
   }

   private static String _jvm_bridge_37(ThemePlaceholders var0, String var1, int var2, Function var3) {
      return var0.render(var1, var2, var3);
   }

   private static int _jvm_bridge_38(ApiService var0, Player var1) {
      return var0.number(var1);
   }

   private static String _jvm_bridge_39(ValueStore var0, String var1, int var2) {
      return var0.raw(var1, var2);
   }

   private static String _jvm_bridge_40(ThemePlaceholders var0, String var1, int var2, Function var3) {
      return var0.render(var1, var2, var3);
   }

   private static String _jvm_bridge_41(PlaceholderHook var0, Player var1, String var2) {
      return var0.apply(var1, var2);
   }

   private static String _jvm_bridge_42(ApiService var0, Player var1, String var2, Map var3) {
      return var0.text(var1, var2, var3);
   }

   private static void _jvm_bridge_43(ValueStore var0, Plugin var1, String var2, String var3) {
      var0.register(var1, var2, var3);
   }

   private static Set _jvm_bridge_44(Plugin var0, String var1) {
      return BruhFunConfigs.fillMissing(var0, var1);
   }

   private static int _jvm_bridge_45(PlayerPreferenceStore var0, Player var1) {
      return var0.theme(var1);
   }

   private static SettingsRegistry.Renderer _jvm_bridge_46(ApiRendering var0) {
      return _lambda_bridge_14(var0);
   }

   private static SettingsRegistry _jvm_bridge_47(ApiService var0) {
      return var0.registry();
   }

   private static SettingsScope _jvm_bridge_48(SettingsRegistry var0, Plugin var1, String var2, String var3) {
      return var0.register(var1, var2, var3);
   }

   private static SettingsRegistry _jvm_bridge_49(ApiService var0) {
      return var0.registry();
   }

   private static SettingsScope _jvm_bridge_50(SettingsRegistry var0, Plugin var1, String var2, String var3, File var4) {
      return var0.register(var1, var2, var3, var4);
   }

   private static SettingsRegistry _jvm_bridge_51(ApiService var0) {
      return var0.registry();
   }

   private static void _jvm_bridge_52(SettingsRegistry var0) {
      var0.reload();
   }

   private static void _jvm_bridge_53(SettingsRegistry var0) {
      var0.clear();
   }
}
