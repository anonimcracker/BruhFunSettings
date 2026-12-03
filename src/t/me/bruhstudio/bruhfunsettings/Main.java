package t.me.bruhstudio.bruhfunsettings;

import java.nio.charset.StandardCharsets;
import java.util.function.BiConsumer;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.java.JavaPlugin;
import t.me.bruhstudio.bruhfunsettings.boot.IntegrationStartup;
import t.me.bruhstudio.bruhfunsettings.boot.Services;
import t.me.bruhstudio.bruhfunsettings.config.api.BoostedConfiguration;
import t.me.bruhstudio.bruhfunsettings.config.api.ConfigApi;
import t.me.bruhstudio.bruhfunsettings.config.bridge.PluginConfig;
import t.me.bruhstudio.bruhfunsettings.config.helper.ConfigException;
import t.me.bruhstudio.bruhfunsettings.storage.SqlSettings;
import t.me.bruhstudio.bruhfunsettings.storage.SqlStorage;

public final class Main extends JavaPlugin {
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
   private PluginConfig commonPluginConfig;
   private Services services;
   private static String[] _c_d00f51;
   private static byte[][] _b_a32b35;

   private synchronized PluginConfig commonPluginConfig() {
      return this._native_api_19();
   }

   public FileConfiguration getConfig() {
      return this._native_api_20();
   }

   public void reloadConfig() {
      this._native_api_21();
   }

   public void saveConfig() {
      this._native_api_22();
   }

   public void saveDefaultConfig() {
      this._native_api_23();
   }

   public void onEnable() {
      t.me.bruhstudio.bruhfunsettings.config.ResourceBootstrap.init(this);
      this._native_api_24();
   }

   public void onDisable() {
      this._native_api_25();
   }

   private void shutdownStep(String var1, Services.Step var2) {
      this._native_api_26(var1, var2);
   }

   public void onLoad() {
      this._native_api_27();
   }

   private static BiConsumer _lambda_bridge_11(Main var0) {
      return _jvm_bridge_29(var0);
   }

   private static Services.Step _lambda_bridge_12(Main var0) {
      return _jvm_bridge_30(var0);
   }

   private static void _sec_2c08b8() {
   }

   static {
      _native_clinit_31();
   }

