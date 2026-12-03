package t.me.bruhstudio.bruhfunsettings.api;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.inventory.ItemStack;

final class SettingsSnapshot {
   private static String[] _c_e2d3a;
   private static byte[][] _b_4593f0;

   private SettingsSnapshot() {
   }

   static void fill(ConfigurationSection var0, Object var1) {
      _native_api_13(var0, var1);
   }

   static Object copy(Object var0) {
      return _native_api_14(var0);
   }

   private static BiConsumer _lambda_bridge_5(LinkedHashMap var0) {
      return _jvm_bridge_17(var0);
   }

   private static Consumer _lambda_bridge_6(ArrayList var0) {
      return _jvm_bridge_18(var0);
   }

   private static void _sec_6eb8c2() {
   }

   static {
      _native_clinit_19();
   }

   private static String _str_b3b85a(int var0, int var1) {
      String var2 = _c_e2d3a[var0];
      switch (var2 != null ? 1908964934 : -2094537566) {
         case -2094537566:
            byte[] var3 = _b_4593f0[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -73,
               -110,
               -55,
               -98,
               18,
               96,
               53,
               -120,
               -94,
               56,
               60,
               -70,
               43,
               20,
               -116,
               -21,
               113,
               28,
               41,
               0,
               -97,
               -74,
               69,
               -49,
               -80,
               122,
               83,
               7,
               48,
               86,
               -64,
               -122
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1139087696 : 533181772) {
                  case 533181772:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_e2d3a[var0] = var7;
                     return var7;
                  case 1139087696:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (116335528) {
                        case 116335528:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 1908964934:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_4593f0[0] = new byte[]{82, 101, -96, -33, -76, -126, 87, -59, 8, -108, 88, -6, -108, -14};
      _b_4593f0[1] = new byte[]{22, 8, -124, 77, -85, -2, 44, 91, 3, -73, 96, 103, -106, -122, -63, 40, -98, -127, 113, -45, 60, 56, 14, 16};
      _b_4593f0[2] = new byte[]{-80, -13, -38, -13, 86, 19, 48, -25, -8};
      _b_4593f0[3] = new byte[]{-55, -81, 4, 5, 35, 80, -5};
      _b_4593f0[4] = new byte[]{-22, 6, 121, -93, 91};
      _b_4593f0[5] = new byte[]{57, 47, -90, -59, -100, -36};
   }

   // $VF: Could not properly define all variable types!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void _native_api_13(ConfigurationSection var0, Object var1) {
      label103: {
         <unknown> var8;

         var8_1 = switch ((8771 * 8772 & 1) != 0 ? -1298701169 : 587161593) {
            case -1298701169 -> throw null;
            case 587161593 -> {
               Map var2;
               label65:
               switch (var1 instanceof ConfigurationSection ? -1318228217 : -240310974) {
                  case -1318228217:
                     ConfigurationSection var4 = (ConfigurationSection)var1;
                     var2 = var4.getValues(((-198767070 + 198767070) != 0));
                     switch (1255987121) {
                        case 1255987121:
                           break label65;
                        default:
                           throw null;
                     }
                  case -240310974:
                     switch (var1 instanceof Map ? -172829053 : -1261367667) {
                        case -1261367667:
                           _jvm_bridge_20(var1);
                           throw new IllegalArgumentException(
                              new String(
                                 new char[]{
                                    (char)(26179 ^ 25209),
                                    (char)('냗' ^ '듩'),
                                    (char)('芢' ^ '蛢'),
                                    (char)(13023 ^ 14058),
                                    (char)(13869 ^ 12816),
                                    (char)(19778 ^ 18702),
                                    (char)(21034 ^ 21002),
                                    (char)(11035 ^ 12070),
                                    (char)('걦' ^ 'ꡖ'),
                                    (char)(19804 ^ 18717),
                                    (char)(32631 ^ 31541),
                                    (char)(16448 ^ 17408),
                                    (char)(5564 ^ 4482),
                                    (char)(24469 ^ 23456),
                                    (char)('鑜' ^ '遦'),
                                    (char)('츨' ^ '츈'),
                                    (char)('깴' ^ 'ꩀ'),
                                    (char)('\uea2e' ^ '\uee10'),
                                    (char)(22856 ^ 23923),
                                    (char)(18023 ^ 16977),
                                    (char)('\ue3e7' ^ '\ue7d2'),
                                    (char)('꘧' ^ 'ꈚ'),
                                    (char)(13421 ^ 13389),
                                    (char)('\ue79a' ^ '\ue3ab'),
                                    (char)('釾' ^ '閵'),
                                    (char)(6779 ^ 7737),
                                    (char)(10402 ^ 11502),
                                    (char)(4263 ^ 4231),
                                    (char)('\uea4b' ^ '\uee0b'),
                                    (char)(25071 ^ 26079),
                                    (char)('\ueb21' ^ '\uef16'),
                                    (char)('몡' ^ '뺕'),
                                    (char)(17881 ^ 16876),
                                    (char)(7421 ^ 6342),
                                    (char)('ꤍ' ^ '괳'),
                                    (char)(21895 ^ 20923)
                                 }
                              )
                           );
                        case -172829053:
                           Map var3 = (Map)var1;
                           var2 = var3;
                           switch (216463203) {
                              case 216463203:
                                 break label65;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }

               yield var2.entrySet().iterator();

               while (true) {
                  switch (var8.hasNext() ? -146163533 : 1893454454) {
                     case -146163533:
                        Entry var5 = (Entry)var8.next();
                        String var6 = String.valueOf(var5.getKey());
                        Object var7 = var5.getValue();
                        label81:
                        switch (!(var7 instanceof ConfigurationSection) ? 167242124 : 2081010686) {
                           case 167242124:
                              switch (var7 instanceof Map ? 1500654201 : -563800000) {
                                 case -563800000:
                                    var0.set(var6, _jvm_bridge_22(var7));
                                    break label81;
                                 case 1500654201:
                                    break;
                                 default:
                                    throw null;
                              }
                           case 2081010686:
                              _jvm_bridge_21(var0.createSection(var6), var7);
                              switch (-1322440303) {
                                 case -1322440303:
                                    break label81;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }

                        switch (-1668787397) {
                           case -1668787397:
                              continue;
                           default:
                              throw null;
                        }
                     case 1893454454:
                        return;
                     default:
                        throw null;
                  }
               }
            }
            default -> throw null;
         };
      }
   }

   private static Object _native_api_14(Object var0) {
      switch ((1269 * 1270 & 1) != 0 ? -1937349479 : -1991573150) {
         case -1991573150:
            switch (var0 instanceof ConfigurationSection ? -2069369390 : 2035031448) {
               case -2069369390:
                  ConfigurationSection var1 = (ConfigurationSection)var0;
                  return _jvm_bridge_23(var1.getValues(((-87217402 + 87217402) != 0)));
               case 2035031448:
                  switch (var0 instanceof Map ? -1407505149 : -85322961) {
                     case -1407505149:
                        Map var2 = (Map)var0;
                        LinkedHashMap var7 = new LinkedHashMap();
                        var2.forEach(_jvm_bridge_24(var7));
                        return var7;
                     case -85322961:
                        switch (var0 instanceof List ? -1465078370 : 268872330) {
                           case -1465078370:
                              List var3 = (List)var0;
                              ArrayList var5 = new ArrayList(var3.size());
                              var3.forEach(_jvm_bridge_25(var5));
                              return var5;
                           case 268872330:
                              switch (var0 instanceof ItemStack ? 1039254077 : -405964246) {
                                 case -405964246:
                                    switch (var0 != null ? 201174769 : 789978745) {
                                       case 201174769:
                                          switch (!(var0 instanceof Number) ? 2071580010 : 1567144455) {
                                             case 1567144455:
                                                break;
                                             case 2071580010:
                                                switch (!(var0 instanceof String) ? 182088734 : 1963396773) {
                                                   case 182088734:
                                                      switch (!(var0 instanceof Boolean) ? 2136066513 : 1642889596) {
                                                         case 1642889596:
                                                            return var0;
                                                         case 2136066513:
                                                            switch (!(var0 instanceof Character) ? 2049199715 : -1921497539) {
                                                               case -1921497539:
                                                                  return var0;
                                                               case 2049199715:
                                                                  String var6 = var0.getClass().getName();
                                                                  throw new IllegalArgumentException(
                                                                     new String(
                                                                           new char[]{
                                                                              (char)(4565 ^ 5608),
                                                                              (char)(12345 ^ 13324),
                                                                              (char)('\uebbe' ^ '\uef81'),
                                                                              (char)(32684 ^ 31634),
                                                                              (char)(16579 ^ 17655),
                                                                              (char)(11836 ^ 10760),
                                                                              (char)('몹' ^ '뺌'),
                                                                              (char)('釉' ^ '閉'),
                                                                              (char)('钸' ^ '邎'),
                                                                              (char)(26382 ^ 25398),
                                                                              (char)(20157 ^ 19087),
                                                                              (char)('鄅' ^ '锵'),
                                                                              (char)(23821 ^ 22840),
                                                                              (char)(20122 ^ 19110),
                                                                              (char)('릡' ^ '뷪'),
                                                                              (char)('륑' ^ '뵨'),
                                                                              (char)('륎' ^ '륮'),
                                                                              (char)('ꨨ' ^ '깪'),
                                                                              (char)('곖' ^ '꣮'),
                                                                              (char)(19071 ^ 20032),
                                                                              (char)('\ue337' ^ '\ue317'),
                                                                              (char)('줽' ^ '촀'),
                                                                              (char)('졒' ^ '챢'),
                                                                              (char)('\udc60' ^ '\ud821'),
                                                                              (char)(10593 ^ 11555),
                                                                              (char)(14697 ^ 15657),
                                                                              (char)('ꣵ' ^ '곋'),
                                                                              (char)(19644 ^ 18565),
                                                                              (char)(20214 ^ 19148),
                                                                              (char)(5871 ^ 4823),
                                                                              (char)(25914 ^ 25856),
                                                                              (char)('였' ^ '옠')
                                                                           }
                                                                        )
                                                                        + var6
                                                                  );
                                                               default:
                                                                  throw null;
                                                            }
                                                         default:
                                                            throw null;
                                                      }
                                                   case 1963396773:
                                                      return var0;
                                                   default:
                                                      throw null;
                                                }
                                             default:
                                                throw null;
                                          }
                                       case 789978745:
                                          return var0;
                                       default:
                                          throw null;
                                    }
                                 case 1039254077:
                                    ItemStack var4 = (ItemStack)var0;
                                    return var4.clone();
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
         case -1937349479:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_15(ArrayList var0, Object var1) {
      switch ((2197 * 2198 & 1) != 0 ? 265533449 : 287325169) {
         case 265533449:
            throw null;
         case 287325169:
            var0.add(_jvm_bridge_26(var1));
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_16(LinkedHashMap var0, Object var1, Object var2) {
      switch ((6138 * 6139 & 1) != 0 ? 2127880720 : 1293286123) {
         case 1293286123:
            var0.put(String.valueOf(var1), _jvm_bridge_27(var2));
            return;
         case 2127880720:
            throw null;
         default:
            throw null;
      }
   }

   private static BiConsumer _jvm_bridge_17(LinkedHashMap var0) {
      return (var1, var2) -> _native_api_16(var0, var1, var2);
   }

   private static Consumer _jvm_bridge_18(ArrayList var0) {
      return var1 -> _native_api_15(var0, var1);
   }

   private static void _native_clinit_19() {
      _c_e2d3a = new String[6];
      _b_4593f0 = new byte[6][];
      _str_chunk_0();
      _sec_6eb8c2();
   }

   private static Object _jvm_bridge_20(Object var0) {
      return copy(var0);
   }

   private static void _jvm_bridge_21(ConfigurationSection var0, Object var1) {
      fill(var0, var1);
   }

   private static Object _jvm_bridge_22(Object var0) {
      return copy(var0);
   }

   private static Object _jvm_bridge_23(Object var0) {
      return copy(var0);
   }

   private static BiConsumer _jvm_bridge_24(LinkedHashMap var0) {
      return _lambda_bridge_5(var0);
   }

   private static Consumer _jvm_bridge_25(ArrayList var0) {
      return _lambda_bridge_6(var0);
   }

   private static Object _jvm_bridge_26(Object var0) {
      return copy(var0);
   }

   private static Object _jvm_bridge_27(Object var0) {
      return copy(var0);
   }
}
