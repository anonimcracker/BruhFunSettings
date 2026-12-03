package t.me.bruhstudio.bruhfunsettings.boot;

import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.Predicate;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.ServicePriority;
import org.bukkit.plugin.java.JavaPlugin;
import t.me.bruhstudio.bruhfunsettings.api.ApiService;
import t.me.bruhstudio.bruhfunsettings.api.BruhFunSettingsApi;
import t.me.bruhstudio.bruhfunsettings.api.GameplayPreferences;
import t.me.bruhstudio.bruhfunsettings.api.SettingsScope;
import t.me.bruhstudio.bruhfunsettings.config.Register;
import t.me.bruhstudio.bruhfunsettings.config.list.Messages;
import t.me.bruhstudio.bruhfunsettings.config.list.Settings;
import t.me.bruhstudio.bruhfunsettings.config.list.Themes;
import t.me.bruhstudio.bruhfunsettings.gui.helper.DefinitionBook;
import t.me.bruhstudio.bruhfunsettings.gui.helper.GuiRegistry;
import t.me.bruhstudio.bruhfunsettings.hook.list.EssentialsHook;
import t.me.bruhstudio.bruhfunsettings.hook.list.EventsHook;
import t.me.bruhstudio.bruhfunsettings.hook.list.PlaceholderHook;
import t.me.bruhstudio.bruhfunsettings.listener.list.ClanChatListener;
import t.me.bruhstudio.bruhfunsettings.listener.list.ThemedChatListener;
import t.me.bruhstudio.bruhfunsettings.model.WarmupSpec;
import t.me.bruhstudio.bruhfunsettings.setting.BindingBook;
import t.me.bruhstudio.bruhfunsettings.setting.PermissionWriter;
import t.me.bruhstudio.bruhfunsettings.setting.SettingsKeeper;
import t.me.bruhstudio.bruhfunsettings.storage.PlayerPreferenceStore;
import t.me.bruhstudio.bruhfunsettings.storage.SettingsStore;
import t.me.bruhstudio.bruhfunsettings.theme.ThemePlaceholders;
import t.me.bruhstudio.bruhfunsettings.travel.TravelMenus;
import t.me.bruhstudio.bruhfunsettings.value.ValueStore;

public final class Services {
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
   private final JavaPlugin plugin;
   private final Register configs = new Register();
   private final t.me.bruhstudio.bruhfunsettings.hook.Register hooks = new t.me.bruhstudio.bruhfunsettings.hook.Register();
   private final t.me.bruhstudio.bruhfunsettings.listener.Register listeners = new t.me.bruhstudio.bruhfunsettings.listener.Register();
   private final t.me.bruhstudio.bruhfunsettings.cmd.Register commands = new t.me.bruhstudio.bruhfunsettings.cmd.Register();
   private t.me.bruhstudio.bruhfunsettings.gui.Register guis;
   private ValueStore values;
   private ApiService api;
   private SettingsStore store;
   private DefinitionBook definitions;
   private SettingsKeeper keeper;
   private ClassWarmer warmer;
   private PermissionWriter permissions;
   private BindingBook bindings;
   private ThemePlaceholders themes;
   private boolean integrationsStarted;
   private TravelMenus travel;
   private static String[] _c_41281c;
   private static byte[][] _b_3213cd;

   public Services(JavaPlugin var1) {
      this.plugin = var1;
   }

   public void start() {
      this._native_api_50();
   }

   public void startIntegrations() {
      this._native_api_51();
   }

   public void reload() {
      this._native_api_52();
   }

   public void stop(BiConsumer<String, Services.Step> var1) {
      this._native_api_53(var1);
   }

   private void close(AutoCloseable var1) throws Exception {
      this._native_api_54(var1);
   }

   public JavaPlugin plugin() {
      return this._native_api_55();
   }

   public Register configs() {
      return this._native_api_56();
   }

   public t.me.bruhstudio.bruhfunsettings.hook.Register hooks() {
      return this._native_api_57();
   }

   public t.me.bruhstudio.bruhfunsettings.listener.Register listeners() {
      return this._native_api_58();
   }

   public t.me.bruhstudio.bruhfunsettings.cmd.Register commands() {
      return this._native_api_59();
   }

   public t.me.bruhstudio.bruhfunsettings.gui.Register guis() {
      return this._native_api_60();
   }

   public ValueStore values() {
      return this._native_api_61();
   }

   public ApiService api() {
      return this._native_api_62();
   }

   public SettingsStore store() {
      return this._native_api_63();
   }

   public DefinitionBook definitions() {
      return this._native_api_64();
   }

   public SettingsKeeper keeper() {
      return this._native_api_65();
   }

   public ClassWarmer warmer() {
      return this._native_api_66();
   }

   public PermissionWriter permissions() {
      return this._native_api_67();
   }

   public BindingBook bindings() {
      return this._native_api_68();
   }

   public ThemePlaceholders themes() {
      return this._native_api_69();
   }

