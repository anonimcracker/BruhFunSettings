package t.me.bruhstudio.bruhfunsettings.theme;

import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Predicate;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunsettings.config.list.Themes;
import t.me.bruhstudio.bruhfunsettings.model.ThemeSpec;
import t.me.bruhstudio.bruhfunsettings.util.ColorUtil;

final class DynamicThemes {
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
   private static final int DYNAMIC_CACHE_LIMIT = 2048;
   private final Map<DynamicThemes.DynamicKey, String> dynamicCache = new LinkedHashMap<DynamicThemes.DynamicKey, String>(256, 0.75F, true) {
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
      private static String[] _c_f19156;
      private static byte[][] _b_ecedfe;

      @Override
      protected boolean removeEldestEntry(Entry<DynamicThemes.DynamicKey, String> var1) {
         return this._native_api_8(var1);
      }

      private static void _sec_34b920() {
      }

      static {
         _native_clinit_9();
      }

      private static String _str_737742(int var0, int var1) {
         String var2 = _c_f19156[var0];
         switch (var2 != null ? -1190083280 : 907406348) {
            case -1190083280:
               return var2;
            case 907406348:
               byte[] var3 = _b_ecedfe[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -105,
                  -62,
                  33,
                  29,
                  -67,
                  12,
                  14,
                  -25,
                  109,
                  -104,
                  -72,
                  24,
                  -67,
                  -6,
                  -16,
                  -65,
                  83,
                  126,
                  -17,
                  -48,
                  -124,
                  77,
                  -34,
                  19,
                  93,
                  -20,
                  81,
                  -90,
                  -81,
                  83,
                  13,
                  58
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -1437599072 : 708824274) {
                     case -1437599072:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-1683711729) {
                           case -1683711729:
                              continue;
                           default:
                              throw null;
                        }
                     case 708824274:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_f19156[var0] = var7;
                        return var7;
                     default:
                        throw null;
                  }
               }
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_ecedfe[0] = new byte[]{-74, -41, -60, 39, -33, 12, -32, -47, 3, -42, 80, 35, -58, -2};
         _b_ecedfe[1] = new byte[]{59, -52, -30, -75, 9, 6, -103, 79, -63, -125, 106, -66, 13, -4, 51, 7, -79, 119, 57, 120, 42, 87, 27, -73};
         _b_ecedfe[2] = new byte[]{-62, 101, -68, 11, -85, -71, -123, -13, 101};
         _b_ecedfe[3] = new byte[]{-47, -61, 109, -3, -76, 0, 65};
         _b_ecedfe[4] = new byte[]{-41, -94, 30, 91, -23};
         _b_ecedfe[5] = new byte[]{-30, 65, -63, 61, -56, -114};
      }

