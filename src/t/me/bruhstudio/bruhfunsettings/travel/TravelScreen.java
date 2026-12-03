package t.me.bruhstudio.bruhfunsettings.travel;

import dev.by1337.item.ItemModel;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Predicate;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import t.me.bruhstudio.bruhfunmenu.menu.AbstractMenu;
import t.me.bruhstudio.bruhfunmenu.menu.MenuMatrix;
import t.me.bruhstudio.bruhfunmenu.slot.SlotContent;
import t.me.bruhstudio.bruhfunmenu.slot.impl.SimpleSlotContent;

final class TravelScreen extends AbstractMenu {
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
   private final TravelMenus owner;
   private final ItemStack[] icons;
   private final Map<Integer, Consumer<ClickType>> handlers = new HashMap<>();
   private static String[] _c_ee80c7;
   private static byte[][] _b_e33275;

   TravelScreen(TravelMenus var1, Player var2, String var3, int var4) {
      super(new TravelMenuConfig(var1.plugin, var1.loader, var3, var4), var2, null);
      this.owner = var1;
      this.icons = new ItemStack[var4];
   }

   void item(int var1, ItemStack var2, Consumer<ClickType> var3) {
      this._native_api_15(var1, var2, var3);
   }

   void action(int var1, Consumer<ClickType> var2) {
      this._native_api_16(var1, var2);
   }

   protected void generate() {
      this._native_api_17();
   }

   public void onClick(InventoryClickEvent var1) {
      this._native_api_18(var1);
   }

   public void onClick(InventoryDragEvent var1) {
      this._native_api_19(var1);
   }

   private static Runnable _lambda_bridge_8(TravelScreen var0, Consumer var1, InventoryClickEvent var2) {
      switch ((6974 * 6975 & 1) != 0 ? 36573073 : -468258113) {
         case -468258113:
            return _jvm_bridge_22(var0, var1, var2);
         case 36573073:
            throw null;
         default:
            throw null;
      }
   }

   private static Predicate _lambda_bridge_9(TravelScreen var0) {
      return _jvm_bridge_23(var0);
   }

   private static void _sec_30adca() {
   }

   static {
      _native_clinit_24();
   }

