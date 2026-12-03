package t.me.bruhstudio.bruhfunsettings.setting.list;

import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import t.me.bruhstudio.bruhfunsettings.setting.SettingBinding;

public final class DuelRequestsBinding implements SettingBinding {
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
   private static String[] _c_3abdc6;
   private static byte[][] _b_2055d5;

   @Override
   public int read(Player var1) {
      return this._native_api_11(var1);
   }

   @Override
   public void write(Player var1, int var2) {
      this._native_api_12(var1, var2);
   }

   private boolean ignored(Player var1) {
      return this._native_api_13(var1);
   }

   private Object invoke(String var1, UUID var2) {
      return this._native_api_14(var1, var2);
   }

   private static void _sec_e75c70() {
   }

   static {
      _native_clinit_15();
   }

   private static String _str_186879(int var0, int var1) {
      String var2 = _c_3abdc6[var0];
      switch (var2 != null ? 1569864693 : 1705625557) {
         case 1569864693:
            return var2;
         case 1705625557:
            byte[] var3 = _b_2055d5[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -44,
               -66,
               44,
               -70,
               2,
               -89,
               3,
               -1,
               126,
               3,
               -120,
               -100,
               114,
               20,
               85,
               42,
               -107,
               -6,
               97,
               -42,
               -58,
               -98,
               -91,
               -25,
               88,
               -27,
               -82,
               -105,
               112,
               -47,
               58,
               69
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -525041496 : 1605743261) {
                  case -525041496:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1967112638) {
                        case -1967112638:
                           continue;
                        default:
                           throw null;
                     }
                  case 1605743261:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_3abdc6[var0] = var7;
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
      _b_2055d5[0] = new byte[]{
         5,
         43,
         -99,
         110,
         -45,
         61,
         -78,
         35,
         -81,
         -111,
         57,
         78,
         83,
         -18,
         -128,
         -108,
         23,
         1,
         -115,
         105,
         124,
         100,
         113,
         88,
         -32,
         -17,
         31,
         69,
         -95,
         78,
         -117,
         -98,
         5,
         42,
         -100,
         84,
         -46,
         15,
         -77,
         19,
         -81,
         -106,
         57,
         70,
         -93,
         -125
      };
      _b_2055d5[1] = new byte[]{102, -18, 19, 46, -13, -30, 55, 103, -125, 8, -70, 9, -102, 85};
      _b_2055d5[2] = new byte[]{-121, -74, 87, -128, 73, -85, 44, -59, 45, 30, -30, -88, 61, 20, 46, 0, -120, -11, 15, -20, -105, -126, -40, -47};
      _b_2055d5[3] = new byte[]{-72, 126, -104, 122, 45, 117, -95, 61, 79};
      _b_2055d5[4] = new byte[]{-21, -33, -10, -56, 114, -53, -38};
      _b_2055d5[5] = new byte[]{-74, 43, 58, -93, 116};
      _b_2055d5[6] = new byte[]{-56, 102, 117, 8, 30, 126};
   }

   private int _native_api_11(Player var1) {
      switch ((4493 * 4494 & 1) != 0 ? -1006795674 : -904440505) {
         case -1006795674:
            throw null;
         case -904440505:
            return switch (_jvm_bridge_16(this, var1) ? 793325466 : 879543531) {
               case 793325466 -> {
                  yield (42221683 ^ -42221683) + ((42221683 & -42221683) << 1);
                  switch (1892453439) {
                     case 1892453439:
                     default:
                        throw null;
                  }
               }
               case 879543531 -> -120794495 + 120794496;
               default -> throw null;
            };
         default:
            throw null;
      }
   }

   private void _native_api_12(Player var1, int var2) {
      switch ((2589 * 2590 & 1) != 0 ? 1741716957 : 1177501782) {
         case 1177501782:
            switch (var2 != 0 ? 1159950001 : 1012429826) {
               case 1159950001:
                  switch (var2 != -125462871 + 125462872 ? -2134146852 : -430412098) {
                     case -2134146852:
                        throw new IllegalArgumentException(
                           new String(
                              new char[]{
                                 (char)(12918 ^ 13899),
                                 (char)('鰻' ^ '頎'),
                                 (char)(27474 ^ 28512),
                                 (char)('ꈧ' ^ 'ꘒ'),
                                 (char)('굊' ^ 'ꤊ'),
                                 (char)(11972 ^ 11001),
                                 (char)(6616 ^ 7654),
                                 (char)('춒' ^ '즧'),
                                 (char)(9764 ^ 9732),
                                 (char)('鑲' ^ '逳'),
                                 (char)('냞' ^ '든'),
                                 (char)(20724 ^ 21685),
                                 (char)(12011 ^ 10921),
                                 (char)('Ꚃ' ^ 'ꊼ'),
                                 (char)('잲' ^ '쏽'),
                                 (char)('텣' ^ '핞'),
                                 (char)('鏪' ^ '韒'),
                                 (char)(20309 ^ 19296),
                                 (char)(24372 ^ 24340),
                                 (char)(15619 ^ 14652),
                                 (char)(12560 ^ 13648),
                                 (char)(28948 ^ 29996),
                                 (char)(15424 ^ 14353),
                                 (char)('쏲' ^ '쟎'),
                                 (char)(22358 ^ 21350),
                                 (char)('\ue52a' ^ '\ue50a'),
                                 (char)('騖' ^ '鸢'),
                                 (char)(10689 ^ 11650),
                                 (char)('쪣' ^ '컮'),
                                 (char)(7868 ^ 6791),
                                 (char)(31349 ^ 32320),
                                 (char)(16569 ^ 17536)
                              }
                           )
                        );
                     case -430412098:
                        break;
                     default:
                        throw null;
                  }
               case 1012429826:
                  label64: {
                     byte var10000;

                     var10000 = _jvm_bridge_17(this, var1);
                  }
               default:
                  throw null;
            }
         case 1741716957:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_13(Player var1) {
      switch ((4053 * 4054 & 1) != 0 ? -685285044 : 1255341537) {
         case -685285044:
            throw null;
         case 1255341537:
            Object var3 = _jvm_bridge_19(
               this,
               new String(
                  new char[]{
                     (char)(31677 ^ 31700),
                     (char)('膹' ^ '臞'),
                     (char)(8744 ^ 8774),
                     (char)(25005 ^ 25026),
                     (char)(10187 ^ 10169),
                     (char)(4388 ^ 4417),
                     (char)('ꨦ' ^ 'ꩂ')
                  }
               ),
               var1.getUniqueId()
            );
            switch (var3 instanceof Boolean ? -464437112 : 1870325907) {
               case -464437112:
                  Boolean var2 = (Boolean)var3;
                  return var2;
               case 1870325907:
                  throw new IllegalStateException(
                     new String(
                        new char[]{
                           (char)('ꓓ' ^ 'ꃮ'),
                           (char)(12646 ^ 13651),
                           (char)(13789 ^ 12783),
                           (char)(18873 ^ 19852),
                           (char)('鐐' ^ '遐'),
                           (char)(32734 ^ 31715),
                           (char)(21640 ^ 20675),
                           (char)(11287 ^ 10286),
                           (char)('\udc35' ^ '\udc15'),
                           (char)(12410 ^ 13380),
                           (char)(12769 ^ 13731),
                           (char)(32272 ^ 31266),
                           (char)(12244 ^ 11233),
                           (char)('쳗' ^ '좕'),
                           (char)(6199 ^ 6167),
                           (char)(22346 ^ 21263),
                           (char)(22663 ^ 23751),
                           (char)('훘' ^ '틨'),
                           (char)(15208 ^ 16213),
                           (char)('\uedc2' ^ '\ue9fa'),
                           (char)('\uef28' ^ '\ueb13'),
                           (char)('蛻' ^ '苃'),
                           (char)('ꍽ' ^ 'Ꜵ'),
                           (char)('뇖' ^ '뗦'),
                           (char)(9069 ^ 9037),
                           (char)('\ue074' ^ '\ue440'),
                           (char)(27910 ^ 26949),
                           (char)('순' ^ '왑'),
                           (char)(14902 ^ 15885),
                           (char)('ꆪ' ^ 'ꖟ'),
                           (char)('骪' ^ '麓')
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

   private Object _native_api_14(String var1, UUID var2) {
      if ((7896 * 7897 & 1) != 0) {
         throw null;
      } else {
         Plugin var3 = Bukkit.getPluginManager()
            .getPlugin(
               new String(
                  new char[]{
                     (char)(21022 ^ 21084),
                     (char)(19939 ^ 19857),
                     (char)(22760 ^ 22685),
                     (char)(14529 ^ 14505),
                     (char)(8521 ^ 8463),
                     (char)('贊' ^ '赿'),
                     (char)(14265 ^ 14295),
                     (char)(17392 ^ 17332),
                     (char)('꼌' ^ '꽹'),
                     (char)('뵵' ^ '봐'),
                     (char)(8941 ^ 8833),
                     (char)('\ue142' ^ '\ue131')
                  }
               )
            );
         if (var3 != null && var3.isEnabled()) {
            try {
               Object var4 = var3.getClass()
                  .getMethod(
                     new String(new char[]{(char)(8078 ^ 8189), (char)(6044 ^ 6120), (char)('\ud8a5' ^ '\ud8ca'), (char)(30632 ^ 30682), (char)(24060 ^ 23961)})
                  )
                  .invoke(var3);
               Class var10000 = var4.getClass();
               Class[] var10002 = new Class[(33489028 ^ -33489027) + ((33489028 & -33489027) << 1)];
               var10002[(32108733 ^ -32108733) + ((32108733 & -32108733) << 1)] = UUID.class;
               Method var6 = var10000.getMethod(var1, var10002);
               Object[] var7 = new Object[-533694628 ^ -533694627];
               var7[1492763741 ^ 1492763741] = var2;
               return var6.invoke(var4, var7);
            } catch (ReflectiveOperationException var5) {
               throw new IllegalStateException(
                  new String(
                     new char[]{
                        (char)(17551 ^ 16562),
                        (char)('\uefea' ^ '\uebdf'),
                        (char)(19912 ^ 19944),
                        (char)(29489 ^ 30473),
                        (char)('삯' ^ '쒘'),
                        (char)(30747 ^ 31783),
                        (char)('눜' ^ '똩'),
                        (char)(24901 ^ 25976),
                        (char)('ꛞ' ^ 'ꊏ'),
                        (char)(18789 ^ 19800),
                        (char)(30001 ^ 29969),
                        (char)(27352 ^ 28391),
                        (char)(8348 ^ 9436),
                        (char)('쀃' ^ '쐻'),
                        (char)('蹇' ^ '訖'),
                        (char)('餁' ^ '鴽'),
                        (char)(15700 ^ 15732),
                        (char)(4234 ^ 5310),
                        (char)('骤' ^ '黧'),
                        (char)('\ueda9' ^ '\ue9e4'),
                        (char)(8904 ^ 9971),
                        (char)('龸' ^ '鮍'),
                        (char)(9912 ^ 8833)
                     }
                  ),
                  var5
               );
            }
         } else {
            throw new IllegalStateException(_str_186879(0, 1868638721));
         }
      }
   }

   private static void _native_clinit_15() {
      _c_3abdc6 = new String[7];
      _b_2055d5 = new byte[7][];
      _str_chunk_0();
      _sec_e75c70();
   }

   private static boolean _jvm_bridge_16(DuelRequestsBinding var0, Player var1) {
      return var0.ignored(var1);
   }

   private static boolean _jvm_bridge_17(DuelRequestsBinding var0, Player var1) {
      return var0.ignored(var1);
   }

   private static Object _jvm_bridge_18(DuelRequestsBinding var0, String var1, UUID var2) {
      return var0.invoke(var1, var2);
   }

   private static Object _jvm_bridge_19(DuelRequestsBinding var0, String var1, UUID var2) {
      return var0.invoke(var1, var2);
   }
}
