package t.me.bruhstudio.bruhfunsettings.api;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.HexFormat;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.Plugin;
import t.me.bruhstudio.bruhfunsettings.storage.SqlFiles;

public final class SettingsDocuments implements AutoCloseable {
   private final Plugin owner;
   private final BruhFunSettingsApi api;
   private final Map<String, SettingsScope> scopes = new LinkedHashMap<>();
   private final Map<String, YamlConfiguration> snapshots = new LinkedHashMap<>();
   private final Map<String, AutoCloseable> subscriptions = new LinkedHashMap<>();
   private Runnable refresh = _lambda_bridge_12();
   private boolean loading;
   private static String[] _c_78d0cd;
   private static byte[][] _b_dd0e14;

   public SettingsDocuments(Plugin var1, BruhFunSettingsApi var2) {
      this.owner = Objects.requireNonNull(var1);
      this.api = Objects.requireNonNull(var2);
   }

   public YamlConfiguration yaml(File var1) {
      return this._native_api_20(var1);
   }

   public YamlConfiguration yaml(String var1) {
      return this._native_api_21(var1);
   }

   public YamlConfiguration yaml(String var1, File var2) {
      return this._native_api_22(var1, var2);
   }

   public void reload() {
      this._native_api_23();
   }

   public void onReload(Runnable var1) {
      this._native_api_24(var1);
   }

   private void changed(String var1) {
      this._native_api_25(var1);
   }

   private void refreshOnce() {
      this._native_api_26();
   }

   @Override
   public void close() {
      this._native_api_27();
   }

   private static Runnable _lambda_bridge_12() {
      return _jvm_bridge_31();
   }

