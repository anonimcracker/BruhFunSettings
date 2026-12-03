package t.me.bruhstudio.bruhfunsettings.setting.config;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.inventory.ItemStack;

final class SettingsTree {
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
   private static String[] _c_d9548c;
   private static byte[][] _b_acd720;

   private SettingsTree() {
   }

   static Object copy(Object var0) {
      return _native_api_12(var0);
   }

   private static BiConsumer _lambda_bridge_4(LinkedHashMap var0) {
      return _jvm_bridge_15(var0);
   }

   private static Consumer _lambda_bridge_5(ArrayList var0) {
      return _jvm_bridge_16(var0);
   }

   private static void _sec_86be40() {
   }

   static {
      _native_clinit_17();
   }

   private static String _str_a077af(int var0, int var1) {
      String var2 = _c_d9548c[var0];
      switch (var2 != null ? 1390724536 : 4304528) {
         case 4304528:
            byte[] var3 = _b_acd720[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -55,
               96,
               36,
               -62,
               -53,
               -47,
               64,
               -114,
               -122,
               -55,
               -87,
               -17,
               -53,
               -47,
               -54,
               -116,
               56,
               -107,
               -22,
               102,
               -102,
               14,
               40,
               -9,
               -65,
               -33,
               -56,
               63,
               9,
               -67,
               -57,
               45
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1337267030 : 776029482) {
                  case 776029482:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_d9548c[var0] = var7;
                     return var7;
                  case 1337267030:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-188207914) {
                        case -188207914:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 1390724536:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_acd720[0] = new byte[]{61, 97, 87, -111, 124, -59, 56, -47, 61, -109, -41, -67, 101, -63};
      _b_acd720[1] = new byte[]{-42, -109, 115, 3, -52, 38, 67, 79, -103, 47, -17, 32, -56, 42, -99, 93, 105, 97, -88, -89, -121, -23, 121, 58};
      _b_acd720[2] = new byte[]{124, -81, 44, -67, 61, 12, 94, -13, 110};
      _b_acd720[3] = new byte[]{-100, 13, -13, 75, -47, -79, -108};
      _b_acd720[4] = new byte[]{16, 62, -115, -19, 6};
      _b_acd720[5] = new byte[]{52, -95, 81, -117, 54, 17};
   }

   private static Object _native_api_12(Object var0) {
      switch ((8693 * 8694 & 1) != 0 ? -496281183 : -606720957) {
         case -606720957:
            switch (var0 instanceof ConfigurationSection ? 1032986728 : 1616381520) {
               case 1032986728:
                  ConfigurationSection var1 = (ConfigurationSection)var0;
                  return _jvm_bridge_18(var1.getValues((((151221956 ^ -151221956) + ((151221956 & -151221956) << 1)) != 0)));
               case 1616381520:
                  switch (var0 instanceof Map ? 77975318 : 1649785007) {
                     case 77975318:
                        Map var2 = (Map)var0;
                        LinkedHashMap var7 = new LinkedHashMap();
                        var2.forEach(_jvm_bridge_19(var7));
                        return Collections.unmodifiableMap(var7);
                     case 1649785007:
                        switch (var0 instanceof List ? 1069655780 : 1235610089) {
                           case 1069655780:
                              List var3 = (List)var0;
                              ArrayList var5 = new ArrayList(var3.size());
                              var3.forEach(_jvm_bridge_20(var5));
                              return Collections.unmodifiableList(var5);
                           case 1235610089:
                              switch (var0 instanceof ItemStack ? 1378637414 : 1927744388) {
                                 case 1378637414:
                                    ItemStack var4 = (ItemStack)var0;
                                    return var4.clone();
                                 case 1927744388:
                                    switch (var0 != null ? -185372062 : 1140224702) {
                                       case -185372062:
                                          switch (!(var0 instanceof String) ? 702900102 : -223028802) {
                                             case -223028802:
                                                break;
                                             case 702900102:
                                                switch (!(var0 instanceof Number) ? -2059526940 : 874556936) {
                                                   case -2059526940:
                                                      switch (!(var0 instanceof Boolean) ? 1185938612 : -2114321786) {
                                                         case -2114321786:
                                                            return var0;
                                                         case 1185938612:
                                                            String var6 = var0.getClass().getName();
                                                            throw new IllegalArgumentException(
                                                               new String(
                                                                     new char[]{
                                                                        (char)(9252 ^ 8217),
                                                                        (char)('ꥏ' ^ '굺'),
                                                                        (char)(26131 ^ 25132),
                                                                        (char)('횱' ^ '튏'),
                                                                        (char)(10644 ^ 11680),
                                                                        (char)(21159 ^ 22163),
                                                                        (char)('ꀉ' ^ 'ꐼ'),
                                                                        (char)(7982 ^ 7022),
                                                                        (char)('\uee9a' ^ '\ueaac'),
                                                                        (char)('螏' ^ '获'),
                                                                        (char)(18719 ^ 19757),
                                                                        (char)('謚' ^ '輪'),
                                                                        (char)('값' ^ 'ꠧ'),
                                                                        (char)('\ue164' ^ '\ue558'),
                                                                        (char)('흠' ^ '팫'),
                                                                        (char)('쁭' ^ '쑔'),
                                                                        (char)('\udd1e' ^ '\udd3e'),
                                                                        (char)('힑' ^ '폓'),
                                                                        (char)('ꗊ' ^ 'ꇲ'),
                                                                        (char)(25296 ^ 26351),
                                                                        (char)('켚' ^ '켺'),
                                                                        (char)(12859 ^ 13830),
                                                                        (char)('\uda8d' ^ '\udebd'),
                                                                        (char)(11514 ^ 10427),
                                                                        (char)('\ud948' ^ '\udd0a'),
                                                                        (char)('ꎀ' ^ 'Ꟁ'),
                                                                        (char)('鳠' ^ '飞'),
                                                                        (char)('\ude17' ^ '\uda2e'),
                                                                        (char)('껟' ^ 'ꫥ'),
                                                                        (char)(12808 ^ 13872),
                                                                        (char)(13382 ^ 13436),
                                                                        (char)(18238 ^ 18206)
                                                                     }
                                                                  )
                                                                  + var6
                                                            );
                                                         default:
                                                            throw null;
                                                      }
                                                   case 874556936:
                                                      return var0;
                                                   default:
                                                      throw null;
                                                }
                                             default:
                                                throw null;
                                          }
                                       case 1140224702:
                                          return var0;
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
         case -496281183:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_13(ArrayList var0, Object var1) {
      switch ((6160 * 6161 & 1) != 0 ? 767955556 : -94629535) {
         case -94629535:
            var0.add(_jvm_bridge_21(var1));
            return;
         case 767955556:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_14(LinkedHashMap var0, Object var1, Object var2) {
      switch ((9825 * 9826 & 1) != 0 ? 94539153 : 1772076859) {
         case 94539153:
            throw null;
         case 1772076859:
            var0.put(var1, _jvm_bridge_22(var2));
            return;
         default:
            throw null;
      }
   }

   private static BiConsumer _jvm_bridge_15(LinkedHashMap var0) {
      return (var1, var2) -> _native_api_14(var0, var1, var2);
   }

   private static Consumer _jvm_bridge_16(ArrayList var0) {
      return var1 -> _native_api_13(var0, var1);
   }

   private static void _native_clinit_17() {
      _c_d9548c = new String[6];
      _b_acd720 = new byte[6][];
      _str_chunk_0();
      _sec_86be40();
   }

   private static Object _jvm_bridge_18(Object var0) {
      return copy(var0);
   }

   private static BiConsumer _jvm_bridge_19(LinkedHashMap var0) {
      return _lambda_bridge_4(var0);
   }

   private static Consumer _jvm_bridge_20(ArrayList var0) {
      return _lambda_bridge_5(var0);
   }

   private static Object _jvm_bridge_21(Object var0) {
      return copy(var0);
   }

   private static Object _jvm_bridge_22(Object var0) {
      return copy(var0);
   }
}