   private static String _str_16d249(int var0, int var1) {
      String var2 = _c_d00f51[var0];
      switch (var2 != null ? -1986679679 : 411573455) {
         case -1986679679:
            return var2;
         case 411573455:
            byte[] var3 = _b_a32b35[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               90,
               -11,
               47,
               93,
               -106,
               96,
               -62,
               -9,
               -25,
               66,
               -100,
               -114,
               -50,
               80,
               66,
               4,
               118,
               20,
               -25,
               -29,
               -48,
               -44,
               102,
               100,
               -71,
               -39,
               -67,
               38,
               124,
               -21,
               -22,
               66
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -909029542 : 1418696038) {
                  case -909029542:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (2027550727) {
                        case 2027550727:
                           continue;
                        default:
                           throw null;
                     }
                  case 1418696038:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_d00f51[var0] = var7;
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
      _b_a32b35[0] = new byte[]{
         -54,
         46,
         -45,
         -115,
         6,
         -67,
         63,
         30,
         119,
         -99,
         97,
         102,
         -82,
         -27,
         -43,
         -116,
         -120,
         -95,
         119,
         106,
         20,
         97,
         -13,
         -20,
         74,
         109,
         19,
         -81,
         -68,
         94,
         119,
         -53,
         -100,
         64,
         -70,
         -43,
         110,
         63,
         -49
      };
      _b_a32b35[1] = new byte[]{
         13, -8, -30, 19, -63, 107, 14, -128, -80, 75, 80, -8, 105, 51, -23, 18, 65, 119, 68, -12, -44, -74, -5, 114, -124, -70, 17, -38, -37
      };
      _b_a32b35[2] = new byte[]{-28, -83, 11, 92, 107, 45, -19, -6, 22, 65, -75, -114, 42, 25};
      _b_a32b35[3] = new byte[]{56, 115, -47, -74, -20, -30, 104, 28, -123, -47, 115, 107, -80, -34, -68, -1, 90, -107, 12, 8, -80, 70, -98, -125};
      _b_a32b35[4] = new byte[]{-89, -49, -81, 8, 40, 72, 84, -96, 71};
      _b_a32b35[5] = new byte[]{8, -20, 113, 119, -117, 116, -97};
      _b_a32b35[6] = new byte[]{-38, 85, 44, -47, 2};
      _b_a32b35[7] = new byte[]{73, 91, -13, 62, -123, -49};
   }

   private PluginConfig _native_api_19() {
      switch ((4101 * 4102 & 1) != 0 ? 245398650 : 1410122570) {
         case 245398650:
            throw null;
         case 1410122570:
            switch (this.commonPluginConfig == null ? 1010218912 : -95992337) {
               case 1010218912:
                  this.commonPluginConfig = new PluginConfig(this);
               case -95992337:
                  return this.commonPluginConfig;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private FileConfiguration _native_api_20() {
      switch ((3587 * 3588 & 1) != 0 ? -1721789115 : 1045144183) {
         case -1721789115:
            throw null;
         case 1045144183:
            return _jvm_bridge_33(_jvm_bridge_32(this));
         default:
            throw null;
      }
   }

   private void _native_api_21() {
      switch ((9198 * 9199 & 1) != 0 ? 37724530 : 2067739680) {
         case 37724530:
            throw null;
         case 2067739680:
            _jvm_bridge_35(_jvm_bridge_34(this));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_22() {
      switch ((9555 * 9556 & 1) != 0 ? 1223117141 : 1649661685) {
         case 1223117141:
            throw null;
         case 1649661685:
            _jvm_bridge_37(_jvm_bridge_36(this));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_23() {
      switch ((6 * 7 & 1) != 0 ? -629120029 : -882850880) {
         case -882850880:
            _jvm_bridge_39(_jvm_bridge_38(this));
            return;
         case -629120029:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_24() {
      if ((9025 * 9026 & 1) != 0) {
         throw null;
      } else {
         _jvm_bridge_40();
         this.services = new Services(this);

         try {
            _jvm_bridge_41(this.services);
            if (Bukkit.getPluginManager()
                  .isPluginEnabled(
                     new String(
                        new char[]{
                           (char)('\uec20' ^ '\uec62'),
                           (char)('뢙' ^ '룫'),
                           (char)(13055 ^ 12938),
                           (char)(25098 ^ 25186),
                           (char)(26481 ^ 26423),
                           (char)('隂' ^ '雷'),
                           (char)('툢' ^ '퉌'),
                           (char)('ꑈ' ^ 'ꐅ'),
                           (char)(30112 ^ 30149),
                           (char)('\udfce' ^ '\udfa0'),
                           (char)('궥' ^ '귐')
                        }
                     )
                  )
               && Bukkit.getPluginManager()
                  .isPluginEnabled(
                     new String(
                        new char[]{
                           (char)('뒪' ^ '듺'),
                           (char)(23497 ^ 23461),
                           (char)('鏤' ^ '鎅'),
                           (char)(13673 ^ 13578),
                           (char)(16975 ^ 16938),
                           (char)(4689 ^ 4665),
                           (char)(14851 ^ 14956),
                           (char)('\ue382' ^ '\ue3ee'),
                           (char)('\ue8ff' ^ '\ue89b'),
                           (char)(18098 ^ 18135),
                           (char)('퉲' ^ '툀'),
                           (char)('륐' ^ '뤑'),
                           (char)(22495 ^ 22415),
                           (char)(15267 ^ 15338)
                        }
                     )
                  )) {
               _jvm_bridge_42(this.services);
            } else {
               Bukkit.getPluginManager().registerEvents(new IntegrationStartup(this, this.services), this);
            }
         } catch (ConfigException var3) {
            Logger var6 = _jvm_bridge_43(this);
            String var5 = _jvm_bridge_44(var3);
            var6.severe(_str_16d249(0, 1479370048) + var5);
            Bukkit.getPluginManager().disablePlugin(this);
         } catch (RuntimeException var4) {
            Logger var10000 = _jvm_bridge_45(this);
            Level var10001 = Level.SEVERE;
            String var2 = String.valueOf(var4);
            var10000.log(var10001, _str_16d249(1, -971197561) + var2, (Throwable)var4);
            Bukkit.getPluginManager().disablePlugin(this);
         }
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void _native_api_25() {
      if ((865 * 866 & 1) != 0) {
         throw null;
      } else {
         boolean var3 = false /* VF: Semaphore variable */;

         try {
            var3 = true;
            if (this.services != null) {
               _jvm_bridge_47(this.services, _jvm_bridge_46(this));
               _jvm_bridge_49(
                  this,
                  new String(
                     new char[]{
                        (char)(8557 ^ 9516),
                        (char)(17420 ^ 16439),
                        (char)(27426 ^ 28513),
                        (char)(6046 ^ 5078),
                        (char)('줦' ^ '촖'),
                        (char)('꒨' ^ 'ꃪ'),
                        (char)('\ue1ad' ^ '\ue598'),
                        (char)(15997 ^ 14918),
                        (char)('\udf59' ^ '\udb61')
                     }
                  ),
                  _jvm_bridge_48(this)
               );
               var3 = false;
            } else {
               var3 = false;
            }
         } finally {
            if (var3) {
               _jvm_bridge_51();
            }
         }

         _jvm_bridge_50();
      }
   }

   private void _native_api_26(String var1, Services.Step var2) {
      if ((4113 * 4114 & 1) != 0) {
         throw null;
      } else {
         try {
            var2.run();
         } catch (Exception var6) {
            Logger var10000 = _jvm_bridge_52(this);
            String var5 = String.valueOf(var6);
            var10000.warning(
               new String(
                     new char[]{
                        (char)(16368 ^ 15298),
                        (char)(30431 ^ 29332),
                        (char)('轱' ^ '譋'),
                        (char)(12486 ^ 13565),
                        (char)(16916 ^ 18010),
                        (char)(10568 ^ 11535),
                        (char)(8946 ^ 9927),
                        (char)('闋' ^ '釶'),
                        (char)('\uedcd' ^ '\ue9f5'),
                        (char)(24393 ^ 23420),
                        (char)(8649 ^ 8681),
                        (char)('ꊔ' ^ 'ꊼ')
                     }
                  )
                  + var1
                  + new String(new char[]{(char)('맭' ^ '맄'), (char)('컸' ^ '컂'), (char)('鱕' ^ '鱵')})
                  + var5
            );
         }
      }
   }

   private void _native_api_27() {
      switch ((111 * 112 & 1) != 0 ? 1958260109 : -1201799990) {
         case -1201799990:
            super.onLoad();
            _jvm_bridge_53();
            return;
         case 1958260109:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_28() {
      switch ((8273 * 8274 & 1) != 0 ? -1522971574 : 667570025) {
         case -1522971574:
            throw null;
         case 667570025:
            HandlerList.unregisterAll(this);
            return;
         default:
            throw null;
      }
   }

   private static BiConsumer _jvm_bridge_29(Main var0) {
      return var0::shutdownStep;
   }

   private static Services.Step _jvm_bridge_30(Main var0) {
      return () -> this._native_api_28();
   }

   private static void _native_clinit_31() {
      _c_d00f51 = new String[8];
      _b_a32b35 = new byte[8][];
      _str_chunk_0();
      _sec_2c08b8();
   }

   private static PluginConfig _jvm_bridge_32(Main var0) {
      return var0.commonPluginConfig();
   }

   private static FileConfiguration _jvm_bridge_33(PluginConfig var0) {
      return var0.getConfig();
   }

   private static PluginConfig _jvm_bridge_34(Main var0) {
      return var0.commonPluginConfig();
   }

   private static void _jvm_bridge_35(PluginConfig var0) {
      var0.reloadConfig();
   }

   private static PluginConfig _jvm_bridge_36(Main var0) {
      return var0.commonPluginConfig();
   }

   private static void _jvm_bridge_37(PluginConfig var0) {
      var0.saveConfig();
   }

   private static PluginConfig _jvm_bridge_38(Main var0) {
      return var0.commonPluginConfig();
   }

   private static void _jvm_bridge_39(PluginConfig var0) {
      var0.saveDefaultConfig();
   }

   private static SqlSettings _jvm_bridge_40() {
      return SqlStorage.settings();
   }

   private static void _jvm_bridge_41(Services var0) {
      var0.start();
   }

   private static void _jvm_bridge_42(Services var0) {
      var0.startIntegrations();
   }

   private static Logger _jvm_bridge_43(Main var0) {
      return var0.getLogger();
   }

   private static String _jvm_bridge_44(ConfigException var0) {
      return var0.getMessage();
   }

   private static Logger _jvm_bridge_45(Main var0) {
      return var0.getLogger();
   }

   private static BiConsumer _jvm_bridge_46(Main var0) {
      return _lambda_bridge_11(var0);
   }

   private static void _jvm_bridge_47(Services var0, BiConsumer var1) {
      var0.stop(var1);
   }

   private static Services.Step _jvm_bridge_48(Main var0) {
      return _lambda_bridge_12(var0);
   }

   private static void _jvm_bridge_49(Main var0, String var1, Services.Step var2) {
      var0.shutdownStep(var1, var2);
   }

   private static void _jvm_bridge_50() {
      SqlStorage.close();
   }

   private static void _jvm_bridge_51() {
      SqlStorage.close();
   }

   private static Logger _jvm_bridge_52(Main var0) {
      return var0.getLogger();
   }

   private static BoostedConfiguration _jvm_bridge_53() {
      return ConfigApi.createConfiguration();
   }
}
