package t.me.bruhstudio.bruhfunsettings.travel;

import com.destroystokyo.paper.profile.PlayerProfile;
import com.destroystokyo.paper.profile.ProfileProperty;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.function.Function;
import me.clip.placeholderapi.PlaceholderAPI;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.inventory.meta.components.CustomModelDataComponent;
import t.me.bruhstudio.bruhfunsettings.api.SettingsScope;
import t.me.bruhstudio.bruhfunsettings.util.TextUtil;

final class TravelIcons {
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
   private static String[] _c_1d8f62;
   private static byte[][] _b_bc612b;

   private TravelIcons() {
   }

   static ItemStack create(SettingsScope var0, Player var1, String var2, Map<String, String> var3) {
      return _native_api_10(var0, var1, var2, var3);
   }

   private static Function _lambda_bridge_3(Map var0, Player var1) {
      switch ((9769 * 9770 & 1) != 0 ? -1870751440 : -1419523524) {
         case -1870751440:
            throw null;
         case -1419523524:
            return _jvm_bridge_12(var0, var1);
         default:
            throw null;
      }
   }

   private static void _sec_39b91b() {
   }

   static {
      _native_clinit_13();
   }

   private static String _str_ee10a2(int var0, int var1) {
      String var2 = _c_1d8f62[var0];
      switch (var2 != null ? 278106135 : -1020823051) {
         case -1020823051:
            byte[] var3 = _b_bc612b[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               73, -70, 21, -17, 105, 125, -111, 65, -81, 22, 92, 50, 73, -115, 78, -67, -118, 33, 61, -76, -68, -56, -72, 78, -37, 72, 9, -92, 86, 7, -93, 13
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1228499850 : -686175355) {
                  case -1228499850:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-856800983) {
                        case -856800983:
                           continue;
                        default:
                           throw null;
                     }
                  case -686175355:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_1d8f62[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 278106135:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_bc612b[0] = new byte[]{121, 122, 16, -82, 67, -16};
      _b_bc612b[1] = new byte[]{13, -76, 58, 115, 110, 96, -70, -107, -73, 3, 98, -17};
      _b_bc612b[2] = new byte[]{-41, -81, 115, -111, -68};
      _b_bc612b[3] = new byte[]{-12, -85, -86, 104, -97};
      _b_bc612b[4] = new byte[]{-21, -64, -60, -64, -111, 6, 87, 115};
      _b_bc612b[5] = new byte[]{99, 1, 17, -93, 66, -47, -120, 10};
      _b_bc612b[6] = new byte[]{-58, -96, 93, 16};
      _b_bc612b[7] = new byte[]{-52, 74, -117, -10, -18, -63, 18, 82, 62, -30, -34};
      _b_bc612b[8] = new byte[]{-13, 64, -96, 84, -112, -110, 47, -10, 90, -73, -28, -120, -87, 102};
      _b_bc612b[9] = new byte[]{114, -86, -6, 38, 74, 105, 42, -120, -108, 19, -94, -11, 110, -107, -95, 100, -1, 54, -57, 125, -123, -52, 81, -117};
      _b_bc612b[10] = new byte[]{-109, -104, 36, -101, -16, 77, -74, 55, 40};
      _b_bc612b[11] = new byte[]{24, 62, 122, 105, 119, -12, -3};
      _b_bc612b[12] = new byte[]{-99, -30, -121, -53, -87};
      _b_bc612b[13] = new byte[]{101, 59, -39, -96, 69, -3};
   }

   private static ItemStack _native_api_10(SettingsScope var0, Player var1, String var2, Map<String, String> var3) {
      switch ((8055 * 8056 & 1) != 0 ? -1349250635 : 171011348) {
         case -1349250635:
            throw null;
         case 171011348:
            String var4 = _str_ee10a2(0, 795517785) + var2;
            ItemStack var5 = new ItemStack(Material.valueOf(var0.string(var4 + _str_ee10a2(1, -1319142294))));
            ItemMeta var6 = var5.getItemMeta();
            var6.displayName(
               _jvm_bridge_14(var0.text(var1, var4 + _str_ee10a2(2, 319257520), var3)).decoration(TextDecoration.ITALIC, ((-71018203 + 71018203) != 0))
            );
            var6.lore(var0.strings(var4 + _str_ee10a2(3, -170885741)).stream().map(_jvm_bridge_15(var3, var1)).toList());
            switch (var6 instanceof SkullMeta ? -884375666 : 2036397066) {
               case -884375666:
                  SkullMeta var7 = (SkullMeta)var6;
                  label53:
                  switch (var0.contains(var4 + _str_ee10a2(4, 1471417996)) ? -1539573524 : -1291395140) {
                     case -1539573524:
                        String var12 = var0.string(var4 + _str_ee10a2(4, 1471417996));
                        Base64.getDecoder().decode(var12);
                        PlayerProfile var9 = Bukkit.createProfile(UUID.nameUUIDFromBytes(var12.getBytes(StandardCharsets.UTF_8)));
                        var9.setProperty(new ProfileProperty(_str_ee10a2(5, 947707486), var12));
                        var7.setPlayerProfile(var9);
                        switch (-566157946) {
                           case -566157946:
                              break label53;
                           default:
                              throw null;
                        }
                     case -1291395140:
                        switch (var3.containsKey(_str_ee10a2(6, -1708819487)) ? 441037931 : -1830867528) {
                           case -1830867528:
                              break label53;
                           case 441037931:
                              Player var8 = Bukkit.getPlayerExact((String)var3.get(_str_ee10a2(6, -1708819487)));
                              switch (var8 != null ? -1586577895 : -1341827191) {
                                 case -1586577895:
                                    var7.setPlayerProfile(var8.getPlayerProfile());
                                 case -1341827191:
                                    break label53;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 2036397066:
                  switch (var5.getType() == Material.PAPER ? 2139948545 : -1374418281) {
                     case 2139948545:
                        CustomModelDataComponent var11 = var6.getCustomModelDataComponent();
                        var11.setFloats(List.of((float)var0.decimal(_str_ee10a2(7, 2096009717))));
                        var6.setCustomModelDataComponent(var11);
                     case -1374418281:
                        var5.setItemMeta(var6);
                        return var5;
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

   private static Component _native_api_11(Map var0, Player var1, String var2) {
      switch ((611 * 612 & 1) != 0 ? -1699838262 : -272428436) {
         case -1699838262:
            throw null;
         case -272428436:
            String var3 = var2;
            Iterator var4 = var0.entrySet().iterator();

            while (true) {
               switch (var4.hasNext() ? 1303785480 : 27917073) {
                  case 27917073:
                     return _jvm_bridge_17(_jvm_bridge_16(var1, var3))
                        .decoration(TextDecoration.ITALIC, (((141010766 ^ -141010766) + ((141010766 & -141010766) << 1)) != 0));
                  case 1303785480:
                     Entry var5 = (Entry)var4.next();
                     String var6 = (String)var5.getKey();
                     var3 = var3.replace(
                        new String(new char[]{(char)(29387 ^ 29360)}) + var6 + new String(new char[]{(char)(6021 ^ 6136)}), (CharSequence)var5.getValue()
                     );
                     switch (1628192852) {
                        case 1628192852:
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

   private static Function _jvm_bridge_12(Map var0, Player var1) {
      return var2 -> _native_api_11(var0, var1, var2);
   }

   private static void _native_clinit_13() {
      _c_1d8f62 = new String[14];
      _b_bc612b = new byte[14][];
      _str_chunk_0();
      _sec_39b91b();
   }

   private static Component _jvm_bridge_14(String var0) {
      return TextUtil.component(var0);
   }

   private static Function _jvm_bridge_15(Map var0, Player var1) {
      return _lambda_bridge_3(var0, var1);
   }

   private static String _jvm_bridge_16(Player var0, String var1) {
      return PlaceholderAPI.setPlaceholders(var0, var1);
   }

   private static Component _jvm_bridge_17(String var0) {
      return TextUtil.component(var0);
   }
}
