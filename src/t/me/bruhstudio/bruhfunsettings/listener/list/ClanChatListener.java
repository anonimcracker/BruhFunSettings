package t.me.bruhstudio.bruhfunsettings.listener.list;

import io.papermc.paper.event.player.AsyncChatEvent;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.UUID;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.PluginCommand;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.plugin.java.JavaPlugin;
import t.me.bruhstudio.bruhfunsettings.api.SettingsScope;
import t.me.bruhstudio.bruhfunsettings.setting.SettingsKeeper;
import t.me.bruhstudio.bruhfunsettings.storage.SettingsStore;

public final class ClanChatListener implements Listener {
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
   private final JavaPlugin plugin;
   private final ClanChannel channel;
   private final SettingsStore store;
   private static String[] _c_7d2e58;
   private static byte[][] _b_138c4f;

   public ClanChatListener(JavaPlugin var1, SettingsKeeper var2, SettingsStore var3, SettingsScope var4) {
      this.plugin = var1;
      this.store = var3;
      this.channel = new ClanChannel(var2, var4);
   }

   @EventHandler(
      priority = EventPriority.LOW,
      ignoreCancelled = true
   )
   public void command(PlayerCommandPreprocessEvent var1) {
      this._native_api_11(var1);
   }

   @EventHandler(
      priority = EventPriority.LOWEST,
      ignoreCancelled = true
   )
   public void chat(AsyncChatEvent var1) {
      this._native_api_12(var1);
   }

   private static Runnable _lambda_bridge_4(AsyncChatEvent var0, String var1) {
      switch ((8645 * 8646 & 1) != 0 ? -1290246942 : -1883023733) {
         case -1883023733:
            return _jvm_bridge_14(var0, var1);
         case -1290246942:
            throw null;
         default:
            throw null;
      }
   }

   private static void _sec_91f3a3() {
   }

   static {
      _native_clinit_15();
   }