   public boolean integrationsStarted() {
      return this._native_api_70();
   }

   public TravelMenus travel() {
      return this._native_api_71();
   }

   private static Runnable _lambda_bridge_31(Services var0) {
      return _jvm_bridge_80(var0);
   }

   private static Predicate _lambda_bridge_32(GuiRegistry var0) {
      return _jvm_bridge_81(var0);
   }

   private static Runnable _lambda_bridge_33(Services var0) {
      return _jvm_bridge_82(var0);
   }

   private static Services.Step _lambda_bridge_34(Services var0) {
      return _jvm_bridge_83(var0);
   }

   private static Services.Step _lambda_bridge_35(Services var0) {
      return _jvm_bridge_84(var0);
   }

   private static Services.Step _lambda_bridge_36(Services var0) {
      return _jvm_bridge_85(var0);
   }

   private static Services.Step _lambda_bridge_37(t.me.bruhstudio.bruhfunsettings.hook.Register var0) {
      return _jvm_bridge_86(var0);
   }

   private static Services.Step _lambda_bridge_38(Services var0) {
      return _jvm_bridge_87(var0);
   }

   private static Services.Step _lambda_bridge_39(Services var0) {
      return _jvm_bridge_88(var0);
   }

   private static Services.Step _lambda_bridge_40(Services var0) {
      return _jvm_bridge_89(var0);
   }

   private static Services.Step _lambda_bridge_41(Services var0) {
      return _jvm_bridge_90(var0);
   }

   private static Services.Step _lambda_bridge_42(Services var0) {
      return _jvm_bridge_91(var0);
   }

   private static void _sec_9d8753() {
   }

   static {
      _native_clinit_92();
   }

