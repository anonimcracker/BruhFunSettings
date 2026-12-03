package t.me.bruhstudio.bruhfunsettings.config.list;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.bukkit.plugin.java.JavaPlugin;
import t.me.bruhstudio.bruhfunsettings.config.helper.ConfigException;
import t.me.bruhstudio.bruhfunsettings.config.helper.Values;
import t.me.bruhstudio.bruhfunsettings.config.helper.Yaml;
import t.me.bruhstudio.bruhfunsettings.model.ChatChannel;
import t.me.bruhstudio.bruhfunsettings.model.ChatSpec;
import t.me.bruhstudio.bruhfunsettings.model.ChattyNodes;
import t.me.bruhstudio.bruhfunsettings.model.ScopeNodes;
import t.me.bruhstudio.bruhfunsettings.model.WarmupSpec;
import t.me.bruhstudio.bruhfunsettings.util.PlaceholderUtil;

public final class Settings {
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
   private static final String CHAT_COMMANDS = "themedChat.commands";
   private String menu;
   private String permissionCommand;
   private long permissionWindowSeconds;
   private ScopeNodes scopeNodes;
   private ChattyNodes chattyNodes;
   private ChatSpec chat;
   private WarmupSpec warmup;
   private static String[] _c_e40788;
   private static byte[][] _b_8a405f;

   public void load(JavaPlugin var1) {
      this._native_api_16(var1);
   }

   public String permissionCommand(String var1, String var2, boolean var3) {
      return this._native_api_17(var1, var2, var3);
   }

   private ChatSpec chat(Values var1) {
      return this._native_api_18(var1);
   }

   public String menu() {
      return this._native_api_19();
   }

   public String permissionCommand() {
      return this._native_api_20();
   }

   public long permissionWindowSeconds() {
      return this._native_api_21();
   }

   public ScopeNodes scopeNodes() {
      return this._native_api_22();
   }

   public ChattyNodes chattyNodes() {
      return this._native_api_23();
   }

   public ChatSpec chat() {
      return this._native_api_24();
   }

   public WarmupSpec warmup() {
      return this._native_api_25();
   }

   private static void _sec_7caadb() {
   }

   static {
      _native_clinit_26();
   }

