package t.me.bruhstudio.bruhfunsettings.listener.list;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import t.me.bruhstudio.bruhfunsettings.config.list.Messages;
import t.me.bruhstudio.bruhfunsettings.model.ChatChannel;

final class ChatCooldowns {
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
   private final Map<UUID, long[]> cooldowns = new HashMap<>();
   private final Messages messages;
   private static String[] _c_17a5f2;
   private static byte[][] _b_9fe7ed;

   ChatCooldowns(Messages var1) {
      this.messages = var1;
   }

   void unload(UUID var1) {
      this._native_api_13(var1);
   }

   void clear() {
      this._native_api_14();
   }

   boolean ready(Player var1, ChatChannel var2, long var3) {
      return this._native_api_15(var1, var2, var3);
   }

   void mark(Player var1, ChatChannel var2, long var3) {
      this._native_api_16(var1, var2, var3);
   }

   private static Function _lambda_bridge_6() {
      return _jvm_bridge_18();
   }

   private static void _sec_7b591e() {
   }

   static {
      _native_clinit_19();
   }

   private static String _str_da2b5c(int var0, int var1) {
      String var2 = _c_17a5f2[var0];
      switch (var2 != null ? 2057077043 : 272334240) {
         case 272334240:
            byte[] var3 = _b_9fe7ed[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               53,
               50,
               32,
               39,
               43,
               -37,
               -73,
               -83,
               25,
               -63,
               -109,
               -101,
               -53,
               -114,
               26,
               -97,
               -15,
               100,
               -84,
               -89,
               -119,
               -109,
               3,
               89,
               18,
               -50,
               -114,
               110,
               -120,
               -99,
               97,
               65
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 459308489 : 1108879270) {
                  case 459308489:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1562373181) {
                        case 1562373181:
                           continue;
                        default:
                           throw null;
                     }
                  case 1108879270:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_17a5f2[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 2057077043:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_9fe7ed[0] = new byte[]{13, -95, 14, 82, 80, 93, -110, -44, 110, 9, -80, -17, -87, 12};
      _b_9fe7ed[1] = new byte[]{-94, 30, 43, -64, -92, -13, -24, 74, -114, -8, -119, 114, 64, -86, 17, 104, 40, 79, -78, 64, 28, -85, 14, -78};
      _b_9fe7ed[2] = new byte[]{-62, 115, 117, 126, -97, -120, -12, -10, -77};
      _b_9fe7ed[3] = new byte[]{-40, -115, -85, -120, -119, 105, 63};
      _b_9fe7ed[4] = new byte[]{104, 66, -41, 46, 98};
      _b_9fe7ed[5] = new byte[]{-120, 59, 9, 72, -106, -45};
   }

   private void _native_api_13(UUID var1) {
      switch ((8958 * 8959 & 1) != 0 ? 88786339 : 548330908) {
         case 88786339:
            throw null;
         case 548330908:
            this.cooldowns.remove(var1);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_14() {
      switch ((7962 * 7963 & 1) != 0 ? 83258870 : 889588871) {
         case 83258870:
            throw null;
         case 889588871:
            this.cooldowns.clear();
            return;
         default:
            throw null;
      }
   }

   private boolean _native_api_15(Player var1, ChatChannel var2, long var3) {
      switch ((8705 * 8706 & 1) != 0 ? -1345072028 : 437713281) {
         case -1345072028:
            throw null;
         case 437713281:
            long[] var5 = this.cooldowns.get(var1.getUniqueId());
            switch (var5 == null ? 1160725703 : -325762229) {
               case -325762229:
                  long var6 = var5[_jvm_bridge_20(var2)] - System.nanoTime();
                  switch (var6 <= 0L ? -518331971 : 1177121095) {
                     case -518331971:
                        return ((972228514 ^ 972228515) != 0);
                     case 1177121095:
                        long var8 = TimeUnit.NANOSECONDS.toSeconds(var6 + TimeUnit.SECONDS.toNanos(1L) - 1L);
                        _jvm_bridge_21(
                           this.messages,
                           var1,
                           new String(
                              new char[]{
                                 (char)('\udd3b' ^ '\udd58'),
                                 (char)(18856 ^ 18880),
                                 (char)(19355 ^ 19450),
                                 (char)('菟' ^ '莫'),
                                 (char)('謍' ^ '謣'),
                                 (char)(9888 ^ 9923),
                                 (char)('쿱' ^ '쾞'),
                                 (char)(32327 ^ 32296),
                                 (char)('ꍋ' ^ 'ꌧ'),
                                 (char)(5836 ^ 5800),
                                 (char)('짺' ^ '즕'),
                                 (char)('훬' ^ '횛'),
                                 (char)(7244 ^ 7202)
                              }
                           ),
                           Map.of(
                              new String(
                                 new char[]{
                                    (char)(15475 ^ 15360),
                                    (char)('뼱' ^ '뽔'),
                                    (char)(6660 ^ 6759),
                                    (char)(32008 ^ 32103),
                                    (char)('슆' ^ '싨'),
                                    (char)(25976 ^ 25884),
                                    (char)('꧈' ^ 'ꦻ')
                                 }
                              ),
                              Long.toString(var8)
                           )
                        );
                        return ((-64133458 + 64133458) != 0);
                     default:
                        throw null;
                  }
               case 1160725703:
                  return (((102503001 ^ -102503000) + ((102503001 & -102503000) << 1)) != 0);
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_16(Player var1, ChatChannel var2, long var3) {
      switch ((9417 * 9418 & 1) != 0 ? 2053417482 : -850356699) {
         case -850356699:
            long[] var5 = this.cooldowns.computeIfAbsent(var1.getUniqueId(), _jvm_bridge_22());
            var5[_jvm_bridge_23(var2)] = System.nanoTime() + var3;
            return;
         case 2053417482:
            throw null;
         default:
            throw null;
      }
   }

   private static long[] _native_api_17(UUID var0) {
      switch ((9180 * 9181 & 1) != 0 ? 1586627651 : 71570822) {
         case 71570822:
            return new long[_jvm_bridge_24().length];
         case 1586627651:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_18() {
      return var0 -> _native_api_17(var0);
   }

   private static void _native_clinit_19() {
      _c_17a5f2 = new String[6];
      _b_9fe7ed = new byte[6][];
      _str_chunk_0();
      _sec_7b591e();
   }

   private static int _jvm_bridge_20(ChatChannel var0) {
      return var0.ordinal();
   }

   private static void _jvm_bridge_21(Messages var0, CommandSender var1, String var2, Map var3) {
      var0.send(var1, var2, var3);
   }

   private static Function _jvm_bridge_22() {
      return _lambda_bridge_6();
   }

   private static int _jvm_bridge_23(ChatChannel var0) {
      return var0.ordinal();
   }

   private static ChatChannel[] _jvm_bridge_24() {
      return ChatChannel.values();
   }
}