   private static Runnable _lambda_bridge_13(SettingsDocuments var0, String var1) {
      switch ((7996 * 7997 & 1) != 0 ? -1566415183 : -25655598) {
         case -1566415183:
            throw null;
         case -25655598:
            return _jvm_bridge_32(var0, var1);
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_14(SettingsScope var0) {
      return _jvm_bridge_33(var0);
   }

   private static Runnable _lambda_bridge_15(SettingsDocuments var0) {
      return _jvm_bridge_34(var0);
   }

   private static void _sec_3db8dd() {
   }

   static {
      _native_clinit_35();
   }

   private static String _str_e9eadf(int var0, int var1) {
      String var2 = _c_78d0cd[var0];
      switch (var2 != null ? 1331037243 : -1300116547) {
         case -1300116547:
            byte[] var3 = _b_dd0e14[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -85,
               -122,
               -5,
               10,
               13,
               62,
               90,
               30,
               75,
               -107,
               117,
               -120,
               -79,
               -109,
               -8,
               63,
               14,
               -98,
               -117,
               36,
               -57,
               116,
               72,
               -31,
               -44,
               -50,
               38,
               23,
               41,
               -119,
               -82,
               73
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1815189429 : 75855707) {
                  case 75855707:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_78d0cd[var0] = var7;
                     return var7;
                  case 1815189429:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1064949444) {
                        case 1064949444:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 1331037243:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_dd0e14[0] = new byte[]{8, -103, -89, 13, -19, 52, 13, 21, -89, -47, 36, -114, 72, -99};
      _b_dd0e14[1] = new byte[]{115, -93, -126, -97, -51, 31, 119, -117, -109, -91, 29, 19, 117, -66, -127, -70, -104, -68, -25, -79, 29, 69, 55, 120};
      _b_dd0e14[2] = new byte[]{-119, 55, -33, 33, 108, -99, 104, 55, 52};
      _b_dd0e14[3] = new byte[]{-57, 16, 2, -41, 46, -91, -96};
      _b_dd0e14[4] = new byte[]{-107, 77, 127, 113, 39};
      _b_dd0e14[5] = new byte[]{-16, 89, -95, 23, 86, -32};
   }

   private YamlConfiguration _native_api_20(File var1) {
      switch ((7523 * 7524 & 1) != 0 ? 1677246179 : 2039496891) {
         case 1677246179:
            throw null;
         case 2039496891:
            Path var2 = this.owner.getDataFolder().toPath().toAbsolutePath().normalize();
            Path var3 = var1.toPath().toAbsolutePath().normalize();
            switch (var3.startsWith(var2) ? 8262497 : -636593354) {
               case 8262497:
                  switch (!var3.equals(var2) ? 606942220 : 516810728) {
                     case 516810728:
                        break;
                     case 606942220:
                        return _jvm_bridge_36(
                           this, var2.relativize(var3).toString().replace((char)(-344168822 ^ -344168746), (char)(-216811982 ^ -216812003)), var1
                        );
                     default:
                        throw null;
                  }
               case -636593354:
                  String var4 = this.owner.getName();
                  throw new IllegalArgumentException(
                     new String(
                           new char[]{
                              (char)('袬' ^ '貑'),
                              (char)('ꮂ' ^ '꾲'),
                              (char)('\ude0c' ^ '\uda4d'),
                              (char)('螿' ^ '菽'),
                              (char)('\ueaff' ^ '\ueebf'),
                              (char)('\ue8f3' ^ '\ueccd'),
                              (char)('뽩' ^ '뭐'),
                              (char)(6617 ^ 7651),
                              (char)(26474 ^ 25426),
                              (char)(31732 ^ 31700),
                              (char)(18979 ^ 19998),
                              (char)('芁' ^ '蚱'),
                              (char)(11244 ^ 12201),
                              (char)('뱁' ^ '롿'),
                              (char)('ꗑ' ^ 'ꇥ'),
                              (char)(12592 ^ 13695),
                              (char)(16560 ^ 17650),
                              (char)(21096 ^ 22057),
                              (char)('\ue09f' ^ '\ue4d0'),
                              (char)('\uda83' ^ '\udaa3'),
                              (char)('鸸' ^ '騊'),
                              (char)('鐣' ^ '逞'),
                              (char)('쮆' ^ '쾳'),
                              (char)('줽' ^ '줝'),
                              (char)(24189 ^ 23106),
                              (char)('\ud937' ^ '\udd07'),
                              (char)(31022 ^ 32017),
                              (char)('\ua4c7' ^ 'ꃽ'),
                              (char)(8454 ^ 9534),
                              (char)('륉' ^ '륩')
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

   private YamlConfiguration _native_api_21(String var1) {
      switch ((8565 * 8566 & 1) != 0 ? -1186658421 : -1207999696) {
         case -1207999696:
            return _jvm_bridge_37(this, var1, new File(this.owner.getDataFolder(), var1));
         case -1186658421:
            throw null;
         default:
            throw null;
      }
   }

   private YamlConfiguration _native_api_22(String var1, File var2) {
      switch ((8610 * 8611 & 1) != 0 ? 1906459174 : 2089816461) {
         case 1906459174:
            throw null;
         case 2089816461:
            SettingsScope var3 = this.scopes.get(var1);
            switch (var3 == null ? -771860813 : -1311157718) {
               case -771860813:
                  String var5 = HexFormat.of().formatHex(var1.getBytes(StandardCharsets.UTF_8));
                  String var4 = new String(
                        new char[]{
                           (char)('鈚' ^ '鉾'),
                           (char)('\ued34' ^ '\ued5b'),
                           (char)(15129 ^ 15226),
                           (char)(6810 ^ 6895),
                           (char)('\ueb13' ^ '\ueb7e'),
                           (char)(26959 ^ 26922),
                           (char)('쇓' ^ '솽'),
                           (char)(32154 ^ 32238),
                           (char)(24192 ^ 24287)
                        }
                     )
                     + var5;

                  var3 = switch (_jvm_bridge_38(var2) ? 998658064 : -592075260) {
                     case -592075260 -> this.api.settings(this.owner, var1, var4);
                     case 998658064 -> {
                        yield this.api.settings(this.owner, var1, var4, var2);
                        switch (887015897) {
                           case 887015897:
                           default:
                              throw null;
                        }
                     }
                     default -> throw null;
                  };
                  this.scopes.put(var1, var3);
                  this.subscriptions.put(var1, var3.onReload(_jvm_bridge_39(this, var1)));
               case -1311157718:
                  return this.snapshots.computeIfAbsent(var1, _jvm_bridge_40(var3));
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void _native_api_23() {
      if ((3442 * 3443 & 1) != 0) {
         throw null;
      } else {
         if (!this.loading) {
            this.loading = (((11224926 ^ -11224925) + ((11224926 & -11224925) << 1)) != 0);
            boolean var4 = false /* VF: Semaphore variable */;

            try {
               var4 = true;
               Iterator var1 = List.copyOf(this.scopes.values()).iterator();

               while (var1.hasNext()) {
                  ((SettingsScope)var1.next()).reload();
               }

               var4 = false;
            } finally {
               if (var4) {
                  this.loading = ((-35474125 + 35474125) != 0);
               }
            }

            this.loading = ((-253292750 + 253292750) != 0);
         }
      }
   }

   private void _native_api_24(Runnable var1) {
      switch ((1113 * 1114 & 1) != 0 ? 125241659 : 1390288611) {
         case 125241659:
            throw null;
         case 1390288611:
            this.refresh = Objects.requireNonNull(var1);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_25(String var1) {
      switch ((2734 * 2735 & 1) != 0 ? -913370771 : -477995462) {
         case -913370771:
            throw null;
         case -477995462:
            this.snapshots.remove(var1);
            switch (!this.loading ? 1834143749 : 1643699716) {
               case 1834143749:
                  _jvm_bridge_42(this, _jvm_bridge_41(this));
               case 1643699716:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void _native_api_26() {
      if ((5837 * 5838 & 1) != 0) {
         throw null;
      } else {
         if (!this.loading) {
            this.loading = ((-537436491 ^ -537436492) != 0);
            boolean var3 = false /* VF: Semaphore variable */;

            try {
               var3 = true;
               this.refresh.run();
               var3 = false;
            } finally {
               if (var3) {
                  this.loading = ((240425930 ^ 240425930) != 0);
               }
            }

            this.loading = ((-250244329 ^ -250244329) != 0);
         }
      }
   }

   private void _native_api_27() {
      if ((3819 * 3820 & 1) != 0) {
         throw null;
      } else {
         IllegalStateException var1 = null;

         for (AutoCloseable var3 : this.subscriptions.values()) {
            try {
               var3.close();
            } catch (Exception var5) {
               if (var1 == null) {
                  var1 = new IllegalStateException(
                     new String(
                        new char[]{
                           (char)('迾' ^ '诃'),
                           (char)('걒' ^ 'ꡧ'),
                           (char)(11123 ^ 11091),
                           (char)('\ud865' ^ '\udc52'),
                           (char)('鹒' ^ '驢'),
                           (char)('聆' ^ '葼'),
                           (char)(24758 ^ 25846),
                           (char)(16935 ^ 18028),
                           (char)('\udbb9' ^ '\udffb'),
                           (char)(5584 ^ 4576),
                           (char)('\uec88' ^ '\ueca8'),
                           (char)('鄚' ^ '锥'),
                           (char)(27167 ^ 28193),
                           (char)(31178 ^ 32254),
                           (char)('蘌' ^ '舳'),
                           (char)('隊' ^ '銲'),
                           (char)('蚰' ^ '英'),
                           (char)(30581 ^ 29519),
                           (char)(19620 ^ 18580),
                           (char)('蜹' ^ '蜙'),
                           (char)('쥥' ^ '쵘'),
                           (char)(13240 ^ 14216),
                           (char)('쪯' ^ '컮'),
                           (char)('뽔' ^ '묖'),
                           (char)(12222 ^ 11262),
                           (char)(32316 ^ 31234),
                           (char)('ꝥ' ^ 'ꍐ'),
                           (char)('뱗' ^ '롭')
                        }
                     ),
                     var5
                  );
               } else {
                  var1.addSuppressed(var5);
               }
            }
         }

         this.subscriptions.clear();
         this.scopes.clear();
         this.snapshots.clear();
         if (var1 != null) {
            throw var1;
         }
      }
   }

   private static YamlConfiguration _native_api_28(SettingsScope var0, String var1) {
      switch ((4254 * 4255 & 1) != 0 ? -852216402 : -506638759) {
         case -852216402:
            throw null;
         case -506638759:
            return new StrictConfiguration(var0.raw(""));
         default:
            throw null;
      }
   }

   private void _native_api_29(String var1) {
      switch ((5670 * 5671 & 1) != 0 ? -1363893136 : -1364077560) {
         case -1364077560:
            _jvm_bridge_43(this, var1);
            return;
         case -1363893136:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_30() {
   }

   private static Runnable _jvm_bridge_31() {
      return () -> _native_api_30();
   }

   private static Runnable _jvm_bridge_32(SettingsDocuments var0, String var1) {
      return () -> this._native_api_29(var1);
   }

   private static Function _jvm_bridge_33(SettingsScope var0) {
      return var1 -> _native_api_28(var0, var1);
   }

   private static Runnable _jvm_bridge_34(SettingsDocuments var0) {
      return var0::refreshOnce;
   }

   private static void _native_clinit_35() {
      _c_78d0cd = new String[6];
      _b_dd0e14 = new byte[6][];
      _str_chunk_0();
      _sec_3db8dd();
   }

   private static YamlConfiguration _jvm_bridge_36(SettingsDocuments var0, String var1, File var2) {
      return var0.yaml(var1, var2);
   }

   private static YamlConfiguration _jvm_bridge_37(SettingsDocuments var0, String var1, File var2) {
      return var0.yaml(var1, var2);
   }

   private static boolean _jvm_bridge_38(File var0) {
      return SqlFiles.isFile(var0);
   }

   private static Runnable _jvm_bridge_39(SettingsDocuments var0, String var1) {
      return _lambda_bridge_13(var0, var1);
   }

   private static Function _jvm_bridge_40(SettingsScope var0) {
      return _lambda_bridge_14(var0);
   }

   private static Runnable _jvm_bridge_41(SettingsDocuments var0) {
      return _lambda_bridge_15(var0);
   }

   private static void _jvm_bridge_42(Object var0, Runnable var1) {
      ReloadNotifications.afterBatch(var0, var1);
   }

   private static void _jvm_bridge_43(SettingsDocuments var0, String var1) {
      var0.changed(var1);
   }
}
