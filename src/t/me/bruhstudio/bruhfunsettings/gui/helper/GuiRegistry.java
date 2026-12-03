package t.me.bruhstudio.bruhfunsettings.gui.helper;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunmenu.loader.MenuConfig;
import t.me.bruhstudio.bruhfunmenu.loader.MenuLoader;
import t.me.bruhstudio.bruhfunmenu.loader.MenuSupplier;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;
import t.me.bruhstudio.bruhfunsettings.boot.PreferencesMigration;
import t.me.bruhstudio.bruhfunsettings.config.list.Messages;
import t.me.bruhstudio.bruhfunsettings.gui.list.SettingsMenu;
import t.me.bruhstudio.bruhfunsettings.hook.list.PlaceholderHook;
import t.me.bruhstudio.bruhfunsettings.setting.SettingsKeeper;
import t.me.bruhstudio.bruhfunsettings.storage.SqlFiles;

public final class GuiRegistry implements AutoCloseable {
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
   private static final List<String> DEFAULT_MENUS = List.of(
      _str_2e818d(0, 1553202940),
      _str_2e818d(1, -1029389521),
      _str_2e818d(2, 1627301181),
      _str_2e818d(3, -2043317114),
      _str_2e818d(4, 609156748),
      _str_2e818d(5, 1267126136),
      _str_2e818d(6, -371208265),
      _str_2e818d(7, 253195028),
      _str_2e818d(8, -1389809540),
      _str_2e818d(9, -748626691),
      _str_2e818d(10, 1924820498),
      _str_2e818d(11, -1863228606)
   );
   private final MenuLoader loader;
   private final DefinitionBook definitions;
   private final SettingsKeeper keeper;
   private final Messages messages;
   private final PlaceholderHook placeholders;
   private static String[] _c_131a01 = new String[18];
   private static byte[][] _b_c7546f = new byte[18][];

   public GuiRegistry(JavaPlugin var1, DefinitionBook var2, SettingsKeeper var3, Messages var4, PlaceholderHook var5) {
      copyDefaults(var1);
      PreferencesMigration.apply(var1);
      this.loader = new MenuLoader(
         new File(var1.getDataFolder(), new String(new char[]{(char)('\ue79c' ^ '\ue7db'), (char)(4681 ^ 4668), (char)(29454 ^ 29543), (char)('옲' ^ '왁')})),
         var1
      );
      this.definitions = var2;
      this.keeper = var3;
      this.messages = var4;
      this.placeholders = var5;
      this.loader
         .codecRegistry()
         .register(
            new String(
               new char[]{
                  (char)('\udf2b' ^ '\udf49'),
                  (char)(11015 ^ 11125),
                  (char)(10288 ^ 10309),
                  (char)('틴' ^ '튜'),
                  (char)(18308 ^ 18402),
                  (char)(15881 ^ 15996),
                  (char)(19628 ^ 19650),
                  (char)(10129 ^ 10210),
                  (char)('\udaae' ^ '\udacb'),
                  (char)('ꫤ' ^ 'ꪐ'),
                  (char)(30528 ^ 30516),
                  (char)('\ue607' ^ '\ue66e'),
                  (char)(26235 ^ 26133),
                  (char)('\uebd2' ^ '\uebb5'),
                  (char)(27216 ^ 27171),
                  (char)('讑' ^ '讫'),
                  (char)(6822 ^ 6869),
                  (char)('袮' ^ '裋'),
                  (char)(12609 ^ 12597),
                  (char)('꺢' ^ '껖'),
                  (char)(17635 ^ 17546),
                  (char)(27526 ^ 27624),
                  (char)(31521 ^ 31558),
                  (char)('覚' ^ '觩')
               }
            ),
            _lambda_bridge_11(this)
         );
   }

   public void enable() {
      this._native_api_19();
   }

   public void reload() {
      this._native_api_20();
   }

   public boolean open(Player var1, String var2) {
      return this._native_api_21(var1, var2);
   }

   public boolean hasResourcePack(Player var1) {
      return this._native_api_22(var1);
   }