   private static String _str_cb1406(int var0, int var1) {
      String var2 = _c_ee80c7[var0];
      switch (var2 != null ? -568630735 : -181677907) {
         case -568630735:
            return var2;
         case -181677907:
            byte[] var3 = _b_e33275[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               57, -53, 4, 71, -71, -60, -12, 3, 125, 68, 126, 36, 119, 95, -110, 95, -47, -4, 25, 101, -21, 100, 80, 3, 53, 51, -78, -37, -120, -17, -79, 115
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 195213931 : 52728825) {
                  case 52728825:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_ee80c7[var0] = var7;
                     return var7;
                  case 195213931:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (592892999) {
                        case 592892999:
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
      _b_e33275[0] = new byte[]{82, 98, -81, 26, -111, 120, 84, 82, 89, -74, -40, 120, 70, -25};
      _b_e33275[1] = new byte[]{-43, 28, -117, -120, 77, 23, 47, -52, -111, -122, -32, -27, -121, -128, 29, -128, 115, 44, -125, -86, 5, -89, -39, -64};
      _b_e33275[2] = new byte[]{40, -83, -43, 54, -21, -80, 51, 112, 49};
      _b_e33275[3] = new byte[]{-112, 100, 10, -64, 95, 102, -7};
      _b_e33275[4] = new byte[]{-35, 78, 118, 102, 73};
      _b_e33275[5] = new byte[]{127, 21, -87, 0, -1, 27};
   }

   private void _native_api_15(int var1, ItemStack var2, Consumer<ClickType> var3) {
      switch ((4206 * 4207 & 1) != 0 ? -1548410857 : -1948817021) {
         case -1948817021:
            this.icons[var1] = var2;
            this.handlers.put(var1, var3);
            return;
         case -1548410857:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_16(int var1, Consumer<ClickType> var2) {
      switch ((7602 * 7603 & 1) != 0 ? 1005189910 : -388456268) {
         case -388456268:
            this.handlers.put(var1, var2);
            return;
         case 1005189910:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_17() {
      switch ((7475 * 7476 & 1) != 0 ? 241564543 : 1724318726) {
         case 241564543:
            throw null;
         case 1724318726:
            SlotContent[] var1 = _jvm_bridge_25(this.layers);
            int var2 = -122602037 + 122602037;

            while (true) {
               switch (var2 < this.icons.length ? -1848857269 : -719211622) {
                  case -1848857269:
                     label37:
                     switch (this.icons[var2] == null ? 840425766 : 783479918) {
                        case 783479918:
                           SimpleSlotContent var3 = new SimpleSlotContent(_jvm_bridge_26(this.icons[var2]));
                           _jvm_bridge_27(var3, this.icons[var2].clone());
                           _jvm_bridge_28(var3, ((1463139215 ^ 1463139215) != 0));
                           var1[var2] = var3;
                           break;
                        case 840425766:
                           var1[var2] = null;
                           switch (518825643) {
                              case 518825643:
                                 break label37;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }

                     var2++;
                     switch (929770421) {
                        case 929770421:
                           continue;
                        default:
                           throw null;
                     }
                  case -719211622:
                     return;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private void _native_api_18(InventoryClickEvent var1) {
      switch ((3356 * 3357 & 1) != 0 ? -525954239 : 1113212934) {
         case -525954239:
            throw null;
         case 1113212934:
            switch (var1.getRawSlot() < this.icons.length ? -198229557 : -1081945976) {
               case -1081945976:
                  switch (!var1.isShiftClick() ? 1372184753 : -1903609351) {
                     case 1372184753:
                        switch (var1.getClick() == ClickType.DOUBLE_CLICK ? 754069136 : -1142414889) {
                           case -1142414889:
                              return;
                           case 754069136:
                              break;
                           default:
                              throw null;
                        }
                     case -1903609351:
                        var1.setCancelled((((68945314 ^ -68945313) + ((68945314 & -68945313) << 1)) != 0));
                        return;
                     default:
                        throw null;
                  }
               case -198229557:
                  var1.setCancelled(((-165442552 + 165442553) != 0));
                  switch (var1.getClick() != ClickType.LEFT ? -448699458 : 1968543504) {
                     case -448699458:
                        switch (var1.getClick() == ClickType.RIGHT ? -2098405288 : 2080833259) {
                           case -2098405288:
                              break;
                           case 2080833259:
                              return;
                           default:
                              throw null;
                        }
                     case 1968543504:
                        Consumer var2 = this.handlers.get(var1.getRawSlot());
                        switch (var2 != null ? 140155167 : 837267831) {
                           case 140155167:
                              Bukkit.getScheduler().runTask(this.owner.plugin, _jvm_bridge_29(this, var2, var1));
                           case 837267831:
                              switch (2144063616) {
                                 case 2144063616:
                                    return;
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
   }

   private void _native_api_19(InventoryDragEvent var1) {
      switch ((296 * 297 & 1) != 0 ? -602637678 : -797515786) {
         case -797515786:
            switch (var1.getRawSlots().stream().anyMatch(_jvm_bridge_30(this)) ? 2143402145 : -806352671) {
               case 2143402145:
                  var1.setCancelled(((1722049315 ^ 1722049314) != 0));
               case -806352671:
                  return;
               default:
                  throw null;
            }
         case -602637678:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_20(Integer var1) {
      switch ((5429 * 5430 & 1) != 0 ? -201764859 : 1326888306) {
         case -201764859:
            throw null;
         case 1326888306:
            return ((switch (var1 < this.icons.length ? 286600468 : 1880104802) {
               case 286600468 -> {
                  yield -201223048 + 201223049;
                  switch (613398109) {
                     case 613398109:
                     default:
                        throw null;
                  }
               }
               case 1880104802 -> -249581875 + 249581875;
               default -> throw null;
            }) != 0);
         default:
            throw null;
      }
   }

   private void _native_api_21(Consumer var1, InventoryClickEvent var2) {
      switch ((5760 * 5761 & 1) != 0 ? -1095392523 : 39405894) {
         case -1095392523:
            throw null;
         case 39405894:
            switch (this.viewer.isOnline() ? 1644600938 : 103808385) {
               case 1644600938:
                  switch (this.viewer.getOpenInventory().getTopInventory().equals(_jvm_bridge_31(this)) ? 57608561 : 1951021456) {
                     case 57608561:
                        _jvm_bridge_32(this.owner, this.viewer);
                        var1.accept(var2.getClick());
                     case 1951021456:
                        break;
                     default:
                        throw null;
                  }
               case 103808385:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static Runnable _jvm_bridge_22(TravelScreen var0, Consumer var1, InventoryClickEvent var2) {
      return () -> this._native_api_21(var1, var2);
   }

   private static Predicate _jvm_bridge_23(TravelScreen var0) {
      return var1 -> this._native_api_20(var1);
   }

   private static void _native_clinit_24() {
      _c_ee80c7 = new String[6];
      _b_e33275 = new byte[6][];
      _str_chunk_0();
      _sec_30adca();
   }

   private static SlotContent[] _jvm_bridge_25(MenuMatrix var0) {
      return var0.getBaseLayer();
   }

   private static ItemModel _jvm_bridge_26(ItemStack var0) {
      return ItemModel.fromItemStack(var0);
   }

   private static void _jvm_bridge_27(SimpleSlotContent var0, Object var1) {
      var0.setPayload(var1);
   }

   private static void _jvm_bridge_28(SimpleSlotContent var0, boolean var1) {
      var0.setDirty(var1);
   }

   private static Runnable _jvm_bridge_29(TravelScreen var0, Consumer var1, InventoryClickEvent var2) {
      return _lambda_bridge_8(var0, var1, var2);
   }

   private static Predicate _jvm_bridge_30(TravelScreen var0) {
      return _lambda_bridge_9(var0);
   }

   private static Inventory _jvm_bridge_31(TravelScreen var0) {
      return var0.getInventory();
   }

   private static void _jvm_bridge_32(TravelMenus var0, Player var1) {
      var0.sound(var1);
   }
}
