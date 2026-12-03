package t.me.bruhstudio.bruhfunsettings.hook.list;

import com.earth2me.essentials.Essentials;
import com.earth2me.essentials.User;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.HashSet;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.logging.Logger;
import litebans.api.Database;
import me.clip.placeholderapi.PlaceholderAPI;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;
import t.me.bruhstudio.bruhfunsettings.model.ChatSpec;
import t.me.bruhstudio.bruhfunsettings.storage.SqlFiles;
import t.me.bruhstudio.bruhfunsettings.storage.SqlYamlConfiguration;
import t.me.bruhstudio.bruhfunsettings.util.TextUtil;

public final class MuteGuard implements Listener {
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
   private final Set<String> commands = new HashSet<>();
   private final Set<UUID> pending = new HashSet<>();
   private final Set<UUID> replaying = new HashSet<>();
   private final String mutedMessage;
   private final String failureMessage;
   private final boolean enabled;
   private volatile long lastError;
   private static String[] _c_322430;
   private static byte[][] _b_52ebd;

   public MuteGuard(JavaPlugin var1, ChatSpec var2) {
      this.plugin = var1;
      File var3 = new File(
         var1.getDataFolder(),
         new String(
            new char[]{
               (char)(20786 ^ 20863),
               (char)('켂' ^ '콷'),
               (char)(32737 ^ 32661),
               (char)(24600 ^ 24701),
               (char)('럟' ^ '래'),
               (char)('\ue519' ^ '\ue56c'),
               (char)('鱨' ^ '鰉'),
               (char)('ꥈ' ^ 'ꤺ'),
               (char)('\ue535' ^ '\ue551'),
               (char)(24973 ^ 24995),
               (char)(5182 ^ 5191),
               (char)('\uecdf' ^ '\uecb2'),
               (char)(30771 ^ 30815)
            }
         )
      );
      if (!SqlFiles.isFile(var3)) {
         var1.saveResource(
            new String(
               new char[]{
                  (char)('\ua7eb' ^ 'Ꞧ'),
                  (char)(29229 ^ 29272),
                  (char)(24006 ^ 23986),
                  (char)('압' ^ '씰'),
                  (char)('鋉' ^ '銎'),
                  (char)('죛' ^ '좮'),
                  (char)(21400 ^ 21497),
                  (char)('횚' ^ '훨'),
                  (char)(8509 ^ 8537),
                  (char)('떪' ^ '떄'),
                  (char)('꾌' ^ '꿵'),
                  (char)(27329 ^ 27308),
                  (char)('醸' ^ '釔')
               }
            ),
            false
         );
      }

      YamlConfiguration var4 = SqlYamlConfiguration.loadConfiguration(var3);
      this.enabled = var4.getBoolean(_str_e27de9(0, 1909687423));
      this.commands.addAll(var4.getStringList(_str_e27de9(1, -270212249)));
      this.commands.add(_str_e27de9(2, 1304307183));
      Collection var10000 = var2.aliases().values();
      Set var10001 = this.commands;
      Objects.requireNonNull(this.commands);
      var10000.forEach(_lambda_bridge_7(var10001));
      this.mutedMessage = var4.getString(_str_e27de9(3, -1418318218));
      this.failureMessage = var4.getString(_str_e27de9(4, 152008038));
      if (this.commands.isEmpty() || this.mutedMessage == null || this.failureMessage == null) {
         throw new IllegalArgumentException(_str_e27de9(5, 1724314194));
      }
   }

   @EventHandler(
      priority = EventPriority.LOWEST,
      ignoreCancelled = true
   )
   public void command(PlayerCommandPreprocessEvent var1) {
      this._native_api_16(var1);
   }

   private boolean essentialsMuted(Player var1) {
      return this._native_api_17(var1);
   }

   private void replay(Player var1, String var2) {
      this._native_api_18(var1, var2);
   }

   private void send(Player var1, String var2) {
      this._native_api_19(var1, var2);
   }

   private static Consumer _lambda_bridge_7(Set var0) {
      return _jvm_bridge_22(var0);
   }

