package t.me.bruhstudio.bruhfunsettings.storage;

import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.Nullable;

public final class SettingsStore implements AutoCloseable {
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
   private static final long CLOSE_TIMEOUT_SECONDS = 5L;
   private final JavaPlugin plugin;
   private final Map<UUID, Map<String, Integer>> cache = new ConcurrentHashMap<>();
   private final Set<UUID> loaded = ConcurrentHashMap.newKeySet();
   private final Set<UUID> loading = ConcurrentHashMap.newKeySet();
   private final ExecutorService worker = Executors.newSingleThreadExecutor(_lambda_bridge_14());
   private final SettingsDatabase database;
   private volatile boolean closed;
   private static String[] _c_d7221b;
   private static byte[][] _b_211c54;

   public SettingsStore(JavaPlugin var1) {
      this.plugin = var1;
      this.database = new SettingsDatabase(var1);
   }

   public void open() {
      this._native_api_27();
   }

   public void load(UUID var1, Consumer<Map<String, Integer>> var2) {
      this._native_api_28(var1, var2);
   }

   public boolean isLoaded(UUID var1) {
      return this._native_api_29(var1);
   }

   @Nullable
   public Integer value(UUID var1, String var2) {
      return this._native_api_30(var1, var2);
   }

   public void set(UUID var1, String var2, int var3) {
      this._native_api_31(var1, var2, var3);
   }

   public void unload(UUID var1) {
      this._native_api_32(var1);
   }

   @Override
   public void close() {
      this._native_api_33();
   }

   private static ThreadFactory _lambda_bridge_14() {
      return _jvm_bridge_40();
   }

   private static Function _lambda_bridge_15() {
      return _jvm_bridge_41();
   }

