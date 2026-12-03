package t.me.bruhstudio.bruhfunsettings.model;

import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.bukkit.Material;

public record SettingState(
   int index,
   Material material,
   String name,
   List<String> lore,
   List<String> commands,
   int modelData,
   List<Integer> slots,
   String selectedName,
   List<String> selectedLore,
   String font
) {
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
   private static String[] _c_a24c77;
   private static byte[][] _b_938bec;

   public String nameFor(boolean var1) {
      return this._native_api_20(var1);
   }

   public List<String> loreFor(boolean var1) {
      return this._native_api_21(var1);
   }

   @Override
   public final String toString() {
      return this._native_api_22();
   }

   @Override
   public final int hashCode() {
      return this._native_api_23();
   }

   @Override
   public final boolean equals(Object var1) {
      return this._native_api_24(var1);
   }

   public int index() {
      return this._native_api_25();
   }

   public Material material() {
      return this._native_api_26();
   }

   public String name() {
      return this._native_api_27();
   }

   public List<String> lore() {
      return this._native_api_28();
   }

   public List<String> commands() {
      return this._native_api_29();
   }

   public int modelData() {
      return this._native_api_30();
   }

   public List<Integer> slots() {
      return this._native_api_31();
   }

   public String selectedName() {
      return this._native_api_32();
   }

   public List<String> selectedLore() {
      return this._native_api_33();
   }

   public String font() {
      return this._native_api_34();
   }

   private static void _sec_19d0ba() {
   }

   static {
      _native_clinit_35();
   }

   private static String _str_5dd1f(int var0, int var1) {
      String var2 = _c_a24c77[var0];
      switch (var2 != null ? 1103565965 : 959360472) {
         case 959360472:
            byte[] var3 = _b_938bec[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -49,
               -110,
               -78,
               22,
               -93,
               40,
               -62,
               127,
               90,
               92,
               48,
               41,
               -90,
               -87,
               -17,
               -61,
               -63,
               87,
               82,
               120,
               4,
               69,
               -18,
               -56,
               -80,
               -53,
               -126,
               92,
               -10,
               -71,
               50,
               -122
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -683400146 : 1242148903) {
                  case -683400146:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1076791959) {
                        case -1076791959:
                           continue;
                        default:
                           throw null;
                     }
                  case 1242148903:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_a24c77[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 1103565965:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_938bec[0] = new byte[]{117, 126, 73, 91, 90, -47, 50, 62, -81, -21, -58, 101, 70, 84};
      _b_938bec[1] = new byte[]{-29, -38, 106, -55, -105, 100, 78, -96, 118, 1, -7, -8, -106, -23, 55, 12, -93, 24, -97, -89, 42, 25, 48, 27};
      _b_938bec[2] = new byte[]{-74, 22, 50, 119, -103, -66, 84, 28, 126};
      _b_938bec[3] = new byte[]{114, 107, -20, -127, 81, -36, -97};
      _b_938bec[4] = new byte[]{-125, 54, -112, 39, -5};
      _b_938bec[5] = new byte[]{40, 115, 79, 65, 68, -56};
   }

   private String _native_api_20(boolean var1) {
      switch ((9796 * 9797 & 1) != 0 ? -2059825124 : 2061795140) {
         case -2059825124:
            throw null;
         case 2061795140:
            return switch (var1 ? -918525812 : -1282693896) {
               case -918525812 -> {
                  switch (!this.selectedName.isEmpty() ? 1410732505 : -265045573) {
                     case -265045573:
                        break;
                     case 1410732505:
                        yield this.selectedName;
                        switch (-961576876) {
                           case -961576876:
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
               case -1282693896 -> this.name;
               default -> throw null;
            };
         default:
            throw null;
      }
   }

   private List<String> _native_api_21(boolean var1) {
      switch ((997 * 998 & 1) != 0 ? 1716521325 : -457195254) {
         case -457195254:
            return switch (var1 ? -1207735065 : 1232787654) {
               case -1207735065 -> {
                  switch (!this.selectedLore.isEmpty() ? 1000934958 : 964465745) {
                     case 964465745:
                        break;
                     case 1000934958:
                        yield this.selectedLore;
                        switch (2010312777) {
                           case 2010312777:
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
               case 1232787654 -> this.lore;
               default -> throw null;
            };
         case 1716521325:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_22() {
      switch ((6301 * 6302 & 1) != 0 ? -1694779390 : -568245976) {
         case -1694779390:
            throw null;
         case -568245976:
            return _jvm_bridge_36(this);
         default:
            throw null;
      }
   }

   private int _native_api_23() {
      switch ((8873 * 8874 & 1) != 0 ? -1198192728 : 1937434756) {
         case -1198192728:
            throw null;
         case 1937434756:
            return _jvm_bridge_37(this);
         default:
            throw null;
      }
   }

   private boolean _native_api_24(Object var1) {
      switch ((3054 * 3055 & 1) != 0 ? -2073689542 : -2082019720) {
         case -2082019720:
            return _jvm_bridge_38(this, var1);
         case -2073689542:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_25() {
      switch ((4780 * 4781 & 1) != 0 ? -46924832 : 280133153) {
         case -46924832:
            throw null;
         case 280133153:
            return this.index;
         default:
            throw null;
      }
   }

   private Material _native_api_26() {
      switch ((4581 * 4582 & 1) != 0 ? 435091854 : 1126115951) {
         case 435091854:
            throw null;
         case 1126115951:
            return this.material;
         default:
            throw null;
      }
   }

   private String _native_api_27() {
      switch ((2525 * 2526 & 1) != 0 ? -530091404 : 748124293) {
         case -530091404:
            throw null;
         case 748124293:
            return this.name;
         default:
            throw null;
      }
   }

   private List<String> _native_api_28() {
      switch ((2156 * 2157 & 1) != 0 ? 1062166416 : -744860685) {
         case -744860685:
            return this.lore;
         case 1062166416:
            throw null;
         default:
            throw null;
      }
   }

   private List<String> _native_api_29() {
      switch ((176 * 177 & 1) != 0 ? -738103582 : -796338369) {
         case -796338369:
            return this.commands;
         case -738103582:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_30() {
      switch ((1201 * 1202 & 1) != 0 ? 1510291103 : -575158223) {
         case -575158223:
            return this.modelData;
         case 1510291103:
            throw null;
         default:
            throw null;
      }
   }

   private List<Integer> _native_api_31() {
      switch ((9836 * 9837 & 1) != 0 ? 1392160858 : -555088345) {
         case -555088345:
            return this.slots;
         case 1392160858:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_32() {
      switch ((1808 * 1809 & 1) != 0 ? 1246144017 : 1884831591) {
         case 1246144017:
            throw null;
         case 1884831591:
            return this.selectedName;
         default:
            throw null;
      }
   }

   private List<String> _native_api_33() {
      switch ((6648 * 6649 & 1) != 0 ? 792965185 : -54848303) {
         case -54848303:
            return this.selectedLore;
         case 792965185:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_34() {
      switch ((6109 * 6110 & 1) != 0 ? -2058728882 : -1406087421) {
         case -2058728882:
            throw null;
         case -1406087421:
            return this.font;
         default:
            throw null;
      }
   }

   private static void _native_clinit_35() {
      _c_a24c77 = new String[6];
      _b_938bec = new byte[6][];
      _str_chunk_0();
      _sec_19d0ba();
   }

   private static String _jvm_bridge_36(SettingState var0) {
      return ("SettingState[index=" + (var0).index() + ", material=" + (var0).material() + ", name=" + (var0).name() + ", lore=" + (var0).lore() + ", commands=" + (var0).commands() + ", modelData=" + (var0).modelData() + ", slots=" + (var0).slots() + ", selectedName=" + (var0).selectedName() + ", selectedLore=" + (var0).selectedLore() + ", font=" + (var0).font() + "]");
   }

   private static int _jvm_bridge_37(SettingState var0) {
      return java.util.Objects.hash((var0).index(), (var0).material(), (var0).name(), (var0).lore(), (var0).commands(), (var0).modelData(), (var0).slots(), (var0).selectedName(), (var0).selectedLore(), (var0).font());
   }

   private static boolean _jvm_bridge_38(SettingState var0, Object var1) {
      return ((var1) instanceof SettingState _o && java.util.Objects.equals((var0).index(), _o.index()) && java.util.Objects.equals((var0).material(), _o.material()) && java.util.Objects.equals((var0).name(), _o.name()) && java.util.Objects.equals((var0).lore(), _o.lore()) && java.util.Objects.equals((var0).commands(), _o.commands()) && java.util.Objects.equals((var0).modelData(), _o.modelData()) && java.util.Objects.equals((var0).slots(), _o.slots()) && java.util.Objects.equals((var0).selectedName(), _o.selectedName()) && java.util.Objects.equals((var0).selectedLore(), _o.selectedLore()) && java.util.Objects.equals((var0).font(), _o.font()));
   }
}
