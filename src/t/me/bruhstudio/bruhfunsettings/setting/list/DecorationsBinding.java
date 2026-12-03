package t.me.bruhstudio.bruhfunsettings.setting.list;

import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.entity.Player;
import t.me.bruhstudio.bruhfunsettings.model.ChattyNodes;
import t.me.bruhstudio.bruhfunsettings.setting.PermissionWriter;
import t.me.bruhstudio.bruhfunsettings.setting.SettingBinding;

public final class DecorationsBinding implements SettingBinding {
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
   private static final int MINIMUM = 0;
   private static final int COLORS = 1;
   private static final int EVERYTHING = 2;
   private final PermissionWriter permissions;
   private final ChattyNodes nodes;
   private final Map<UUID, long[]> pending = new ConcurrentHashMap<>();
   private static String[] _c_6c95ae;
   private static byte[][] _b_472fb5;

   public DecorationsBinding(PermissionWriter var1, ChattyNodes var2) {
      this.permissions = var1;
      this.nodes = var2;
   }

   @Override
   public int read(Player var1) {
      return this._native_api_10(var1);
   }

   @Override
   public void write(Player var1, int var2) {
      this._native_api_11(var1, var2);
   }

   @Override
   public void unload(UUID var1) {
      this._native_api_12(var1);
   }

   private static void _sec_2a5442() {
   }

   static {
      _native_clinit_13();
   }

   private static String _str_dfa730(int var0, int var1) {
      String var2 = _c_6c95ae[var0];
      switch (var2 != null ? 425833622 : 1911003186) {
         case 425833622:
            return var2;
         case 1911003186:
            byte[] var3 = _b_472fb5[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               92, -41, -72, 101, 44, -19, 52, 5, 119, 83, 82, -3, 31, -38, -87, 44, 26, -128, 89, -50, 31, -66, -107, -2, -71, -62, 58, -1, 52, -46, 42, 107
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 607868380 : 365829723) {
                  case 365829723:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_6c95ae[var0] = var7;
                     return var7;
                  case 607868380:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (427859633) {
                        case 427859633:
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
      _b_472fb5[0] = new byte[]{-78, -82, 88, 117, -127, -127, -33, 25, -42, 113, -65, -20, -85, -78};
      _b_472fb5[1] = new byte[]{-53, 102, 125, -25, -93, 88, -91, -121, -32, -9, -122, 113, -108, 99, 108, -66, -61, 54, -119, 76, -118, 27, 86, 112};
      _b_472fb5[2] = new byte[]{-122, -52, 34, 89, -75, -28, -72, 59, -16};
      _b_472fb5[3] = new byte[]{106, -32, -3, -81, 85, -41, 114};
      _b_472fb5[4] = new byte[]{-3, -123, -128, 9, -103};
      _b_472fb5[5] = new byte[]{-63, -34, 88, 111, -79, -27};
   }

   private int _native_api_10(Player var1) {
      switch ((8983 * 8984 & 1) != 0 ? -1932345842 : 759836104) {
         case -1932345842:
            throw null;
         case 759836104:
            long[] var2 = this.pending.get(var1.getUniqueId());
            switch (var2 != null ? -923466553 : -1462758636) {
               case -923466553:
                  switch (System.currentTimeMillis() < var2[(223028736 ^ -223028735) + ((223028736 & -223028735) << 1)] ? -1479374161 : 635782135) {
                     case -1479374161:
                        return (int)var2[-1090113151 ^ -1090113151];
                     case 635782135:
                        this.pending.remove(var1.getUniqueId());
                        break;
                     default:
                        throw null;
                  }
               case -1462758636:
                  switch (!var1.isPermissionSet(_jvm_bridge_14(this.nodes)) ? 857952206 : 2555604) {
                     case 857952206:
                        switch (!var1.isPermissionSet(_jvm_bridge_15(this.nodes)) ? 638817429 : -942201556) {
                           case -942201556:
                              break;
                           case 638817429:
                              return -182311802 + 182311804;
                           default:
                              throw null;
                        }
                     case 2555604:
                        switch (!var1.hasPermission(_jvm_bridge_16(this.nodes)) ? -1121481187 : -2146788781) {
                           case -2146788781:
                              return switch (var1.hasPermission(_jvm_bridge_17(this.nodes)) ? -58454759 : -1419159465) {
                                 case -1419159465 -> -129474525 + 129474526;
                                 case -58454759 -> {
                                    yield 1561247545 ^ 1561247547;
                                    switch (1759988865) {
                                       case 1759988865:
                                       default:
                                          throw null;
                                    }
                                 }
                                 default -> throw null;
                              };
                           case -1121481187:
                              return -78546391 + 78546391;
                           default:
                              throw null;
                        }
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

   // $VF: Could not properly define all variable types!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void _native_api_11(Player var1, int var2) {
      switch ((1355 * 1356 & 1) != 0 ? 1711874174 : -655432161) {
         case -655432161:
            label49: {
               Object var10002;
               ((Object[])var10002)[-1717667999 ^ -1717667999] = (long)var2;
               ((Object[])var10002)[-103816757 + 103816758] = System.currentTimeMillis() + _jvm_bridge_18(this.permissions);
               <unknown> var10000;
               Object var10001;
               var10000.put(var10001, var10002);
               PermissionWriter var3;

               var1.getUniqueId();
               var10002 = new long[(84615396 ^ -84615394) + ((84615396 & -84615394) << 1)];
               var3 = this.permissions;
               var10002 = _jvm_bridge_19(this.nodes);
            }
         case 1711874174:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_12(UUID var1) {
      switch ((184 * 185 & 1) != 0 ? 1788663773 : -1079020588) {
         case -1079020588:
            this.pending.remove(var1);
            return;
         case 1788663773:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_13() {
      _c_6c95ae = new String[6];
      _b_472fb5 = new byte[6][];
      _str_chunk_0();
      _sec_2a5442();
   }

   private static String _jvm_bridge_14(ChattyNodes var0) {
      return var0.colors();
   }

   private static String _jvm_bridge_15(ChattyNodes var0) {
      return var0.decorations();
   }

   private static String _jvm_bridge_16(ChattyNodes var0) {
      return var0.colors();
   }

   private static String _jvm_bridge_17(ChattyNodes var0) {
      return var0.decorations();
   }

   private static long _jvm_bridge_18(PermissionWriter var0) {
      return var0.windowMillis();
   }

   private static String _jvm_bridge_19(ChattyNodes var0) {
      return var0.colors();
   }

   private static void _jvm_bridge_20(PermissionWriter var0, Player var1, String var2, boolean var3) {
      var0.set(var1, var2, var3);
   }

   private static String _jvm_bridge_21(ChattyNodes var0) {
      return var0.decorations();
   }

   private static void _jvm_bridge_22(PermissionWriter var0, Player var1, String var2, boolean var3) {
      var0.set(var1, var2, var3);
   }
}
