package t.me.bruhstudio.bruhfunsettings.setting.config;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import t.me.bruhstudio.bruhfunsettings.api.ReloadNotifications;
import t.me.bruhstudio.bruhfunsettings.api.SettingsScope;

public final class SettingsRegistry {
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
   private final Plugin provider;
   private final SettingsRegistry.Renderer renderer;
   private final Map<String, SettingsDocument> documents = new LinkedHashMap<>();
   private final Map<String, String> scopes = new LinkedHashMap<>();
   private static String[] _c_79a8e8;
   private static byte[][] _b_9fa7b0;

   public SettingsRegistry(Plugin var1, SettingsRegistry.Renderer var2) {
      this.provider = var1;
      this.renderer = var2;
   }

   public synchronized SettingsScope register(Plugin var1, String var2, String var3) {
      return this._native_api_15(var1, var2, var3);
   }

   public synchronized SettingsScope register(Plugin var1, String var2, String var3, File var4) {
      return this._native_api_16(var1, var2, var3, var4);
   }

   public synchronized void reload() {
      this._native_api_17();
   }

   private void notifyBatch(List<SettingsDocument> var1) {
      this._native_api_18(var1);
   }

   public synchronized void clear() {
      this._native_api_19();
   }

   private static BiConsumer _lambda_bridge_6() {
      return _jvm_bridge_20();
   }

   private static BiConsumer _lambda_bridge_7() {
      return _jvm_bridge_21();
   }

   private static Consumer _lambda_bridge_8() {
      return _jvm_bridge_22();
   }

   private static Consumer _lambda_bridge_9() {
      return _jvm_bridge_23();
   }

   private static void _sec_69d1fb() {
   }

   static {
      _native_clinit_24();
   }