   private static Runnable _lambda_bridge_8(MuteGuard var0, UUID var1, String var2, Player var3, String var4) {
      switch ((9259 * 9260 & 1) != 0 ? -1785826152 : -1227118890) {
         case -1785826152:
            throw null;
         case -1227118890:
            return _jvm_bridge_23(var0, var1, var2, var3, var4);
         default:
            throw null;
      }
   }

   private static Runnable _lambda_bridge_9(MuteGuard var0, UUID var1, Player var2, Boolean var3, String var4) {
      switch ((3715 * 3716 & 1) != 0 ? 295434728 : 224401983) {
         case 224401983:
            return _jvm_bridge_24(var0, var1, var2, var3, var4);
         case 295434728:
            throw null;
         default:
            throw null;
      }
   }

   private static void _sec_f13ec4() {
   }

   static {
      _native_clinit_25();
   }

   private static String _str_e27de9(int var0, int var1) {
      String var2 = _c_322430[var0];
      switch (var2 != null ? -1505161864 : -244530837) {
         case -1505161864:
            return var2;
         case -244530837:
            byte[] var3 = _b_52ebd[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -63,
               33,
               -123,
               120,
               -6,
               70,
               -93,
               118,
               -101,
               69,
               105,
               64,
               -105,
               -56,
               49,
               -3,
               77,
               71,
               -55,
               -119,
               -23,
               -119,
               -83,
               76,
               46,
               43,
               -33,
               -77,
               17,
               -48,
               16,
               68
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -621488188 : 2032683274) {
                  case -621488188:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (364581036) {
                        case 364581036:
                           continue;
                        default:
                           throw null;
                     }
                  case 2032683274:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_322430[var0] = var7;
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
      _b_52ebd[0] = new byte[]{-37, -53, 55, 107, -23, -89, 20};
      _b_52ebd[1] = new byte[]{-59, -83, 12, -6, -4, -53, 35, -22};
      _b_52ebd[2] = new byte[]{77, 104, 90, 91, 56, 0, 117, 90, 0};
      _b_52ebd[3] = new byte[]{-38, 106, -128, -96, -19, 15, -80, -82, -61, 6, 106, -97, -124, -126};
      _b_52ebd[4] = new byte[]{-54, 49, -7, 2, -3, 84, -55, 12, -45, 69, 8, 40, -121, -36, 87, -104, 74, 80, -86, -27};
      _b_52ebd[5] = new byte[]{
         67,
         110,
         -109,
         -85,
         -120,
         100,
         -46,
         -64,
         121,
         103,
         16,
         -10,
         123,
         -22,
         76,
         75,
         -94,
         101,
         -70,
         63,
         6,
         91,
         38,
         95,
         8,
         -68,
         94,
         -96,
         34,
         80,
         -78,
         12,
         -22,
         -66,
         47
      };
      _b_52ebd[6] = new byte[]{-67, 1, 66, -39, -59, 115, 111, -37, -88, 62, -93, -32, -79, -7};
      _b_52ebd[7] = new byte[]{9, 12, -87, 51, 42, 111, -37, 61, 83, 125, 84, 5, 67, -19, 29, -90, -53, 109, -16, -62, 35, -80, -121, 11};
      _b_52ebd[8] = new byte[]{49, -98, -98, -115, 73, -21, -82, -127, 54};
      _b_52ebd[9] = new byte[]{-91, 105, -64, -29, -47, 3, -27};
      _b_52ebd[10] = new byte[]{-32, -114, 28, 70, -49};
      _b_52ebd[11] = new byte[]{-77, 30, 64, -83, -120, 120};
   }

   private void _native_api_16(PlayerCommandPreprocessEvent var1) {
      switch ((3768 * 3769 & 1) != 0 ? 1669463622 : -251121031) {
         case -251121031:
            Player var2 = var1.getPlayer();
            switch (this.enabled ? -1978781538 : 866629129) {
               case -1978781538:
                  switch (!this.replaying.contains(var2.getUniqueId()) ? 794568113 : 2102079099) {
                     case 794568113:
                        String[] var3 = var1.getMessage()
                           .substring((91389301 ^ -91389300) + ((91389301 & -91389300) << 1))
                           .split(new String(new char[]{(char)(26166 ^ 26218), (char)(14926 ^ 14909), (char)(32407 ^ 32444)}), -15335938 + 15335940);
                        switch (var3.length >= -2679784 + 2679786 ? 411672528 : -92682657) {
                           case -92682657:
                              break;
                           case 411672528:
                              switch (!var3[-172864330 + 172864331].isBlank() ? -1722437576 : 1575711718) {
                                 case -1722437576:
                                    String var4 = var3[917361155 ^ 917361155].toLowerCase(Locale.ROOT);
                                    String var5 = var4.substring(var4.lastIndexOf(-157519665 + 157519723) + (-1107715833 ^ -1107715834));
                                    Command var6 = Bukkit.getCommandMap().getCommand(var4);

                                    String var7 = switch (var6 == null ? -1787818907 : -54019455) {
                                       case -1787818907 -> {
                                          yield var5;
                                          switch (-790601229) {
                                             case -790601229:
                                             default:
                                                throw null;
                                          }
                                       }
                                       case -54019455 -> var6.getName().toLowerCase(Locale.ROOT);
                                       default -> throw null;
                                    };
                                    switch (!this.commands.contains(var5) ? -2099871085 : 1157899895) {
                                       case -2099871085:
                                          switch (this.commands.contains(var7) ? -671889149 : 145889395) {
                                             case -671889149:
                                                break;
                                             case 145889395:
                                                return;
                                             default:
                                                throw null;
                                          }
                                       case 1157899895:
                                          var1.setCancelled(((-180693670 ^ -180693669) != 0));
                                          switch (_jvm_bridge_26(this, var2) ? -951599154 : -290102383) {
                                             case -951599154:
                                                _jvm_bridge_27(this, var2, this.mutedMessage);
                                                switch (-1101794108) {
                                                   case -1101794108:
                                                      return;
                                                   default:
                                                      throw null;
                                                }
                                             case -290102383:
                                                switch (!Bukkit.getPluginManager()
                                                      .isPluginEnabled(
                                                         new String(
                                                            new char[]{
                                                               (char)('锏' ^ '镃'),
                                                               (char)('뗢' ^ '떋'),
                                                               (char)(23745 ^ 23733),
                                                               (char)('튜' ^ '틹'),
                                                               (char)('鵘' ^ '鴚'),
                                                               (char)(15930 ^ 15963),
                                                               (char)('탦' ^ '킈'),
                                                               (char)(22965 ^ 22982)
                                                            }
                                                         )
                                                      )
                                                   ? -129444921
                                                   : 1892541419) {
                                                   case -129444921:
                                                      _jvm_bridge_28(this, var2, var1.getMessage());
                                                      switch (599172881) {
                                                         case 599172881:
                                                            return;
                                                         default:
                                                            throw null;
                                                      }
                                                   case 1892541419:
                                                      switch (this.pending.add(var2.getUniqueId()) ? 481010955 : -1328903436) {
                                                         case -1328903436:
                                                            return;
                                                         case 481010955:
                                                            UUID var8 = var2.getUniqueId();

                                                            String var9 = switch (var2.getAddress() == null ? 1267123908 : 580523075) {
                                                               case 580523075 -> var2.getAddress().getAddress().getHostAddress();
                                                               case 1267123908 -> {
                                                                  yield null;
                                                                  switch (-1882651595) {
                                                                     case -1882651595:
                                                                     default:
                                                                        throw null;
                                                                  }
                                                               }
                                                               default -> throw null;
                                                            };
                                                            String var10 = var1.getMessage();
                                                            Bukkit.getScheduler()
                                                               .runTaskAsynchronously(this.plugin, _jvm_bridge_29(this, var8, var9, var2, var10));
                                                            return;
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
                                 case 1575711718:
                                    return;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 2102079099:
                        break;
                     default:
                        throw null;
                  }
               case 866629129:
                  break;
               default:
                  throw null;
            }

            return;
         case 1669463622:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_17(Player var1) {
      switch ((4207 * 4208 & 1) != 0 ? 620280445 : -746223072) {
         case -746223072:
            Plugin var2 = Bukkit.getPluginManager()
               .getPlugin(
                  new String(
                     new char[]{
                        (char)(11748 ^ 11681),
                        (char)('舞' ^ '艭'),
                        (char)(12344 ^ 12363),
                        (char)('쓱' ^ '쒔'),
                        (char)(17032 ^ 17126),
                        (char)('Ꜵ' ^ 'Ꝁ'),
                        (char)(19838 ^ 19735),
                        (char)('킖' ^ '탷'),
                        (char)('鼁' ^ '齭'),
                        (char)(11090 ^ 11041)
                     }
                  )
               );

            return ((switch (var2 instanceof Essentials ? 1887357524 : 1342891977) {
               case 1887357524 -> {
                  switch (_jvm_bridge_31(_jvm_bridge_30((Essentials)var2, var1)) ? 1370031109 : 14565799) {
                     case 14565799:
                        break;
                     case 1370031109:
                        yield (156081002 ^ -156081001) + ((156081002 & -156081001) << 1);
                        switch (-967369411) {
                           case -967369411:
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
               case 1342891977 -> -214804861 + 214804861;
               default -> throw null;
            }) != 0);
         case 620280445:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_18(Player var1, String var2) {
      if ((4756 * 4757 & 1) != 0) {
         throw null;
      } else {
         this.replaying.add(var1.getUniqueId());

         try {
            PlayerCommandPreprocessEvent var3 = new PlayerCommandPreprocessEvent(var1, var2);
            Bukkit.getPluginManager().callEvent(var3);
            if (!var3.isCancelled()) {
               var1.performCommand(var3.getMessage().substring(-2072452776 ^ -2072452775));
            }
         } finally {
            this.replaying.remove(var1.getUniqueId());
         }
      }
   }

   private void _native_api_19(Player var1, String var2) {
      switch ((1338 * 1339 & 1) != 0 ? -1847460294 : -1916332842) {
         case -1916332842:
            var1.sendMessage(_jvm_bridge_33(_jvm_bridge_32(var1, var2)));
            return;
         case -1847460294:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_20(UUID var1, String var2, Player var3, String var4) {
      if ((6277 * 6278 & 1) != 0) {
         throw null;
      } else {
         Boolean var5 = null;

         try {
            var5 = _jvm_bridge_35(_jvm_bridge_34(), var1, var2);
         } catch (RuntimeException var10) {
            long var7 = System.currentTimeMillis();
            if (var7 - this.lastError > (-4843617165456347144L ^ -4843617165456368952L)) {
               this.lastError = var7;
               Logger var10000 = this.plugin.getLogger();
               String var9 = var10.getMessage();
               var10000.warning(
                  new String(
                        new char[]{
                           (char)(29810 ^ 28751),
                           (char)('貐' ^ '袥'),
                           (char)('ꯚ' ^ '\uabfa'),
                           (char)('쒔' ^ '삫'),
                           (char)(18988 ^ 20076),
                           (char)(27472 ^ 28526),
                           (char)('땐' ^ '녢'),
                           (char)(15550 ^ 14475),
                           (char)('ꁚ' ^ 'ꐚ'),
                           (char)('鼌' ^ '鬹'),
                           (char)(27733 ^ 26728),
                           (char)('\ue96b' ^ '\ue94b'),
                           (char)(10540 ^ 11536),
                           (char)(20336 ^ 19251),
                           (char)(11635 ^ 10545),
                           (char)(15975 ^ 15965),
                           (char)(14460 ^ 14428)
                        }
                     )
                     + var9
               );
            }
         }

         Bukkit.getScheduler().runTask(this.plugin, _jvm_bridge_36(this, var1, var3, var5, var4));
      }
   }

   private void _native_api_21(UUID var1, Player var2, Boolean var3, String var4) {
      switch ((3919 * 3920 & 1) != 0 ? 1666474111 : -618521058) {
         case -618521058:
            this.pending.remove(var1);
            switch (var2.isOnline() ? 2128187081 : 2018757504) {
               case 2018757504:
                  return;
               case 2128187081:
                  switch (Bukkit.getPlayer(var1) == var2 ? 1057194746 : -406328053) {
                     case -406328053:
                        return;
                     case 1057194746:
                        switch (var3 == null ? -1629929465 : -1788906958) {
                           case -1788906958:
                              switch (!var3 ? -1204131786 : -1821531500) {
                                 case -1204131786:
                                    switch (!_jvm_bridge_38(this, var2) ? -327503537 : -426685709) {
                                       case -426685709:
                                          break;
                                       case -327503537:
                                          _jvm_bridge_39(this, var2, var4);
                                          switch (29507347) {
                                             case 29507347:
                                                return;
                                             default:
                                                throw null;
                                          }
                                       default:
                                          throw null;
                                    }
                                 case -1821531500:
                                    _jvm_bridge_40(this, var2, this.mutedMessage);
                                    return;
                                 default:
                                    throw null;
                              }
                           case -1629929465:
                              _jvm_bridge_37(this, var2, this.failureMessage);
                              switch (1754930796) {
                                 case 1754930796:
                                    return;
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
         case 1666474111:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _jvm_bridge_22(Set var0) {
      return var0::addAll;
   }

   private static Runnable _jvm_bridge_23(MuteGuard var0, UUID var1, String var2, Player var3, String var4) {
      return () -> this._native_api_20(var1, var2, var3, var4);
   }

   private static Runnable _jvm_bridge_24(MuteGuard var0, UUID var1, Player var2, Boolean var3, String var4) {
      return () -> this._native_api_21(var1, var2, var3, var4);
   }

   private static void _native_clinit_25() {
      _c_322430 = new String[12];
      _b_52ebd = new byte[12][];
      _str_chunk_0();
      _sec_f13ec4();
   }

   private static boolean _jvm_bridge_26(MuteGuard var0, Player var1) {
      return var0.essentialsMuted(var1);
   }

   private static void _jvm_bridge_27(MuteGuard var0, Player var1, String var2) {
      var0.send(var1, var2);
   }

   private static void _jvm_bridge_28(MuteGuard var0, Player var1, String var2) {
      var0.replay(var1, var2);
   }

   private static Runnable _jvm_bridge_29(MuteGuard var0, UUID var1, String var2, Player var3, String var4) {
      return _lambda_bridge_8(var0, var1, var2, var3, var4);
   }

   private static User _jvm_bridge_30(Essentials var0, Player var1) {
      return var0.getUser(var1);
   }

   private static boolean _jvm_bridge_31(User var0) {
      return var0.isMuted();
   }

   private static String _jvm_bridge_32(Player var0, String var1) {
      return PlaceholderAPI.setPlaceholders(var0, var1);
   }

   private static Component _jvm_bridge_33(String var0) {
      return TextUtil.component(var0);
   }

   private static Database _jvm_bridge_34() {
      return Database.get();
   }

   private static boolean _jvm_bridge_35(Database var0, UUID var1, String var2) {
      return var0.isPlayerMuted(var1, var2);
   }

   private static Runnable _jvm_bridge_36(MuteGuard var0, UUID var1, Player var2, Boolean var3, String var4) {
      return _lambda_bridge_9(var0, var1, var2, var3, var4);
   }

   private static void _jvm_bridge_37(MuteGuard var0, Player var1, String var2) {
      var0.send(var1, var2);
   }

   private static boolean _jvm_bridge_38(MuteGuard var0, Player var1) {
      return var0.essentialsMuted(var1);
   }

   private static void _jvm_bridge_39(MuteGuard var0, Player var1, String var2) {
      var0.replay(var1, var2);
   }

   private static void _jvm_bridge_40(MuteGuard var0, Player var1, String var2) {
      var0.send(var1, var2);
   }
}