   private static String _str_147a7c(int var0, int var1) {
      String var2 = _c_e40788[var0];
      switch (var2 != null ? 1295876391 : -1844832018) {
         case -1844832018:
            byte[] var3 = _b_8a405f[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -72,
               9,
               -115,
               91,
               101,
               73,
               -28,
               -70,
               86,
               -92,
               117,
               67,
               40,
               -43,
               -56,
               -50,
               80,
               47,
               -91,
               -77,
               40,
               74,
               111,
               -30,
               -54,
               -115,
               -20,
               -90,
               -33,
               -95,
               -29,
               -75
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 75625671 : -1716079397) {
                  case -1716079397:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_e40788[var0] = var7;
                     return var7;
                  case 75625671:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1284252865) {
                        case 1284252865:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 1295876391:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_8a405f[0] = new byte[]{32, -34, -82, 11, -57, -107, -44, -19, -77, 111, 79, 11};
      _b_8a405f[1] = new byte[]{-4, 51, -127, -108};
      _b_8a405f[2] = new byte[]{-79, -119, -57, 46, 117, -33, -81, -53, 64, 47, 14, 52, 60, 93, -111, -72, 77};
      _b_8a405f[3] = new byte[]{1, 112, 14, -56, -59, 38, 102, 45, -16, -42, -45, -44, -113, -83, 86, 71};
      _b_8a405f[4] = new byte[]{12, 51, 104, 99, -38, 116, 8, -107, -82, -108, -110, 126, -112, -43, 32, -3, -10, 25, 0, -126, -115, 126};
      _b_8a405f[5] = new byte[]{71, -125, -96, 12, -111, -60, -64, -6, -27, 36, 90, 17, -37, 101, -24, -110, -67, -87, -56, -12, -59};
      _b_8a405f[6] = new byte[]{35, -35, -7, -82, -11, -102, -103, 88, -127, 122, 3, -77, -65, 59, -79, 48, -39, -9, -111, 82, -80, -114};
      _b_8a405f[7] = new byte[]{-115, 37, 48, 72, 91, 98, 80, -66, 47, -126, -50, 85, 11, -28, 98, -105, 100, 5, 26, -85, 13, 124};
      _b_8a405f[8] = new byte[]{76, 49, 14, -22, -102, 118, 110, 28, -18, -106, -16, -9, -54, -16, 92, 53, -94, 27, 43, 9, -52, 122, -10, 94, 51, -78, 114};
      _b_8a405f[9] = new byte[]{51, -51, 89, -99, -20, -100, 108, 116, -60, 96, -79, -124, -79, 20};
      _b_8a405f[10] = new byte[]{103, -63, -125, 60, -72, -112, -74, -44, -101, 97, 104, 48};
      _b_8a405f[11] = new byte[]{13, -44, -54, -34, -46, -123, -1, 34, -26, 119, 52, -60, -119, 6, -111, 106, -5, -15};
      _b_8a405f[12] = new byte[]{59, 102, 47, 120, -28, 55, 26, -105, -50, -53, -42, 126, -71, -88};
      _b_8a405f[13] = new byte[]{-25, 11, -70, -90, -103, 74, -19, 71, -85};
      _b_8a405f[14] = new byte[]{-19, 118, -73, -75, 33, 58, -8, 81, 22, -57, 4, -93, 102, -83, -5, 41, 30, 79, -108, 30, 121, 40, 82, 13, -126, -7};
   }

   private static void _str_chunk_1() {
      _b_8a405f[15] = new byte[]{127, 79, -1, 87, -77, 3, -80, -77, -124, -2, 76, 65, -12, -108, -77, -53, -116, 118, -36, -4, -1, 11, 22, -30, 13, -58};
      _b_8a405f[16] = new byte[]{
         104, -104, -55, -15, -92, -44, -122, 21, -109, 41, 122, -12, -23, 94, -124, 96, -121, -91, -19, 27, -30, -64, 96, 85, 27, 22, -95, 8, 8, 48
      };
      _b_8a405f[17] = new byte[]{
         -86, -58, 18, -109, 102, -118, 93, 119, 81, 119, -95, -106, 43, 0, 95, 2, 69, -5, 54, 121, 32, -98, -69, 35, -61, 68, 119, 119, -36
      };
      _b_8a405f[18] = new byte[]{
         2, 125, 89, 13, -50, 49, 22, -23, -7, -52, -22, 8, -125, -69, 20, -100, -19, 64, 125, -25, -120, 37, -16, -67, 107, -1, 60, -23, 116, -17, 55, -17, 18
      };
      _b_8a405f[19] = new byte[]{-80, -46, -93, -92, 46, -121, -63, 73, 17, 36, 86, -67, 122, 31};
      _b_8a405f[20] = new byte[]{31, -96, -6, 74, -38, -28, -57, -85, -15, 24, 19, 92, -109, 116, -65, -49, -71, -127, -57, -94, -115, -9, 30, -1};
      _b_8a405f[21] = new byte[]{89, 66, 37, -16, -57, 16, 90, 19, -22};
      _b_8a405f[22] = new byte[]{45, 68, 122, -126, -65, 9, 16};
      _b_8a405f[23] = new byte[]{-124, -24, 67, 40, 77};
      _b_8a405f[24] = new byte[]{-118, 70, -97, -62, 87, 7};
   }

   private void _native_api_16(JavaPlugin var1) {
      switch ((5239 * 5240 & 1) != 0 ? 696394962 : -1511713741) {
         case -1511713741:
            Values var2 = _jvm_bridge_28(_jvm_bridge_27(new Yaml(var1, _str_147a7c(0, 609727179))));
            this.menu = _jvm_bridge_29(var2, _str_147a7c(1, -1167958231)).toLowerCase(Locale.ROOT);
            this.permissionCommand = _jvm_bridge_30(var2, _str_147a7c(2, 406381945));
            this.permissionWindowSeconds = _jvm_bridge_31(var2, _str_147a7c(3, -17752887));
            this.scopeNodes = new ScopeNodes(
               _jvm_bridge_32(var2, _str_147a7c(4, 1552634838)),
               _jvm_bridge_33(var2, _str_147a7c(5, 860087197)),
               _jvm_bridge_34(var2, _str_147a7c(6, -1860518407))
            );
            this.chattyNodes = new ChattyNodes(_jvm_bridge_35(var2, _str_147a7c(7, 2010334551)), _jvm_bridge_36(var2, _str_147a7c(8, -705867370)));
            this.chat = _jvm_bridge_37(this, var2);
            this.warmup = new WarmupSpec(
               _jvm_bridge_38(var2, _str_147a7c(9, -1415141892)),
               _jvm_bridge_39(var2, _str_147a7c(10, 175942056)),
               _jvm_bridge_40(var2, _str_147a7c(11, -399131454)),
               _jvm_bridge_41(var2, _str_147a7c(12, 1322258164))
            );
            return;
         case 696394962:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_17(String var1, String var2, boolean var3) {
      switch ((3236 * 3237 & 1) != 0 ? 2138926062 : -463009898) {
         case -463009898:
            return _jvm_bridge_42(
               this.permissionCommand,
               Map.of(
                  new String(
                     new char[]{
                        (char)('쏤' ^ '쎔'), (char)(13008 ^ 12988), (char)('\ue48d' ^ '\ue4ec'), (char)(14725 ^ 14844), (char)('鱵' ^ '鰐'), (char)('ꆋ' ^ 'ꇹ')
                     }
                  ),
                  var1,
                  new String(new char[]{(char)(9731 ^ 9837), (char)('쳴' ^ '첛'), (char)('솧' ^ '쇃'), (char)(20963 ^ 20870)}),
                  var2,
                  new String(new char[]{(char)('袠' ^ '裖'), (char)(16259 ^ 16354), (char)(11604 ^ 11576), (char)(29332 ^ 29409), (char)(7136 ^ 7045)}),
                  String.valueOf(var3)
               )
            );
         case 2138926062:
            throw null;
         default:
            throw null;
      }
   }

   private ChatSpec _native_api_18(Values var1) {
      switch ((8390 * 8391 & 1) != 0 ? -1387614874 : 2014319805) {
         case -1387614874:
            throw null;
         case 2014319805:
            Values var2 = _jvm_bridge_43(
               var1,
               new String(
                  new char[]{
                     (char)('삓' ^ '샧'),
                     (char)('밞' ^ '뱶'),
                     (char)(8380 ^ 8409),
                     (char)(30357 ^ 30456),
                     (char)('끞' ^ '뀻'),
                     (char)(27201 ^ 27173),
                     (char)('邉' ^ '郊'),
                     (char)(10968 ^ 10928),
                     (char)('\ue915' ^ '\ue974'),
                     (char)('눽' ^ '뉉'),
                     (char)(10229 ^ 10203),
                     (char)('\ue087' ^ '\ue0e4'),
                     (char)(19539 ^ 19516),
                     (char)('쩢' ^ '쨏'),
                     (char)(28835 ^ 28878),
                     (char)(19688 ^ 19593),
                     (char)('찉' ^ '챧'),
                     (char)('퉸' ^ '툜'),
                     (char)(31960 ^ 31915)
                  }
               )
            );
            EnumMap var3 = new EnumMap<>(ChatChannel.class);
            ChatChannel[] var4 = _jvm_bridge_44();
            int var5 = var4.length;
            int var6 = (79946963 ^ -79946963) + ((79946963 & -79946963) << 1);

            label53:
            while (true) {
               switch (var6 < var5 ? -1966544587 : -1121275937) {
                  case -1966544587:
                     ChatChannel var7 = var4[var6];
                     ArrayList var8 = new ArrayList();
                     Iterator var9 = _jvm_bridge_46(var2, _jvm_bridge_45(var7)).iterator();

                     while (true) {
                        switch (var9.hasNext() ? 159274158 : -365906620) {
                           case -365906620:
                              switch (var8.isEmpty() ? 879617015 : 224632206) {
                                 case 224632206:
                                    var3.put(var7, List.copyOf(var8));
                                    var6++;
                                    switch (-1197638591) {
                                       case -1197638591:
                                          continue label53;
                                       default:
                                          throw null;
                                    }
                                 case 879617015:
                                    String var11 = _jvm_bridge_47(var7);
                                    throw new ConfigException(
                                       new String(
                                             new char[]{
                                                (char)('艋' ^ '舿'),
                                                (char)(28147 ^ 28059),
                                                (char)('雽' ^ '隘'),
                                                (char)('臣' ^ '膎'),
                                                (char)('\ue22d' ^ '\ue248'),
                                                (char)(25624 ^ 25724),
                                                (char)('푟' ^ '퐜'),
                                                (char)('\udb3a' ^ '\udb52'),
                                                (char)(28144 ^ 28049),
                                                (char)('ꁑ' ^ 'ꀥ'),
                                                (char)(32353 ^ 32335),
                                                (char)('鱅' ^ '鰦'),
                                                (char)(24953 ^ 24854),
                                                (char)('髧' ^ '骊'),
                                                (char)('뤢' ^ '륏'),
                                                (char)('Ꟑ' ^ 'Ʇ'),
                                                (char)(11363 ^ 11277),
                                                (char)(8921 ^ 8893),
                                                (char)(17178 ^ 17257),
                                                (char)('ꐄ' ^ 'ꐪ')
                                             }
                                          )
                                          + var11
                                          + _str_147a7c(13, 747164287)
                                    );
                                 default:
                                    throw null;
                              }
                           case 159274158:
                              String var10 = (String)var9.next();
                              var8.add(var10.trim().toLowerCase(Locale.ROOT));
                              switch (-3660196) {
                                 case -3660196:
                                    continue;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     }
                  case -1121275937:
                     return new ChatSpec(
                        _jvm_bridge_48(var1, _str_147a7c(14, -2090920159)),
                        _jvm_bridge_49(var1, _str_147a7c(15, 1628909235)),
                        _jvm_bridge_50(var1, _str_147a7c(16, -954074716)),
                        _jvm_bridge_51(var1, _str_147a7c(17, -1510299802)),
                        _jvm_bridge_52(var1, _str_147a7c(18, 1001462990)),
                        Map.copyOf(var3)
                     );
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private String _native_api_19() {
      switch ((6975 * 6976 & 1) != 0 ? 647069836 : -124070758) {
         case -124070758:
            return this.menu;
         case 647069836:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_20() {
      switch ((5538 * 5539 & 1) != 0 ? -1838667689 : 754087023) {
         case -1838667689:
            throw null;
         case 754087023:
            return this.permissionCommand;
         default:
            throw null;
      }
   }

   private long _native_api_21() {
      switch ((4835 * 4836 & 1) != 0 ? -755385170 : 769301533) {
         case -755385170:
            throw null;
         case 769301533:
            return this.permissionWindowSeconds;
         default:
            throw null;
      }
   }

   private ScopeNodes _native_api_22() {
      switch ((6281 * 6282 & 1) != 0 ? 1165750709 : 100123891) {
         case 100123891:
            return this.scopeNodes;
         case 1165750709:
            throw null;
         default:
            throw null;
      }
   }

   private ChattyNodes _native_api_23() {
      switch ((8554 * 8555 & 1) != 0 ? -390381596 : -1616999435) {
         case -1616999435:
            return this.chattyNodes;
         case -390381596:
            throw null;
         default:
            throw null;
      }
   }

   private ChatSpec _native_api_24() {
      switch ((9426 * 9427 & 1) != 0 ? -975284254 : 101590500) {
         case -975284254:
            throw null;
         case 101590500:
            return this.chat;
         default:
            throw null;
      }
   }

   private WarmupSpec _native_api_25() {
      switch ((8892 * 8893 & 1) != 0 ? 952226827 : 1423854879) {
         case 952226827:
            throw null;
         case 1423854879:
            return this.warmup;
         default:
            throw null;
      }
   }

   private static void _native_clinit_26() {
      _c_e40788 = new String[25];
      _b_8a405f = new byte[25][];
      _str_chunk_0();
      _str_chunk_1();
      _sec_7caadb();
   }

   private static Yaml _jvm_bridge_27(Yaml var0) {
      return var0.load();
   }

   private static Values _jvm_bridge_28(Yaml var0) {
      return var0.values();
   }

   private static String _jvm_bridge_29(Values var0, String var1) {
      return var0.required(var1);
   }

   private static String _jvm_bridge_30(Values var0, String var1) {
      return var0.required(var1);
   }

   private static long _jvm_bridge_31(Values var0, String var1) {
      return var0.durationSeconds(var1);
   }

   private static String _jvm_bridge_32(Values var0, String var1) {
      return var0.required(var1);
   }

   private static String _jvm_bridge_33(Values var0, String var1) {
      return var0.required(var1);
   }

   private static String _jvm_bridge_34(Values var0, String var1) {
      return var0.required(var1);
   }

   private static String _jvm_bridge_35(Values var0, String var1) {
      return var0.required(var1);
   }

   private static String _jvm_bridge_36(Values var0, String var1) {
      return var0.required(var1);
   }

   private static ChatSpec _jvm_bridge_37(Settings var0, Values var1) {
      return var0.chat(var1);
   }

   private static boolean _jvm_bridge_38(Values var0, String var1) {
      return var0.flag(var1);
   }

   private static long _jvm_bridge_39(Values var0, String var1) {
      return var0.ticks(var1);
   }

   private static List _jvm_bridge_40(Values var0, String var1) {
      return var0.strings(var1);
   }

   private static List _jvm_bridge_41(Values var0, String var1) {
      return var0.strings(var1);
   }

   private static String _jvm_bridge_42(String var0, Map var1) {
      return PlaceholderUtil.apply(var0, var1);
   }

   private static Values _jvm_bridge_43(Values var0, String var1) {
      return var0.section(var1);
   }

   private static ChatChannel[] _jvm_bridge_44() {
      return ChatChannel.values();
   }

   private static String _jvm_bridge_45(ChatChannel var0) {
      return var0.key();
   }

   private static List _jvm_bridge_46(Values var0, String var1) {
      return var0.strings(var1);
   }

   private static String _jvm_bridge_47(ChatChannel var0) {
      return var0.key();
   }

   private static long _jvm_bridge_48(Values var0, String var1) {
      return var0.durationSeconds(var1);
   }

   private static long _jvm_bridge_49(Values var0, String var1) {
      return var0.durationSeconds(var1);
   }

   private static String _jvm_bridge_50(Values var0, String var1) {
      return var0.required(var1);
   }

   private static String _jvm_bridge_51(Values var0, String var1) {
      return var0.required(var1);
   }

   private static String _jvm_bridge_52(Values var0, String var1) {
      return var0.required(var1);
   }
}
