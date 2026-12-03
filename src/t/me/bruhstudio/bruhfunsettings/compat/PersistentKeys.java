package t.me.bruhstudio.bruhfunsettings.compat;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import org.bukkit.NamespacedKey;
import org.bukkit.plugin.Plugin;

public final class PersistentKeys {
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
   private static String[] _c_cce916;
   private static byte[][] _b_45e787;

   private PersistentKeys() {
   }

   public static String namespace(Plugin var0) {
      return _native_api_15(var0);
   }

   public static NamespacedKey of(Plugin var0, String var1) {
      return _native_api_16(var0, var1);
   }

   public static String normalizeKey(String var0) {
      return _native_api_17(var0);
   }

   public static NamespacedKey of(String var0, String var1) {
      return _native_api_18(var0, var1);
   }

   private static void _sec_2ba0a6() {
   }

   static {
      _native_clinit_19();
   }

   private static String _str_a3b633(int var0, int var1) {
      String var2 = _c_cce916[var0];
      switch (var2 != null ? 1098017738 : -863459066) {
         case -863459066:
            byte[] var3 = _b_45e787[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -50,
               24,
               37,
               116,
               -27,
               6,
               68,
               24,
               -4,
               78,
               -18,
               -102,
               -103,
               -80,
               107,
               107,
               -7,
               -122,
               9,
               -76,
               24,
               15,
               -127,
               100,
               -11,
               -86,
               76,
               -36,
               -125,
               -47,
               -87,
               63
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 781766261 : -1210908841) {
                  case -1210908841:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_cce916[var0] = var7;
                     return var7;
                  case 781766261:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1423707655) {
                        case -1423707655:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 1098017738:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_45e787[0] = new byte[]{99, -49, 84, 97, 113, -45, 96, 9, 96, -101, -124, -121, 16, 43, 13, 124, 36, 83, 120, -86, -119};
      _b_45e787[1] = new byte[]{116, -95, 100, -16, 91, -72, 30, -109, 86, -32, -69, 2, 42, 18, 43, -12};
      _b_45e787[2] = new byte[]{-46, 15, 61, 82, -3, 22, 71, 53, -16, 74, -27, -96, -108};
      _b_45e787[3] = new byte[]{-47, -12, -11, -76, -2, -19, -113, -60, -32, -68, 34, 65, -119, 79, -96, -80};
      _b_45e787[4] = new byte[]{-80, -118, -114, 22, -97, -109, -12, 115, -107, -51, 68, -7, -22, 62};
      _b_45e787[5] = new byte[]{-17, 65, 71, 121, -64, 88, 61, 16, -38, 11, -116};
      _b_45e787[6] = new byte[]{-29, -70, 31, -37, -52, -93, 101, -67, -46, -22, -43, 49, -77, 16, 69, -33, -59};
      _b_45e787[7] = new byte[]{-44, -83, -41, 61, -5, -76, -83, 91, -24, -26, 10, -48, -110};
      _b_45e787[8] = new byte[]{45, -86, -24, -97, 2, -77, -110, -8, 28, -3, 51};
      _b_45e787[9] = new byte[]{-81, -100, -96, -31, -128, -123, -38, -122, -105, -39, 108, 0, -1, 53};
      _b_45e787[10] = new byte[]{-30, 97, 122, 64, -51, 120, 0, 32, -41, 54, -83, -95, -71};
      _b_45e787[11] = new byte[]{-38, 4, 50, -94, -11, 29, 72, -62, -25, 65, -2, 79, -118, -86};
      _b_45e787[12] = new byte[]{-5, 2, -54, 4, -44, 27, -80, 100, -34, 67, 24, -15};
      _b_45e787[13] = new byte[]{-106, -46, -125, 102, -71, -53, -7, 6, -77, -109, 81, -109, -51, 109, -49};
      _b_45e787[14] = new byte[]{-76, -15, 91, -55, -101, -24, 33, -87, -111, -69, -126, 42, -18, 69};
   }

   private static void _str_chunk_1() {
      _b_45e787[15] = new byte[]{20, -52, 20, 43, 59, -43, 110, 74, 50, -115, -60, -39, 82};
      _b_45e787[16] = new byte[]{-12, 113, 37, -115, -37, 104, 95, -20, -36, 33, -23, 106, -77, -50, 110, -101, -56, -17};
      _b_45e787[17] = new byte[]{34, -69, -3, -17, 13, -94, -121, -126, 6, -6, 46, 26};
      _b_45e787[18] = new byte[]{-92, -19, -75, 113, -117, -12, -49, 25, -101, -90, 127, -124};
      _b_45e787[19] = new byte[]{-16, 108, 78, -48, -33, 117, 52, -72, -49, 60, -124, 51, -73, -49};
      _b_45e787[20] = new byte[]{-90, -81, 6, 50, -119, -74, 124, 91, -103, -17, -47, -46, -6, 22, 92, 49, -100, 49, 44};
      _b_45e787[21] = new byte[]{-96, -82, -33, -108, -113, -73, -91, -32, -126, -27, 7, 123, -7, 17};
      _b_45e787[22] = new byte[]{-125, 11, -104, -10, -84, 18, -30, -128, -78, 70, 66, 3};
      _b_45e787[23] = new byte[]{-6, -45, -88, 88, -43, -54, -46, 46, -49, -121, 121, -84, -69, 122};
      _b_45e787[24] = new byte[]{5, 54, 97, -69, 42, 47, 27, -52, 48, 102, -85, 84, 94, -117, 41};
      _b_45e787[25] = new byte[]{-82, 104, 58, 29, -127, 113, 64, 109, -111, 60, -9};
      _b_45e787[26] = new byte[]{69, -124, -15, 127, 106, -99, -117, 12, 112, -63, 63, -106, 30, 45};
      _b_45e787[27] = new byte[]{-32, 126, -117, -63, -49, 103, -15, -90, -62, 59, 83, 51, -96, -48, -39, -38};
      _b_45e787[28] = new byte[]{-124, -3, 67, 32, -85, -28, 57, 86, -96, -87};
      _b_45e787[29] = new byte[]{22, 123, 28, -126, 57, 98, 102, -29, 40, 60, -54, 101, 77, -43, 74, -112, 45, -29, 54};
   }

   private static void _str_chunk_2() {
      _b_45e787[30] = new byte[]{-121, 123, -44, -28, -88, 98, -82, -127, -91, 58, 4, 3};
      _b_45e787[31] = new byte[]{110, 10, -28, 70, 65, 19, -98, 32, 75, 87, 63, -78};
      _b_45e787[32] = new byte[]{-110, -78, -68, -88, -67, -85, -58, -49, -93, -27, 107, 64, -56};
      _b_45e787[33] = new byte[]{-116, 23, 117, 11, -93, 14, 15, 108, -80, 82, -91};
      _b_45e787[34] = new byte[]{-3, 57, 14, 109, -46, 32, 116, 4, -60, 115, -43};
      _b_45e787[35] = new byte[]{72, -118, -58, -49, 103, -109, -68, -69, 119, -38, 17, 38, 19, 35};
      _b_45e787[36] = new byte[]{-95, 3, -97, 81, -114, 26, -27, 39, -108, 64, 72, -72, -6, -86};
      _b_45e787[37] = new byte[]{86, 13, 88, -80, 121, 20, 34, -57, 114, 72, -107, 94};
      _b_45e787[38] = new byte[]{-93, 5, 16, 18, -116, 28, 106, 99, -121, 72, -62, -25};
      _b_45e787[39] = new byte[]{-119, 122, 33, 116, -90, 99, 91, 7, -80, 48, -21, -99, -52, -45};
      _b_45e787[40] = new byte[]{-101, 7, -7, -42, -76, 30, -125, -96, -82, 85, 46, 35, -53};
      _b_45e787[41] = new byte[]{-53, 66, -93, 41, -30, 64, -61, 93, -24, 17, 101, -54, -118};
      _b_45e787[42] = new byte[]{-71, -105, 81, -112, -122, -99, 56, -21, -98};
      _b_45e787[43] = new byte[]{-29, 123, 24, -31, -49, 124, 126, -118, -38, 57, -45, 8};
      _b_45e787[44] = new byte[]{50, 82, -51, 67, 17, 86, -95};
   }

   private static void _str_chunk_3() {
      _b_45e787[45] = new byte[]{103, 35, -124, -89, 91};
      _b_45e787[46] = new byte[]{-9, -34, -72, 17, -58, -54, -47, 115, -46, -116, 127, -11, -94, 109, -20};
      _b_45e787[47] = new byte[]{14, 89, 97, 112, 63, 77, 5, 9, 60, 12, -80};
      _b_45e787[48] = new byte[]{-43, -53, 41, -42, -28, -34, 64, -77, -31};
      _b_45e787[49] = new byte[]{-96, 8, -46, 52, -111, 29, -78, 67, -125, 81, 21, -45};
      _b_45e787[50] = new byte[]{-47, 98, -101, -102, -32, 112, -10, -1, -23, 59, 87, 35, -125, -42};
      _b_45e787[51] = new byte[]{-84, -125, 66, -7, -99, -111, 39, -114, -113, -42, -123, 25};
      _b_45e787[52] = new byte[]{108, -95, 11, 95, 93, -77, 118, 44, 81, -20, -57, -82, 47};
      _b_45e787[53] = new byte[]{-2, -116, 51, -67, -49, -98, 78, -59, -56, -41, -2, 71};
      _b_45e787[54] = new byte[]{63, 113, -3, 35, 14, 98, -125, 80, 0, 59, 44, -102, 109, -59};
      _b_45e787[55] = new byte[]{-104, -59, -91, -127, -87, -42, -43, -29, -69, -102, 117, 112, -36, 100, -21, -106};
      _b_45e787[56] = new byte[]{-114, -84, 109, -32, -65, -77, 17, -109, -78, -31, -30, 18, -50};
      _b_45e787[57] = new byte[]{-26, 80, 22, 70, -41, 74, 113, 63, -61, 29};
      _b_45e787[58] = new byte[]{-16, -64, -34, -92, -63, -38, -71, -58, -43, -101, 14, 73, -23, 102, -115};
      _b_45e787[59] = new byte[]{109, 0, -121, 10, 92, 27, -32, 120, 85, 88, 76, -3, 56, -76, -49, 29, 74, -37, -92, -60};
   }

   private static void _str_chunk_4() {
      _b_45e787[60] = new byte[]{-114, -42, 79, 105, -65, -48, 53, 16, -71, -127, -127, -104, -105, 112, 28};
      _b_45e787[61] = new byte[]{-11, -26, 112, -49, -60, -30, 25, -80, -64, -85};
      _b_45e787[62] = new byte[]{60, 125, 33, 45, 13, 121, 76, 75, 2, 49, -9, -54};
      _b_45e787[63] = new byte[]{43, -11, -23, -109, 26, -16, -124, -15, 14, -94, 37, 96, 108, 24, -88, -126};
      _b_45e787[64] = new byte[]{-127, 40, -110, -15, -80, 42, -11, -105, -93};
      _b_45e787[65] = new byte[]{25, 86, 90, 80, 40, 87, 55, 39, 56, 7, -106, -73};
      _b_45e787[66] = new byte[]{13, -16, 14, -75, 32, -14, 106, -58, 46, -67, -43, 75, 83};
      _b_45e787[67] = new byte[]{97, 37, -58, 23, 93, 33, -77, 47, 80, 105};
      _b_45e787[68] = new byte[]{-79, -6, -128, 110, -97, -8, -27, 2, -111, -75, 75, -128, -12, 85};
      _b_45e787[69] = new byte[]{-93, 120, -70, -61, -100, 118, -37, -81};
      _b_45e787[70] = new byte[]{75, 67, 98, 39, 115, 81, 8, 91};
      _b_45e787[71] = new byte[]{-53, 16, 42, -124, -25, 8, 76, -27, -16};
      _b_45e787[72] = new byte[]{100, -113, -46, 26, 69, -123, -77};
      _b_45e787[73] = new byte[]{30, 84, -104, 118, 58, 81, -14};
      _b_45e787[74] = new byte[]{-45, 3, 64, -54, -15, 28, 38, -71, -23, 83};
   }

   private static void _str_chunk_5() {
      _b_45e787[75] = new byte[]{-77, 11, 8, 46, -101, 7, 110, 95, -119, 91};
      _b_45e787[76] = new byte[]{76, -79, 48, -115, 117, -69, 76, -6};
      _b_45e787[77] = new byte[]{66, -88, -25, -28, 102, -82, -115, -119, 98, -30, 46, 13};
      _b_45e787[78] = new byte[]{7, 56, -82, 69, 35, 61, -43, 49, 35, 104};
      _b_45e787[79] = new byte[]{-124, 41, 79, -89, -92, 36, 51, -54, -67};
      _b_45e787[80] = new byte[]{73, -85, 20, 18, 33, -96, 126, 114, 52, -90, -46, -3, 68, 18};
      _b_45e787[81] = new byte[]{-31, 1, -34, 96, -46, 27, -21, 12, -45, 66, 4, -128, -86, -95, -112, 111, -104, -104, -25, -96, 53, 2, 124, 124};
      _b_45e787[82] = new byte[]{7, -17, -112, -34, 111, -29, -25, -80, 104};
      _b_45e787[83] = new byte[]{-85, 113, 65, 43, -49, 98, 35};
      _b_45e787[84] = new byte[]{-60, 18, 118, -115, -5};
      _b_45e787[85] = new byte[]{-25, 28, 56, -26, -52, 3};
   }

   private static String _native_api_15(Plugin var0) {
      switch ((7426 * 7427 & 1) != 0 ? 454970863 : -582509745) {
         case -582509745:
            switch (var0 == null ? -1776080540 : 2073300324) {
               case -1776080540:
                  throw new IllegalArgumentException(_str_a3b633(0, 1912912893));
               case 2073300324:
                  int var2;
                  String var1 = var0.getName().toLowerCase(Locale.ROOT);
                  var2 = -221760032 + 221760031;
                  label695:
                  switch (var1.hashCode()) {
                     case -1783525117:
                        switch (var1.equals(_str_a3b633(9, -34540029)) ? 126964873 : 137593608) {
                           case 126964873:
                              var2 = (130802261 ^ -130802253) + ((130802261 & -130802253) << 1);
                              switch (403348264) {
                                 case 403348264:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 137593608:
                              break label695;
                           default:
                              throw null;
                        }
                     case -1739013535:
                        switch (var1.equals(_str_a3b633(16, -1854596264)) ? -1397230047 : -248616075) {
                           case -1397230047:
                              var2 = -198928221 + 198928236;
                              switch (-501728377) {
                                 case -501728377:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case -248616075:
                              break label695;
                           default:
                              throw null;
                        }
                     case -1600064276:
                        switch (var1.equals(_str_a3b633(8, -2085044095)) ? 573180024 : 1914334757) {
                           case 573180024:
                              var2 = -150419844 + 150419851;
                              switch (1481145614) {
                                 case 1481145614:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 1914334757:
                              break label695;
                           default:
                              throw null;
                        }
                     case -1600054254:
                        switch (var1.equals(_str_a3b633(33, 388332832)) ? -724885784 : 1908027211) {
                           case -724885784:
                              var2 = 439067570 ^ 439067538;
                              switch (1718629615) {
                                 case 1718629615:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 1908027211:
                              break label695;
                           default:
                              throw null;
                        }
                     case -1599762661:
                        switch (var1.equals(_str_a3b633(5, 1696017219)) ? -920066032 : 359286694) {
                           case -920066032:
                              var2 = (136150135 ^ -136150131) + ((136150135 & -136150131) << 1);
                              switch (-1771142477) {
                                 case -1771142477:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 359286694:
                              break label695;
                           default:
                              throw null;
                        }
                     case -1599758833:
                        switch (var1.equals(_str_a3b633(34, 1902007121)) ? -1215392988 : 945863601) {
                           case -1215392988:
                              var2 = (216270674 ^ -216270641) + ((216270674 & -216270641) << 1);
                              switch (-153912951) {
                                 case -153912951:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 945863601:
                              break label695;
                           default:
                              throw null;
                        }
                     case -1599544454:
                        switch (var1.equals(_str_a3b633(25, 23724546)) ? -1130652591 : -1317431139) {
                           case -1317431139:
                              break label695;
                           case -1130652591:
                              var2 = 1697680454 ^ 1697680478;
                              switch (-829528064) {
                                 case -829528064:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case -1436478269:
                        switch (var1.equals(_str_a3b633(36, 1305438477)) ? -799524176 : 758459641) {
                           case -799524176:
                              var2 = (57450452 ^ -57450417) + ((57450452 & -57450417) << 1);
                              switch (1081682857) {
                                 case 1081682857:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 758459641:
                              break label695;
                           default:
                              throw null;
                        }
                     case -1427984765:
                        switch (var1.equals(_str_a3b633(23, 1157151062)) ? -1289240854 : 863394960) {
                           case -1289240854:
                              var2 = -896608458 ^ -896608480;
                              switch (522341207) {
                                 case 522341207:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 863394960:
                              break label695;
                           default:
                              throw null;
                        }
                     case -1299259749:
                        switch (var1.equals(_str_a3b633(26, 1671556841)) ? -459096716 : 1828449773) {
                           case -459096716:
                              var2 = (214557932 ^ -214557907) + ((214557932 & -214557907) << 1);
                              switch (-1251729620) {
                                 case -1251729620:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 1828449773:
                              break label695;
                           default:
                              throw null;
                        }
                     case -1172618146:
                        switch (var1.equals(_str_a3b633(39, 1752240165)) ? -1530303170 : 623364643) {
                           case -1530303170:
                              var2 = (224778801 ^ -224778763) + ((224778801 & -224778763) << 1);
                              switch (1954861974) {
                                 case 1954861974:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 623364643:
                              break label695;
                           default:
                              throw null;
                        }
                     case -752871836:
                        switch (var1.equals(_str_a3b633(11, -1100845450)) ? -1033596771 : 1090502622) {
                           case -1033596771:
                              var2 = 1660130041 ^ 1660130035;
                              switch (-30909463) {
                                 case -30909463:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 1090502622:
                              break label695;
                           default:
                              throw null;
                        }
                     case -512166018:
                        switch (var1.equals(_str_a3b633(14, -720659688)) ? -2027927531 : -1715834911) {
                           case -2027927531:
                              var2 = -1528767421 ^ -1528767410;
                              switch (1572024903) {
                                 case 1572024903:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case -1715834911:
                              break label695;
                           default:
                              throw null;
                        }
                     case -467986472:
                        switch (var1.equals(_str_a3b633(29, -1639181894)) ? -1700874766 : 1312638785) {
                           case -1700874766:
                              var2 = -219701371 + 219701399;
                              switch (-239621838) {
                                 case -239621838:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 1312638785:
                              break label695;
                           default:
                              throw null;
                        }
                     case -358515226:
                        switch (var1.equals(_str_a3b633(27, -572844980)) ? 1382699488 : -181705276) {
                           case -181705276:
                              break label695;
                           case 1382699488:
                              var2 = -1985684319 ^ -1985684293;
                              switch (-208142936) {
                                 case -208142936:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case -82065342:
                        switch (var1.equals(_str_a3b633(7, 562546552)) ? 740150244 : -1303255316) {
                           case -1303255316:
                              break label695;
                           case 740150244:
                              var2 = -984576524 ^ -984576526;
                              switch (736339309) {
                                 case 736339309:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case -63469903:
                        switch (var1.equals(_str_a3b633(32, -1259546562)) ? 1990848770 : -994488369) {
                           case -994488369:
                              break label695;
                           case 1990848770:
                              var2 = (240820825 ^ -240820794) + ((240820825 & -240820794) << 1);
                              switch (-1963284927) {
                                 case -1963284927:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case -48308977:
                        switch (var1.equals(_str_a3b633(2, 1315792254)) ? 1288293702 : -170345678) {
                           case -170345678:
                              break label695;
                           case 1288293702:
                              var2 = (233045000 ^ -233044999) + ((233045000 & -233044999) << 1);
                              switch (-1225916457) {
                                 case -1225916457:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case -31146886:
                        switch (var1.equals(_str_a3b633(10, 1546259278)) ? 874784335 : 886692156) {
                           case 874784335:
                              var2 = -168166287 ^ -168166280;
                              switch (-377277235) {
                                 case -377277235:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 886692156:
                              break label695;
                           default:
                              throw null;
                        }
                     case 12770261:
                        switch (var1.equals(_str_a3b633(15, 927246008)) ? -873024820 : -1070127091) {
                           case -1070127091:
                              break label695;
                           case -873024820:
                              var2 = -157905599 + 157905613;
                              switch (70292278) {
                                 case 70292278:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 113195054:
                        switch (var1.equals(_str_a3b633(1, -332084264)) ? 583960762 : 1195264020) {
                           case 583960762:
                              var2 = (191408269 ^ -191408269) + ((191408269 & -191408269) << 1);
                              switch (-302333715) {
                                 case -302333715:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 1195264020:
                              break label695;
                           default:
                              throw null;
                        }
                     case 369750964:
                        switch (var1.equals(_str_a3b633(40, -894866121)) ? 534076167 : -992397633) {
                           case -992397633:
                              break label695;
                           case 534076167:
                              var2 = (202886162 ^ -202886123) + ((202886162 & -202886123) << 1);
                              break label695;
                           default:
                              throw null;
                        }
                     case 542959168:
                        switch (var1.equals(_str_a3b633(20, 777438474)) ? 475025349 : 519451358) {
                           case 475025349:
                              var2 = (62912909 ^ -62912890) + ((62912909 & -62912890) << 1);
                              switch (152400153) {
                                 case 152400153:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 519451358:
                              break label695;
                           default:
                              throw null;
                        }
                     case 543815647:
                        switch (var1.equals(_str_a3b633(24, -1489937239)) ? 1342896383 : -40195502) {
                           case -40195502:
                              break label695;
                           case 1342896383:
                              var2 = (131288000 ^ -131287977) + ((131288000 & -131287977) << 1);
                              switch (-355638120) {
                                 case -355638120:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 673838758:
                        switch (var1.equals(_str_a3b633(3, -1465540995)) ? -1660494723 : 1837499098) {
                           case -1660494723:
                              var2 = 2116311681 ^ 2116311683;
                              switch (236017622) {
                                 case 236017622:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 1837499098:
                              break label695;
                           default:
                              throw null;
                        }
                     case 679269765:
                        switch (var1.equals(_str_a3b633(6, -951070641)) ? -1135305708 : 172539443) {
                           case -1135305708:
                              var2 = -101395220 + 101395225;
                              switch (578508264) {
                                 case 578508264:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 172539443:
                              break label695;
                           default:
                              throw null;
                        }
                     case 918231346:
                        switch (var1.equals(_str_a3b633(28, 1007916840)) ? 1136227573 : -26578687) {
                           case -26578687:
                              break label695;
                           case 1136227573:
                              var2 = -228098913 + 228098940;
                              switch (1188502089) {
                                 case 1188502089:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 1050093825:
                        switch (var1.equals(_str_a3b633(13, 2060695610)) ? -1399839244 : 1703782011) {
                           case -1399839244:
                              var2 = -73526955 + 73526967;
                              switch (1785772070) {
                                 case 1785772070:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 1703782011:
                              break label695;
                           default:
                              throw null;
                        }
                     case 1110522631:
                        switch (var1.equals(_str_a3b633(4, 182378524)) ? 1471638010 : 62451748) {
                           case 62451748:
                              break label695;
                           case 1471638010:
                              var2 = (173450546 ^ -173450543) + ((173450546 & -173450543) << 1);
                              switch (-280272361) {
                                 case -280272361:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 1381778948:
                        switch (var1.equals(_str_a3b633(35, -745086748)) ? -1770758563 : -1501723465) {
                           case -1770758563:
                              var2 = -210813349 + 210813383;
                              switch (770008718) {
                                 case 770008718:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case -1501723465:
                              break label695;
                           default:
                              throw null;
                        }
                     case 1462953581:
                        switch (var1.equals(_str_a3b633(21, -2003844084)) ? -529738934 : -1940847606) {
                           case -1940847606:
                              break label695;
                           case -529738934:
                              var2 = -160655623 ^ -160655635;
                              switch (-164621783) {
                                 case -164621783:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 1936261323:
                        switch (var1.equals(_str_a3b633(30, -125562581)) ? -487953077 : 133055580) {
                           case -487953077:
                              var2 = -94096855 + 94096884;
                              switch (-272539121) {
                                 case -272539121:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 133055580:
                              break label695;
                           default:
                              throw null;
                        }
                     case 1937293175:
                        switch (var1.equals(_str_a3b633(31, 1521770690)) ? 841558673 : 937254245) {
                           case 841558673:
                              var2 = -150280460 + 150280490;
                              switch (1776922278) {
                                 case 1776922278:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 937254245:
                              break label695;
                           default:
                              throw null;
                        }
                     case 1939121215:
                        switch (var1.equals(_str_a3b633(12, 412772439)) ? 1756507109 : 2088888342) {
                           case 1756507109:
                              var2 = -1301533657 ^ -1301533652;
                              switch (1773959763) {
                                 case 1773959763:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 2088888342:
                              break label695;
                           default:
                              throw null;
                        }
                     case 1943709060:
                        switch (var1.equals(_str_a3b633(17, -206712434)) ? -534431973 : 1169233879) {
                           case -534431973:
                              var2 = -205234146 + 205234162;
                              switch (-2014350914) {
                                 case -2014350914:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 1169233879:
                              break label695;
                           default:
                              throw null;
                        }
                     case 1946340495:
                        switch (var1.equals(_str_a3b633(18, 1843758856)) ? -321336616 : 67149763) {
                           case -321336616:
                              var2 = (262084671 ^ -262084654) + ((262084671 & -262084654) << 1);
                              switch (1948397403) {
                                 case 1948397403:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 67149763:
                              break label695;
                           default:
                              throw null;
                        }
                     case 1951458285:
                        switch (var1.equals(_str_a3b633(22, -355966673)) ? 1764102703 : -57179007) {
                           case -57179007:
                              break label695;
                           case 1764102703:
                              var2 = -655167818 ^ -655167837;
                              switch (-775643451) {
                                 case -775643451:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 1952940601:
                        switch (var1.equals(_str_a3b633(37, -1408735238)) ? -1755970199 : -1921804597) {
                           case -1921804597:
                              break label695;
                           case -1755970199:
                              var2 = -25157726 + 25157762;
                              switch (2099997791) {
                                 case 2099997791:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 1954795125:
                        switch (var1.equals(_str_a3b633(38, 239103759)) ? -495609825 : -1809457509) {
                           case -1809457509:
                              break label695;
                           case -495609825:
                              var2 = -52797346 + 52797383;
                              switch (83815935) {
                                 case 83815935:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 2127049741:
                        label583:
                        switch (var1.equals(_str_a3b633(19, -870447524)) ? 1730170679 : -1280143511) {
                           case -1280143511:
                              break;
                           case 1730170679:
                              var2 = (13709073 ^ -13709055) + ((13709073 & -13709055) << 1);
                              switch (1572677614) {
                                 case 1572677614:
                                    break label583;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                  }
                  return switch (var2) {
                     case 0 -> {
                        yield _str_a3b633(41, 618804320);
                        switch (822230163) {
                           case 822230163:
                           default:
                              throw null;
                        }
                     }
                     case 1 -> {
                        yield _str_a3b633(42, -2028275183);
                        switch (271748366) {
                           case 271748366:
                           default:
                              throw null;
                        }
                     }
                     case 2 -> {
                        yield _str_a3b633(43, -514648501);
                        switch (861807742) {
                           case 861807742:
                           default:
                              throw null;
                        }
                     }
                     case 3 -> {
                        yield _str_a3b633(44, 1133199261);
                        switch (1957359289) {
                           case 1957359289:
                           default:
                              throw null;
                        }
                     }
                     case 4 -> {
                        yield _str_a3b633(45, -1111206197);
                        switch (1622735212) {
                           case 1622735212:
                           default:
                              throw null;
                        }
                     }
                     case 5 -> {
                        yield _str_a3b633(46, 536129114);
                        switch (-689427201) {
                           case -689427201:
                           default:
                              throw null;
                        }
                     }
                     case 6 -> {
                        yield _str_a3b633(47, 2116888995);
                        switch (-547783485) {
                           case -547783485:
                           default:
                              throw null;
                        }
                     }
                     case 7 -> {
                        yield _str_a3b633(48, -664421512);
                        switch (-2119236037) {
                           case -2119236037:
                           default:
                              throw null;
                        }
                     }
                     case 8 -> {
                        yield _str_a3b633(49, 983463949);
                        switch (-1905497854) {
                           case -1905497854:
                           default:
                              throw null;
                        }
                     }
                     case 9 -> {
                        yield _str_a3b633(50, -1797844356);
                        switch (1481325389) {
                           case 1481325389:
                           default:
                              throw null;
                        }
                     }
                     case 10 -> {
                        yield _str_a3b633(51, -150015231);
                        switch (1174029094) {
                           case 1174029094:
                           default:
                              throw null;
                        }
                     }
                     case 11, 12 -> {
                        yield _str_a3b633(52, 1363661249);
                        switch (549102946) {
                           case 549102946:
                           default:
                              throw null;
                        }
                     }
                     case 13 -> {
                        yield _str_a3b633(53, -1283457965);
                        switch (-1749855674) {
                           case -1749855674:
                           default:
                              throw null;
                        }
                     }
                     case 14 -> {
                        yield _str_a3b633(54, 766574994);
                        switch (1404650468) {
                           case 1404650468:
                           default:
                              throw null;
                        }
                     }
                     case 15 -> {
                        yield _str_a3b633(55, -1880509131);
                        switch (-1091622214) {
                           case -1091622214:
                           default:
                              throw null;
                        }
                     }
                     case 16 -> {
                        yield _str_a3b633(56, -299770845);
                        switch (782311061) {
                           case 782311061:
                           default:
                              throw null;
                        }
                     }
                     case 17 -> {
                        yield _str_a3b633(57, 1213866059);
                        switch (-1172896862) {
                           case -1172896862:
                           default:
                              throw null;
                        }
                     }
                     case 18 -> {
                        yield _str_a3b633(58, -1433227171);
                        switch (380077835) {
                           case 380077835:
                           default:
                              throw null;
                        }
                     }
                     case 19 -> {
                        yield _str_a3b633(59, 80441536);
                        switch (-900788614) {
                           case -900788614:
                           default:
                              throw null;
                        }
                     }
                     case 20 -> {
                        yield _str_a3b633(60, 1728292387);
                        switch (407146957) {
                           case 407146957:
                           default:
                              throw null;
                        }
                     }
                     case 21 -> {
                        yield _str_a3b633(61, -1052993960);
                        switch (-744480784) {
                           case -744480784:
                           default:
                              throw null;
                        }
                     }
                     case 22 -> {
                        yield _str_a3b633(62, 594349457);
                        switch (-1043416719) {
                           case -1043416719:
                           default:
                              throw null;
                        }
                     }
                     case 23 -> {
                        yield _str_a3b633(63, -1650096762);
                        switch (2146201412) {
                           case 2146201412:
                           default:
                              throw null;
                        }
                     }
                     case 24 -> {
                        yield _str_a3b633(64, -2205652);
                        switch (1924810847) {
                           case 1924810847:
                           default:
                              throw null;
                        }
                     }
                     case 25 -> {
                        yield _str_a3b633(65, 1578510004);
                        switch (675901447) {
                           case 675901447:
                           default:
                              throw null;
                        }
                     }
                     case 26 -> {
                        yield _str_a3b633(66, -1202747738);
                        switch (2016544735) {
                           case 2016544735:
                           default:
                              throw null;
                        }
                     }
                     case 27 -> {
                        yield _str_a3b633(67, 445076426);
                        switch (305922946) {
                           case 305922946:
                           default:
                              throw null;
                        }
                     }
                     case 28 -> {
                        yield _str_a3b633(68, 1958778393);
                        switch (587645065) {
                           case 587645065:
                           default:
                              throw null;
                        }
                     }
                     case 29 -> {
                        yield _str_a3b633(69, -688843509);
                        switch (-32822523) {
                           case -32822523:
                           default:
                              throw null;
                        }
                     }
                     case 30 -> {
                        yield _str_a3b633(70, 824782563);
                        switch (1186122321) {
                           case 1186122321:
                           default:
                              throw null;
                        }
                     }
                     case 31 -> {
                        yield _str_a3b633(71, -1822327453);
                        switch (266841006) {
                           case 266841006:
                           default:
                              throw null;
                        }
                     }
                     case 32 -> {
                        yield _str_a3b633(72, 228188876);
                        switch (-1610660220) {
                           case -1610660220:
                           default:
                              throw null;
                        }
                     }
                     case 33 -> {
                        yield _str_a3b633(73, 1876113846);
                        switch (-687466409) {
                           case -687466409:
                           default:
                              throw null;
                        }
                     }
                     case 34 -> {
                        yield _str_a3b633(74, -838111621);
                        switch (-1278766459) {
                           case -1278766459:
                           default:
                              throw null;
                        }
                     }
                     case 35 -> {
                        yield _str_a3b633(75, 675505691);
                        switch (-1562860667) {
                           case -1562860667:
                           default:
                              throw null;
                        }
                     }
                     case 36 -> {
                        yield _str_a3b633(76, -1971594012);
                        switch (-2010638489) {
                           case -2010638489:
                           default:
                              throw null;
                        }
                     }
                     case 37 -> {
                        yield _str_a3b633(77, -458439190);
                        switch (1924250361) {
                           case 1924250361:
                           default:
                              throw null;
                        }
                     }
                     case 38 -> {
                        yield _str_a3b633(78, 1189434799);
                        switch (311346398) {
                           case 311346398:
                           default:
                              throw null;
                        }
                     }
                     case 39 -> {
                        yield _str_a3b633(79, -1591847900);
                        switch (1762736432) {
                           case 1762736432:
                           default:
                              throw null;
                        }
                     }
                     default -> var0.namespace();
                  };
               default:
                  throw null;
            }
         case 454970863:
            throw null;
         default:
            throw null;
      }
   }

   private static NamespacedKey _native_api_16(Plugin var0, String var1) {
      switch ((1856 * 1857 & 1) != 0 ? -871411916 : -183090869) {
         case -871411916:
            throw null;
         case -183090869:
            return new NamespacedKey(_jvm_bridge_20(var0), _jvm_bridge_21(var1));
         default:
            throw null;
      }
   }

   private static String _native_api_17(String var0) {
      switch ((6236 * 6237 & 1) != 0 ? -1272374588 : -822175567) {
         case -1272374588:
            throw null;
         case -822175567:
            switch (var0 == null ? 217861166 : -2135843316) {
               case -2135843316:
                  return var0.toLowerCase(Locale.ROOT);
               case 217861166:
                  throw new IllegalArgumentException(
                     new String(
                        new char[]{
                           (char)('ꩅ' ^ 'ꨎ'),
                           (char)('탆' ^ '킣'),
                           (char)(16522 ^ 16627),
                           (char)('ퟺ' ^ 'ퟚ'),
                           (char)('퓈' ^ '풫'),
                           (char)(27843 ^ 27810),
                           (char)('괲' ^ '굜'),
                           (char)('쑄' ^ '쐪'),
                           (char)('饻' ^ '餔'),
                           (char)(29815 ^ 29699),
                           (char)(14579 ^ 14547),
                           (char)('靉' ^ '霫'),
                           (char)(26377 ^ 26476),
                           (char)('賨' ^ '賈'),
                           (char)(32383 ^ 32273),
                           (char)('詉' ^ '証'),
                           (char)(14184 ^ 14084),
                           (char)(18954 ^ 19046)
                        }
                     )
                  );
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static NamespacedKey _native_api_18(String var0, String var1) {
      switch ((6680 * 6681 & 1) != 0 ? -730533659 : 1739497233) {
         case -730533659:
            throw null;
         case 1739497233:
            return new NamespacedKey(var0, var1);
         default:
            throw null;
      }
   }

   private static void _native_clinit_19() {
      _c_cce916 = new String[86];
      _b_45e787 = new byte[86][];
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _str_chunk_3();
      _str_chunk_4();
      _str_chunk_5();
      _sec_2ba0a6();
   }

   private static String _jvm_bridge_20(Plugin var0) {
      return namespace(var0);
   }

   private static String _jvm_bridge_21(String var0) {
      return normalizeKey(var0);
   }
}
