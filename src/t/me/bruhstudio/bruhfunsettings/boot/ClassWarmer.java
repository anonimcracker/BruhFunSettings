package t.me.bruhstudio.bruhfunsettings.boot;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.logging.Logger;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitTask;
import t.me.bruhstudio.bruhfunsettings.model.WarmupSpec;

public final class ClassWarmer implements AutoCloseable {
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
   private final WarmupSpec spec;
   private BukkitTask task;
   private static String[] _c_8b2517;
   private static byte[][] _b_74109d;

   public ClassWarmer(JavaPlugin var1, WarmupSpec var2) {
      this.plugin = var1;
      this.spec = var2;
   }

   public void schedule() {
      this._native_api_12();
   }

   private void warm() {
      this._native_api_13();
   }

   private boolean invoke(String var1) {
      return this._native_api_14(var1);
   }

   @Override
   public void close() {
      this._native_api_15();
   }

   private static Runnable _lambda_bridge_5(ClassWarmer var0) {
      return _jvm_bridge_16(var0);
   }

   private static void _sec_c40ace() {
   }

   static {
      _native_clinit_17();
   }

   private static String _str_ba7e74(int var0, int var1) {
      String var2 = _c_8b2517[var0];
      switch (var2 != null ? -220335539 : -318635442) {
         case -318635442:
            byte[] var3 = _b_74109d[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -103, 47, 2, 4, 83, -40, 42, -86, -80, 68, 106, 108, 12, -22, 78, 83, 125, 25, 75, -39, 59, 58, 0, -22, -78, 48, -96, 42, 107, -93, -12, 81
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1815780449 : -1873455874) {
                  case -1873455874:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_8b2517[var0] = var7;
                     return var7;
                  case -1815780449:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1034229954) {
                        case 1034229954:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case -220335539:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_74109d[0] = new byte[]{-15, -110};
      _b_74109d[1] = new byte[]{
         80,
         -26,
         103,
         113,
         -102,
         16,
         78,
         -32,
         120,
         -79,
         15,
         16,
         -59,
         41,
         42,
         27,
         -75,
         -28,
         -33,
         -3,
         -92,
         -100,
         1,
         -49,
         16,
         -106,
         -84,
         -1,
         -94,
         106,
         -111,
         36,
         80,
         -25,
         102,
         66,
         -101,
         46,
         78,
         -22,
         121,
         -128,
         14,
         41,
         53,
         76,
         68,
         119,
         -26,
         -65,
         69,
         -4,
         -103,
         -99,
         58,
         -50,
         44,
         -105,
         -123,
         15,
         -49,
         5,
         -3,
         117,
         11,
         -120,
         51,
         -47,
         -102,
         17,
         78,
         -28,
         121,
         -126,
         14,
         42,
         -59,
         36,
         42,
         27,
         -76,
         -47,
         47,
         -98,
         24,
         108
      };
      _b_74109d[2] = new byte[]{-62, 74, -125, 39, 55, -84, -85, -111, -9, 58, -26};
      _b_74109d[3] = new byte[]{
         111,
         94,
         -9,
         0,
         85,
         -60,
         -67,
         -54,
         29,
         88,
         -16,
         13,
         -108,
         -10,
         -48,
         50,
         -26,
         5,
         -37,
         -72,
         -96,
         -42,
         -11,
         -28,
         69,
         124,
         85,
         37,
         -99,
         -36,
         0,
         96,
         111,
         86,
         -9,
         7,
         85
      };
      _b_74109d[4] = new byte[]{-40, -59, 58, 114, 81, 39, 25, -48, -66, -11, 95, 27, 23, 17};
      _b_74109d[5] = new byte[]{0, 75, -31, 17, -46, -72, -99, -65, 41, 53, -104, 119, -119, -122, -83, 86, -86, 122, -67, -52, -96, 74, -27, -13};
      _b_74109d[6] = new byte[]{71, 78, -96, -81, -50, -85, -98, 3, 51};
      _b_74109d[7] = new byte[]{75, 12, 110, 89, -50, -10, 69};
      _b_74109d[8] = new byte[]{12, 111, 88, -1, -46};
      _b_74109d[9] = new byte[]{-35, 72, 7, -120, 23, -66};
   }

   private void _native_api_12() {
      switch ((6174 * 6175 & 1) != 0 ? 1457766692 : 971135201) {
         case 971135201:
            switch (_jvm_bridge_18(this.spec) ? -1483732581 : -769577855) {
               case -1483732581:
                  this.task = Bukkit.getScheduler().runTaskLater(this.plugin, _jvm_bridge_19(this), _jvm_bridge_20(this.spec));
               case -769577855:
                  return;
               default:
                  throw null;
            }
         case 1457766692:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_13() {
      if ((4137 * 4138 & 1) != 0) {
         throw null;
      } else {
         if (Bukkit.getPluginManager()
            .isPluginEnabled(
               new String(
                  new char[]{
                     (char)(24026 ^ 23946),
                     (char)('ꍪ' ^ 'ꌘ'),
                     (char)(7445 ^ 7546),
                     (char)(24460 ^ 24568),
                     (char)('헦' ^ '행'),
                     (char)('\uede6' ^ '\ued85'),
                     (char)(26639 ^ 26720),
                     (char)('늭' ^ '닁'),
                     (char)(15587 ^ 15535),
                     (char)(31311 ^ 31270),
                     (char)(17492 ^ 17462)
                  }
               )
            )) {
            for (String var2 : _jvm_bridge_21(this.spec)) {
               _jvm_bridge_22(this, var2);
            }
         }

         int var11 = -907632438 ^ -907632438;

         for (String var3 : _jvm_bridge_23(this.spec)) {
            int var4 = var3.indexOf((209879890 ^ -209879832) + ((209879890 & -209879832) << 1));
            String var5 = var4 < 0 ? var3 : var3.substring(var4 + (1975622977 ^ 1975622976));
            ClassLoader var6 = ClassWarmer.class.getClassLoader();
            if (var4 >= 0) {
               Plugin var7 = Bukkit.getPluginManager().getPlugin(var3.substring((113896804 ^ -113896804) + ((113896804 & -113896804) << 1), var4));
               if (var7 == null || !var7.isEnabled()) {
                  var11++;
                  continue;
               }

               var6 = var7.getClass().getClassLoader();
            }

            try {
               Class.forName(var5, (((116372414 ^ -116372413) + ((116372414 & -116372413) << 1)) != 0), var6);
            } catch (LinkageError | ClassNotFoundException var10) {
               Logger var10000 = this.plugin.getLogger();
               String var9 = var10.getMessage();
               var10000.warning(
                  new String(
                        new char[]{
                           (char)('쯄' ^ '쿹'),
                           (char)('\ue1a5' ^ '\ue590'),
                           (char)('趁' ^ '趡'),
                           (char)('쯧' ^ '쿘'),
                           (char)(15807 ^ 14847),
                           (char)(8947 ^ 9933),
                           (char)(9467 ^ 8392),
                           (char)('ꮐ' ^ '꿐'),
                           (char)('쟾' ^ '쏋'),
                           (char)('Ꜿ' ^ 'ꍼ'),
                           (char)(22345 ^ 22377),
                           (char)('닎' ^ '뛴'),
                           (char)(4442 ^ 5473),
                           (char)(12558 ^ 13630),
                           (char)('멚' ^ '븛'),
                           (char)('鷅' ^ '馄'),
                           (char)(20638 ^ 20670)
                        }
                     )
                     + var5
                     + _str_ba7e74(0, 1803787602)
                     + var9
               );
            }
         }

         if (var11 > 0) {
            this.plugin.getLogger().info(_str_ba7e74(1, -172722663) + var11);
         }
      }
   }

   private boolean _native_api_14(String var1) {
      if ((6883 * 6884 & 1) != 0) {
         throw null;
      } else {
         String[] var2 = var1.split(new String(new char[]{(char)(27681 ^ 27650)}));
         if (var2.length != -199578951 + 199578953) {
            throw new IllegalArgumentException(
               new String(
                     new char[]{
                        (char)(20803 ^ 21886),
                        (char)(29790 ^ 28779),
                        (char)(10359 ^ 11333),
                        (char)(13051 ^ 14030),
                        (char)('騷' ^ '鹷'),
                        (char)(23035 ^ 24006),
                        (char)(7244 ^ 6268),
                        (char)(7981 ^ 7010),
                        (char)('\udcf8' ^ '\udcd8'),
                        (char)(32618 ^ 31532),
                        (char)(5914 ^ 4911),
                        (char)(15675 ^ 14592),
                        (char)(15275 ^ 16359),
                        (char)(15684 ^ 15716),
                        (char)(13875 ^ 12812),
                        (char)('\ud85e' ^ '\udc1e'),
                        (char)('콊' ^ '쭴'),
                        (char)('讉' ^ '辺'),
                        (char)('鶭' ^ '駭'),
                        (char)('聅' ^ '葰'),
                        (char)(10029 ^ 8991),
                        (char)(16027 ^ 15019),
                        (char)('\udd97' ^ '\uddad'),
                        (char)('\uece9' ^ '\uecc9')
                     }
                  )
                  + var1
            );
         } else {
            try {
               Plugin var3 = Bukkit.getPluginManager().getPlugin(_str_ba7e74(2, 1475221259));
               if (var3 != null && var3.isEnabled()) {
                  Class.forName(var2[-118138875 + 118138875], ((-49331178 + 49331179) != 0), var3.getClass().getClassLoader())
                     .getMethod(var2[(51316195 ^ -51316194) + ((51316195 & -51316194) << 1)])
                     .invoke(null);
                  return ((-1658980 ^ -1658979) != 0);
               } else {
                  return ((-242602009 + 242602009) != 0);
               }
            } catch (LinkageError | RuntimeException | ReflectiveOperationException var6) {
               Logger var10000 = this.plugin.getLogger();
               String var5 = var6.getMessage();
               var10000.warning(_str_ba7e74(3, -1322922970) + var1 + _str_ba7e74(0, 1803787602) + var5);
               return ((61773410 ^ 61773410) != 0);
            }
         }
      }
   }

   private void _native_api_15() {
      switch ((7583 * 7584 & 1) != 0 ? -1796986898 : -1144805489) {
         case -1796986898:
            throw null;
         case -1144805489:
            switch (this.task != null ? 1709042814 : 1284110876) {
               case 1709042814:
                  this.task.cancel();
               case 1284110876:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static Runnable _jvm_bridge_16(ClassWarmer var0) {
      return var0::warm;
   }

   private static void _native_clinit_17() {
      _c_8b2517 = new String[10];
      _b_74109d = new byte[10][];
      _str_chunk_0();
      _sec_c40ace();
   }

   private static boolean _jvm_bridge_18(WarmupSpec var0) {
      return var0.enabled();
   }

   private static Runnable _jvm_bridge_19(ClassWarmer var0) {
      return _lambda_bridge_5(var0);
   }

   private static long _jvm_bridge_20(WarmupSpec var0) {
      return var0.delayTicks();
   }

   private static List _jvm_bridge_21(WarmupSpec var0) {
      return var0.protocolLib();
   }

   private static boolean _jvm_bridge_22(ClassWarmer var0, String var1) {
      return var0.invoke(var1);
   }

   private static List _jvm_bridge_23(WarmupSpec var0) {
      return var0.classes();
   }
}
