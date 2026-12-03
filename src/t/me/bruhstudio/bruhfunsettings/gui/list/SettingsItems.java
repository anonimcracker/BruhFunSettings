package t.me.bruhstudio.bruhfunsettings.gui.list;

import dev.by1337.item.ItemModel;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.components.CustomModelDataComponent;
import t.me.bruhstudio.bruhfunmenu.slot.SlotContent;
import t.me.bruhstudio.bruhfunmenu.slot.impl.SimpleSlotContent;
import t.me.bruhstudio.bruhfunsettings.model.SettingState;
import t.me.bruhstudio.bruhfunsettings.util.TextUtil;

final class SettingsItems {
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
   private final Function<String, String> format;
   private static String[] _c_a57577;
   private static byte[][] _b_464c5d;

   SettingsItems(Function<String, String> var1) {
      this.format = var1;
   }

   SlotContent content(SettingState var1, boolean var2) {
      return this._native_api_8(var1, var2);
   }

   private static void _sec_f55e17() {
   }

   static {
      _native_clinit_9();
   }

   private static String _str_5f3c80(int var0, int var1) {
      String var2 = _c_a57577[var0];
      switch (var2 != null ? 590750244 : -1198543749) {
         case -1198543749:
            byte[] var3 = _b_464c5d[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               112,
               92,
               -107,
               49,
               56,
               56,
               -1,
               84,
               113,
               -46,
               22,
               -67,
               110,
               -40,
               4,
               101,
               -13,
               6,
               -64,
               99,
               120,
               116,
               -82,
               90,
               -103,
               -24,
               109,
               -37,
               -61,
               -8,
               -61,
               -42
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 792612397 : -325984373) {
                  case -325984373:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_a57577[var0] = var7;
                     return var7;
                  case 792612397:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1045655747) {
                        case -1045655747:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 590750244:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_464c5d[0] = new byte[]{-126, -33, -41, 60, -119, -82, -74, 85, -52, 10, 89, -79, -58, 74};
      _b_464c5d[1] = new byte[]{-72, 110, -14, -82, -24, 14, -52, -53, -71, -11, 96, 44, -70, -30, 99, -22, 117, 51, -78, -4, -78, 82, -49, -55};
      _b_464c5d[2] = new byte[]{-124, -27, -85, 16, -113, -109, -41, 119, -40};
      _b_464c5d[3] = new byte[]{28, -54, 114, -26, 27, -93, 27};
      _b_464c5d[4] = new byte[]{-28, -50, 14, 64, -72};
      _b_464c5d[5] = new byte[]{-98, -51, -47, 38, -42, -88};
   }

   private SlotContent _native_api_8(SettingState var1, boolean var2) {
      switch ((8451 * 8452 & 1) != 0 ? 1865777974 : 1406223189) {
         case 1406223189:
            ItemStack var3 = new ItemStack(_jvm_bridge_10(var1));
            ItemMeta var4 = var3.getItemMeta();
            switch (var4 != null ? -1143344210 : -1485518619) {
               case -1485518619:
                  return new SimpleSlotContent(_jvm_bridge_17(var3));
               case -1143344210:
                  String var5 = this.format.apply(_jvm_bridge_11(var1, var2));
                  switch (!var5.isEmpty() ? -856810801 : -1361549891) {
                     case -856810801:
                        var4.displayName(_jvm_bridge_12(var5));
                     case -1361549891:
                        List var6 = _jvm_bridge_13(var1, var2);
                        switch (!var6.isEmpty() ? 1049168712 : 175842656) {
                           case 1049168712:
                              ArrayList var7 = new ArrayList(var6.size());
                              Iterator var8 = var6.iterator();

                              label74:
                              while (true) {
                                 switch (var8.hasNext() ? 371775967 : 153073574) {
                                    case 153073574:
                                       var4.lore(var7);
                                       break label74;
                                    case 371775967:
                                       String var9 = (String)var8.next();
                                       var7.add(_jvm_bridge_14(this.format.apply(var9)));
                                       switch (1136110224) {
                                          case 1136110224:
                                             continue;
                                          default:
                                             throw null;
                                       }
                                    default:
                                       throw null;
                                 }
                              }
                           case 175842656:
                              switch (_jvm_bridge_15(var1) > 0 ? 1439899449 : 624892893) {
                                 case 1439899449:
                                    CustomModelDataComponent var10 = var4.getCustomModelDataComponent();
                                    var10.setFloats(List.of((float)_jvm_bridge_16(var1)));
                                    var4.setCustomModelDataComponent(var10);
                                 case 624892893:
                                    switch (var2 ? -409242378 : 1812035228) {
                                       case -409242378:
                                          var4.setEnchantmentGlintOverride(Boolean.valueOf((((94413036 ^ -94413035) + ((94413036 & -94413035) << 1)) != 0)));
                                       case 1812035228:
                                          var3.setItemMeta(var4);
                                          return new SimpleSlotContent(_jvm_bridge_17(var3));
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
               default:
                  throw null;
            }
         case 1865777974:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_9() {
      _c_a57577 = new String[6];
      _b_464c5d = new byte[6][];
      _str_chunk_0();
      _sec_f55e17();
   }

   private static Material _jvm_bridge_10(SettingState var0) {
      return var0.material();
   }

   private static String _jvm_bridge_11(SettingState var0, boolean var1) {
      return var0.nameFor(var1);
   }

   private static Component _jvm_bridge_12(String var0) {
      return TextUtil.component(var0);
   }

   private static List _jvm_bridge_13(SettingState var0, boolean var1) {
      return var0.loreFor(var1);
   }

   private static Component _jvm_bridge_14(String var0) {
      return TextUtil.component(var0);
   }

   private static int _jvm_bridge_15(SettingState var0) {
      return var0.modelData();
   }

   private static int _jvm_bridge_16(SettingState var0) {
      return var0.modelData();
   }

   private static ItemModel _jvm_bridge_17(ItemStack var0) {
      return ItemModel.fromItemStack(var0);
   }
}