   private static Runnable _lambda_bridge_16(SettingsStore var0, UUID var1, Consumer var2) {
      switch ((2976 * 2977 & 1) != 0 ? -1178206406 : 1624819276) {
         case -1178206406:
            throw null;
         case 1624819276:
            return _jvm_bridge_42(var0, var1, var2);
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_17() {
      return _jvm_bridge_43();
   }

   private static Runnable _lambda_bridge_18(SettingsStore var0, UUID var1, String var2, int var3) {
      switch ((9189 * 9190 & 1) != 0 ? -1388898133 : 500164738) {
         case -1388898133:
            throw null;
         case 500164738:
            return _jvm_bridge_44(var0, var1, var2, var3);
         default:
            throw null;
      }
   }

   private static BiConsumer _lambda_bridge_19(Map var0) {
      return _jvm_bridge_45(var0);
   }

   private static Runnable _lambda_bridge_20(Consumer var0, Map var1) {
      switch ((4030 * 4031 & 1) != 0 ? -383489829 : -1318990318) {
         case -1318990318:
            return _jvm_bridge_46(var0, var1);
         case -383489829:
            throw null;
         default:
            throw null;
      }
   }

   private static void _sec_e619d1() {
   }

   static {
      _native_clinit_47();
   }

   private static String _str_788f11(int var0, int var1) {
      String var2 = _c_d7221b[var0];
      switch (var2 != null ? 1255949441 : -1082022906) {
         case -1082022906:
            byte[] var3 = _b_211c54[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               45,
               4,
               -119,
               -72,
               -122,
               -53,
               -3,
               -18,
               81,
               -78,
               3,
               -25,
               10,
               -64,
               79,
               100,
               103,
               93,
               48,
               -10,
               -4,
               30,
               -98,
               67,
               77,
               -56,
               -2,
               -107,
               -59,
               -73,
               -19,
               109
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1252168900 : 1693475852) {
                  case 1252168900:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-864642166) {
                        case -864642166:
                           continue;
                        default:
                           throw null;
                     }
                  case 1693475852:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_d7221b[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 1255949441:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_211c54[0] = new byte[]{-63, -120, -2, -57, 41, 82, -127, -99, -14, 101, 121, -103, -68, 93};
      _b_211c54[1] = new byte[]{16, -36, -43, 85, -93, 23, -11, 3, 108, 127, 78, 4, 43, 16, 19, -103, 20, -126, 121, 27, -61, -46, -60, -94};
      _b_211c54[2] = new byte[]{-73, 105, -124, -21, 95, -76, -26, -65, -106};
      _b_211c54[3] = new byte[]{-92, 14, 90, 29, 64, -52, 45};
      _b_211c54[4] = new byte[]{-105, 59, 36, -69, 40};
      _b_211c54[5] = new byte[]{-43, 122, -5, -35, 126, -76};
   }

   private void _native_api_27() {
      switch ((179 * 180 & 1) != 0 ? -873722861 : 1526840345) {
         case -873722861:
            throw null;
         case 1526840345:
            _jvm_bridge_48(this.database);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_28(UUID var1, Consumer<Map<String, Integer>> var2) {
      switch ((5303 * 5304 & 1) != 0 ? 1821301490 : 34257466) {
         case 34257466:
            Map var3 = this.cache.computeIfAbsent(var1, _jvm_bridge_49());
            switch (this.loaded.contains(var1) ? -1927332564 : 1028185067) {
               case -1927332564:
                  var2.accept(var3);
                  switch (-1227299509) {
                     case -1227299509:
                        return;
                     default:
                        throw null;
                  }
               case 1028185067:
                  switch (!this.closed ? -1860429548 : 1107064083) {
                     case -1860429548:
                        switch (this.loading.add(var1) ? -593094285 : -798426752) {
                           case -798426752:
                              return;
                           case -593094285:
                              this.worker.execute(_jvm_bridge_50(this, var1, var2));
                              return;
                           default:
                              throw null;
                        }
                     case 1107064083:
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 1821301490:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_29(UUID var1) {
      switch ((1080 * 1081 & 1) != 0 ? 307689040 : 1040338003) {
         case 307689040:
            throw null;
         case 1040338003:
            return this.loaded.contains(var1);
         default:
            throw null;
      }
   }

   private Integer _native_api_30(UUID var1, String var2) {
      switch ((9006 * 9007 & 1) != 0 ? 872243311 : -1038391849) {
         case -1038391849:
            Map var3 = this.cache.get(var1);

            return switch (var3 == null ? -344317452 : -2130029555) {
               case -2130029555 -> (Integer)var3.get(var2);
               case -344317452 -> {
                  yield null;
                  switch (1447457673) {
                     case 1447457673:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
         case 872243311:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_31(UUID var1, String var2, int var3) {
      switch ((6603 * 6604 & 1) != 0 ? 1350017677 : 494266828) {
         case 494266828:
            this.cache.computeIfAbsent(var1, _jvm_bridge_51()).put(var2, var3);
            switch (!this.closed ? 506452180 : -956300383) {
               case 506452180:
                  this.worker.execute(_jvm_bridge_52(this, var1, var2, var3));
               case -956300383:
                  return;
               default:
                  throw null;
            }
         case 1350017677:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_32(UUID var1) {
      switch ((6697 * 6698 & 1) != 0 ? 464277943 : 1042239384) {
         case 464277943:
            throw null;
         case 1042239384:
            this.cache.remove(var1);
            this.loaded.remove(var1);
            this.loading.remove(var1);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_33() {
      if ((9313 * 9314 & 1) != 0) {
         throw null;
      } else {
         this.closed = ((-180909652 + 180909653) != 0);
         this.worker.shutdown();

         try {
            if (!this.worker.awaitTermination(-7974440374962462917L ^ -7974440374962462914L, TimeUnit.SECONDS)) {
               this.plugin
                  .getLogger()
                  .severe(
                     new String(
                        new char[]{
                           (char)('숢' ^ '옟'),
                           (char)(22212 ^ 21236),
                           (char)(21894 ^ 20935),
                           (char)(17396 ^ 18358),
                           (char)(9740 ^ 8780),
                           (char)('몎' ^ '뺰'),
                           (char)(7504 ^ 6505),
                           (char)('\ue921' ^ '\ued1b'),
                           (char)('\uebb2' ^ '\uef8a'),
                           (char)('\ueefd' ^ '\ueedd'),
                           (char)(20474 ^ 19399),
                           (char)(19776 ^ 18805),
                           (char)(14265 ^ 14233),
                           (char)(16643 ^ 17728),
                           (char)('챏' ^ '젎'),
                           (char)(18718 ^ 19745),
                           (char)('鈡' ^ '阔'),
                           (char)(31113 ^ 32178),
                           (char)('튲' ^ '횊'),
                           (char)(30379 ^ 30347),
                           (char)(10905 ^ 11992),
                           (char)(10952 ^ 12022),
                           (char)('騫' ^ '鹮'),
                           (char)(27033 ^ 28121),
                           (char)('\uef9a' ^ '\uebaa'),
                           (char)(13406 ^ 12387),
                           (char)('듎' ^ '냶'),
                           (char)('\uee67' ^ '\uea25'),
                           (char)('뮎' ^ '뿂'),
                           (char)(22866 ^ 23827),
                           (char)('첬' ^ '죣'),
                           (char)('\ue0d0' ^ '\ue0f0'),
                           (char)(10666 ^ 11677),
                           (char)(31676 ^ 32652),
                           (char)(30448 ^ 30416),
                           (char)('\ue7f1' ^ '\ue7c4'),
                           (char)('蘄' ^ '蘤'),
                           (char)(27563 ^ 28650)
                        }
                     )
                  );
            }
         } catch (InterruptedException var2) {
            Thread.currentThread().interrupt();
         }

         this.cache.clear();
         this.loaded.clear();
         this.loading.clear();
         _jvm_bridge_53(this.database);
      }
   }

   private void _native_api_34(UUID var1, String var2, int var3) {
      switch ((3193 * 3194 & 1) != 0 ? 1650557660 : -2031393289) {
         case -2031393289:
            _jvm_bridge_54(this.database, var1, var2, var3);
            return;
         case 1650557660:
            throw null;
         default:
            throw null;
      }
   }

   private static Map _native_api_35(UUID var0) {
      switch ((2029 * 2030 & 1) != 0 ? -1401004217 : -444539931) {
         case -1401004217:
            throw null;
         case -444539931:
            return new ConcurrentHashMap();
         default:
            throw null;
      }
   }

   private void _native_api_36(UUID var1, Consumer var2) {
      if ((3638 * 3639 & 1) != 0) {
         throw null;
      } else {
         Map var3;
         try {
            var3 = _jvm_bridge_55(this.database, var1);
         } catch (RuntimeException var5) {
            this.loading.remove(var1);
            this.plugin.getLogger().severe(var5.getMessage());
            return;
         }

         Map var4 = this.cache.get(var1);
         if (var4 != null) {
            Objects.requireNonNull(var4);
            var3.forEach(_jvm_bridge_56(var4));
            this.loaded.add(var1);
         }

         this.loading.remove(var1);
         if (var4 != null && this.plugin.isEnabled()) {
            Bukkit.getScheduler().runTask(this.plugin, _jvm_bridge_57(var2, var4));
         }
      }
   }

   private static void _native_api_37(Consumer var0, Map var1) {
      switch ((2261 * 2262 & 1) != 0 ? -755991919 : 1891429275) {
         case -755991919:
            throw null;
         case 1891429275:
            var0.accept(var1);
            return;
         default:
            throw null;
      }
   }

   private static Map _native_api_38(UUID var0) {
      switch ((9229 * 9230 & 1) != 0 ? 1369458150 : -735547657) {
         case -735547657:
            return new ConcurrentHashMap();
         case 1369458150:
            throw null;
         default:
            throw null;
      }
   }

   private static Thread _native_api_39(Runnable var0) {
      switch ((280 * 281 & 1) != 0 ? -1763795199 : -777719151) {
         case -1763795199:
            throw null;
         case -777719151:
            Thread var1 = new Thread(
               var0,
               new String(
                  new char[]{
                     (char)(24302 ^ 24204),
                     (char)(19693 ^ 19615),
                     (char)('\ue094' ^ '\ue0e1'),
                     (char)('\ueb6c' ^ '\ueb04'),
                     (char)(15530 ^ 15564),
                     (char)(11625 ^ 11548),
                     (char)('釫' ^ '醅'),
                     (char)('앴' ^ '씇'),
                     (char)('ꒈ' ^ 'ꓭ'),
                     (char)(23368 ^ 23356),
                     (char)('젝' ^ '졩'),
                     (char)(15484 ^ 15381),
                     (char)(19144 ^ 19110),
                     (char)('껀' ^ '꺧'),
                     (char)(23449 ^ 23530),
                     (char)('\ue75f' ^ '\ue772'),
                     (char)('鈏' ^ '鉼'),
                     (char)('쯙' ^ '쮭'),
                     (char)(26071 ^ 26040),
                     (char)(22844 ^ 22862),
                     (char)('뵪' ^ '봋'),
                     (char)('鑂' ^ '鐥'),
                     (char)('븎' ^ '빫')
                  }
               )
            );
            var1.setDaemon((((262271223 ^ -262271222) + ((262271223 & -262271222) << 1)) != 0));
            return var1;
         default:
            throw null;
      }
   }

   private static ThreadFactory _jvm_bridge_40() {
      return var0 -> _native_api_39(var0);
   }

   private static Function _jvm_bridge_41() {
      return var0 -> _native_api_38(var0);
   }

   private static Runnable _jvm_bridge_42(SettingsStore var0, UUID var1, Consumer var2) {
      return () -> this._native_api_36(var1, var2);
   }

   private static Function _jvm_bridge_43() {
      return var0 -> _native_api_35(var0);
   }

   private static Runnable _jvm_bridge_44(SettingsStore var0, UUID var1, String var2, int var3) {
      return () -> this._native_api_34(var1, var2, var3);
   }

   private static BiConsumer _jvm_bridge_45(Map var0) {
      return var0::putIfAbsent;
   }

   private static Runnable _jvm_bridge_46(Consumer var0, Map var1) {
      return () -> _native_api_37(var0, var1);
   }

   private static void _native_clinit_47() {
      _c_d7221b = new String[6];
      _b_211c54 = new byte[6][];
      _str_chunk_0();
      _sec_e619d1();
   }

   private static void _jvm_bridge_48(SettingsDatabase var0) {
      var0.open();
   }

   private static Function _jvm_bridge_49() {
      return _lambda_bridge_15();
   }

   private static Runnable _jvm_bridge_50(SettingsStore var0, UUID var1, Consumer var2) {
      return _lambda_bridge_16(var0, var1, var2);
   }

   private static Function _jvm_bridge_51() {
      return _lambda_bridge_17();
   }

   private static Runnable _jvm_bridge_52(SettingsStore var0, UUID var1, String var2, int var3) {
      return _lambda_bridge_18(var0, var1, var2, var3);
   }

   private static void _jvm_bridge_53(SettingsDatabase var0) {
      var0.close();
   }

   private static void _jvm_bridge_54(SettingsDatabase var0, UUID var1, String var2, int var3) {
      var0.write(var1, var2, var3);
   }

   private static Map _jvm_bridge_55(SettingsDatabase var0, UUID var1) {
      return var0.read(var1);
   }

   private static BiConsumer _jvm_bridge_56(Map var0) {
      return _lambda_bridge_19(var0);
   }

   private static Runnable _jvm_bridge_57(Consumer var0, Map var1) {
      return _lambda_bridge_20(var0, var1);
   }
}