   private static String _str_1b5ade(int var0, int var1) {
      String var2 = _c_7d2e58[var0];
      switch (var2 != null ? -1116593303 : 2098888114) {
         case -1116593303:
            return var2;
         case 2098888114:
            byte[] var3 = _b_138c4f[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -6,
               92,
               18,
               -10,
               0,
               61,
               106,
               9,
               -24,
               -15,
               -87,
               -14,
               57,
               45,
               -47,
               -121,
               -39,
               -82,
               -11,
               -92,
               -70,
               -28,
               -91,
               52,
               -126,
               -103,
               -123,
               -44,
               82,
               -24,
               -113,
               127
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1916711688 : -779900120) {
                  case -779900120:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_7d2e58[var0] = var7;
                     return var7;
                  case 1916711688:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (250722636) {
                        case 250722636:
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
      _b_138c4f[0] = new byte[]{-41, -70, -28, -81, 110, -50, -105, 92, -118, 76, 82, -86, 78, -38};
      _b_138c4f[1] = new byte[]{-35, 82, -63, 61, 63, 55, -19, -62, -49, -22, 107, 55, 2, 43, 2, 92, -80, -89, 51, 111, -97, -2, 112, -13};
      _b_138c4f[2] = new byte[]{90, -110, -97, -125, -29, -31, -15, 126, 21};
      _b_138c4f[3] = new byte[]{107, -74, 78, 117, -34, -38, 53};
      _b_138c4f[4] = new byte[]{-108, -8, 61, -45, 122};
      _b_138c4f[5] = new byte[]{-85, -114, -29, -75, 81, -18};
   }

   private void _native_api_11(PlayerCommandPreprocessEvent var1) {
      switch ((2398 * 2399 & 1) != 0 ? -481714123 : -534001500) {
         case -534001500:
            String[] var2 = var1.getMessage()
               .substring((162786554 ^ -162786553) + ((162786554 & -162786553) << 1))
               .split(new String(new char[]{(char)('ꁵ' ^ 'ꀩ'), (char)('萻' ^ '葈'), (char)(28088 ^ 28051)}), -214525500 + 214525502);
            Command var4 = Bukkit.getCommandMap().getCommand(var2[-223328365 + 223328365].toLowerCase(Locale.ROOT));
            switch (var4 instanceof PluginCommand ? -1387360692 : 1652552767) {
               case -1387360692:
                  PluginCommand var3 = (PluginCommand)var4;
                  switch (var3.getPlugin()
                        .getName()
                        .equals(
                           new String(
                              new char[]{
                                 (char)(8375 ^ 8437),
                                 (char)(26666 ^ 26712),
                                 (char)(16669 ^ 16744),
                                 (char)(23247 ^ 23207),
                                 (char)('컄' ^ '캂'),
                                 (char)('덮' ^ '댛'),
                                 (char)('胤' ^ '肊'),
                                 (char)(32713 ^ 32650),
                                 (char)('뭘' ^ '무'),
                                 (char)(31534 ^ 31567),
                                 (char)(31880 ^ 31974)
                              }
                           )
                        )
                     ? 161184323
                     : 1151597148) {
                     case 161184323:
                        switch (var3.getName()
                              .equalsIgnoreCase(
                                 new String(
                                    new char[]{
                                       (char)('肽' ^ '胞'),
                                       (char)('\uebd6' ^ '\uebba'),
                                       (char)('觨' ^ '覉'),
                                       (char)('\ue743' ^ '\ue72d'),
                                       (char)(8714 ^ 8743),
                                       (char)(13130 ^ 13097),
                                       (char)('\ue832' ^ '\ue85a'),
                                       (char)(15854 ^ 15759),
                                       (char)(4760 ^ 4844)
                                    }
                                 )
                              )
                           ? 1079514221
                           : -70798902) {
                           case -70798902:
                              break;
                           case 1079514221:
                              var1.setCancelled(((180609302 ^ 180609303) != 0));
                              switch (var3.testPermission(var1.getPlayer()) ? 2000699096 : -1447916858) {
                                 case -1447916858:
                                    return;
                                 case 2000699096:
                                    _jvm_bridge_16(this.channel, var1.getPlayer(), switch (var2.length < -237423069 + 237423071 ? 1344472583 : -1691519579) {
                                       case -1691519579 -> var2[(58292301 ^ -58292300) + ((58292301 & -58292300) << 1)];
                                       case 1344472583 -> {
                                          yield "";
                                          switch (1323323000) {
                                             case 1323323000:
                                             default:
                                                throw null;
                                          }
                                       }
                                       default -> throw null;
                                    });
                                    return;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 1151597148:
                        break;
                     default:
                        throw null;
                  }
               case 1652552767:
                  return;
               default:
                  throw null;
            }
         case -481714123:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_12(AsyncChatEvent var1) {
      switch ((3545 * 3546 & 1) != 0 ? 321509720 : -628244043) {
         case -628244043:
            String var2 = _jvm_bridge_17().serialize(var1.message());
            boolean var3 = var2.startsWith(new String(new char[]{(char)('작' ^ '잭'), (char)(6165 ^ 6196), (char)(30054 ^ 30040)}));
            switch (!var3 ? 509971515 : -2025775078) {
               case 509971515:
                  switch (var2.startsWith(new String(new char[]{(char)('꺊' ^ '꺫')})) ? 774252193 : -1676215745) {
                     case -1676215745:
                        return;
                     case 774252193:
                        break;
                     default:
                        throw null;
                  }
               case -2025775078:
                  switch (!var3 ? -1506332470 : 1176591744) {
                     case -1506332470:
                        switch (Integer.valueOf(-91943242 + 91943243)
                              .equals(
                                 _jvm_bridge_18(
                                    this.store,
                                    var1.getPlayer().getUniqueId(),
                                    new String(
                                       new char[]{
                                          (char)(7882 ^ 7849),
                                          (char)('ꚷ' ^ 'ꛛ'),
                                          (char)('麔' ^ '黵'),
                                          (char)('광' ^ '굿'),
                                          (char)(27554 ^ 27645),
                                          (char)(18647 ^ 18612),
                                          (char)('鶟' ^ '鷷'),
                                          (char)('\ue67f' ^ '\ue61e'),
                                          (char)(27279 ^ 27387)
                                       }
                                    )
                                 )
                              )
                           ? -844092787
                           : -19996051) {
                           case -844092787:
                              break;
                           case -19996051:
                              return;
                           default:
                              throw null;
                        }
                     case 1176591744:
                        var1.setCancelled(((-19673831 + 19673832) != 0));

                        String var4 = var2.substring(switch (var3 ? -630269196 : 2127273960) {
                           case -630269196 -> {
                              yield 1481814395 ^ 1481814392;
                              switch (1873675923) {
                                 case 1873675923:
                                 default:
                                    throw null;
                              }
                           }
                           case 2127273960 -> -1163794276 ^ -1163794275;
                           default -> throw null;
                        }).stripLeading();
                        Bukkit.getScheduler().runTask(this.plugin, _jvm_bridge_19(var1, var4));
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 321509720:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_13(AsyncChatEvent var0, String var1) {
      switch ((1835 * 1836 & 1) != 0 ? 1740675127 : 485485676) {
         case 485485676:
            switch (var0.getPlayer().isOnline() ? 401356133 : -438094318) {
               case 401356133:
                  PlayerCommandPreprocessEvent var2 = new PlayerCommandPreprocessEvent(
                     var0.getPlayer(), new String(new char[]{(char)('팺' ^ '팕'), (char)(21687 ^ 21716), (char)('묀' ^ '뭣'), (char)('藻' ^ '藛')}) + var1
                  );
                  Bukkit.getPluginManager().callEvent(var2);
                  switch (!var2.isCancelled() ? -1016513240 : -62117118) {
                     case -1016513240:
                        Bukkit.dispatchCommand(var0.getPlayer(), var2.getMessage().substring(-90910463 + 90910464));
                     case -62117118:
                        break;
                     default:
                        throw null;
                  }
               case -438094318:
                  return;
               default:
                  throw null;
            }
         case 1740675127:
            throw null;
         default:
            throw null;
      }
   }

   private static Runnable _jvm_bridge_14(AsyncChatEvent var0, String var1) {
      return () -> _native_api_13(var0, var1);
   }

   private static void _native_clinit_15() {
      _c_7d2e58 = new String[6];
      _b_138c4f = new byte[6][];
      _str_chunk_0();
      _sec_91f3a3();
   }

   private static void _jvm_bridge_16(ClanChannel var0, Player var1, String var2) {
      var0.send(var1, var2);
   }

   private static PlainTextComponentSerializer _jvm_bridge_17() {
      return PlainTextComponentSerializer.plainText();
   }

   private static Integer _jvm_bridge_18(SettingsStore var0, UUID var1, String var2) {
      return var0.value(var1, var2);
   }

   private static Runnable _jvm_bridge_19(AsyncChatEvent var0, String var1) {
      return _lambda_bridge_4(var0, var1);
   }
}