   private static String _str_a52540(int var0, int var1) {
      String var2 = _c_79a8e8[var0];
      switch (var2 != null ? 477600253 : 1688416815) {
         case 477600253:
            return var2;
         case 1688416815:
            byte[] var3 = _b_9fa7b0[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               114,
               51,
               -71,
               -89,
               -21,
               -105,
               79,
               34,
               100,
               -94,
               40,
               -1,
               103,
               92,
               -107,
               21,
               54,
               119,
               92,
               -62,
               42,
               51,
               -111,
               -15,
               88,
               15,
               -63,
               22,
               37,
               33,
               73,
               -116
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -2057365946 : -576264077) {
                  case -2057365946:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1352974560) {
                        case -1352974560:
                           continue;
                        default:
                           throw null;
                     }
                  case -576264077:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_79a8e8[var0] = var7;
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
      _b_9fa7b0[0] = new byte[]{14};
      _b_9fa7b0[1] = new byte[]{
         -60,
         -58,
         -106,
         -41,
         92,
         85,
         96,
         86,
         -45,
         98,
         7,
         -124,
         32,
         -7,
         -41,
         5,
         -31,
         -45,
         34,
         -45,
         -49,
         -105,
         -18,
         -31,
         -127,
         -86,
         -117,
         6,
         -8,
         116,
         103,
         -49,
         -59,
         -16,
         -106,
         -46,
         -84,
         50,
         7,
         50,
         -77,
         7,
         106,
         -18,
         -113,
         -8,
         -24,
         -17,
         113
      };
      _b_9fa7b0[2] = new byte[]{-89, 108, 121, -96, 125, -35, -124, 41, -2, -90, -27, -7, -24, 18};
      _b_9fa7b0[3] = new byte[]{104, 12, -93, 74, -23, -84, 1, -49, 126, -120, 35, 28, 97, 107, -113, -24, 98, 79, 83, 47, 50, 24, -115, 16};
      _b_9fa7b0[4] = new byte[]{16, -24, -35, -12, -54, 94, 61, 115, 91};
      _b_9fa7b0[5] = new byte[]{34, -38, 0, -117, -12, 115, -11};
      _b_9fa7b0[6] = new byte[]{42, -84, 94, 45, -89};
      _b_9fa7b0[7] = new byte[]{-86, -83, -127, -62, 51, 8};
   }

   private SettingsScope _native_api_15(Plugin var1, String var2, String var3) {
      switch ((6210 * 6211 & 1) != 0 ? 209374785 : 1755988516) {
         case 209374785:
            throw null;
         case 1755988516:
            return _jvm_bridge_25(this, var1, var2, var3, null);
         default:
            throw null;
      }
   }

   private SettingsScope _native_api_16(Plugin var1, String var2, String var3, File var4) {
      switch ((5323 * 5324 & 1) != 0 ? 108654877 : 1069142568) {
         case 108654877:
            throw null;
         case 1069142568:
            switch (var1 != null ? -1828602206 : -1727043649) {
               case -1828602206:
                  switch (var3 != null ? 126798362 : -823528491) {
                     case -823528491:
                        break;
                     case 126798362:
                        switch (var3.isBlank() ? 546051464 : -2080722396) {
                           case -2080722396:
                              String var9 = var1.getName();
                              String var5 = var9 + _str_a52540(0, 1590219347) + var3;
                              String var6 = this.scopes.get(var5);
                              switch (var6 != null ? 414173133 : -2136474066) {
                                 case 414173133:
                                    switch (!var6.equals(var2) ? -72548249 : -715359466) {
                                       case -715359466:
                                          break;
                                       case -72548249:
                                          throw new IllegalArgumentException(_str_a52540(1, -1057000089) + var5);
                                       default:
                                          throw null;
                                    }
                                 case -2136474066:
                                    SettingsDocument var8;
                                    var9 = var1.getName();
                                    String var7 = var9 + _str_a52540(0, 1590219347) + var2;
                                    var8 = this.documents.get(var7);
                                    label69:
                                    switch (var8 != null ? 173137353 : 1579563552) {
                                       case 173137353:
                                          switch (_jvm_bridge_26(var8) != var1 ? 817010677 : -1362576745) {
                                             case -1362576745:
                                                break label69;
                                             case 817010677:
                                                break;
                                             default:
                                                throw null;
                                          }
                                       case 1579563552:
                                          var8 = new SettingsDocument(this.provider, var1, var2, var4);
                                          _jvm_bridge_27(var8);
                                          this.documents.put(var7, var8);
                                          break;
                                       default:
                                          throw null;
                                    }

                                    this.scopes.put(var5, var2);
                                    return new DocumentScope(var8, "", this.renderer);
                                 default:
                                    throw null;
                              }
                           case 546051464:
                              throw new IllegalArgumentException(
                                 new String(
                                    new char[]{
                                       (char)(5402 ^ 4391),
                                       (char)(29800 ^ 28765),
                                       (char)(28507 ^ 28539),
                                       (char)('\uec2c' ^ '\ue86f'),
                                       (char)('\ue6f0' ^ '\ue2ca'),
                                       (char)(17641 ^ 16601),
                                       (char)(32063 ^ 30984),
                                       (char)('쑋' ^ '쁻'),
                                       (char)('膼' ^ '薁'),
                                       (char)('첷' ^ '첗'),
                                       (char)(28021 ^ 26951),
                                       (char)('\uea49' ^ '\uee72'),
                                       (char)('ꂲ' ^ 'ꒂ'),
                                       (char)(7864 ^ 6796),
                                       (char)(25560 ^ 26605),
                                       (char)('풕' ^ '킮'),
                                       (char)('낻' ^ '뒎'),
                                       (char)('觥' ^ '趣'),
                                       (char)(29508 ^ 29540),
                                       (char)(32611 ^ 31579),
                                       (char)('ꮚ' ^ '꾡'),
                                       (char)(28837 ^ 29853),
                                       (char)(10401 ^ 10369),
                                       (char)('땟' ^ '넟'),
                                       (char)('캣' ^ '쪓'),
                                       (char)(16547 ^ 17556),
                                       (char)(28223 ^ 27147),
                                       (char)(14525 ^ 15496),
                                       (char)('腶' ^ '蕍'),
                                       (char)('釟' ^ '釿'),
                                       (char)('蛾' ^ '苃'),
                                       (char)(32538 ^ 31530),
                                       (char)('詅' ^ '踄'),
                                       (char)('쐓' ^ '쁑'),
                                       (char)('覾' ^ '跾'),
                                       (char)(22236 ^ 21218),
                                       (char)('슘' ^ '욭'),
                                       (char)(14702 ^ 15700)
                                    }
                                 )
                              );
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case -1727043649:
                  throw new IllegalArgumentException(
                     new String(
                        new char[]{
                           (char)(5402 ^ 4391),
                           (char)(29800 ^ 28765),
                           (char)(28507 ^ 28539),
                           (char)('\uec2c' ^ '\ue86f'),
                           (char)('\ue6f0' ^ '\ue2ca'),
                           (char)(17641 ^ 16601),
                           (char)(32063 ^ 30984),
                           (char)('쑋' ^ '쁻'),
                           (char)('膼' ^ '薁'),
                           (char)('첷' ^ '첗'),
                           (char)(28021 ^ 26951),
                           (char)('\uea49' ^ '\uee72'),
                           (char)('ꂲ' ^ 'ꒂ'),
                           (char)(7864 ^ 6796),
                           (char)(25560 ^ 26605),
                           (char)('풕' ^ '킮'),
                           (char)('낻' ^ '뒎'),
                           (char)('觥' ^ '趣'),
                           (char)(29508 ^ 29540),
                           (char)(32611 ^ 31579),
                           (char)('ꮚ' ^ '꾡'),
                           (char)(28837 ^ 29853),
                           (char)(10401 ^ 10369),
                           (char)('땟' ^ '넟'),
                           (char)('캣' ^ '쪓'),
                           (char)(16547 ^ 17556),
                           (char)(28223 ^ 27147),
                           (char)(14525 ^ 15496),
                           (char)('腶' ^ '蕍'),
                           (char)('釟' ^ '釿'),
                           (char)('蛾' ^ '苃'),
                           (char)(32538 ^ 31530),
                           (char)('詅' ^ '踄'),
                           (char)('쐓' ^ '쁑'),
                           (char)('覾' ^ '跾'),
                           (char)(22236 ^ 21218),
                           (char)('슘' ^ '욭'),
                           (char)(14702 ^ 15700)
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

   private void _native_api_17() {
      if ((8529 * 8530 & 1) != 0) {
         throw null;
      } else {
         List var1 = List.copyOf(this.documents.values());
         LinkedHashMap var2 = new LinkedHashMap();
         LinkedHashMap var3 = new LinkedHashMap();

         for (SettingsDocument var5 : var1) {
            var2.put(var5, _jvm_bridge_28(var5));
            var3.put(var5, _jvm_bridge_29(var5));
         }

         var3.forEach(_jvm_bridge_30());

         try {
            _jvm_bridge_31(this, var1);
         } catch (RuntimeException var7) {
            var2.forEach(_jvm_bridge_32());

            try {
               _jvm_bridge_33(this, var1);
            } catch (RuntimeException var6) {
               var7.addSuppressed(var6);
            }

            throw new IllegalArgumentException(
               new String(
                  new char[]{
                     (char)(16990 ^ 18017),
                     (char)(26883 ^ 27958),
                     (char)('칣' ^ '쨣'),
                     (char)('ꎱ' ^ 'Ꞅ'),
                     (char)(28991 ^ 29960),
                     (char)(31671 ^ 32647),
                     (char)(6352 ^ 7395),
                     (char)('꿤' ^ 'ꮤ'),
                     (char)('ꊾ' ^ '\ua6fd'),
                     (char)('鱨' ^ '顟'),
                     (char)('뼈' ^ '묲'),
                     (char)('륺' ^ '뵊'),
                     (char)(9531 ^ 9499),
                     (char)('釯' ^ '闒'),
                     (char)(26521 ^ 25513),
                     (char)('\uda2b' ^ '\ude6a'),
                     (char)(14823 ^ 15781),
                     (char)('顽' ^ '鰽'),
                     (char)('踱' ^ '訏'),
                     (char)(29735 ^ 28690),
                     (char)('議' ^ '轊'),
                     (char)(8120 ^ 8088),
                     (char)('쁆' ^ '쑸'),
                     (char)('듾' ^ '낼'),
                     (char)('趻' ^ '覇'),
                     (char)('쓸' ^ '샍'),
                     (char)(22034 ^ 21039),
                     (char)('\uea11' ^ '\uee24'),
                     (char)(5942 ^ 4875),
                     (char)('\uaad6' ^ '껦')
                  }
               ),
               var7
            );
         }
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void _native_api_18(List<SettingsDocument> var1) {
      if ((2146 * 2147 & 1) != 0) {
         throw null;
      } else {
         _jvm_bridge_34();
         boolean var4 = false /* VF: Semaphore variable */;

         try {
            var4 = true;
            var1.forEach(_jvm_bridge_35());
            _jvm_bridge_36();
            var4 = false;
         } finally {
            if (var4) {
               _jvm_bridge_38();
            }
         }

         _jvm_bridge_37();
      }
   }

   private void _native_api_19() {
      switch ((9020 * 9021 & 1) != 0 ? -2040131576 : 439487394) {
         case -2040131576:
            throw null;
         case 439487394:
            this.documents.values().forEach(_jvm_bridge_39());
            this.documents.clear();
            this.scopes.clear();
            return;
         default:
            throw null;
      }
   }

   private static BiConsumer _jvm_bridge_20() {
      return SettingsDocument::replace;
   }

   private static BiConsumer _jvm_bridge_21() {
      return SettingsDocument::replace;
   }

   private static Consumer _jvm_bridge_22() {
      return SettingsDocument::notifyReload;
   }

   private static Consumer _jvm_bridge_23() {
      return SettingsDocument::clear;
   }

   private static void _native_clinit_24() {
      _c_79a8e8 = new String[8];
      _b_9fa7b0 = new byte[8][];
      _str_chunk_0();
      _sec_69d1fb();
   }

   private static SettingsScope _jvm_bridge_25(SettingsRegistry var0, Plugin var1, String var2, String var3, File var4) {
      return var0.register(var1, var2, var3, var4);
   }

   private static Plugin _jvm_bridge_26(SettingsDocument var0) {
      return var0.owner();
   }

   private static void _jvm_bridge_27(SettingsDocument var0) {
      var0.reload();
   }

   private static YamlConfiguration _jvm_bridge_28(SettingsDocument var0) {
      return var0.snapshot();
   }

   private static YamlConfiguration _jvm_bridge_29(SettingsDocument var0) {
      return var0.prepare();
   }

   private static BiConsumer _jvm_bridge_30() {
      return _lambda_bridge_6();
   }

   private static void _jvm_bridge_31(SettingsRegistry var0, List var1) {
      var0.notifyBatch(var1);
   }

   private static BiConsumer _jvm_bridge_32() {
      return _lambda_bridge_7();
   }

   private static void _jvm_bridge_33(SettingsRegistry var0, List var1) {
      var0.notifyBatch(var1);
   }

   private static void _jvm_bridge_34() {
      ReloadNotifications.begin();
   }

   private static Consumer _jvm_bridge_35() {
      return _lambda_bridge_8();
   }

   private static void _jvm_bridge_36() {
      ReloadNotifications.end();
   }

   private static void _jvm_bridge_37() {
      ReloadNotifications.abort();
   }

   private static void _jvm_bridge_38() {
      ReloadNotifications.abort();
   }

   private static Consumer _jvm_bridge_39() {
      return _lambda_bridge_9();
   }

   @FunctionalInterface
   public interface Renderer {
      String render(Player var1, String var2, Map<String, String> var3);
   }
}