   private static String _str_1c7dbd(int var0, int var1) {
      String var2 = _c_41281c[var0];
      switch (var2 != null ? 1910219260 : -1923606489) {
         case -1923606489:
            byte[] var3 = _b_3213cd[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               0, 87, 3, 122, 0, -83, -52, -51, 122, -32, 75, 66, 110, -2, -72, -104, 36, 99, 25, -94, 96, 62, 16, -6, -88, 97, 109, 114, -76, -2, -61, 33
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1402320157 : -1969813802) {
                  case -1969813802:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_41281c[var0] = var7;
                     return var7;
                  case 1402320157:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (480997900) {
                        case 480997900:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 1910219260:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_3213cd[0] = new byte[]{102, 44, -120, 6, 119};
      _b_3213cd[1] = new byte[]{-80, -19, -74, -128, -125, 5, 58, 36, -18, 90, -11, -96, -19, 75, 21, 57, -69, -43, -84};
      _b_3213cd[2] = new byte[]{-108, -26, -29, 48, -97, 11, 35, -108};
      _b_3213cd[3] = new byte[]{-48, -116, 42, -46, -27, 114, -21, 106, -98, 50, 113, -56, -66, 0};
      _b_3213cd[4] = new byte[]{
         -28,
         -65,
         -25,
         -90,
         20,
         40,
         79,
         116,
         -2,
         101,
         -64,
         -6,
         -39,
         122,
         5,
         33,
         -91,
         -26,
         -112,
         27,
         -28,
         75,
         -12,
         36,
         76,
         -124,
         -119,
         -87,
         80,
         19,
         38,
         -55,
         -28,
         -70,
         -25,
         -81,
         -28,
         70,
         41,
         37,
         -97,
         55,
         -82,
         -89,
         122
      };
      _b_3213cd[5] = new byte[]{47, -16, -115, 20, 43, 13, 89, -120, 123, 84, -34};
      _b_3213cd[6] = new byte[]{80, 48, -59, -72, 101, -54, 10, 7, 25, -112, -101, -56, 23, -122, 119};
      _b_3213cd[7] = new byte[]{57, 106, 9, 65, 44, -114, -8, -1, 65, -44, 70, 101, 85, -54, -67, -71, 8, 65};
      _b_3213cd[8] = new byte[]{116, -3, -123, 42, 117, 59, 75, -81, 15, 119, -51, 28, 26, 80, 62, -62, 80, -52, 111, 3, -108, 96};
      _b_3213cd[9] = new byte[]{-41, 50, -50, 81, -42, -5, 1, -21, -83, -124, -121, 94, -71, -101, 117, -74, -13, 0, -44, -124, -73, 84, 45, 37, -2, -51};
      _b_3213cd[10] = new byte[]{12, -61, 23, -59, 12, 56, -39, 65, 119, 75, 94, -56, 98, 103};
      _b_3213cd[11] = new byte[]{95, 16, 95, 28, 95, -32, -112, -87, 36, -103, 22, 26, 49, -72, -28, -2, 123, 47, 69, -54, 62, 70, 77, -84};
      _b_3213cd[12] = new byte[]{38, -118, -85, -79, 38, 117};
      _b_3213cd[13] = new byte[]{54, -100, -20, -42, 55, 95, 35, 97, 77, 22, -92, -27, 88, 55, 86, 3, 19, -102, -9, 61, 87, -49, -1, 91};
      _b_3213cd[14] = new byte[]{-54, -11, 52, 121, -54, 14, -6, -11};
   }

   private static void _str_chunk_1() {
      _b_3213cd[15] = new byte[]{
         123, -27, 124, -99, 122, 39, -77, 39, 1, 88, 53, -99, 21, 65, 55, 28, 50, -71, 6, 39, 74, -27, 61, 127, -125, -69, 124, -10, -90, 36, -42, -91, 19
      };
      _b_3213cd[16] = new byte[]{10, 122, 74, 56, 10, -122, -123, -113, -128, -84, 111, 96, 4, -77, -96, -69, 124, 46, 0, -128, 4, 114, 60, -40, -56};
      _b_3213cd[17] = new byte[]{-84, -38, 37, -113, -17, 53, -31, 52, -103, 54, 96, -74, -104, 98};
      _b_3213cd[18] = new byte[]{-109, -1, 127, 29, -117, 1, -28, -86, -23, 93, 38, 43, -31, 94, -60, -17, -7, -52, 112, -59, -15, -126, 106, -111};
      _b_3213cd[19] = new byte[]{106, -90, -127, -96, 41, 78, 88, 21, 77};
      _b_3213cd[20] = new byte[]{-70, 109, -37, 82, -11, -102, 23};
      _b_3213cd[21] = new byte[]{-65, 14, 3, -16, -85};
      _b_3213cd[22] = new byte[]{54, 83, 93, -101, 54, -88};
   }

   private void _native_api_50() {
      switch ((1287 * 1288 & 1) != 0 ? -1882398852 : 1976463937) {
         case -1882398852:
            throw null;
         case 1976463937:
            _jvm_bridge_93(this.plugin);
            _jvm_bridge_94();
            _jvm_bridge_95(this.hooks, this.plugin);
            this.values = new ValueStore(this.plugin);
            _jvm_bridge_96(
               this.values,
               this.plugin,
               new String(
                  new char[]{
                     (char)('퉖' ^ '툀'),
                     (char)('ꆅ' ^ 'ꇤ'),
                     (char)(25719 ^ 25627),
                     (char)('츎' ^ '칻'),
                     (char)(19225 ^ 19324),
                     (char)('뢰' ^ '룃'),
                     (char)(23231 ^ 23184),
                     (char)('쑇' ^ '쐳'),
                     (char)(13860 ^ 13900),
                     (char)(17424 ^ 17525),
                     (char)('츑' ^ '칼'),
                     (char)('\ud861' ^ '\ud804'),
                     (char)(19956 ^ 19930),
                     (char)('춠' ^ '췙'),
                     (char)('豨' ^ '谅'),
                     (char)('\udd93' ^ '\uddff')
                  }
               ),
               _str_1c7dbd(0, 300815122)
            );
            _jvm_bridge_97(this.values, this.plugin, _str_1c7dbd(1, -1881547802), _str_1c7dbd(2, 763479026));
            _jvm_bridge_99(this.configs, this.plugin, _jvm_bridge_98(this.hooks));
            _jvm_bridge_102(this.hooks, this.plugin, _jvm_bridge_101(_jvm_bridge_100(this.configs)));
            this.store = new SettingsStore(this.plugin);
            _jvm_bridge_103(this.store);
            this.definitions = new DefinitionBook(this.plugin.getLogger(), this.plugin.getDataFolder());
            this.permissions = new PermissionWriter(this.plugin.getLogger(), _jvm_bridge_104(this.configs));
            this.bindings = new BindingBook(this.permissions);
            this.keeper = new SettingsKeeper(this.plugin.getLogger(), this.store, this.bindings, this.definitions);
            this.themes = new ThemePlaceholders(_jvm_bridge_105(this.configs), this.values, this.plugin.getLogger());
            this.api = new ApiService(
               this.plugin.getLogger(), this.values, this.themes, _jvm_bridge_106(this.hooks), _jvm_bridge_107(this.hooks), _jvm_bridge_108(this)
            );
            _jvm_bridge_109(this.api, this.plugin);
            Bukkit.getServicesManager().register(BruhFunSettingsApi.class, this.api, this.plugin, ServicePriority.Normal);
            Bukkit.getServicesManager().register(GameplayPreferences.class, _jvm_bridge_110(this.hooks), this.plugin, ServicePriority.Normal);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_51() {
      switch ((8694 * 8695 & 1) != 0 ? 1298733152 : -1680095507) {
         case -1680095507:
            switch (!this.integrationsStarted ? 337811879 : 10237695) {
               case 10237695:
                  return;
               case 337811879:
                  Iterator var1 = List.of(
                        new String(
                           new char[]{
                              (char)('\ue3b3' ^ '\ue3f1'),
                              (char)('\uef08' ^ '\uef7a'),
                              (char)(24245 ^ 24256),
                              (char)(20575 ^ 20535),
                              (char)('챍' ^ '찋'),
                              (char)(20567 ^ 20514),
                              (char)('\ue27b' ^ '\ue215'),
                              (char)(18272 ^ 18221),
                              (char)(22358 ^ 22323),
                              (char)(12281 ^ 12183),
                              (char)(20437 ^ 20384)
                           }
                        ),
                        _str_1c7dbd(3, -884426880)
                     )
                     .iterator();

                  while (true) {
                     switch (var1.hasNext() ? -2045183817 : 824437729) {
                        case -2045183817:
                           String var2 = (String)var1.next();
                           switch (!Bukkit.getPluginManager().isPluginEnabled(var2) ? -1958592685 : 101900106) {
                              case -1958592685:
                                 String var3 = var2.toLowerCase(Locale.ROOT);
                                 throw new IllegalStateException(_str_1c7dbd(4, 1765037364) + var3);
                              case 101900106:
                                 switch (1766499924) {
                                    case 1766499924:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        case 824437729:
                           this.guis = new t.me.bruhstudio.bruhfunsettings.gui.Register();
                           _jvm_bridge_113(this.guis, this.plugin, this.definitions, this.keeper, _jvm_bridge_111(this.configs), _jvm_bridge_112(this.hooks));
                           _jvm_bridge_118(
                              this.bindings,
                              this.permissions,
                              _jvm_bridge_114(this.configs),
                              this.store,
                              _jvm_bridge_115(this.hooks),
                              _jvm_bridge_116(this.hooks),
                              _jvm_bridge_117(this.hooks)
                           );
                           t.me.bruhstudio.bruhfunsettings.hook.Register var10000 = this.hooks;
                           JavaPlugin var10001 = this.plugin;
                           ThemePlaceholders var10002 = this.themes;
                           SettingsKeeper var10003 = this.keeper;
                           PlayerPreferenceStore var10004 = _jvm_bridge_119(this.hooks);
                           GuiRegistry var10005 = _jvm_bridge_120(this.guis);
                           Objects.requireNonNull(var10005);
                           _jvm_bridge_122(var10000, var10001, var10002, var10003, var10004, _jvm_bridge_121(var10005));
                           _jvm_bridge_126(
                              this.listeners,
                              this.plugin,
                              _jvm_bridge_123(this.configs),
                              _jvm_bridge_124(this.configs),
                              this.permissions,
                              this.store,
                              _jvm_bridge_125(this.guis),
                              this.bindings
                           );
                           switch (Bukkit.getPluginManager().getPlugin(_str_1c7dbd(5, 117167469)) != null ? -1254697593 : 1588804700) {
                              case -1254697593:
                                 SettingsScope var4 = _jvm_bridge_127(this.api, this.plugin, _str_1c7dbd(6, -1532816128), _str_1c7dbd(7, 1114329417));
                                 Bukkit.getPluginManager().registerEvents(new ClanChatListener(this.plugin, this.keeper, this.store, var4), this.plugin);
                              case 1588804700:
                                 _jvm_bridge_134(
                                    this.commands,
                                    this.plugin,
                                    _jvm_bridge_128(this.configs),
                                    _jvm_bridge_129(this.configs),
                                    _jvm_bridge_130(this.configs),
                                    _jvm_bridge_131(this.guis),
                                    _jvm_bridge_132(this.hooks),
                                    _jvm_bridge_133(this)
                                 );
                                 this.travel = new TravelMenus(this.plugin, this.api);
                                 this.warmer = new ClassWarmer(this.plugin, _jvm_bridge_136(_jvm_bridge_135(this.configs)));
                                 _jvm_bridge_137(this.warmer);
                                 this.integrationsStarted = ((-220422786 + 220422787) != 0);
                                 return;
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
         case 1298733152:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_52() {
      switch ((4330 * 4331 & 1) != 0 ? -1103855061 : 1059682698) {
         case -1103855061:
            throw null;
         case 1059682698:
            _jvm_bridge_139(this.configs, this.plugin, _jvm_bridge_138(this.hooks));
            _jvm_bridge_140(this.values);
            _jvm_bridge_141(this.api);
            _jvm_bridge_145(_jvm_bridge_142(this.hooks), _jvm_bridge_144(_jvm_bridge_143(this.configs)));
            switch (this.integrationsStarted ? -1251026282 : 982649642) {
               case -1251026282:
                  _jvm_bridge_147(_jvm_bridge_146(this.guis));
               case 982649642:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_53(BiConsumer<String, Services.Step> var1) {
      switch ((6811 * 6812 & 1) != 0 ? 1243422919 : 1822178262) {
         case 1243422919:
            throw null;
         case 1822178262:
            var1.accept(_str_1c7dbd(8, -531228764), _jvm_bridge_148(this));
            var1.accept(_str_1c7dbd(9, -1642207994), _jvm_bridge_149(this));
            var1.accept(_str_1c7dbd(10, 1069886428), _jvm_bridge_150(this));
            String var10001 = _str_1c7dbd(11, -577963889);
            t.me.bruhstudio.bruhfunsettings.hook.Register var10002 = this.hooks;
            Objects.requireNonNull(this.hooks);
            var1.accept(var10001, _jvm_bridge_151(var10002));
            var1.accept(_str_1c7dbd(12, 2071485175), _jvm_bridge_152(this));
            var1.accept(_str_1c7dbd(13, 423578087), _jvm_bridge_153(this));
            var1.accept(_str_1c7dbd(14, -1226367462), _jvm_bridge_154(this));
            var1.accept(_str_1c7dbd(15, 1420757675), _jvm_bridge_155(this));
            var1.accept(_str_1c7dbd(16, -224813862), _jvm_bridge_156(this));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_54(AutoCloseable var1) {
      switch ((8361 * 8362 & 1) != 0 ? 278088510 : 1422597413) {
         case 278088510:
            throw null;
         case 1422597413:
            switch (var1 != null ? 1465838324 : 733465380) {
               case 1465838324:
                  var1.close();
               case 733465380:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private JavaPlugin _native_api_55() {
      switch ((6472 * 6473 & 1) != 0 ? 127031919 : 980573511) {
         case 127031919:
            throw null;
         case 980573511:
            return this.plugin;
         default:
            throw null;
      }
   }

   private Register _native_api_56() {
      switch ((2236 * 2237 & 1) != 0 ? -1106828050 : 1058371402) {
         case -1106828050:
            throw null;
         case 1058371402:
            return this.configs;
         default:
            throw null;
      }
   }

   private t.me.bruhstudio.bruhfunsettings.hook.Register _native_api_57() {
      switch ((6057 * 6058 & 1) != 0 ? 5771965 : -949490359) {
         case -949490359:
            return this.hooks;
         case 5771965:
            throw null;
         default:
            throw null;
      }
   }

   private t.me.bruhstudio.bruhfunsettings.listener.Register _native_api_58() {
      switch ((9810 * 9811 & 1) != 0 ? 667537307 : -1522939913) {
         case -1522939913:
            return this.listeners;
         case 667537307:
            throw null;
         default:
            throw null;
      }
   }

   private t.me.bruhstudio.bruhfunsettings.cmd.Register _native_api_59() {
      switch ((3464 * 3465 & 1) != 0 ? -670122517 : 653911322) {
         case -670122517:
            throw null;
         case 653911322:
            return this.commands;
         default:
            throw null;
      }
   }

   private t.me.bruhstudio.bruhfunsettings.gui.Register _native_api_60() {
      switch ((8986 * 8987 & 1) != 0 ? -1949433763 : -2085610812) {
         case -2085610812:
            return this.guis;
         case -1949433763:
            throw null;
         default:
            throw null;
      }
   }

   private ValueStore _native_api_61() {
      switch ((2178 * 2179 & 1) != 0 ? -1903332937 : 905608383) {
         case -1903332937:
            throw null;
         case 905608383:
            return this.values;
         default:
            throw null;
      }
   }

   private ApiService _native_api_62() {
      switch ((1083 * 1084 & 1) != 0 ? -1670283173 : -900651344) {
         case -1670283173:
            throw null;
         case -900651344:
            return this.api;
         default:
            throw null;
      }
   }

   private SettingsStore _native_api_63() {
      switch ((8294 * 8295 & 1) != 0 ? 892546688 : 753265902) {
         case 753265902:
            return this.store;
         case 892546688:
            throw null;
         default:
            throw null;
      }
   }

   private DefinitionBook _native_api_64() {
      switch ((3650 * 3651 & 1) != 0 ? -152922827 : -938471761) {
         case -938471761:
            return this.definitions;
         case -152922827:
            throw null;
         default:
            throw null;
      }
   }

   private SettingsKeeper _native_api_65() {
      switch ((2406 * 2407 & 1) != 0 ? -538858159 : 1378791051) {
         case -538858159:
            throw null;
         case 1378791051:
            return this.keeper;
         default:
            throw null;
      }
   }

   private ClassWarmer _native_api_66() {
      switch ((6277 * 6278 & 1) != 0 ? 819226949 : -1195189785) {
         case -1195189785:
            return this.warmer;
         case 819226949:
            throw null;
         default:
            throw null;
      }
   }

   private PermissionWriter _native_api_67() {
      switch ((882 * 883 & 1) != 0 ? -719523021 : -376832259) {
         case -719523021:
            throw null;
         case -376832259:
            return this.permissions;
         default:
            throw null;
      }
   }

   private BindingBook _native_api_68() {
      switch ((1252 * 1253 & 1) != 0 ? -728467526 : -1914792650) {
         case -1914792650:
            return this.bindings;
         case -728467526:
            throw null;
         default:
            throw null;
      }
   }

   private ThemePlaceholders _native_api_69() {
      switch ((7598 * 7599 & 1) != 0 ? -1153119435 : 2139554329) {
         case -1153119435:
            throw null;
         case 2139554329:
            return this.themes;
         default:
            throw null;
      }
   }

   private boolean _native_api_70() {
      switch ((2465 * 2466 & 1) != 0 ? 808059268 : 1744543479) {
         case 808059268:
            throw null;
         case 1744543479:
            return this.integrationsStarted;
         default:
            throw null;
      }
   }

   private TravelMenus _native_api_71() {
      switch ((7290 * 7291 & 1) != 0 ? -962359279 : 267612842) {
         case -962359279:
            throw null;
         case 267612842:
            return this.travel;
         default:
            throw null;
      }
   }

   private void _native_api_72() {
      switch ((4838 * 4839 & 1) != 0 ? 195045483 : -1690427899) {
         case -1690427899:
            _jvm_bridge_157(this, this.store);
            return;
         case 195045483:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_73() {
      switch ((1304 * 1305 & 1) != 0 ? 636127650 : 1908564040) {
         case 636127650:
            throw null;
         case 1908564040:
            _jvm_bridge_159(this, _jvm_bridge_158(this.hooks));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_74() {
      switch ((7206 * 7207 & 1) != 0 ? -1974031291 : -350497084) {
         case -1974031291:
            throw null;
         case -350497084:
            switch (this.guis != null ? -1796300544 : -1825618485) {
               case -1796300544:
                  _jvm_bridge_161(this, _jvm_bridge_160(this.guis));
               case -1825618485:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_75() {
      switch ((4952 * 4953 & 1) != 0 ? -2090392572 : 1333086639) {
         case -2090392572:
            throw null;
         case 1333086639:
            _jvm_bridge_162(this, this.travel);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_76() {
      switch ((1640 * 1641 & 1) != 0 ? -417294389 : -1997713794) {
         case -1997713794:
            _jvm_bridge_164(this, _jvm_bridge_163(this.listeners));
            return;
         case -417294389:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_77() {
      switch ((5738 * 5739 & 1) != 0 ? 1057151790 : 1484597066) {
         case 1057151790:
            throw null;
         case 1484597066:
            _jvm_bridge_165(this, this.warmer);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_78() {
      switch ((6319 * 6320 & 1) != 0 ? 852240496 : 1750814808) {
         case 852240496:
            throw null;
         case 1750814808:
            Bukkit.getServicesManager().unregisterAll(this.plugin);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_79() {
      switch ((9958 * 9959 & 1) != 0 ? -692619548 : 708428369) {
         case -692619548:
            throw null;
         case 708428369:
            switch (this.api != null ? -2095297031 : 1925972311) {
               case -2095297031:
                  _jvm_bridge_166(this.api);
               case 1925972311:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static Runnable _jvm_bridge_80(Services var0) {
      return var0::reload;
   }

   private static Predicate _jvm_bridge_81(GuiRegistry var0) {
      return var0::hasResourcePack;
   }

   private static Runnable _jvm_bridge_82(Services var0) {
      return var0::reload;
   }

   private static Services.Step _jvm_bridge_83(Services var0) {
      return () -> this._native_api_79();
   }

   private static Services.Step _jvm_bridge_84(Services var0) {
      return () -> this._native_api_78();
   }

   private static Services.Step _jvm_bridge_85(Services var0) {
      return () -> this._native_api_77();
   }

   private static Services.Step _jvm_bridge_86(t.me.bruhstudio.bruhfunsettings.hook.Register var0) {
      return var0::unregisterExpansion;
   }

   private static Services.Step _jvm_bridge_87(Services var0) {
      return () -> this._native_api_76();
   }

   private static Services.Step _jvm_bridge_88(Services var0) {
      return () -> this._native_api_75();
   }

   private static Services.Step _jvm_bridge_89(Services var0) {
      return () -> this._native_api_74();
   }

   private static Services.Step _jvm_bridge_90(Services var0) {
      return () -> this._native_api_73();
   }

   private static Services.Step _jvm_bridge_91(Services var0) {
      return () -> this._native_api_72();
   }

   private static void _native_clinit_92() {
      _c_41281c = new String[23];
      _b_3213cd = new byte[23][];
      _str_chunk_0();
      _str_chunk_1();
      _sec_9d8753();
   }

   private static void _jvm_bridge_93(Plugin var0) {
      WarmupProfileMigration.apply(var0);
   }

   private static void _jvm_bridge_94() {
      Permissions.register();
   }

   private static void _jvm_bridge_95(t.me.bruhstudio.bruhfunsettings.hook.Register var0, JavaPlugin var1) {
      var0.load(var1);
   }

   private static void _jvm_bridge_96(ValueStore var0, Plugin var1, String var2, String var3) {
      var0.register(var1, var2, var3);
   }

   private static void _jvm_bridge_97(ValueStore var0, Plugin var1, String var2, String var3) {
      var0.register(var1, var2, var3);
   }

   private static PlaceholderHook _jvm_bridge_98(t.me.bruhstudio.bruhfunsettings.hook.Register var0) {
      return var0.placeholders();
   }

   private static void _jvm_bridge_99(Register var0, JavaPlugin var1, PlaceholderHook var2) {
      var0.load(var1, var2);
   }

   private static Themes _jvm_bridge_100(Register var0) {
      return var0.themes();
   }

   private static int _jvm_bridge_101(Themes var0) {
      return var0.count();
   }

   private static void _jvm_bridge_102(t.me.bruhstudio.bruhfunsettings.hook.Register var0, JavaPlugin var1, int var2) {
      var0.loadThemes(var1, var2);
   }

   private static void _jvm_bridge_103(SettingsStore var0) {
      var0.open();
   }

   private static Settings _jvm_bridge_104(Register var0) {
      return var0.settings();
   }

   private static Themes _jvm_bridge_105(Register var0) {
      return var0.themes();
   }

   private static PlayerPreferenceStore _jvm_bridge_106(t.me.bruhstudio.bruhfunsettings.hook.Register var0) {
      return var0.preferences();
   }

   private static PlaceholderHook _jvm_bridge_107(t.me.bruhstudio.bruhfunsettings.hook.Register var0) {
      return var0.placeholders();
   }

   private static Runnable _jvm_bridge_108(Services var0) {
      return _lambda_bridge_31(var0);
   }

   private static void _jvm_bridge_109(ApiService var0, Plugin var1) {
      var0.settings(var1);
   }

   private static PlayerPreferenceStore _jvm_bridge_110(t.me.bruhstudio.bruhfunsettings.hook.Register var0) {
      return var0.preferences();
   }

   private static Messages _jvm_bridge_111(Register var0) {
      return var0.messages();
   }

   private static PlaceholderHook _jvm_bridge_112(t.me.bruhstudio.bruhfunsettings.hook.Register var0) {
      return var0.placeholders();
   }

   private static void _jvm_bridge_113(
      t.me.bruhstudio.bruhfunsettings.gui.Register var0, JavaPlugin var1, DefinitionBook var2, SettingsKeeper var3, Messages var4, PlaceholderHook var5
   ) {
      var0.load(var1, var2, var3, var4, var5);
   }

   private static Settings _jvm_bridge_114(Register var0) {
      return var0.settings();
   }

   private static EssentialsHook _jvm_bridge_115(t.me.bruhstudio.bruhfunsettings.hook.Register var0) {
      return var0.essentials();
   }

   private static EventsHook _jvm_bridge_116(t.me.bruhstudio.bruhfunsettings.hook.Register var0) {
      return var0.events();
   }

   private static PlayerPreferenceStore _jvm_bridge_117(t.me.bruhstudio.bruhfunsettings.hook.Register var0) {
      return var0.preferences();
   }

   private static void _jvm_bridge_118(
      BindingBook var0, PermissionWriter var1, Settings var2, SettingsStore var3, EssentialsHook var4, EventsHook var5, PlayerPreferenceStore var6
   ) {
      BindingWiring.wire(var0, var1, var2, var3, var4, var5, var6);
   }

   private static PlayerPreferenceStore _jvm_bridge_119(t.me.bruhstudio.bruhfunsettings.hook.Register var0) {
      return var0.preferences();
   }

   private static GuiRegistry _jvm_bridge_120(t.me.bruhstudio.bruhfunsettings.gui.Register var0) {
      return var0.menus();
   }

   private static Predicate _jvm_bridge_121(GuiRegistry var0) {
      return _lambda_bridge_32(var0);
   }

   private static void _jvm_bridge_122(
      t.me.bruhstudio.bruhfunsettings.hook.Register var0,
      JavaPlugin var1,
      ThemePlaceholders var2,
      SettingsKeeper var3,
      PlayerPreferenceStore var4,
      Predicate var5
   ) {
      var0.registerExpansion(var1, var2, var3, var4, var5);
   }

   private static Settings _jvm_bridge_123(Register var0) {
      return var0.settings();
   }

   private static Messages _jvm_bridge_124(Register var0) {
      return var0.messages();
   }

   private static GuiRegistry _jvm_bridge_125(t.me.bruhstudio.bruhfunsettings.gui.Register var0) {
      return var0.menus();
   }

   private static void _jvm_bridge_126(
      t.me.bruhstudio.bruhfunsettings.listener.Register var0,
      JavaPlugin var1,
      Settings var2,
      Messages var3,
      PermissionWriter var4,
      SettingsStore var5,
      GuiRegistry var6,
      BindingBook var7
   ) {
      var0.load(var1, var2, var3, var4, var5, var6, var7);
   }

   private static SettingsScope _jvm_bridge_127(ApiService var0, Plugin var1, String var2, String var3) {
      return var0.settings(var1, var2, var3);
   }

   private static Settings _jvm_bridge_128(Register var0) {
      return var0.settings();
   }

   private static Messages _jvm_bridge_129(Register var0) {
      return var0.messages();
   }

   private static Themes _jvm_bridge_130(Register var0) {
      return var0.themes();
   }

   private static GuiRegistry _jvm_bridge_131(t.me.bruhstudio.bruhfunsettings.gui.Register var0) {
      return var0.menus();
   }

   private static PlayerPreferenceStore _jvm_bridge_132(t.me.bruhstudio.bruhfunsettings.hook.Register var0) {
      return var0.preferences();
   }

   private static Runnable _jvm_bridge_133(Services var0) {
      return _lambda_bridge_33(var0);
   }

   private static void _jvm_bridge_134(
      t.me.bruhstudio.bruhfunsettings.cmd.Register var0,
      JavaPlugin var1,
      Settings var2,
      Messages var3,
      Themes var4,
      GuiRegistry var5,
      PlayerPreferenceStore var6,
      Runnable var7
   ) {
      var0.load(var1, var2, var3, var4, var5, var6, var7);
   }

   private static Settings _jvm_bridge_135(Register var0) {
      return var0.settings();
   }

   private static WarmupSpec _jvm_bridge_136(Settings var0) {
      return var0.warmup();
   }

   private static void _jvm_bridge_137(ClassWarmer var0) {
      var0.schedule();
   }

   private static PlaceholderHook _jvm_bridge_138(t.me.bruhstudio.bruhfunsettings.hook.Register var0) {
      return var0.placeholders();
   }

   private static void _jvm_bridge_139(Register var0, JavaPlugin var1, PlaceholderHook var2) {
      var0.load(var1, var2);
   }

   private static void _jvm_bridge_140(ValueStore var0) {
      var0.load();
   }

   private static void _jvm_bridge_141(ApiService var0) {
      var0.reloadSettings();
   }

   private static PlayerPreferenceStore _jvm_bridge_142(t.me.bruhstudio.bruhfunsettings.hook.Register var0) {
      return var0.preferences();
   }

   private static Themes _jvm_bridge_143(Register var0) {
      return var0.themes();
   }

   private static int _jvm_bridge_144(Themes var0) {
      return var0.count();
   }

   private static void _jvm_bridge_145(PlayerPreferenceStore var0, int var1) {
      var0.themeCount(var1);
   }

   private static GuiRegistry _jvm_bridge_146(t.me.bruhstudio.bruhfunsettings.gui.Register var0) {
      return var0.menus();
   }

   private static void _jvm_bridge_147(GuiRegistry var0) {
      var0.reload();
   }

   private static Services.Step _jvm_bridge_148(Services var0) {
      return _lambda_bridge_34(var0);
   }

   private static Services.Step _jvm_bridge_149(Services var0) {
      return _lambda_bridge_35(var0);
   }

   private static Services.Step _jvm_bridge_150(Services var0) {
      return _lambda_bridge_36(var0);
   }

   private static Services.Step _jvm_bridge_151(t.me.bruhstudio.bruhfunsettings.hook.Register var0) {
      return _lambda_bridge_37(var0);
   }

   private static Services.Step _jvm_bridge_152(Services var0) {
      return _lambda_bridge_38(var0);
   }

   private static Services.Step _jvm_bridge_153(Services var0) {
      return _lambda_bridge_39(var0);
   }

   private static Services.Step _jvm_bridge_154(Services var0) {
      return _lambda_bridge_40(var0);
   }

   private static Services.Step _jvm_bridge_155(Services var0) {
      return _lambda_bridge_41(var0);
   }

   private static Services.Step _jvm_bridge_156(Services var0) {
      return _lambda_bridge_42(var0);
   }

   private static void _jvm_bridge_157(Services var0, AutoCloseable var1) {
      var0.close(var1);
   }

   private static PlayerPreferenceStore _jvm_bridge_158(t.me.bruhstudio.bruhfunsettings.hook.Register var0) {
      return var0.preferences();
   }

   private static void _jvm_bridge_159(Services var0, AutoCloseable var1) {
      var0.close(var1);
   }

   private static GuiRegistry _jvm_bridge_160(t.me.bruhstudio.bruhfunsettings.gui.Register var0) {
      return var0.menus();
   }

   private static void _jvm_bridge_161(Services var0, AutoCloseable var1) {
      var0.close(var1);
   }

   private static void _jvm_bridge_162(Services var0, AutoCloseable var1) {
      var0.close(var1);
   }

   private static ThemedChatListener _jvm_bridge_163(t.me.bruhstudio.bruhfunsettings.listener.Register var0) {
      return var0.chat();
   }

   private static void _jvm_bridge_164(Services var0, AutoCloseable var1) {
      var0.close(var1);
   }

   private static void _jvm_bridge_165(Services var0, AutoCloseable var1) {
      var0.close(var1);
   }

   private static void _jvm_bridge_166(ApiService var0) {
      var0.closeSettings();
   }

   @FunctionalInterface
   public interface Step {
      void run() throws Exception;
   }
}