   @Nullable
   public Integer settingValue(Player var1, String var2) {
      return this._native_api_23(var1, var2);
   }

   @Override
   public void close() {
      this._native_api_24();
   }

   private SettingsMenu menu(MenuConfig var1, Player var2, @Nullable Menu var3) {
      return this._native_api_25(var1, var2, var3);
   }

   private static void copyDefaults(JavaPlugin var0) {
      _native_api_26(var0);
   }

   static {
      _str_chunk_0();
      _str_chunk_1();
      _sec_a596fa();
   }

   private static MenuSupplier _lambda_bridge_11(GuiRegistry var0) {
      return _jvm_bridge_28(var0);
   }

   private static void _sec_a596fa() {
   }

   private static List _f_3da349() {
      return DEFAULT_MENUS;
   }

   private static String _str_2e818d(int var0, int var1) {
      String var2 = _c_131a01[var0];
      switch (var2 != null ? -980013318 : 366522867) {
         case -980013318:
            return var2;
         case 366522867:
            byte[] var3 = _b_c7546f[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               108,
               38,
               -74,
               -106,
               -19,
               -100,
               115,
               17,
               -67,
               96,
               -9,
               -53,
               -75,
               -128,
               0,
               90,
               -79,
               26,
               -108,
               124,
               -27,
               -80,
               114,
               -85,
               20,
               5,
               -8,
               21,
               -10,
               -29,
               124,
               117
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -491920314 : 1018252591) {
                  case -491920314:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1390476754) {
                        case 1390476754:
                           continue;
                        default:
                           throw null;
                     }
                  case 1018252591:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_131a01[var0] = var7;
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
      _b_c7546f[0] = new byte[]{-41, -83, 76, -71, 62, 12, -113, 96, 51, -18, 75, -61, 33, 27, -2, 99, 14, -117, 107, 79, 107, 61, -49, -114, -123, -105};
      _b_c7546f[1] = new byte[]{4, -112, 123, 39, -19, 45, -89, -4, -47, -53, 50, 125, -76, 58, -55, -12};
      _b_c7546f[2] = new byte[]{22, -10, 33, -123, -1, 75, -3, 94, -61, -83, 104, -33, -70, 11, -121, 87, -32};
      _b_c7546f[3] = new byte[]{-83, 39, -22, 99, 68, -102, 54, -72, 120, 124, -93, 57, 0, -38, 76, -79, 91};
      _b_c7546f[4] = new byte[]{-89, -83, -111, -63, 78, 16, 77, 26, 125, -15, -42, -101, 23, 7, 35, 18};
      _b_c7546f[5] = new byte[]{83, -100, 89, -82, -70, 33, -123, 117, -119, -64, 30, -12, -1, 97, -1, 124, -91};
      _b_c7546f[6] = new byte[]{-100, -100, 0, 12, 117, 33, -36, -41, 89, -64, 75, 75, 99, 35, -15, -54, 107, -71};
      _b_c7546f[7] = new byte[]{63, 32, -56, -22, -42, -99, 20, 49, -6, 124, -125, -83, -64, -97, 37, 123, -36, 4, -17};
      _b_c7546f[8] = new byte[]{87, 99, -10, 72, -66, -34, 42, -109, -110, 63, -85, 8, -83, -98, 80, -102, -95};
      _b_c7546f[9] = new byte[]{-42, -113, -65, 54, 63, 50, 99, -19, 20, -44, -14, 117, 45, 114, 25, -28, 32};
      _b_c7546f[10] = new byte[]{57, 61, 101, -105, -48, -128, -71, 76, -5, 103, 32, -36, -119, -105, -41, 68};
      _b_c7546f[11] = new byte[]{105, 48, 46, 117, -128, -115, -14, -82, -87, 106, 117, 46, -106, -113, -33, -77, -98, 21};
      _b_c7546f[12] = new byte[]{-77, 45, -38, -59, 113, -126, 20, 78, 45, 48, -106, -103, 48, -102};
      _b_c7546f[13] = new byte[]{-31, -107, -128, -85, 120, 43, 17, 44, 48, -58, -48, -8, 36, 59, 54, 119, 114, -82, -73, 65, 106, 23, 66, -102};
      _b_c7546f[14] = new byte[]{-39, -60, 88, 24, 27, 108, -117, -99, 85};
   }

   private static void _str_chunk_1() {
      _b_c7546f[15] = new byte[]{75, -87, 1, -22, -123, 30, -57};
      _b_c7546f[16] = new byte[]{104, -39, 48, 72, -3};
      _b_c7546f[17] = new byte[]{-24, 67, -1, 35, 105, -8};
   }

   private void _native_api_19() {
      switch ((3952 * 3953 & 1) != 0 ? -1773373547 : 268731130) {
         case -1773373547:
            throw null;
         case 268731130:
            _jvm_bridge_29(this.definitions);
            _jvm_bridge_30(this.loader);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_20() {
      switch ((957 * 958 & 1) != 0 ? 788822019 : -1997472325) {
         case -1997472325:
            _jvm_bridge_31(this.definitions);
            _jvm_bridge_32(this.loader);
            return;
         case 788822019:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_21(Player var1, String var2) {
      switch ((6388 * 6389 & 1) != 0 ? 1816765238 : 924645462) {
         case 924645462:
            Menu var3 = _jvm_bridge_33(this.loader, var2, var1, null);
            switch (var3 == null ? -414516832 : -571597011) {
               case -571597011:
                  var3.open();
                  return (((212772923 ^ -212772922) + ((212772923 & -212772922) << 1)) != 0);
               case -414516832:
                  return ((-34968711 + 34968711) != 0);
               default:
                  throw null;
            }
         case 1816765238:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_22(Player var1) {
      switch ((9192 * 9193 & 1) != 0 ? -1298768309 : -1088262545) {
         case -1298768309:
            throw null;
         case -1088262545:
            return _jvm_bridge_34(this.loader, var1);
         default:
            throw null;
      }
   }

   private Integer _native_api_23(Player var1, String var2) {
      switch ((9396 * 9397 & 1) != 0 ? 1739856913 : 1535533500) {
         case 1535533500:
            return _jvm_bridge_35(this.keeper, var1, var2);
         case 1739856913:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_24() {
      switch ((1027 * 1028 & 1) != 0 ? -1286540364 : -384274454) {
         case -1286540364:
            throw null;
         case -384274454:
            _jvm_bridge_36(this.loader);
            return;
         default:
            throw null;
      }
   }

   private SettingsMenu _native_api_25(MenuConfig var1, Player var2, Menu var3) {
      switch ((1937 * 1938 & 1) != 0 ? 767172118 : -273112209) {
         case -273112209:
            List var4 = _jvm_bridge_39(this.definitions, _jvm_bridge_37(var1), _jvm_bridge_38(this.loader, var2));
            return new SettingsMenu(var1, var2, var3, this.keeper, this.messages, var4, this.placeholders);
         case 767172118:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_26(JavaPlugin var0) {
      switch ((8394 * 8395 & 1) != 0 ? -859933752 : -2134585868) {
         case -2134585868:
            Iterator var1 = _jvm_bridge_40().iterator();

            while (true) {
               switch (var1.hasNext() ? -510013949 : -1213744373) {
                  case -1213744373:
                     return;
                  case -510013949:
                     String var2 = (String)var1.next();
                     File var3 = new File(var0.getDataFolder(), var2);
                     switch (!_jvm_bridge_41(var3) ? 462945844 : -371743980) {
                        case 462945844:
                           File var4 = var3.getParentFile();
                           label48:
                           switch (var4 != null ? 2029118130 : 1128588512) {
                              case 2029118130:
                                 var4.mkdirs();
                              case 1128588512:
                                 switch (var0.getResource(var2) == null ? 623663565 : -417256293) {
                                    case -417256293:
                                       var0.saveResource(var2, ((-1294326097 ^ -1294326097) != 0));
                                       break label48;
                                    case 623663565:
                                       String var5 = var2.toLowerCase();
                                       throw new IllegalStateException(
                                          new String(
                                                new char[]{
                                                   (char)('\uecc8' ^ '\ue888'),
                                                   (char)('쮤' ^ '쾑'),
                                                   (char)(6511 ^ 7470),
                                                   (char)('\uece1' ^ '\ue8a2'),
                                                   (char)('\ue35c' ^ '\ue71c'),
                                                   (char)('ꡄ' ^ '갅'),
                                                   (char)('\ue61e' ^ '\ue63e')
                                                }
                                             )
                                             + var5
                                             + new String(
                                                new char[]{
                                                   (char)('\ue233' ^ '\ue213'),
                                                   (char)('蚺' ^ '芄'),
                                                   (char)('臻' ^ '薹'),
                                                   (char)('舘' ^ '虙'),
                                                   (char)('ퟞ' ^ '펝'),
                                                   (char)('티' ^ '횲'),
                                                   (char)(17377 ^ 18336),
                                                   (char)(16048 ^ 15090),
                                                   (char)('\ue1a0' ^ '\ue592'),
                                                   (char)(13636 ^ 12551),
                                                   (char)('\uee29' ^ '\uea1c'),
                                                   (char)(19067 ^ 20025),
                                                   (char)('혨' ^ '혈'),
                                                   (char)(5859 ^ 4817),
                                                   (char)('쑥' ^ '쑅'),
                                                   (char)(13799 ^ 13709),
                                                   (char)(28262 ^ 28167),
                                                   (char)('蠀' ^ '衲')
                                                }
                                             )
                                       );
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        case -371743980:
                           switch (1906136787) {
                              case 1906136787:
                                 continue;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case -859933752:
            throw null;
         default:
            throw null;
      }
   }

   private Menu _native_api_27(MenuConfig var1, Player var2, Menu var3) {
      switch ((11 * 12 & 1) != 0 ? 1079636029 : -1794663485) {
         case -1794663485:
            return _jvm_bridge_42(this, var1, var2, var3);
         case 1079636029:
            throw null;
         default:
            throw null;
      }
   }

   private static MenuSupplier _jvm_bridge_28(GuiRegistry var0) {
      return (var1, var2, var3) -> this._native_api_27(var1, var2, var3);
   }

   private static void _jvm_bridge_29(DefinitionBook var0) {
      var0.scan();
   }

   private static void _jvm_bridge_30(MenuLoader var0) {
      var0.enable();
   }

   private static void _jvm_bridge_31(DefinitionBook var0) {
      var0.scan();
   }

   private static void _jvm_bridge_32(MenuLoader var0) {
      var0.reload();
   }

   private static Menu _jvm_bridge_33(MenuLoader var0, String var1, Player var2, Menu var3) {
      return var0.create(var1, var2, var3);
   }

   private static boolean _jvm_bridge_34(MenuLoader var0, Player var1) {
      return var0.hasResourcePack(var1);
   }

   private static Integer _jvm_bridge_35(SettingsKeeper var0, Player var1, String var2) {
      return var0.value(var1, var2);
   }

   private static void _jvm_bridge_36(MenuLoader var0) {
      var0.disable();
   }

   private static NamespacedKey _jvm_bridge_37(MenuConfig var0) {
      return var0.id();
   }

   private static boolean _jvm_bridge_38(MenuLoader var0, Player var1) {
      return var0.hasResourcePack(var1);
   }

   private static List _jvm_bridge_39(DefinitionBook var0, NamespacedKey var1, boolean var2) {
      return var0.definitions(var1, var2);
   }

   private static List _jvm_bridge_40() {
      return _f_3da349();
   }

   private static boolean _jvm_bridge_41(File var0) {
      return SqlFiles.isFile(var0);
   }

   private static SettingsMenu _jvm_bridge_42(GuiRegistry var0, MenuConfig var1, Player var2, Menu var3) {
      return var0.menu(var1, var2, var3);
   }
}
