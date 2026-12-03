package t.me.bruhstudio.bruhfunsettings.util;

import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import org.jetbrains.annotations.Nullable;

public final class PlaceholderUtil {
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
   private static String[] _c_abc967;
   private static byte[][] _b_6623b7;

   public static String apply(@Nullable String var0, String var1, @Nullable String var2) {
      return _native_api_8(var0, var1, var2);
   }

   public static String apply(@Nullable String var0, @Nullable Map<String, String> var1) {
      return _native_api_9(var0, var1);
   }

   private PlaceholderUtil() {
      throw new UnsupportedOperationException(_str_d33be0(0, 1048144066));
   }

   private static void _sec_b75aac() {
   }

   static {
      _native_clinit_10();
   }

   private static String _str_d33be0(int var0, int var1) {
      String var2 = _c_abc967[var0];
      switch (var2 != null ? 131816974 : 850745209) {
         case 131816974:
            return var2;
         case 850745209:
            byte[] var3 = _b_6623b7[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               32,
               -62,
               116,
               -61,
               -33,
               121,
               109,
               6,
               -110,
               -1,
               -117,
               89,
               -119,
               85,
               5,
               68,
               -69,
               79,
               103,
               -44,
               80,
               -49,
               35,
               41,
               -89,
               122,
               -33,
               53,
               81,
               -46,
               -3,
               -56
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 370999538 : -2032475294) {
                  case -2032475294:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_abc967[var0] = var7;
                     return var7;
                  case 370999538:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (769048310) {
                        case 769048310:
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
      _b_6623b7[0] = new byte[]{
         -74,
         -62,
         100,
         -114,
         61,
         120,
         103,
         24,
         49,
         -73,
         -121,
         19,
         34,
         81,
         21,
         14,
         0,
         7,
         125,
         -122,
         -13,
         -44,
         41,
         55,
         4,
         124,
         -62,
         43,
         -16,
         -37,
         -22,
         -104,
         -115,
         -34,
         45,
         -97,
         120,
         49,
         125,
         86,
         35,
         -29,
         -109,
         9,
         63,
         84,
         29,
         14,
         28,
         67
      };
      _b_6623b7[1] = new byte[]{-71, 79, 92, 6, 5, -31, 78, -49, 68, 41, -82, -99, 74, -55};
      _b_6623b7[2] = new byte[]{40, -79, 23, -88, -49, 14, 90, 109, -102, -103, -7, 60, -99, 46, 102, 63, -3, 59, 17, -65, 90, -88, 70, 78};
      _b_6623b7[3] = new byte[]{-79, -110, -39, 82, 13, 59, -42, -107, 94};
      _b_6623b7[4] = new byte[]{-90, 31, -75, -32, 22, -87, -81};
      _b_6623b7[5] = new byte[]{5, -38, 121, -117, -18};
      _b_6623b7[6] = new byte[]{-36, -120, 52, 32, 35, 50};
   }

   private static String _native_api_8(String var0, String var1, String var2) {
      switch ((2784 * 2785 & 1) != 0 ? 2146994918 : 1175598505) {
         case 1175598505:
            return switch (var0 == null ? -1067550646 : 1140057428) {
               case -1067550646 -> {
                  yield null;
                  switch (1120182939) {
                     case 1120182939:
                     default:
                        throw null;
                  }
               }
               case 1140057428 -> {
                  yield var0.replace(
                     new String(new char[]{(char)(31843 ^ 31768)}) + var1 + new String(new char[]{(char)('\udbdf' ^ '\udba2')}),
                     switch (var2 == null ? -931467088 : -1482473979) {
                        case -1482473979 -> var2;
                        case -931467088 -> {
                           yield "";
                           switch (-1892015790) {
                              case -1892015790:
                              default:
                                 throw null;
                           }
                        }
                        default -> throw null;
                     }
                  );
               }
               default -> throw null;
            };
         case 2146994918:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_9(String var0, Map<String, String> var1) {
      switch ((340 * 341 & 1) != 0 ? -314230198 : -2130053692) {
         case -2130053692:
            switch (var0 != null ? -1044162263 : 1851308178) {
               case -1044162263:
                  switch (var1 != null ? -899422741 : -873541678) {
                     case -899422741:
                        switch (!var1.isEmpty() ? 914377452 : 1325724427) {
                           case 914377452:
                              String var2 = var0;
                              Iterator var3 = var1.entrySet().iterator();

                              while (true) {
                                 switch (var3.hasNext() ? -428328743 : -129594572) {
                                    case -428328743:
                                       Entry var4 = (Entry)var3.next();
                                       var2 = _jvm_bridge_11(var2, (String)var4.getKey(), (String)var4.getValue());
                                       switch (929455672) {
                                          case 929455672:
                                             continue;
                                          default:
                                             throw null;
                                       }
                                    case -129594572:
                                       return var2;
                                    default:
                                       throw null;
                                 }
                              }
                           case 1325724427:
                              break;
                           default:
                              throw null;
                        }
                     case -873541678:
                        break;
                     default:
                        throw null;
                  }
               case 1851308178:
                  return var0;
               default:
                  throw null;
            }
         case -314230198:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_10() {
      _c_abc967 = new String[7];
      _b_6623b7 = new byte[7][];
      _str_chunk_0();
      _sec_b75aac();
   }

   private static String _jvm_bridge_11(String var0, String var1, String var2) {
      return apply(var0, var1, var2);
   }
}