      private boolean _native_api_8(Entry<DynamicThemes.DynamicKey, String> var1) {
         switch ((4747 * 4748 & 1) != 0 ? 2059431344 : -1526730318) {
            case -1526730318:
               return ((switch (_jvm_bridge_10(this) > (-1181897734 ^ -1181899782) ? 1023489594 : 152683551) {
                  case 152683551 -> 167525596 ^ 167525596;
                  case 1023489594 -> {
                     yield -128520213 + 128520214;
                     switch (934472852) {
                        case 934472852:
                        default:
                           throw null;
                     }
                  }
                  default -> throw null;
               }) != 0);
            case 2059431344:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_9() {
         _c_f19156 = new String[6];
         _b_ecedfe = new byte[6][];
         _str_chunk_0();
         _sec_34b920();
      }

      private static int _jvm_bridge_10(LinkedHashMap var0) {
         return var0.size();
      }
   };
   private List<ThemeSpec> cachedThemes;
   private final Themes themes;
   private static String[] _c_b2052e;
   private static byte[][] _b_452540;

   DynamicThemes(Themes var1) {
      this.themes = var1;
   }

   @Nullable
   String resolve(String var1, int var2) {
      return this._native_api_14(var1, var2);
   }

   @Nullable
   private String dynamic(String var1, ThemeSpec var2) {
      return this._native_api_15(var1, var2);
   }

   @Nullable
   private String themedOr(String var1, String var2, String var3, ThemeSpec var4) {
      return this._native_api_16(var1, var2, var3, var4);
   }

   @Nullable
   private String gradient(String var1, String var2, String var3, String var4, ThemeSpec var5) {
      return this._native_api_17(var1, var2, var3, var4, var5);
   }

   @Nullable
   private String eventGradient(String var1, String var2, String var3, ThemeSpec var4) {
      return this._native_api_18(var1, var2, var3, var4);
   }

   private static Predicate _lambda_bridge_6() {
      return _jvm_bridge_19();
   }

   private static void _sec_54059e() {
   }

   static {
      _native_clinit_20();
   }

   private static String _str_5671ab(int var0, int var1) {
      String var2 = _c_b2052e[var0];
      switch (var2 != null ? 552364160 : 242451128) {
         case 242451128:
            byte[] var3 = _b_452540[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               102, 33, -68, -79, -46, -63, 55, -98, 7, 35, 102, 30, 17, 121, 26, -18, -48, 66, 119, 67, 95, 64, -95, -105, 7, 31, 38, 36, 90, -15, 77, -75
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1684090188 : 1843187644) {
                  case 1684090188:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-921143302) {
                        case -921143302:
                           continue;
                        default:
                           throw null;
                     }
                  case 1843187644:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_b2052e[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 552364160:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_452540[0] = new byte[]{-79, -18, -64, -28, 20, 57, 75, -48, -63, -22, 11, 121, -62, -84, 106, -69, 18, -105, 23, 36, -109, -107, -25};
      _b_452540[1] = new byte[]{96, -115, -10, 122, -59, 90, 125, 78, 16, -119, 61, -25, 2, -34, 86, 45, -52, -14, 7, -118, 95, -37};
      _b_452540[2] = new byte[]{119, -58, -82, -40, -46, 17, 37, -20, 7, -62, 101, 69, 28, -97, 10, -126, -39, -92, 103, 47, 78, -112, -71, -31, 61};
      _b_452540[3] = new byte[]{21, 35, 25, 62, -80, -12, -121, 14, 105, 36, -57, -114, 111, 76, -75, 126, -120};
      _b_452540[4] = new byte[]{-82, -105, 29, -100, 11, 64, -110, -67, -40, -104, -52, 42, -14, -56, -84, -15};
      _b_452540[5] = new byte[]{51, 36, -44, -13, -106, -13, 78, -44, 94, 58, 52, 94, 66, 75};
      _b_452540[6] = new byte[]{78, -48, -116, 81, -21, 7, 17, 102, 56, -39, 86, -32, 62, -65, 32, 17, -45};
      _b_452540[7] = new byte[]{20, 69, 71, -73, -79, -110, -51, -108, 111, 72, -99, 7, 72, 26, -10, -38};
      _b_452540[8] = new byte[]{-54, 41, 122, 21, 111, -2, -4, 62, -72, 43, -87, -66, -82, 113, -51, 120, 103, 80, -117};
      _b_452540[9] = new byte[]{17, -82, 51, 107, -76, 121, -65, 70, 118, -96, -23, -37, 77, -15, -126, 6};
      _b_452540[10] = new byte[]{-97, -114, -22, -54, 58, 89, 105, -3, -2, -127, 49, 87, -13, -52, 118};
      _b_452540[11] = new byte[]{
         6, -55, -91, 40, -93, 30, 46, 28, 118, -51, 110, -75, 98, -117, 7, 126, -83, -89, 101, -61, 20, -94, -78, 17, 119, -6, 40, -113
      };
      _b_452540[12] = new byte[]{
         -123, 53, 89, -114, 32, -30, -46, -70, -11, 49, -110, 19, -31, 119, -5, -40, 46, 91, -103, 101, -105, 76, 83, -84, -3, 2, -44, 15, -110
      };
      _b_452540[13] = new byte[]{
         -127, -93, 17, -20, 36, 116, -102, -40, -15, -89, -38, 113, -27, -31, -77, -70, 42, -51, -47, 7, -109, -53, 10, -60, -15, -101, -102, 75
      };
   }

   private static void _str_chunk_1() {
      _b_452540[14] = new byte[]{
         -42, -66, -56, 67, 115, 105, 65, 115, -94, -80, 30, -28, -69, -6, 84, 1, 102, -36, 11, -67, -23, -50, -17, 105, -96, -117, 82, -43, -22, 89
      };
      _b_452540[15] = new byte[]{21, 39, -125, -95, -80, -16, 10, -111, 97, 41, 85, 6, 120, 99, 31, -14, -76, 79, 72, 80, 44, 113};
      _b_452540[16] = new byte[]{101, 83, -74, 7, -64, -124, 63, 55, 17, 93, 96, -96, 8, 23, 42, 65, -62, 32, 108, -57};
      _b_452540[17] = new byte[]{104, -126, 109, 109, -97, 119, -19, 78, 70, -37, -70, -61, 69, -53};
      _b_452540[18] = new byte[]{108, 29, 55, -1, -64, -7, -24, -48, 13, 10, -4, 94, 7, 77, -111, -80, -108, 121, -23, 13, 87, 104, 44, -43};
      _b_452540[19] = new byte[]{-23, 127, -58, 66, 30, -115, 91, 111, -43};
      _b_452540[20] = new byte[]{-6, 3, -108, -80, 1, -18, 28};
      _b_452540[21] = new byte[]{-104, 91, 73, 18, 56};
      _b_452540[22] = new byte[]{-22, 68, 22, 121, 94, -91};
   }

   private String _native_api_14(String var1, int var2) {
      if ((830 * 831 & 1) != 0) {
         throw null;
      } else {
         synchronized (this.dynamicCache) {
            List var4 = _jvm_bridge_21(this.themes);
            if (this.cachedThemes != var4) {
               this.dynamicCache.clear();
               this.cachedThemes = var4;
            }

            int var5 = Math.max(-23499117 + 23499117, Math.min(var4.size() - (-5579716 + 5579717), var2 - (-5332814 + 5332815)));
            DynamicThemes.DynamicKey var6 = new DynamicThemes.DynamicKey(var5, var1);
            String var7 = this.dynamicCache.get(var6);
            if (var7 != null) {
               return var7;
            } else {
               String var8 = _jvm_bridge_22(this, var1, (ThemeSpec)var4.get(var5));
               if (var8 != null) {
                  this.dynamicCache.put(var6, var8);
               }

               return var8;
            }
         }
      }
   }

   private String _native_api_15(String var1, ThemeSpec var2) {
      switch ((2783 * 2784 & 1) != 0 ? 1996800796 : -302497649) {
         case -302497649:
            String var3 = _jvm_bridge_24(this, var1, _str_5671ab(0, 941205411), _jvm_bridge_23(var2), var2);
            switch (var3 == null ? -1046045871 : 500978562) {
               case -1046045871:
                  var3 = _jvm_bridge_26(this, var1, _str_5671ab(1, -1506818958), _jvm_bridge_25(var2), var2);
               case 500978562:
                  switch (var3 == null ? 1978862947 : 962116417) {
                     case 1978862947:
                        var3 = _jvm_bridge_28(this, var1, _str_5671ab(2, 74944357), _jvm_bridge_27(var2), var2);
                     case 962116417:
                        switch (var3 == null ? -754818083 : -1055150608) {
                           case -754818083:
                              var3 = _jvm_bridge_30(this, var1, _str_5671ab(3, -490706425), _jvm_bridge_29(var2), var2);
                           case -1055150608:
                              switch (var3 == null ? -1119700558 : -2083595162) {
                                 case -1119700558:
                                    var3 = _jvm_bridge_32(this, var1, _str_5671ab(4, 1086643900), _jvm_bridge_31(var2), var2);
                                 case -2083595162:
                                    switch (var3 == null ? 824745286 : 2113145901) {
                                       case 824745286:
                                          var3 = _jvm_bridge_34(this, var1, _str_5671ab(5, 789409057), _jvm_bridge_33(var2), var2);
                                       case 2113145901:
                                          switch (var3 == null ? -382108431 : 290759916) {
                                             case -382108431:
                                                var3 = _jvm_bridge_36(this, var1, _str_5671ab(6, -1923770020), _jvm_bridge_35(var2), var2);
                                             case 290759916:
                                                switch (var3 == null ? 407425036 : 572099155) {
                                                   case 407425036:
                                                      var3 = _jvm_bridge_38(this, var1, _str_5671ab(7, 1805519878), _jvm_bridge_37(var2), var2);
                                                   case 572099155:
                                                      switch (var3 == null ? -851947013 : 837621386) {
                                                         case -851947013:
                                                            var3 = _jvm_bridge_40(this, var1, _str_5671ab(8, -912039720), _jvm_bridge_39(var2), var2);
                                                         case 837621386:
                                                            switch (var3 == null ? 1688213836 : 101187789) {
                                                               case 1688213836:
                                                                  var3 = _jvm_bridge_42(this, var1, _str_5671ab(9, -1209342205), _jvm_bridge_41(var2), var2);
                                                               case 101187789:
                                                                  switch (var3 == null ? -2095698082 : -688544304) {
                                                                     case -2095698082:
                                                                        var3 = _jvm_bridge_44(
                                                                           this, var1, _str_5671ab(10, 372492173), _jvm_bridge_43(var2), var2
                                                                        );
                                                                     case -688544304:
                                                                        switch (var3 == null ? -2085196633 : -1250690782) {
                                                                           case -2085196633:
                                                                              var3 = _jvm_bridge_46(
                                                                                 this, var1, _str_5671ab(11, -193167340), _jvm_bridge_45(var2), var2
                                                                              );
                                                                           case -1250690782:
                                                                              switch (var3 == null ? -387597508 : -155963589) {
                                                                                 case -387597508:
                                                                                    var3 = _jvm_bridge_48(
                                                                                       this, var1, _str_5671ab(12, 1384152215), _jvm_bridge_47(var2), var2
                                                                                    );
                                                                                 case -155963589:
                                                                                    switch (var3 == null ? -1420981837 : 26424853) {
                                                                                       case -1420981837:
                                                                                          var3 = _jvm_bridge_50(
                                                                                             this, var1, _str_5671ab(13, 818473619), _jvm_bridge_49(var2), var2
                                                                                          );
                                                                                       case 26424853:
                                                                                          switch (var3 == null ? 254261816 : 671412889) {
                                                                                             case 254261816:
                                                                                                var3 = _jvm_bridge_53(
                                                                                                   this,
                                                                                                   var1,
                                                                                                   _str_5671ab(14, -1626212412),
                                                                                                   _jvm_bridge_51(var2),
                                                                                                   _jvm_bridge_52(var2),
                                                                                                   var2
                                                                                                );
                                                                                             case 671412889:
                                                                                                switch (var3 == null ? -850883536 : 1358372418) {
                                                                                                   case -850883536:
                                                                                                      var3 = _jvm_bridge_56(
                                                                                                         this,
                                                                                                         var1,
                                                                                                         _str_5671ab(15, 2103078407),
                                                                                                         _jvm_bridge_54(var2),
                                                                                                         _jvm_bridge_55(var2),
                                                                                                         var2
                                                                                                      );
                                                                                                   case 1358372418:
                                                                                                      switch (var3 == null ? 756587398 : 1875197876) {
                                                                                                         case 756587398:
                                                                                                            var3 = _jvm_bridge_59(
                                                                                                               this,
                                                                                                               var1,
                                                                                                               _str_5671ab(16, -613475721),
                                                                                                               _jvm_bridge_57(var2),
                                                                                                               _jvm_bridge_58(var2),
                                                                                                               var2
                                                                                                            );
                                                                                                         case 1875197876:
                                                                                                            return var3;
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
               default:
                  throw null;
            }
         case 1996800796:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_16(String var1, String var2, String var3, ThemeSpec var4) {
      switch ((4778 * 4779 & 1) != 0 ? 1217741848 : -1714572194) {
         case -1714572194:
            switch (!var1.startsWith(var2) ? -665161721 : 289592200) {
               case -665161721:
                  return null;
               case 289592200:
                  return switch (_jvm_bridge_60(var4) ? 981167669 : 1485795447) {
                     case 981167669 -> {
                        yield _jvm_bridge_61(var1.substring(var2.length()));
                        switch (496836142) {
                           case 496836142:
                           default:
                              throw null;
                        }
                     }
                     case 1485795447 -> var3;
                     default -> throw null;
                  };
               default:
                  throw null;
            }
         case 1217741848:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_17(String var1, String var2, String var3, String var4, ThemeSpec var5) {
      switch ((4126 * 4127 & 1) != 0 ? -2109585037 : 1738589327) {
         case -2109585037:
            throw null;
         case 1738589327:
            switch (!var1.startsWith(var2) ? -1378189785 : -759423769) {
               case -1378189785:
                  return null;
               case -759423769:
                  switch (!_jvm_bridge_62(var5) ? -2096611499 : -1164148357) {
                     case -2096611499:
                        String[] var7 = new String[-1639710656 ^ -1639710654];
                        var7[(141823990 ^ -141823990) + ((141823990 & -141823990) << 1)] = var4;
                        var7[737816217 ^ 737816216] = var4;
                        return _jvm_bridge_63(var7);
                     case -1164148357:
                        String[] var6 = var1.substring(var2.length()).split(new String(new char[]{(char)(13057 ^ 13150)}));

                        return switch (var6.length >= (68023816 ^ -68023814) + ((68023816 & -68023814) << 1) ? 865118482 : -1463748445) {
                           case 865118482 -> {
                              switch (!Arrays.stream(var6).anyMatch(_jvm_bridge_64()) ? -127464160 : -1572183840) {
                                 case -1572183840:
                                    break;
                                 case -127464160:
                                    yield _jvm_bridge_65(var6);
                                    switch (-74279066) {
                                       case -74279066:
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           }
                           case -1463748445 -> null;
                           default -> throw null;
                        };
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

   private String _native_api_18(String var1, String var2, String var3, ThemeSpec var4) {
      switch ((945 * 946 & 1) != 0 ? -1665192477 : -732047855) {
         case -1665192477:
            throw null;
         case -732047855:
            switch (!var1.startsWith(var2) ? -727211074 : -1233396227) {
               case -1233396227:
                  String[] var5 = var1.substring(var2.length()).split(new String(new char[]{(char)('븟' ^ '빀')}));
                  switch (var5.length != -77491960 + 77491962 ? 1103518270 : -2104075122) {
                     case -2104075122:
                        String var6 = switch (_jvm_bridge_66(var4) ? -361360011 : 123702983) {
                           case -361360011 -> {
                              yield _jvm_bridge_67(var5[(236061318 ^ -236061318) + ((236061318 & -236061318) << 1)]);
                              switch (1932924171) {
                                 case 1932924171:
                                 default:
                                    throw null;
                              }
                           }
                           case 123702983 -> var3;
                           default -> throw null;
                        };

                        String var7 = switch (_jvm_bridge_68(var4) ? -125322255 : -1070774828) {
                           case -1070774828 -> var3;
                           case -125322255 -> {
                              yield _jvm_bridge_69(var5[(212504186 ^ -212504185) + ((212504186 & -212504185) << 1)]);
                              switch (-909898649) {
                                 case -909898649:
                                 default:
                                    throw null;
                              }
                           }
                           default -> throw null;
                        };
                        String[] var9 = new String[(186424091 ^ -186424089) + ((186424091 & -186424089) << 1)];
                        var9[499404107 ^ 499404107] = var6;
                        var9[(115430634 ^ -115430633) + ((115430634 & -115430633) << 1)] = var7;
                        return _jvm_bridge_70(var9);
                     case 1103518270:
                        return null;
                     default:
                        throw null;
                  }
               case -727211074:
                  return null;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static Predicate _jvm_bridge_19() {
      return String::isBlank;
   }

   private static void _native_clinit_20() {
      _c_b2052e = new String[23];
      _b_452540 = new byte[23][];
      _str_chunk_0();
      _str_chunk_1();
      _sec_54059e();
   }

   private static List _jvm_bridge_21(Themes var0) {
      return var0.list();
   }

   private static String _jvm_bridge_22(DynamicThemes var0, String var1, ThemeSpec var2) {
      return var0.dynamic(var1, var2);
   }

   private static String _jvm_bridge_23(ThemeSpec var0) {
      return var0.eventPrimary();
   }

   private static String _jvm_bridge_24(DynamicThemes var0, String var1, String var2, String var3, ThemeSpec var4) {
      return var0.themedOr(var1, var2, var3, var4);
   }

   private static String _jvm_bridge_25(ThemeSpec var0) {
      return var0.eventAccent();
   }

   private static String _jvm_bridge_26(DynamicThemes var0, String var1, String var2, String var3, ThemeSpec var4) {
      return var0.themedOr(var1, var2, var3, var4);
   }

   private static String _jvm_bridge_27(ThemeSpec var0) {
      return var0.eventHighlight();
   }

   private static String _jvm_bridge_28(DynamicThemes var0, String var1, String var2, String var3, ThemeSpec var4) {
      return var0.themedOr(var1, var2, var3, var4);
   }

   private static String _jvm_bridge_29(ThemeSpec var0) {
      return var0.primary();
   }

   private static String _jvm_bridge_30(DynamicThemes var0, String var1, String var2, String var3, ThemeSpec var4) {
      return var0.themedOr(var1, var2, var3, var4);
   }

   private static String _jvm_bridge_31(ThemeSpec var0) {
      return var0.accent();
   }

   private static String _jvm_bridge_32(DynamicThemes var0, String var1, String var2, String var3, ThemeSpec var4) {
      return var0.themedOr(var1, var2, var3, var4);
   }

   private static String _jvm_bridge_33(ThemeSpec var0) {
      return var0.text();
   }

   private static String _jvm_bridge_34(DynamicThemes var0, String var1, String var2, String var3, ThemeSpec var4) {
      return var0.themedOr(var1, var2, var3, var4);
   }

   private static String _jvm_bridge_35(ThemeSpec var0) {
      return var0.success();
   }

   private static String _jvm_bridge_36(DynamicThemes var0, String var1, String var2, String var3, ThemeSpec var4) {
      return var0.themedOr(var1, var2, var3, var4);
   }

   private static String _jvm_bridge_37(ThemeSpec var0) {
      return var0.danger();
   }

   private static String _jvm_bridge_38(DynamicThemes var0, String var1, String var2, String var3, ThemeSpec var4) {
      return var0.themedOr(var1, var2, var3, var4);
   }

   private static String _jvm_bridge_39(ThemeSpec var0) {
      return var0.highlight();
   }

   private static String _jvm_bridge_40(DynamicThemes var0, String var1, String var2, String var3, ThemeSpec var4) {
      return var0.themedOr(var1, var2, var3, var4);
   }

   private static String _jvm_bridge_41(ThemeSpec var0) {
      return var0.border();
   }

   private static String _jvm_bridge_42(DynamicThemes var0, String var1, String var2, String var3, ThemeSpec var4) {
      return var0.themedOr(var1, var2, var3, var4);
   }

   private static String _jvm_bridge_43(ThemeSpec var0) {
      return var0.muted();
   }

   private static String _jvm_bridge_44(DynamicThemes var0, String var1, String var2, String var3, ThemeSpec var4) {
      return var0.themedOr(var1, var2, var3, var4);
   }

   private static String _jvm_bridge_45(ThemeSpec var0) {
      return var0.border();
   }

   private static String _jvm_bridge_46(DynamicThemes var0, String var1, String var2, String var3, ThemeSpec var4) {
      return var0.eventGradient(var1, var2, var3, var4);
   }

   private static String _jvm_bridge_47(ThemeSpec var0) {
      return var0.primary();
   }

   private static String _jvm_bridge_48(DynamicThemes var0, String var1, String var2, String var3, ThemeSpec var4) {
      return var0.eventGradient(var1, var2, var3, var4);
   }

   private static String _jvm_bridge_49(ThemeSpec var0) {
      return var0.accent();
   }

   private static String _jvm_bridge_50(DynamicThemes var0, String var1, String var2, String var3, ThemeSpec var4) {
      return var0.eventGradient(var1, var2, var3, var4);
   }

   private static String _jvm_bridge_51(ThemeSpec var0) {
      return var0.primary();
   }

   private static String _jvm_bridge_52(ThemeSpec var0) {
      return var0.accent();
   }

   private static String _jvm_bridge_53(DynamicThemes var0, String var1, String var2, String var3, String var4, ThemeSpec var5) {
      return var0.gradient(var1, var2, var3, var4, var5);
   }

   private static String _jvm_bridge_54(ThemeSpec var0) {
      return var0.accent();
   }

   private static String _jvm_bridge_55(ThemeSpec var0) {
      return var0.accent();
   }

   private static String _jvm_bridge_56(DynamicThemes var0, String var1, String var2, String var3, String var4, ThemeSpec var5) {
      return var0.gradient(var1, var2, var3, var4, var5);
   }

   private static String _jvm_bridge_57(ThemeSpec var0) {
      return var0.text();
   }

   private static String _jvm_bridge_58(ThemeSpec var0) {
      return var0.text();
   }

   private static String _jvm_bridge_59(DynamicThemes var0, String var1, String var2, String var3, String var4, ThemeSpec var5) {
      return var0.gradient(var1, var2, var3, var4, var5);
   }

   private static boolean _jvm_bridge_60(ThemeSpec var0) {
      return var0.dynamic();
   }

   private static String _jvm_bridge_61(String var0) {
      return ColorUtil.tag(var0);
   }

   private static boolean _jvm_bridge_62(ThemeSpec var0) {
      return var0.dynamic();
   }

   private static String _jvm_bridge_63(String[] var0) {
      return ColorUtil.gradient(var0);
   }

   private static Predicate _jvm_bridge_64() {
      return _lambda_bridge_6();
   }

   private static String _jvm_bridge_65(String[] var0) {
      return ColorUtil.gradient(var0);
   }

   private static boolean _jvm_bridge_66(ThemeSpec var0) {
      return var0.dynamic();
   }

   private static String _jvm_bridge_67(String var0) {
      return ColorUtil.tag(var0);
   }

   private static boolean _jvm_bridge_68(ThemeSpec var0) {
      return var0.dynamic();
   }

   private static String _jvm_bridge_69(String var0) {
      return ColorUtil.tag(var0);
   }

   private static String _jvm_bridge_70(String[] var0) {
      return ColorUtil.gradient(var0);
   }

   private static record DynamicKey(int theme, String key) {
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
      private static String[] _c_f0ab02;
      private static byte[][] _b_5849e1;

      @Override
      public final String toString() {
         return this._native_api_10();
      }

      @Override
      public final int hashCode() {
         return this._native_api_11();
      }

      @Override
      public final boolean equals(Object var1) {
         return this._native_api_12(var1);
      }

      public int theme() {
         return this._native_api_13();
      }

      public String key() {
         return this._native_api_14();
      }

      private static void _sec_22ed3d() {
      }

      static {
         _native_clinit_15();
      }

      private static String _str_1aed07(int var0, int var1) {
         String var2 = _c_f0ab02[var0];
         switch (var2 != null ? 171727218 : -1017779272) {
            case -1017779272:
               byte[] var3 = _b_5849e1[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  58, -29, 80, -45, 71, 55, -75, -86, -126, 43, -117, -72, 8, 32, 51, 44, -42, 49, -8, 59, 24, 115, 12, -56, 34, 19, -10, -78, -58, 84, -3, 87
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 102100616 : -1109927223) {
                     case -1109927223:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_f0ab02[var0] = var7;
                        return var7;
                     case 102100616:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (794989273) {
                           case 794989273:
                              continue;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
            case 171727218:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_5849e1[0] = new byte[]{59, -34, -61, -97, 5, 31, 45, -22, -52, 77, 21, -11, 83, 12};
         _b_5849e1[1] = new byte[]{-42, -119, -31, 13, -77, 89, 80, 116, 110, 84, 43, 104, -8, 66, -126, -30, 116, 92, 92, -27, -10, 13, -69, 26};
         _b_5849e1[2] = new byte[]{103, -80, -68, -77, 89, 118, 79, -56, -126};
         _b_5849e1[3] = new byte[]{-58, -68, 97, 69, -12, 101, -121};
         _b_5849e1[4] = new byte[]{-8, 22, 29, -29, -111};
         _b_5849e1[5] = new byte[]{-38, 9, -62, -123, -89, -36};
      }

      private String _native_api_10() {
         switch ((788 * 789 & 1) != 0 ? 1923938484 : 376857529) {
            case 376857529:
               return _jvm_bridge_16(this);
            case 1923938484:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_11() {
         switch ((5604 * 5605 & 1) != 0 ? -839139395 : 630301441) {
            case -839139395:
               throw null;
            case 630301441:
               return _jvm_bridge_17(this);
            default:
               throw null;
         }
      }

      private boolean _native_api_12(Object var1) {
         switch ((6921 * 6922 & 1) != 0 ? 1438581415 : 750732507) {
            case 750732507:
               return _jvm_bridge_18(this, var1);
            case 1438581415:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_13() {
         switch ((8792 * 8793 & 1) != 0 ? 2002129579 : 472148446) {
            case 472148446:
               return this.theme;
            case 2002129579:
               throw null;
            default:
               throw null;
         }
      }

      private String _native_api_14() {
         switch ((9250 * 9251 & 1) != 0 ? 1205345974 : 982483868) {
            case 982483868:
               return this.key;
            case 1205345974:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_15() {
         _c_f0ab02 = new String[6];
         _b_5849e1 = new byte[6][];
         _str_chunk_0();
         _sec_22ed3d();
      }

      private static String _jvm_bridge_16(DynamicThemes.DynamicKey var0) {
         return ("DynamicThemes.DynamicKey[theme=" + (var0).theme() + ", key=" + (var0).key() + "]");
      }

      private static int _jvm_bridge_17(DynamicThemes.DynamicKey var0) {
         return java.util.Objects.hash((var0).theme(), (var0).key());
      }

      private static boolean _jvm_bridge_18(DynamicThemes.DynamicKey var0, Object var1) {
         return ((var1) instanceof DynamicThemes.DynamicKey _o && java.util.Objects.equals((var0).theme(), _o.theme()) && java.util.Objects.equals((var0).key(), _o.key()));
      }
   }
}
