package t.me.bruhstudio.bruhfunsettings.model;

import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;

public record SettingDefinition(
   String key, SettingMode mode, List<Integer> slots, List<SettingState> states, @Nullable String binding, int defaultIndex, @Nullable String permission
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
   private static String[] _c_ec8dbb;
   private static byte[][] _b_5103e3;

   public boolean available(Player var1) {
      return this._native_api_22(var1);
   }

   @Nullable
   public SettingState state(int var1) {
      return this._native_api_23(var1);
   }

   public int firstIndex() {
      return this._native_api_24();
   }

   public int nextIndex(int var1) {
      return this._native_api_25(var1);
   }

   @Nullable
   public SettingState stateBySlot(int var1) {
      return this._native_api_26(var1);
   }

   @Override
   public final String toString() {
      return this._native_api_27();
   }

   @Override
   public final int hashCode() {
      return this._native_api_28();
   }

   @Override
   public final boolean equals(Object var1) {
      return this._native_api_29(var1);
   }

   public String key() {
      return this._native_api_30();
   }

   public SettingMode mode() {
      return this._native_api_31();
   }

   public List<Integer> slots() {
      return this._native_api_32();
   }

   public List<SettingState> states() {
      return this._native_api_33();
   }

   @Nullable
   public String binding() {
      return this._native_api_34();
   }

   public int defaultIndex() {
      return this._native_api_35();
   }

   @Nullable
   public String permission() {
      return this._native_api_36();
   }

   private static void _sec_832890() {
   }

   static {
      _native_clinit_37();
   }

   private static String _str_a40bb3(int var0, int var1) {
      String var2 = _c_ec8dbb[var0];
      switch (var2 != null ? -965837311 : 828240658) {
         case -965837311:
            return var2;
         case 828240658:
            byte[] var3 = _b_5103e3[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               26, 72, 14, 78, 41, 68, 14, 12, 68, 53, 50, -66, -35, 91, 57, 55, 104, 93, -80, -13, -75, -92, -3, -40, -86, -29, 27, 24, -125, 16, 40, -33
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1968217232 : -290236289) {
                  case -1968217232:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1980998280) {
                        case -1980998280:
                           continue;
                        default:
                           throw null;
                     }
                  case -290236289:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_ec8dbb[var0] = var7;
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
      _b_5103e3[0] = new byte[]{69, -27, -98, 51, 53, -4, -107, 125, 84, -61, -81, -62, -40, -25};
      _b_5103e3[1] = new byte[]{-108, -82, -70, -95, -65, -90, -18, -29, -54, -58, -105, 95, 79, -75, -115, -56, -88, -68, 17, 28, 57, 86, 79, 59};
      _b_5103e3[2] = new byte[]{8, 38, -26, 31, 120, 56, -16, 95, 11};
      _b_5103e3[3] = new byte[]{116, 96, 59, -23, 8, 97, 56};
      _b_5103e3[4] = new byte[]{25, -105, 71, 79, 62};
      _b_5103e3[5] = new byte[]{63, 104, -104, 41, 12, 101};
   }

   private boolean _native_api_22(Player var1) {
      switch ((1243 * 1244 & 1) != 0 ? -1895733521 : 198065716) {
         case -1895733521:
            throw null;
         case 198065716:
            return ((switch (this.permission != null ? 295849932 : 1510795652) {
               case 295849932 -> {
                  switch (!this.permission.isEmpty() ? -1481477671 : 1430026536) {
                     case -1481477671:
                        switch (var1.hasPermission(this.permission) ? 361871636 : -2119234450) {
                           case -2119234450:
                              yield 917435834 ^ 917435834;
                           case 361871636:
                              break;
                           default:
                              throw null;
                        }
                     case 1430026536:
                        break;
                     default:
                        throw null;
                  }
               }
               case 1510795652 -> {
                  yield 765928220 ^ 765928221;
                  switch (1132392810) {
                     case 1132392810:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }) != 0);
         default:
            throw null;
      }
   }

   private SettingState _native_api_23(int var1) {
      switch ((6726 * 6727 & 1) != 0 ? 778214890 : 1665104117) {
         case 778214890:
            throw null;
         case 1665104117:
            Iterator var2 = this.states.iterator();

            while (true) {
               switch (var2.hasNext() ? 1491873231 : 616592158) {
                  case 616592158:
                     return switch (this.states.isEmpty() ? 1991349597 : -1132819360) {
                        case -1132819360 -> (SettingState)this.states.getFirst();
                        case 1991349597 -> {
                           yield null;
                           switch (-1014558211) {
                              case -1014558211:
                              default:
                                 throw null;
                           }
                        }
                        default -> throw null;
                     };
                  case 1491873231:
                     SettingState var3 = (SettingState)var2.next();
                     switch (_jvm_bridge_38(var3) == var1 ? -137560535 : 592057029) {
                        case -137560535:
                           return var3;
                        case 592057029:
                           switch (2114797) {
                              case 2114797:
                                 continue;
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
         default:
            throw null;
      }
   }

   private int _native_api_24() {
      switch ((9533 * 9534 & 1) != 0 ? 80218052 : 1474749856) {
         case 80218052:
            throw null;
         case 1474749856:
            switch (this.defaultIndex != -172137243 + 172137242 ? -796274044 : 484260702) {
               case -796274044:
                  return this.defaultIndex;
               case 484260702:
                  return switch (this.states.isEmpty() ? -1194193275 : 364203441) {
                     case -1194193275 -> {
                        yield (80001835 ^ -80001834) + ((80001835 & -80001834) << 1);
                        switch (-1771193815) {
                           case -1771193815:
                           default:
                              throw null;
                        }
                     }
                     case 364203441 -> _jvm_bridge_39(this.states.getFirst());
                     default -> throw null;
                  };
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private int _native_api_25(int var1) {
      switch ((6522 * 6523 & 1) != 0 ? -709786555 : 1011007619) {
         case -709786555:
            throw null;
         case 1011007619:
            int var2 = (160231042 ^ -160231042) + ((160231042 & -160231042) << 1);

            while (true) {
               switch (var2 < this.states.size() ? -458023264 : -1251618295) {
                  case -1251618295:
                     return _jvm_bridge_42(this);
                  case -458023264:
                     switch (_jvm_bridge_40(this.states.get(var2)) == var1 ? -1010067347 : 1896635946) {
                        case -1010067347:
                           return _jvm_bridge_41(this.states.get((var2 + (45482370 ^ -45482369) + ((45482370 & -45482369) << 1)) % this.states.size()));
                        case 1896635946:
                           var2++;
                           switch (-239919166) {
                              case -239919166:
                                 continue;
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
         default:
            throw null;
      }
   }

   private SettingState _native_api_26(int var1) {
      switch ((3279 * 3280 & 1) != 0 ? 1944076840 : 1979982146) {
         case 1944076840:
            throw null;
         case 1979982146:
            Iterator var2 = this.states.iterator();

            while (true) {
               switch (var2.hasNext() ? -1138985455 : 326989183) {
                  case -1138985455:
                     SettingState var3 = (SettingState)var2.next();
                     switch (_jvm_bridge_43(var3).contains(var1) ? -1127321957 : -668137821) {
                        case -1127321957:
                           return var3;
                        case -668137821:
                           switch (1006779544) {
                              case 1006779544:
                                 continue;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  case 326989183:
                     return null;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private String _native_api_27() {
      switch ((4130 * 4131 & 1) != 0 ? -1940170267 : 938586738) {
         case -1940170267:
            throw null;
         case 938586738:
            return _jvm_bridge_44(this);
         default:
            throw null;
      }
   }

   private int _native_api_28() {
      switch ((8730 * 8731 & 1) != 0 ? -2041699778 : -1070755336) {
         case -2041699778:
            throw null;
         case -1070755336:
            return _jvm_bridge_45(this);
         default:
            throw null;
      }
   }

   private boolean _native_api_29(Object var1) {
      switch ((8261 * 8262 & 1) != 0 ? -1914305825 : 818379506) {
         case -1914305825:
            throw null;
         case 818379506:
            return _jvm_bridge_46(this, var1);
         default:
            throw null;
      }
   }

   private String _native_api_30() {
      switch ((6950 * 6951 & 1) != 0 ? 1252757919 : -1035984561) {
         case -1035984561:
            return this.key;
         case 1252757919:
            throw null;
         default:
            throw null;
      }
   }

   private SettingMode _native_api_31() {
      switch ((5773 * 5774 & 1) != 0 ? -5943296 : 1827771954) {
         case -5943296:
            throw null;
         case 1827771954:
            return this.mode;
         default:
            throw null;
      }
   }

   private List<Integer> _native_api_32() {
      switch ((9013 * 9014 & 1) != 0 ? 32472583 : -1696706228) {
         case -1696706228:
            return this.slots;
         case 32472583:
            throw null;
         default:
            throw null;
      }
   }

   private List<SettingState> _native_api_33() {
      switch ((8144 * 8145 & 1) != 0 ? -1777055129 : 1387791217) {
         case -1777055129:
            throw null;
         case 1387791217:
            return this.states;
         default:
            throw null;
      }
   }

   private String _native_api_34() {
      switch ((7087 * 7088 & 1) != 0 ? -1060264635 : 1187340213) {
         case -1060264635:
            throw null;
         case 1187340213:
            return this.binding;
         default:
            throw null;
      }
   }

   private int _native_api_35() {
      switch ((9469 * 9470 & 1) != 0 ? 315634352 : -1063901610) {
         case -1063901610:
            return this.defaultIndex;
         case 315634352:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_36() {
      switch ((6874 * 6875 & 1) != 0 ? 1634090533 : -1139021719) {
         case -1139021719:
            return this.permission;
         case 1634090533:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_37() {
      _c_ec8dbb = new String[6];
      _b_5103e3 = new byte[6][];
      _str_chunk_0();
      _sec_832890();
   }

   private static int _jvm_bridge_38(SettingState var0) {
      return var0.index();
   }

   private static int _jvm_bridge_39(SettingState var0) {
      return var0.index();
   }

   private static int _jvm_bridge_40(SettingState var0) {
      return var0.index();
   }

   private static int _jvm_bridge_41(SettingState var0) {
      return var0.index();
   }

   private static int _jvm_bridge_42(SettingDefinition var0) {
      return var0.firstIndex();
   }

   private static List _jvm_bridge_43(SettingState var0) {
      return var0.slots();
   }

   private static String _jvm_bridge_44(SettingDefinition var0) {
      return ("SettingDefinition[key=" + (var0).key() + ", mode=" + (var0).mode() + ", slots=" + (var0).slots() + ", states=" + (var0).states() + ", binding=" + (var0).binding() + ", defaultIndex=" + (var0).defaultIndex() + ", permission=" + (var0).permission() + "]");
   }

   private static int _jvm_bridge_45(SettingDefinition var0) {
      return java.util.Objects.hash((var0).key(), (var0).mode(), (var0).slots(), (var0).states(), (var0).binding(), (var0).defaultIndex(), (var0).permission());
   }

   private static boolean _jvm_bridge_46(SettingDefinition var0, Object var1) {
      return ((var1) instanceof SettingDefinition _o && java.util.Objects.equals((var0).key(), _o.key()) && java.util.Objects.equals((var0).mode(), _o.mode()) && java.util.Objects.equals((var0).slots(), _o.slots()) && java.util.Objects.equals((var0).states(), _o.states()) && java.util.Objects.equals((var0).binding(), _o.binding()) && java.util.Objects.equals((var0).defaultIndex(), _o.defaultIndex()) && java.util.Objects.equals((var0).permission(), _o.permission()));
   }
}
