package t.me.bruhstudio.bruhfunsettings.model;

import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import org.bukkit.SoundCategory;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;

public record SoundEntry(String key, float volume, float pitch) {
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
   private static final float DEFAULT_VOLUME = 1.0F;
   private static final float DEFAULT_PITCH = 1.0F;
   private static String[] _c_2d423e;
   private static byte[][] _b_9b970d;

   @Nullable
   public static SoundEntry parse(@Nullable String var0) {
      return _native_api_13(var0);
   }

   public void play(Player var1) {
      this._native_api_14(var1);
   }

   @Override
   public final String toString() {
      return this._native_api_15();
   }

   @Override
   public final int hashCode() {
      return this._native_api_16();
   }

   @Override
   public final boolean equals(Object var1) {
      return this._native_api_17(var1);
   }

   public String key() {
      return this._native_api_18();
   }

   public float volume() {
      return this._native_api_19();
   }

   public float pitch() {
      return this._native_api_20();
   }

   private static void _sec_209fa5() {
   }

   static {
      _native_clinit_21();
   }

   private static String _str_ee646c(int var0, int var1) {
      String var2 = _c_2d423e[var0];
      switch (var2 != null ? -1732598896 : -1206506358) {
         case -1732598896:
            return var2;
         case -1206506358:
            byte[] var3 = _b_9b970d[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               29,
               60,
               -48,
               -47,
               108,
               113,
               -19,
               -77,
               111,
               97,
               -44,
               121,
               30,
               -39,
               35,
               -80,
               -54,
               -19,
               -63,
               -36,
               21,
               -77,
               -114,
               72,
               87,
               102,
               -71,
               4,
               -18,
               -67,
               103,
               39
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1500409422 : -451730842) {
                  case -451730842:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_2d423e[var0] = var7;
                     return var7;
                  case 1500409422:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (533690135) {
                        case 533690135:
                           continue;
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
   }

   private static void _str_chunk_0() {
      _b_9b970d[0] = new byte[]{-88, 35, -3, -86, -102, 123, -53, -60, -107, 37, -12, 3, -15, -41};
      _b_9b970d[1] = new byte[]{-81, -119, -37, 56, -58, -64, -78, 90, -35, -63, -50, -98, -80, 100, 40, 73, 54, 95, -33, 53, -91, 18, -125, -83};
      _b_9b970d[2] = new byte[]{5, -63, -123, -122, 55, -98, -82, -26, 42};
      _b_9b970d[3] = new byte[]{94, 21, 68, 112, 96, 85, 122};
      _b_9b970d[4] = new byte[]{-100, 20, 38, -42, -7};
      _b_9b970d[5] = new byte[]{57, -108, -7, -80, 72, -40};
   }

   private static SoundEntry _native_api_13(String var0) {
      if ((4855 * 4856 & 1) != 0) {
         throw null;
      } else if (var0 != null && !var0.isBlank()) {
         String[] var1 = var0.trim().split(new String(new char[]{(char)('\ueeab' ^ '\ueef7'), (char)(25770 ^ 25817), (char)(32765 ^ 32726)}));
         float var2 = 1.0F;
         float var3 = 1.0F;
         if (var1.length >= (1857429371 ^ 1857429368)) {
            try {
               var2 = Float.parseFloat(var1[(2391305 ^ -2391304) + ((2391305 & -2391304) << 1)]);
               var3 = Float.parseFloat(var1[-48522093 + 48522095]);
            } catch (NumberFormatException var5) {
               return null;
            }
         }

         return new SoundEntry(var1[-100635294 + 100635294], var2, var3);
      } else {
         return null;
      }
   }

   private void _native_api_14(Player var1) {
      switch ((179 * 180 & 1) != 0 ? -383791817 : -1822885224) {
         case -1822885224:
            var1.playSound(var1.getLocation(), this.key, SoundCategory.MASTER, this.volume, this.pitch);
            return;
         case -383791817:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_15() {
      switch ((4425 * 4426 & 1) != 0 ? -1745991420 : -1216827196) {
         case -1745991420:
            throw null;
         case -1216827196:
            return _jvm_bridge_22(this);
         default:
            throw null;
      }
   }

   private int _native_api_16() {
      switch ((9564 * 9565 & 1) != 0 ? 1872726111 : 1430941841) {
         case 1430941841:
            return _jvm_bridge_23(this);
         case 1872726111:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_17(Object var1) {
      switch ((2013 * 2014 & 1) != 0 ? 346231320 : -1883499262) {
         case -1883499262:
            return _jvm_bridge_24(this, var1);
         case 346231320:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_18() {
      switch ((9282 * 9283 & 1) != 0 ? 862072225 : -1193761429) {
         case -1193761429:
            return this.key;
         case 862072225:
            throw null;
         default:
            throw null;
      }
   }

   private float _native_api_19() {
      switch ((4001 * 4002 & 1) != 0 ? 1652735821 : 556246506) {
         case 556246506:
            return this.volume;
         case 1652735821:
            throw null;
         default:
            throw null;
      }
   }

   private float _native_api_20() {
      switch ((5479 * 5480 & 1) != 0 ? 466205702 : -56869602) {
         case -56869602:
            return this.pitch;
         case 466205702:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_21() {
      _c_2d423e = new String[6];
      _b_9b970d = new byte[6][];
      _str_chunk_0();
      _sec_209fa5();
   }

   private static String _jvm_bridge_22(SoundEntry var0) {
      return ("SoundEntry[key=" + (var0).key() + ", volume=" + (var0).volume() + ", pitch=" + (var0).pitch() + "]");
   }

   private static int _jvm_bridge_23(SoundEntry var0) {
      return java.util.Objects.hash((var0).key(), (var0).volume(), (var0).pitch());
   }

   private static boolean _jvm_bridge_24(SoundEntry var0, Object var1) {
      return ((var1) instanceof SoundEntry _o && java.util.Objects.equals((var0).key(), _o.key()) && java.util.Objects.equals((var0).volume(), _o.volume()) && java.util.Objects.equals((var0).pitch(), _o.pitch()));
   }
}
