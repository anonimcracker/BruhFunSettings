package t.me.bruhstudio.bruhfunsettings.storage;

import java.io.File;
import java.io.IOException;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.function.UnaryOperator;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunsettings.api.GameplayPreferences;
import t.me.bruhstudio.bruhfunsettings.config.api.ConfigApi;

public final class PlayerPreferenceStore implements GameplayPreferences, AutoCloseable {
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
   private static final String DATASET = "gameplay-preferences.db";
   private static final String IMPORT_ID = "legacy-playerdata-v1";
   private static final Pattern LEGACY_NAME = Pattern.compile(_str_75e3fa(24, -1576917562));
   private static final String INSERT = "INSERT INTO gameplay_preferences (player_name,style,flags,requester) VALUES (?,?,?,?)";
   private static final int ALL_FLAGS = 7;
   private static final PlayerPreferenceStore.State DEFAULT = new PlayerPreferenceStore.State(0, 0, null);
   private final Path dataFolder;
   private final Logger logger;
   private final Map<String, PlayerPreferenceStore.State> states = new ConcurrentHashMap<>();
   private final ExecutorService writer = Executors.newSingleThreadExecutor(_lambda_bridge_29());
   private volatile int lastStyle;
   private boolean closed;
   private static String[] _c_a8d747 = new String[31];
   private static byte[][] _b_df9d5d = new byte[31][];

   public PlayerPreferenceStore(JavaPlugin var1, int var2) {
      this(var1.getDataFolder().toPath(), var1.getLogger(), var2);
   }

   PlayerPreferenceStore(Path var1, Logger var2, int var3) {
      this.dataFolder = var1.toAbsolutePath().normalize();
      this.logger = var2;
      this.themeCount(var3);

      try {
         try (Connection var4 = SqlStorage.open(
               new String(
                  new char[]{
                     (char)(24559 ^ 24456),
                     (char)(4665 ^ 4696),
                     (char)(16080 ^ 16061),
                     (char)(19790 ^ 19755),
                     (char)('\ue656' ^ '\ue626'),
                     (char)('趲' ^ '跞'),
                     (char)('\ue286' ^ '\ue2e7'),
                     (char)(28827 ^ 28898),
                     (char)(5626 ^ 5591),
                     (char)(17224 ^ 17208),
                     (char)('뗺' ^ '떈'),
                     (char)(12581 ^ 12608),
                     (char)('\ue0b0' ^ '\ue0d6'),
                     (char)('짘' ^ '즽'),
                     (char)(30373 ^ 30423),
                     (char)(21995 ^ 21902),
                     (char)('뫐' ^ '몾'),
                     (char)('ꚇ' ^ 'ꛤ'),
                     (char)('ꃹ' ^ 'ꂜ'),
                     (char)(10452 ^ 10407),
                     (char)(22266 ^ 22228),
                     (char)(8475 ^ 8575),
                     (char)('除' ^ '阆')
                  }
               )
            )) {
            try (Statement var5 = var4.createStatement()) {
               var5.executeUpdate(_str_75e3fa(0, 1999811895));
               var5.executeUpdate(_str_75e3fa(1, -385482324));
            }

            this.kolbasa7361598042(var4);

            try (
               Statement var19 = var4.createStatement();
               ResultSet var6 = var19.executeQuery(_str_75e3fa(2, 1264435193));
            ) {
               while (var6.next()) {
                  this.states
                     .put(
                        kolbasa4326017958(var6.getString(1)),
                        new PlayerPreferenceStore.State(Math.max(0, var6.getInt(2)), var6.getInt(3) & 7, kolbasa2068971354(var6.getString(4)))
                     );
               }
            }
         }
      } catch (IOException | SQLException var17) {
         this.writer.shutdownNow();
         throw new SqlStorageException(_str_75e3fa(3, -1382780677), var17);
      } catch (RuntimeException var18) {
         this.writer.shutdownNow();
         throw var18;
      }
   }

   private void kolbasa7361598042(Connection var1) throws SQLException, IOException {
      if ((4961 * 4962 & 1) != 0) {
         throw null;
      } else {
         try (PreparedStatement var2 = var1.prepareStatement(_str_75e3fa(4, 267429739))) {
            var2.setString(-161918021 + 161918022, _str_75e3fa(5, 1613206881));

            try (ResultSet var3 = var2.executeQuery()) {
               if (var3.next()) {
                  return;
               }
            }
         }

         Path var43 = this.dataFolder.getParent();
         Path var44 = var43.resolve(_str_75e3fa(6, -1031834321));
         TreeMap var4 = new TreeMap();
         if (Files.exists(var44)) {
            LinkOption[] var10001 = new LinkOption[(124234230 ^ -124234229) + ((124234230 & -124234229) << 1)];
            var10001[(264883670 ^ -264883670) + ((264883670 & -264883670) << 1)] = LinkOption.NOFOLLOW_LINKS;
            if (!Files.isDirectory(var44, var10001) || !var44.toRealPath().equals(var43.toRealPath().resolve(_str_75e3fa(6, -1031834321)))) {
               throw new IOException(_str_75e3fa(7, 615940819));
            }

            try (Stream var5 = Files.list(var44)) {
               for (Path var7 : var5.sorted().toList()) {
                  String var8 = var7.getFileName().toString();
                  if (var8.endsWith(_str_75e3fa(8, -2037742820))) {
                     String var9 = var8.substring(-236539682 + 236539682, var8.length() - (-101208125 + 101208129));
                     if (_jvm_bridge_57().matcher(var9).matches()) {
                        var10001 = new LinkOption[(136172354 ^ -136172353) + ((136172354 & -136172353) << 1)];
                        var10001[(64931140 ^ -64931140) + ((64931140 & -64931140) << 1)] = LinkOption.NOFOLLOW_LINKS;
                        if (!Files.isRegularFile(var7, var10001) || Files.size(var7) > (-4435104461222238679L ^ -4435104461221976535L)) {
                           throw new IOException(_str_75e3fa(9, -121501357));
                        }

                        YamlConfiguration var10 = _jvm_bridge_58(var7.toFile());
                        ConfigurationSection var11 = var10.getConfigurationSection(var9);
                        if (var11 == null) {
                           for (String var13 : var10.getKeys((((113861619 ^ -113861619) + ((113861619 & -113861619) << 1)) != 0))) {
                              if (var13.equalsIgnoreCase(var9)) {
                                 var11 = var10.getConfigurationSection(var13);
                                 break;
                              }
                           }
                        }

                        if (var11 == null) {
                           if (!var10.getKeys(((-195518262 + 195518262) != 0)).isEmpty()) {
                              throw new IOException(_str_75e3fa(10, 1494805088));
                           }
                        } else {
                           int var51 = (
                                 _jvm_bridge_59(var11.get(_str_75e3fa(11, -1152308907)))
                                    ? _jvm_bridge_60(GameplayPreferences.Flag.AUTO_BOTTLE_EXP)
                                    : -54417845 + 54417845
                              )
                              | (
                                 _jvm_bridge_61(var11.get(_str_75e3fa(12, 497853011)))
                                    ? _jvm_bridge_62(GameplayPreferences.Flag.CLAN_CHAT)
                                    : (117186214 ^ -117186214) + ((117186214 & -117186214) << 1)
                              )
                              | (
                                 _jvm_bridge_63(var11.get(_str_75e3fa(13, 2145614049)))
                                    ? _jvm_bridge_64(GameplayPreferences.Flag.CLAN_TPA)
                                    : (45061563 ^ -45061563) + ((45061563 & -45061563) << 1)
                              );
                           PlayerPreferenceStore.State var52 = new PlayerPreferenceStore.State(
                              _jvm_bridge_65(var11.get(_str_75e3fa(14, -801452905))), var51, _jvm_bridge_66(var11.getString(_str_75e3fa(15, 846385190)))
                           );
                           PlayerPreferenceStore.State var14 = var4.putIfAbsent(_jvm_bridge_67(var9), var52);
                           if (var14 != null && !_jvm_bridge_68(var14, var52)) {
                              throw new IOException(_str_75e3fa(16, -1807331269));
                           }
                        }
                     }
                  }
               }
            }
         }

         boolean var45 = var1.getAutoCommit();
         var1.setAutoCommit(((-1437899453 ^ -1437899453) != 0));

         try {
            String var46 = _jvm_bridge_69() ? _str_75e3fa(17, -157410818) : _str_75e3fa(18, 1758814117);

            try (
               PreparedStatement var47 = var1.prepareStatement(_str_75e3fa(19, -919857717) + var46);
               PreparedStatement var48 = var1.prepareStatement(_str_75e3fa(20, 728229698));
            ) {
               for (Entry var50 : var4.entrySet()) {
                  _jvm_bridge_70(var47, (String)var50.getKey(), (PlayerPreferenceStore.State)var50.getValue());
                  var47.addBatch();
               }

               if (!var4.isEmpty()) {
                  var47.executeBatch();
               }

               var48.setString(-2059754893 ^ -2059754894, _str_75e3fa(5, 1613206881));
               var48.executeUpdate();
               var1.commit();
            }
         } catch (RuntimeException | SQLException var38) {
            try {
               var1.rollback();
            } catch (SQLException var30) {
               var38.addSuppressed(var30);
            }

            throw var38;
         } finally {
            var1.setAutoCommit(var45);
         }

         Logger var10000 = this.logger;
         int var16 = var4.size();
         var10000.info(_str_75e3fa(21, -1916846178) + var16 + _str_75e3fa(22, -269041447));
      }
   }

   private static void bind(PreparedStatement var0, String var1, PlayerPreferenceStore.State var2) throws SQLException {
      _native_api_44(var0, var1, var2);
   }

   private static int kolbasa6512879430(@Nullable Object var0) {
      if ((6522 * 6523 & 1) != 0) {
         throw null;
      } else {
         try {
            return Math.max(-37822728 + 37822728, Integer.parseInt(Objects.toString(var0, new String(new char[]{(char)(21945 ^ 21897)}))));
         } catch (NumberFormatException var2) {
            return (73802167 ^ -73802167) + ((73802167 & -73802167) << 1);
         }
      }
   }

   private static boolean kolbasa9351286740(@Nullable Object var0) {
      switch ((7016 * 7017 & 1) != 0 ? -1920974147 : -191569294) {
         case -1920974147:
            throw null;
         case -191569294:
            return ((switch (!Boolean.TRUE.equals(var0) ? -316651932 : -1851968549) {
               case -316651932 -> {
                  switch (new String(new char[]{(char)(14232 ^ 14249)}).equals(Objects.toString(var0, "")) ? -334353509 : -696196378) {
                     case -696196378:
                        yield -59880375 + 59880375;
                     case -334353509:
                        break;
                     default:
                        throw null;
                  }
               }
               case -1851968549 -> {
                  yield (134288215 ^ -134288214) + ((134288215 & -134288214) << 1);
                  switch (1827022275) {
                     case 1827022275:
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

   private static int kolbasa1098652374(GameplayPreferences.Flag var0) {
      switch ((1433 * 1434 & 1) != 0 ? 708126372 : -997063659) {
         case -997063659:
            return switch (<unrepresentable>.$SwitchMap$t$me$bruhstudio$bruhfunsettings$api$GameplayPreferences$Flag[_jvm_bridge_71(
               Objects.requireNonNull(var0)
            )]) {
               case 1 -> {
                  yield (143072663 ^ -143072662) + ((143072663 & -143072662) << 1);
                  switch (-1983675112) {
                     case -1983675112:
                     default:
                        throw null;
                  }
               }
               case 2 -> {
                  yield 1044954218 ^ 1044954216;
                  switch (-1673443405) {
                     case -1673443405:
                     default:
                        throw null;
                  }
               }
               case 3 -> -101820066 + 101820070;
               default -> throw new MatchException(null, null);
            };
         case 708126372:
            throw null;
         default:
            throw null;
      }
   }

   private static String kolbasa4326017958(String var0) {
      switch ((2785 * 2786 & 1) != 0 ? 1760897060 : 2041306763) {
         case 1760897060:
            throw null;
         case 2041306763:
            switch (!var0.isEmpty() ? 1489608937 : 234543970) {
               case 1489608937:
                  switch (var0.length() <= (2094449415 ^ 2094449479) ? 1642538465 : -1448827717) {
                     case -1448827717:
                        break;
                     case 1642538465:
                        switch (var0.indexOf(-93149665 + 93149665) >= 0 ? 617609035 : -166131936) {
                           case -166131936:
                              return var0.toLowerCase(Locale.ROOT);
                           case 617609035:
                              throw new IllegalArgumentException(
                                 new String(
                                    new char[]{
                                       (char)('胕' ^ '肜'),
                                       (char)(20466 ^ 20380),
                                       (char)('誊' ^ '諼'),
                                       (char)('칌' ^ '츭'),
                                       (char)('걖' ^ '갺'),
                                       (char)('舙' ^ '艰'),
                                       (char)('ꃟ' ^ 'ꂻ'),
                                       (char)('던' ^ '델'),
                                       (char)('툁' ^ '퉱'),
                                       (char)(14945 ^ 14861),
                                       (char)('칪' ^ '츋'),
                                       (char)('겕' ^ '곬'),
                                       (char)(23403 ^ 23310),
                                       (char)('\uebf9' ^ '\ueb8b'),
                                       (char)('赿' ^ '赟'),
                                       (char)(9396 ^ 9434),
                                       (char)('虍' ^ '蘬'),
                                       (char)(17301 ^ 17400),
                                       (char)('蠆' ^ '衣'),
                                       (char)('쬊' ^ '쬪'),
                                       (char)(20275 ^ 20309),
                                       (char)('蝂' ^ '蜭'),
                                       (char)('쭨' ^ '쬚'),
                                       (char)('\ueb83' ^ '\ueba3'),
                                       (char)('읱' ^ '윁'),
                                       (char)('蔆' ^ '蕴'),
                                       (char)(11208 ^ 11181),
                                       (char)(20074 ^ 19980),
                                       (char)('씷' ^ '앒'),
                                       (char)('襯' ^ '褝'),
                                       (char)(28374 ^ 28339),
                                       (char)('갸' ^ '걖'),
                                       (char)(27659 ^ 27752),
                                       (char)(7979 ^ 8014),
                                       (char)(32379 ^ 32347),
                                       (char)('겕' ^ '곦'),
                                       (char)('\ue5e4' ^ '\ue590'),
                                       (char)(29519 ^ 29472),
                                       (char)(15545 ^ 15563),
                                       (char)(16718 ^ 16687),
                                       (char)('줄' ^ '쥣'),
                                       (char)(7379 ^ 7350)
                                    }
                                 )
                              );
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 234543970:
                  throw new IllegalArgumentException(
                     new String(
                        new char[]{
                           (char)('胕' ^ '肜'),
                           (char)(20466 ^ 20380),
                           (char)('誊' ^ '諼'),
                           (char)('칌' ^ '츭'),
                           (char)('걖' ^ '갺'),
                           (char)('舙' ^ '艰'),
                           (char)('ꃟ' ^ 'ꂻ'),
                           (char)('던' ^ '델'),
                           (char)('툁' ^ '퉱'),
                           (char)(14945 ^ 14861),
                           (char)('칪' ^ '츋'),
                           (char)('겕' ^ '곬'),
                           (char)(23403 ^ 23310),
                           (char)('\uebf9' ^ '\ueb8b'),
                           (char)('赿' ^ '赟'),
                           (char)(9396 ^ 9434),
                           (char)('虍' ^ '蘬'),
                           (char)(17301 ^ 17400),
                           (char)('蠆' ^ '衣'),
                           (char)('쬊' ^ '쬪'),
                           (char)(20275 ^ 20309),
                           (char)('蝂' ^ '蜭'),
                           (char)('쭨' ^ '쬚'),
                           (char)('\ueb83' ^ '\ueba3'),
                           (char)('읱' ^ '윁'),
                           (char)('蔆' ^ '蕴'),
                           (char)(11208 ^ 11181),
                           (char)(20074 ^ 19980),
                           (char)('씷' ^ '앒'),
                           (char)('襯' ^ '褝'),
                           (char)(28374 ^ 28339),
                           (char)('갸' ^ '걖'),
                           (char)(27659 ^ 27752),
                           (char)(7979 ^ 8014),
                           (char)(32379 ^ 32347),
                           (char)('겕' ^ '곦'),
                           (char)('\ue5e4' ^ '\ue590'),
                           (char)(29519 ^ 29472),
                           (char)(15545 ^ 15563),
                           (char)(16718 ^ 16687),
                           (char)('줄' ^ '쥣'),
                           (char)(7379 ^ 7350)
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

   @Nullable
   private static String kolbasa2068971354(@Nullable String var0) {
      switch ((2572 * 2573 & 1) != 0 ? 155459234 : -1796449943) {
         case -1796449943:
            return switch (var0 != null ? -271946833 : -832627611) {
               case -271946833 -> {
                  switch (_jvm_bridge_72().matcher(var0).matches() ? 1031504555 : 2135288521) {
                     case 1031504555:
                        yield var0;
                        switch (248714653) {
                           case 248714653:
                           default:
                              throw null;
                        }
                     case 2135288521:
                        break;
                     default:
                        throw null;
                  }
               }
               case -832627611 -> null;
               default -> throw null;
            };
         case 155459234:
            throw null;
         default:
            throw null;
      }
   }

   private PlayerPreferenceStore.State state(Player var1) {
      return this._native_api_45(var1);
   }

   private synchronized PlayerPreferenceStore.State kolbasa5137026984(Player var1, UnaryOperator<PlayerPreferenceStore.State> var2) {
      switch ((8827 * 8828 & 1) != 0 ? 819484634 : 1540079002) {
         case 819484634:
            throw null;
         case 1540079002:
            switch (this.closed ? -2124660224 : -1653033249) {
               case -2124660224:
                  throw new IllegalStateException(
                     new String(
                        new char[]{
                           (char)('\ue75d' ^ '\ue71a'),
                           (char)(26184 ^ 26153),
                           (char)(23523 ^ 23438),
                           (char)('鉏' ^ '鈪'),
                           (char)('ꈟ' ^ 'ꉯ'),
                           (char)('춶' ^ '췚'),
                           (char)(7184 ^ 7281),
                           (char)(30220 ^ 30325),
                           (char)(23579 ^ 23611),
                           (char)(16834 ^ 16818),
                           (char)(31585 ^ 31507),
                           (char)('賉' ^ '責'),
                           (char)(5788 ^ 5882),
                           (char)(8478 ^ 8571),
                           (char)('\udb48' ^ '\udb3a'),
                           (char)('黪' ^ '麏'),
                           (char)('\udbfd' ^ '\udb93'),
                           (char)('豒' ^ '谱'),
                           (char)(13750 ^ 13779),
                           (char)(30207 ^ 30092),
                           (char)(26340 ^ 26308),
                           (char)('身' ^ '車'),
                           (char)(9762 ^ 9808),
                           (char)('\ue1dc' ^ '\ue1b9'),
                           (char)(28890 ^ 28922),
                           (char)(29933 ^ 29838),
                           (char)(17972 ^ 18008),
                           (char)('곚' ^ '겵'),
                           (char)('蟸' ^ '螋'),
                           (char)('횂' ^ '훧'),
                           (char)('\ue30b' ^ '\ue36f')
                        }
                     )
                  );
               case -1653033249:
                  String var3 = _jvm_bridge_73(var1.getName());
                  PlayerPreferenceStore.State var4 = this.states.getOrDefault(var3, _jvm_bridge_74());
                  PlayerPreferenceStore.State var5 = var2.apply(var4);
                  switch (_jvm_bridge_75(var5, var4) ? 1798866857 : 1960423121) {
                     case 1798866857:
                        return var5;
                     case 1960423121:
                        this.states.put(var3, var5);
                        this.writer.execute(_jvm_bridge_76(this, var3, var5));
                        return var5;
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

   private void persist(String var1, PlayerPreferenceStore.State var2) {
      this._native_api_46(var1, var2);
   }

   public void themeCount(int var1) {
      this._native_api_47(var1);
   }

   public int style(Player var1) {
      return this._native_api_48(var1);
   }

   public int theme(Player var1) {
      return this._native_api_49(var1);
   }

   public void theme(Player var1, int var2) {
      this._native_api_50(var1, var2);
   }

   @Override
   public boolean enabled(Player var1, GameplayPreferences.Flag var2) {
      return this._native_api_51(var1, var2);
   }

   @Override
   public boolean toggle(Player var1, GameplayPreferences.Flag var2) {
      return this._native_api_52(var1, var2);
   }

   @Override
   public void enabled(Player var1, GameplayPreferences.Flag var2, boolean var3) {
      this._native_api_53(var1, var2, var3);
   }

   @Nullable
   @Override
   public String teleportRequester(Player var1) {
      return this._native_api_54(var1);
   }

   @Override
   public void teleportRequester(Player var1, @Nullable String var2) {
      this._native_api_55(var1, var2);
   }

   @Override
   public void close() {
      this._native_api_56();
   }

   private static PlayerPreferenceStore.State kolbasa1369047825(String var0, PlayerPreferenceStore.State var1) {
      switch ((2247 * 2248 & 1) != 0 ? 1715914578 : -727156156) {
         case -727156156:
            return _jvm_bridge_77(var1, var0);
         case 1715914578:
            throw null;
         default:
            throw null;
      }
   }

   private static PlayerPreferenceStore.State kolbasa9840762153(boolean var0, int var1, PlayerPreferenceStore.State var2) {
      switch ((2523 * 2524 & 1) != 0 ? -1295515690 : 1224544960) {
         case -1295515690:
            throw null;
         case 1224544960:
            return _jvm_bridge_80(var2, switch (var0 ? -1051510395 : -226195412) {
               case -1051510395 -> {
                  yield _jvm_bridge_78(var2) | var1;
                  switch (-669032120) {
                     case -669032120:
                     default:
                        throw null;
                  }
               }
               case -226195412 -> _jvm_bridge_79(var2) & (var1 ^ -1310266710 ^ 1310266709);
               default -> throw null;
            });
         default:
            throw null;
      }
   }

   private static PlayerPreferenceStore.State kolbasa3684921750(int var0, PlayerPreferenceStore.State var1) {
      switch ((9867 * 9868 & 1) != 0 ? 1660247877 : -1550150135) {
         case -1550150135:
            return _jvm_bridge_82(var1, _jvm_bridge_81(var1) ^ var0);
         case 1660247877:
            throw null;
         default:
            throw null;
      }
   }

   private static PlayerPreferenceStore.State kolbasa9605784321(int var0, PlayerPreferenceStore.State var1) {
      switch ((2833 * 2834 & 1) != 0 ? -1778752811 : -1948734156) {
         case -1948734156:
            return _jvm_bridge_83(var1, var0);
         case -1778752811:
            throw null;
         default:
            throw null;
      }
   }

   private void kolbasa1709538642(String var1, PlayerPreferenceStore.State var2) {
      switch ((1204 * 1205 & 1) != 0 ? -1565147851 : -1667119554) {
         case -1667119554:
            _jvm_bridge_84(this, var1, var2);
            return;
         case -1565147851:
            throw null;
         default:
            throw null;
      }
   }

   private static Thread kolbasa2194608537(Runnable var0) {
      switch ((3332 * 3333 & 1) != 0 ? -654745631 : 783293492) {
         case -654745631:
            throw null;
         case 783293492:
            Thread var1 = new Thread(
               var0,
               new String(
                  new char[]{
                     (char)('\uec9e' ^ '\uecfc'),
                     (char)(32488 ^ 32410),
                     (char)('蹆' ^ '踳'),
                     (char)(31714 ^ 31626),
                     (char)(12811 ^ 12909),
                     (char)(12145 ^ 12036),
                     (char)('萦' ^ '葈'),
                     (char)(15861 ^ 15750),
                     (char)('뵻' ^ '봞'),
                     (char)(13769 ^ 13757),
                     (char)('궬' ^ '귘'),
                     (char)('휢' ^ '흋'),
                     (char)('説' ^ '諂'),
                     (char)(13986 ^ 14021),
                     (char)(23588 ^ 23639),
                     (char)('\ue736' ^ '\ue71b'),
                     (char)(20875 ^ 20987),
                     (char)('\ua8c9' ^ 'ꢻ'),
                     (char)(11128 ^ 11037),
                     (char)('\udac5' ^ '\udaa3'),
                     (char)(14776 ^ 14813),
                     (char)('쟨' ^ '잚'),
                     (char)(16941 ^ 16968),
                     (char)('\udae8' ^ '\uda86'),
                     (char)('ꔹ' ^ 'ꕚ'),
                     (char)(30109 ^ 30200),
                     (char)(8917 ^ 8870)
                  }
               )
            );
            var1.setDaemon(((-155188751 + 155188752) != 0));
            return var1;
         default:
            throw null;
      }
   }

   static {
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _str_chunk_3();
      _str_chunk_4();
      _sec_2b9260();
   }

   private static ThreadFactory _lambda_bridge_29() {
      return _jvm_bridge_85();
   }

   private static Runnable _lambda_bridge_30(PlayerPreferenceStore var0, String var1, PlayerPreferenceStore.State var2) {
      switch ((5137 * 5138 & 1) != 0 ? 1702266050 : -1308579361) {
         case -1308579361:
            return _jvm_bridge_86(var0, var1, var2);
         case 1702266050:
            throw null;
         default:
            throw null;
      }
   }

   private static UnaryOperator _lambda_bridge_31(int var0) {
      return _jvm_bridge_87(var0);
   }

   private static UnaryOperator _lambda_bridge_32(int var0) {
      return _jvm_bridge_88(var0);
   }

   private static UnaryOperator _lambda_bridge_33(boolean var0, int var1) {
      switch ((5737 * 5738 & 1) != 0 ? -1408985234 : -716517473) {
         case -1408985234:
            throw null;
         case -716517473:
            return _jvm_bridge_89(var0, var1);
         default:
            throw null;
      }
   }

   private static UnaryOperator _lambda_bridge_34(String var0) {
      return _jvm_bridge_90(var0);
   }

   private static void _sec_2b9260() {
   }

   private static Pattern _f_3d9a05() {
      return LEGACY_NAME;
   }

   private static Pattern _f_50f912() {
      return LEGACY_NAME;
   }

   private static PlayerPreferenceStore.State _f_57e9f4() {
      return DEFAULT;
   }

   private static PlayerPreferenceStore.State _f_9ce516() {
      return DEFAULT;
   }

   private static String _str_75e3fa(int var0, int var1) {
      String var2 = _c_a8d747[var0];
      switch (var2 != null ? 980250782 : 1592431322) {
         case 980250782:
            return var2;
         case 1592431322:
            byte[] var3 = _b_df9d5d[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               105, -91, 79, 30, 17, 43, 70, -78, -101, 5, 102, 6, 19, -51, 58, -75, 19, 77, -91, -82, -78, -94, 104, -44, -107, 54, 3, -42, -88, 55, -60, -100
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 807295776 : 604023260) {
                  case 604023260:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_a8d747[var0] = var7;
                     return var7;
                  case 807295776:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1719319290) {
                        case 1719319290:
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
      _b_df9d5d[0] = new byte[]{
         29,
         66,
         56,
         40,
         114,
         -37,
         84,
         -111,
         -19,
         -14,
         24,
         52,
         4,
         49,
         78,
         -30,
         106,
         -73,
         -61,
         -7,
         -64,
         79,
         19,
         -16,
         -10,
         -48,
         17,
         -58,
         -2,
         -17,
         -109,
         -101,
         50,
         113,
         4,
         54,
         86,
         -20,
         17,
         -93,
         -55,
         -62,
         49,
         31,
         71,
         29,
         123,
         -30,
         12,
         -120,
         -5,
         -72,
         -4,
         114,
         40,
         -4,
         -52,
         -30,
         92,
         -60,
         -65,
         -44,
         -73,
         -71,
         29,
         88,
         60,
         59,
         14,
         -88,
         64,
         -20,
         -116,
         -2,
         27,
         37,
         4,
         54,
         93,
         -114,
         104,
         -40,
         -57,
         -117,
         -52,
         90,
         27,
         -15,
         -5,
         -93,
         122,
         -28,
         -58,
         -82,
         -42,
         -104,
         42,
         105,
         17,
         12,
         6,
         -41,
         58,
         -111,
         -23,
         -9,
         17,
         35,
         4,
         54,
         71,
         -106,
         4,
         -74,
         -62,
         -107,
         -55,
         59,
         122,
         -59,
         -50,
         -30,
         86,
         -46,
         -65,
         -53,
         -72,
         -65,
         27,
         87,
         56,
         59,
         6,
         -48,
         59,
         -111,
         -116,
         -2,
         1,
         61,
         104,
         84,
         40,
         -80,
         65,
         -119,
         -30,
         -68,
         -10,
         99,
         63,
         -47,
         -126,
         -43,
         112,
         -13,
         -36,
         -54,
         -73,
         -71,
         118,
         33,
         75,
         64,
         15
      };
      _b_df9d5d[1] = new byte[]{
         -122,
         -10,
         12,
         -74,
         -23,
         111,
         96,
         15,
         118,
         70,
         44,
         -86,
         -97,
         -123,
         122,
         124,
         -15,
         3,
         -9,
         103,
         91,
         -5,
         39,
         110,
         109,
         100,
         37,
         88,
         101,
         91,
         -89,
         5,
         -87,
         -59,
         48,
         -88,
         -51,
         88,
         37,
         61,
         82,
         118,
         5,
         -127,
         -36,
         -87,
         99,
         49,
         -42,
         43,
         -47,
         38,
         106,
         -54,
         1,
         83,
         74,
         23,
         45,
         82,
         109,
         81,
         -80,
         20,
         -79,
         -51,
         38,
         -103,
         -30,
         73,
         47,
         63,
         82,
         36,
         54,
         -82,
         -19,
         -113,
         116,
         29,
         -19,
         100,
         -105,
         127,
         55,
         -125,
         32,
         114,
         109,
         23,
         75,
         106,
         72,
         122,
         -30,
         37,
         -105,
         -19,
         4,
         -74,
         -17,
         115,
         96,
         16,
         114,
         93,
         73
      };
   }

   private static void _str_chunk_1() {
      _b_df9d5d[2] = new byte[]{
         -61,
         95,
         94,
         16,
         -85,
         -64,
         59,
         -119,
         14,
         -37,
         66,
         40,
         -104,
         45,
         9,
         -97,
         -121,
         -105,
         -44,
         -106,
         63,
         100,
         89,
         -6,
         64,
         -17,
         50,
         -4,
         54,
         -5,
         -75,
         -91,
         -11,
         107,
         103,
         48,
         -101,
         -32,
         126,
         -117,
         66,
         -4,
         105,
         2,
         -89,
         82,
         0,
         -97,
         -121,
         -105,
         -120,
         -119,
         42,
         100,
         106,
         -17,
         30,
         -20,
         56,
         -8,
         35,
         -19,
         -9,
         -76,
         -11,
         105
      };
      _b_df9d5d[3] = new byte[]{
         -47,
         -76,
         -75,
         -35,
         -123,
         47,
         -14,
         115,
         15,
         20,
         -106,
         -117,
         -101,
         -40,
         -36,
         110,
         -115,
         79,
         17,
         100,
         40,
         -65,
         -103,
         9,
         2,
         39,
         -18,
         91,
         35,
         53,
         53,
         87,
         -9,
         -89,
         -66,
         -35,
         -119,
         62,
         -95
      };
      _b_df9d5d[4] = new byte[]{
         81,
         71,
         -13,
         84,
         57,
         -40,
         -106,
         -48,
         -103,
         -59,
         -28,
         104,
         12,
         3,
         -91,
         -44,
         39,
         -119,
         58,
         -59,
         -68,
         37,
         -34,
         -119,
         -79,
         -36,
         -45,
         -66,
         -94,
         -3,
         81,
         -29,
         110,
         99,
         -58,
         78,
         10,
         -2,
         -45,
         -37,
         -107,
         -48,
         -13,
         103,
         27,
         15,
         -107,
         -41,
         17,
         -115,
         39,
         -64,
         -83,
         108,
         -9,
         -75,
         -115,
         -79,
         -92,
         -111,
         -122,
         -62,
         113,
         -77,
         111,
         107,
         -40,
         99,
         27,
         -8,
         -33,
         -46,
         -98,
         -3,
         -11,
         102,
         28,
         15,
         -9,
         -123
      };
      _b_df9d5d[5] = new byte[]{100, 85, 15, 31, 19, -57, 76, -94, -106, -15, 56, 3, 0, 60, 124, -95, 19, -11, -12, -1};
      _b_df9d5d[6] = new byte[]{11, -87, 115, -77, 83, 51, 88, 30, -48, 95, 105, -88, 93, -63, 32, 5, 88, 89, -82, 13};
      _b_df9d5d[7] = new byte[]{
         -10,
         66,
         -98,
         91,
         -95,
         -48,
         -48,
         -26,
         58,
         -30,
         -74,
         71,
         -78,
         42,
         -30,
         -14,
         -91,
         -17,
         119,
         -29,
         19,
         69,
         -67,
         -124,
         41,
         -58,
         -52,
         -46,
         18,
         -58,
         82,
         -42,
         -43,
         83,
         -39,
         91,
         -30,
         -37,
         -107,
         -15,
         61,
         -21,
         -79,
         80,
         -32,
         63,
         -32,
         -28,
         -89,
         -90,
         125,
         -86,
         5,
         65,
         -86,
         -111,
         102,
         -48,
         -36,
         -128,
         30,
         -42,
         6,
         -41,
         -56,
         94
      };
      _b_df9d5d[8] = new byte[]{91, 95, -88, -12};
   }

   private static void _str_chunk_2() {
      _b_df9d5d[9] = new byte[]{
         115,
         -62,
         -5,
         -121,
         46,
         75,
         -32,
         106,
         -92,
         105,
         -61,
         -97,
         35,
         -67,
         -40,
         61,
         50,
         33,
         1,
         51,
         -109,
         -50,
         -60,
         79,
         -93,
         31,
         -91,
         79,
         -113,
         95,
         38,
         2,
         83,
         -64,
         -24
      };
      _b_df9d5d[10] = new byte[]{
         68,
         38,
         36,
         52,
         24,
         -81,
         57,
         -53,
         -117,
         -125,
         31,
         38,
         22,
         85,
         2,
         -100,
         1,
         -62,
         -37,
         -110,
         -96,
         45,
         30,
         -18,
         -112,
         -4,
         104,
         -22,
         -85,
         -87,
         -75,
         -86,
         103,
         111,
         62,
         41,
         81,
         -83,
         59,
         -116,
         -102,
         -116,
         7,
         127,
         23,
         70,
         86,
         -115
      };
      _b_df9d5d[11] = new byte[]{89, -12, 110, -58, 43, 110, 123, 108, -83, 88};
      _b_df9d5d[12] = new byte[]{89, 100, -105, 108, 37, -18, -122, -54};
      _b_df9d5d[13] = new byte[]{-21, -79, -51, 15, -124, 35, -47, -94, 29, 26, -23, 28};
      _b_df9d5d[14] = new byte[]{-115, 29, 12, -94, -29};
      _b_df9d5d[15] = new byte[]{59, 5, 92, 92, 91, -102, 77, -27, -49};
      _b_df9d5d[16] = new byte[]{
         17,
         -102,
         103,
         -20,
         70,
         18,
         99,
         82,
         -55,
         59,
         71,
         -78,
         75,
         -4,
         15,
         68,
         8,
         107,
         -126,
         72,
         -32,
         -109,
         64,
         52,
         -35,
         70,
         44,
         44,
         -77,
         11,
         -25,
         111,
         51,
         -106,
         112,
         -86,
         90,
         9,
         101,
         64,
         -59,
         39,
         69,
         -4,
         75,
         -8,
         92,
         69,
         73,
         105,
         -126
      };
      _b_df9d5d[17] = new byte[]{
         -73,
         -13,
         -97,
         -56,
         -85,
         103,
         -120,
         8,
         44,
         95,
         -71,
         -92,
         -88,
         -12,
         -17,
         6,
         -76,
         116,
         110,
         8,
         8,
         -6,
         -94,
         103,
         75,
         95,
         -15,
         65,
         47,
         75,
         40,
         53,
         -7,
         -35,
         -68,
         -115,
         -46,
         66,
         -76,
         37,
         28,
         121,
         -118,
         -81,
         -125,
         -75,
         -55,
         38
      };
      _b_df9d5d[18] = new byte[]{
         -20,
         -75,
         -44,
         86,
         -9,
         59,
         -35,
         -100,
         114,
         19,
         -16,
         58,
         -98,
         -30,
         -125,
         -68,
         -49,
         119,
         2,
         -103,
         121,
         -100,
         -48,
         -39,
         25,
         73,
         -110,
         -15,
         45,
         38,
         94,
         -96,
         -124,
         -77,
         -44,
         49
      };
   }

   private static void _str_chunk_3() {
      _b_df9d5d[19] = new byte[]{
         -21,
         -2,
         48,
         -110,
         -120,
         106,
         74,
         50,
         30,
         68,
         5,
         -17,
         -65,
         -71,
         123,
         25,
         -88,
         52,
         -24,
         30,
         38,
         -57,
         54,
         120,
         56,
         70,
         93,
         122,
         13,
         65,
         -115,
         38,
         -126,
         -104,
         19,
         -69,
         -69,
         71,
         15,
         9,
         15,
         126,
         43,
         -94,
         -67,
         -12,
         101,
         8,
         -95,
         52,
         -20,
         75,
         31,
         -37,
         37,
         122,
         45,
         15,
         93,
         122,
         18,
         87,
         -115,
         38,
         -42,
         -43,
         17,
         -2,
         -6,
         104,
         43,
         55,
         5,
         85,
         25,
         -17,
         -16,
         -25,
         58,
         67,
         -12,
         103,
         -91,
         88,
         80
      };
      _b_df9d5d[20] = new byte[]{
         98,
         12,
         123,
         112,
         1,
         -104,
         1,
         -48,
         -105,
         -74,
         78,
         13,
         54,
         75,
         48,
         -5,
         33,
         -58,
         -93,
         -4,
         -81,
         53,
         125,
         -102,
         -79,
         -76,
         22,
         -104,
         -124,
         -77,
         -58,
         -24,
         70,
         43,
         79,
         71,
         50,
         -72,
         72,
         -10,
         -73,
         -111,
         33,
         5,
         60,
         67,
         58,
         -20,
         48,
         -34,
         -85,
         -22,
         -98,
         26,
         108,
         -112,
         -77,
         -76,
         77,
         -35,
         -68,
         -111,
         -17,
         -30,
         110,
         17,
         8,
         29,
         108,
         -27
      };
      _b_df9d5d[21] = new byte[]{
         39,
         2,
         32,
         32,
         94,
         -108,
         41,
         -127,
         -43,
         -120,
         8,
         0,
         93,
         71,
         -91,
         -24,
         48,
         -94,
         -86,
         -14,
         -83,
         76,
         85,
         -120,
         -117,
         -39,
         2,
         -117,
         -113,
         -40,
         -63,
         -63,
         79,
         -70,
         32,
         44,
         95,
         -95,
         40,
         -65,
         -43,
         -113,
         9,
         54,
         93,
         71,
         84,
         -71,
         93,
         -57,
         -54,
         -98,
         -3,
         22,
         -9,
         -119,
         -71,
         41,
         -17,
         10,
         122,
         50,
         91
      };
      _b_df9d5d[22] = new byte[]{-112, -75, 14, 33, 120, 59, 15, -115, -6, 20, 17, 57, 127, -35, 117};
   }

   private static void _str_chunk_4() {
      _b_df9d5d[23] = new byte[]{
         -2,
         38,
         -42,
         26,
         -99,
         -78,
         -84,
         -70,
         11,
         -100,
         -29,
         103,
         -86,
         97,
         -99,
         -111,
         -67,
         -20,
         14,
         -106,
         51,
         31,
         -48,
         -16,
         45,
         -98,
         -69,
         -14,
         24,
         -103,
         107,
         -82,
         -105,
         64,
         -11,
         51,
         -82,
         -97,
         -23,
         -127,
         26,
         -90,
         -51,
         42,
         -88,
         44,
         -125,
         -128,
         -76,
         -20,
         10,
         -61,
         10,
         3,
         -61,
         -14,
         56,
         -41,
         -69,
         -14,
         7,
         -113,
         107,
         -82,
         -61,
         13,
         -9,
         118,
         -17,
         -80,
         -51,
         -65,
         16,
         -115,
         -1,
         103,
         -27,
         63,
         -36,
         -53,
         -31,
         -65,
         67,
         -48,
         69,
         79,
         -19,
         -37,
         107,
         -72,
         -122,
         -39,
         48,
         -74,
         71,
         -98,
         -29,
         64,
         -11,
         51,
         -82,
         -97,
         -23,
         -127,
         26,
         -90,
         -51,
         42,
         -88,
         41,
         -48,
         -80,
         -126,
         -96,
         58,
         -65,
         40,
         46,
         -10,
         -48,
         107,
         -88,
         -116,
         -61,
         86,
         -119,
         122,
         -92,
         -37,
         13,
         -72,
         58,
         -73,
         -123,
         -32,
         -122,
         33,
         -83,
         -56,
         105,
         -66,
         116,
         -119,
         -104,
         -88,
         -84,
         9,
         -125,
         13,
         8,
         -47,
         -88,
         46,
         -125,
         -86,
         -5,
         3,
         -98,
         107,
         -71,
         -103,
         14,
         -23,
         62,
         -88,
         -107,
         -96,
         -127,
         32,
         -71,
         -39,
         34,
         -66,
         116,
         -107,
         -122,
         -16,
         -27,
         23,
         -116,
         0,
         26,
         -58,
         -16,
         47,
         -43,
         -69,
         -14,
         7,
         -113,
         107,
         -82,
         -61,
         13,
         -9
      };
      _b_df9d5d[24] = new byte[]{-12, -63, 96, -26, -74, 35, 62, 32, 112, 25, 59, -7, -82, -39, 20, 38, -29, 21};
      _b_df9d5d[25] = new byte[]{46, 10, 113, 127, 21, -111, 115, -33, -109, -15, 85, 102, 14, 115};
      _b_df9d5d[26] = new byte[]{-30, 29, -85, 17, -126, -105, -10, -67, 16, -88, -109, 7, -124, 125, -34, -86, -42, -14, 84, -95, 59, 14, -118, -41};
      _b_df9d5d[27] = new byte[]{-127, -73, -47, -77, -70, 43, -50, 29, 46};
      _b_df9d5d[28] = new byte[]{38, 30, 8, 66, 17, -99, 2};
      _b_df9d5d[29] = new byte[]{126, 120, 87, -28, 18};
      _b_df9d5d[30] = new byte[]{28, -81, -119, -117, 100, 32};
   }

   private static void _native_api_44(PreparedStatement var0, String var1, PlayerPreferenceStore.State var2) {
      switch ((9092 * 9093 & 1) != 0 ? 693356029 : 1373172664) {
         case 693356029:
            throw null;
         case 1373172664:
            var0.setString(114516155 ^ 114516154, var1);
            var0.setInt(-171669347 + 171669349, _jvm_bridge_91(var2));
            var0.setInt(1658159751 ^ 1658159748, _jvm_bridge_92(var2));
            var0.setString((59924895 ^ -59924891) + ((59924895 & -59924891) << 1), _jvm_bridge_93(var2));
            return;
         default:
            throw null;
      }
   }

   private PlayerPreferenceStore.State _native_api_45(Player var1) {
      switch ((9693 * 9694 & 1) != 0 ? -1774152970 : -1353718116) {
         case -1774152970:
            throw null;
         case -1353718116:
            return this.states.getOrDefault(_jvm_bridge_94(var1.getName()), _jvm_bridge_95());
         default:
            throw null;
      }
   }

   private void _native_api_46(String var1, PlayerPreferenceStore.State var2) {
      if ((6477 * 6478 & 1) != 0) {
         throw null;
      } else {
         try (
            Connection var3 = _jvm_bridge_96(
               new String(
                  new char[]{
                     (char)(11122 ^ 11029),
                     (char)('멌' ^ '먭'),
                     (char)(12855 ^ 12890),
                     (char)('슣' ^ '싆'),
                     (char)('\uedc6' ^ '\uedb6'),
                     (char)(8087 ^ 8187),
                     (char)(30748 ^ 30845),
                     (char)('첊' ^ '쳳'),
                     (char)(7686 ^ 7723),
                     (char)(20493 ^ 20605),
                     (char)('誇' ^ '諵'),
                     (char)(13016 ^ 12989),
                     (char)(5756 ^ 5658),
                     (char)(23538 ^ 23447),
                     (char)('褶' ^ '襄'),
                     (char)('ꭑ' ^ 'ꬴ'),
                     (char)('\ue6bc' ^ '\ue6d2'),
                     (char)(22565 ^ 22598),
                     (char)(19502 ^ 19531),
                     (char)(7593 ^ 7642),
                     (char)(29682 ^ 29660),
                     (char)(26613 ^ 26513),
                     (char)(19945 ^ 19851)
                  }
               )
            );
            PreparedStatement var4 = var3.prepareStatement(_str_75e3fa(23, 1103810014));
         ) {
            _jvm_bridge_97(var4, var1, var2);
            var4.executeUpdate();
         } catch (RuntimeException | SQLException var11) {
            this.logger
               .log(
                  Level.SEVERE,
                  new String(
                     new char[]{
                        (char)('윛' ^ '쌆'),
                        (char)('谛' ^ '蠮'),
                        (char)('\ueba7' ^ '\ueb87'),
                        (char)('隲' ^ '鋱'),
                        (char)('놤' ^ '떐'),
                        (char)('ꚠ' ^ 'ꊐ'),
                        (char)('\udbb8' ^ '\udf83'),
                        (char)('蛉' ^ '苷'),
                        (char)(30898 ^ 31987),
                        (char)('쿄' ^ '쮈'),
                        (char)(4581 ^ 4549),
                        (char)('聱' ^ '萰'),
                        (char)('靋' ^ '鍵'),
                        (char)('\ue899' ^ '\uecdc'),
                        (char)(23543 ^ 24503),
                        (char)('퉥' ^ '확'),
                        (char)(27637 ^ 28616),
                        (char)('섍' ^ '씵'),
                        (char)('찥' ^ '졧'),
                        (char)('\uef14' ^ '\ueb58'),
                        (char)(9241 ^ 9273),
                        (char)(12699 ^ 13731),
                        (char)('킰' ^ '풃'),
                        (char)('\ue315' ^ '\ue755'),
                        (char)('\ueb16' ^ '\uef28'),
                        (char)('贠' ^ '褒'),
                        (char)('햆' ^ '퇍'),
                        (char)('ꑃ' ^ 'ꁶ'),
                        (char)(7215 ^ 7183),
                        (char)(9660 ^ 8577),
                        (char)('骔' ^ '麤'),
                        (char)(15704 ^ 14617),
                        (char)('\ued6c' ^ '\ue92e'),
                        (char)('ꅃ' ^ 'ꔃ'),
                        (char)(16147 ^ 15149),
                        (char)(16044 ^ 14997),
                        (char)('\udf69' ^ '\udb53'),
                        (char)('鉋' ^ '陳')
                     }
                  ),
                  (Throwable)var11
               );
         }
      }
   }

   private void _native_api_47(int var1) {
      switch ((6911 * 6912 & 1) != 0 ? 1360433588 : -1326576728) {
         case -1326576728:
            this.lastStyle = Math.max(-230257570 + 230257570, var1 - (-1155915360 ^ -1155915359));
            return;
         case 1360433588:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_48(Player var1) {
      switch ((2172 * 2173 & 1) != 0 ? -118412516 : -667132131) {
         case -667132131:
            return Math.min(this.lastStyle, _jvm_bridge_99(_jvm_bridge_98(this, var1)));
         case -118412516:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_49(Player var1) {
      switch ((2821 * 2822 & 1) != 0 ? -1583549583 : 917759778) {
         case -1583549583:
            throw null;
         case 917759778:
            return _jvm_bridge_100(this, var1) + (-1300707879 ^ -1300707880);
         default:
            throw null;
      }
   }

   private void _native_api_50(Player var1, int var2) {
      switch ((5411 * 5412 & 1) != 0 ? -76362027 : -1863771721) {
         case -1863771721:
            int var3 = switch (var2 <= -62042194 + 62042195 ? -1472540744 : 41427615) {
               case -1472540744 -> {
                  yield -371006878 ^ -371006878;
                  switch (-660104742) {
                     case -660104742:
                     default:
                        throw null;
                  }
               }
               case 41427615 -> Math.min(this.lastStyle, var2 - (-143411506 + 143411507));
               default -> throw null;
            };
            _jvm_bridge_102(this, var1, _jvm_bridge_101(var3));
            return;
         case -76362027:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_51(Player var1, GameplayPreferences.Flag var2) {
      switch ((9714 * 9715 & 1) != 0 ? -1308603613 : 783344133) {
         case -1308603613:
            throw null;
         case 783344133:
            return ((switch ((_jvm_bridge_104(_jvm_bridge_103(this, var1)) & _jvm_bridge_105(var2)) != 0 ? -1801458733 : -1088563307) {
               case -1801458733 -> {
                  yield (203489063 ^ -203489062) + ((203489063 & -203489062) << 1);
                  switch (-1916808552) {
                     case -1916808552:
                     default:
                        throw null;
                  }
               }
               case -1088563307 -> (51711084 ^ -51711084) + ((51711084 & -51711084) << 1);
               default -> throw null;
            }) != 0);
         default:
            throw null;
      }
   }

   private boolean _native_api_52(Player var1, GameplayPreferences.Flag var2) {
      switch ((8975 * 8976 & 1) != 0 ? 8812893 : 329889379) {
         case 8812893:
            throw null;
         case 329889379:
            int var3 = _jvm_bridge_106(var2);

            return ((switch ((_jvm_bridge_109(_jvm_bridge_108(this, var1, _jvm_bridge_107(var3))) & var3) != 0 ? 1064875429 : 1605420743) {
               case 1064875429 -> {
                  yield (39132814 ^ -39132813) + ((39132814 & -39132813) << 1);
                  switch (1244428110) {
                     case 1244428110:
                     default:
                        throw null;
                  }
               }
               case 1605420743 -> -168777081 + 168777081;
               default -> throw null;
            }) != 0);
         default:
            throw null;
      }
   }

   private void _native_api_53(Player var1, GameplayPreferences.Flag var2, boolean var3) {
      switch ((8962 * 8963 & 1) != 0 ? 51019431 : 1143202397) {
         case 51019431:
            throw null;
         case 1143202397:
            int var4 = _jvm_bridge_110(var2);
            _jvm_bridge_112(this, var1, _jvm_bridge_111(var3, var4));
            return;
         default:
            throw null;
      }
   }

   private String _native_api_54(Player var1) {
      switch ((5688 * 5689 & 1) != 0 ? 277847142 : 1282129232) {
         case 277847142:
            throw null;
         case 1282129232:
            return _jvm_bridge_114(_jvm_bridge_113(this, var1));
         default:
            throw null;
      }
   }

   private void _native_api_55(Player var1, String var2) {
      switch ((2338 * 2339 & 1) != 0 ? -1650071656 : 920770276) {
         case -1650071656:
            throw null;
         case 920770276:
            switch (var2 != null ? 1001936194 : -1054063760) {
               case 1001936194:
                  switch (_jvm_bridge_115(var2) == null ? 420993093 : -1751891711) {
                     case -1751891711:
                        break;
                     case 420993093:
                        throw new IllegalArgumentException(
                           new String(
                              new char[]{
                                 (char)(18392 ^ 18321),
                                 (char)('鬺' ^ '魔'),
                                 (char)(10832 ^ 10790),
                                 (char)('\ue994' ^ '\ue9f5'),
                                 (char)(23894 ^ 23866),
                                 (char)('镜' ^ '锵'),
                                 (char)(11617 ^ 11525),
                                 (char)('툩' ^ '툉'),
                                 (char)(28801 ^ 28917),
                                 (char)(32485 ^ 32384),
                                 (char)(32175 ^ 32195),
                                 (char)('铦' ^ '钃'),
                                 (char)('\uec7d' ^ '\uec0d'),
                                 (char)('밓' ^ '뱼'),
                                 (char)('菚' ^ '莨'),
                                 (char)('빘' ^ '븬'),
                                 (char)('\ue4a4' ^ '\ue484'),
                                 (char)(24291 ^ 24209),
                                 (char)(11448 ^ 11485),
                                 (char)('쬬' ^ '쭝'),
                                 (char)(17947 ^ 18030),
                                 (char)(7391 ^ 7354),
                                 (char)(10989 ^ 10910),
                                 (char)('믩' ^ '뮝'),
                                 (char)('쐞' ^ '쑻'),
                                 (char)('솫' ^ '쇙')
                              }
                           )
                        );
                     default:
                        throw null;
                  }
               case -1054063760:
                  _jvm_bridge_117(this, var1, _jvm_bridge_116(var2));
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_56() {
      if ((1214 * 1215 & 1) != 0) {
         throw null;
      } else {
         synchronized (this) {
            if (this.closed) {
               return;
            }

            this.closed = ((51992458 ^ 51992459) != 0);
            this.writer.shutdown();
         }

         try {
            if (!this.writer.awaitTermination(-422557367435975123L ^ -422557367435975128L, TimeUnit.SECONDS)) {
               this.logger
                  .severe(
                     new String(
                        new char[]{
                           (char)('膲' ^ '薪'),
                           (char)(25500 ^ 26543),
                           (char)(22826 ^ 23914),
                           (char)(30291 ^ 29293),
                           (char)('환' ^ '퉪'),
                           (char)('芒' ^ '蛙'),
                           (char)(13500 ^ 12425),
                           (char)('鼰' ^ '鼐'),
                           (char)('퀃' ^ '퐾'),
                           (char)(13127 ^ 14199),
                           (char)('\ue75f' ^ '\ue31e'),
                           (char)('횗' ^ '틕'),
                           (char)('ꉒ' ^ 'ꘒ'),
                           (char)('\ue9c3' ^ '\uedfd'),
                           (char)(32332 ^ 31349),
                           (char)(10267 ^ 11297),
                           (char)(8839 ^ 9919),
                           (char)('쫾' ^ '쫞'),
                           (char)('흥' ^ '퍘'),
                           (char)('ꘑ' ^ 'ꈤ'),
                           (char)('쾛' ^ '쾻'),
                           (char)(7695 ^ 6732),
                           (char)('鯽' ^ '龼'),
                           (char)(13655 ^ 12648),
                           (char)('뤄' ^ '봱'),
                           (char)(5501 ^ 4422),
                           (char)(30872 ^ 31904),
                           (char)('雪' ^ '雊'),
                           (char)('힛' ^ '폚'),
                           (char)(21018 ^ 22052),
                           (char)('轡' ^ '謤'),
                           (char)(15685 ^ 14597),
                           (char)('냢' ^ '듒'),
                           (char)('뱕' ^ '롨'),
                           (char)('뒃' ^ '낻'),
                           (char)('\ue57e' ^ '\ue13c'),
                           (char)('苗' ^ '蚛'),
                           (char)(4382 ^ 5471),
                           (char)('ꥨ' ^ '괧'),
                           (char)('흢' ^ '흂'),
                           (char)('ꜗ' ^ 'ꌠ'),
                           (char)(8023 ^ 7015),
                           (char)('퓍' ^ '퓭'),
                           (char)(13639 ^ 13682),
                           (char)(15279 ^ 15247),
                           (char)(26930 ^ 28019)
                        }
                     )
                  );
               this.writer.shutdownNow();
            }
         } catch (InterruptedException var3) {
            this.writer.shutdownNow();
            Thread.currentThread().interrupt();
         }
      }
   }

   private static Pattern _jvm_bridge_57() {
      return _f_3d9a05();
   }

   private static YamlConfiguration _jvm_bridge_58(File var0) {
      return ConfigApi.loadConfiguration(var0);
   }

   private static boolean _jvm_bridge_59(Object var0) {
      return kolbasa9351286740(var0);
   }

   private static int _jvm_bridge_60(GameplayPreferences.Flag var0) {
      return kolbasa1098652374(var0);
   }

   private static boolean _jvm_bridge_61(Object var0) {
      return kolbasa9351286740(var0);
   }

   private static int _jvm_bridge_62(GameplayPreferences.Flag var0) {
      return kolbasa1098652374(var0);
   }

   private static boolean _jvm_bridge_63(Object var0) {
      return kolbasa9351286740(var0);
   }

   private static int _jvm_bridge_64(GameplayPreferences.Flag var0) {
      return kolbasa1098652374(var0);
   }

   private static int _jvm_bridge_65(Object var0) {
      return kolbasa6512879430(var0);
   }

   private static String _jvm_bridge_66(String var0) {
      return kolbasa2068971354(var0);
   }

   private static String _jvm_bridge_67(String var0) {
      return kolbasa4326017958(var0);
   }

   private static boolean _jvm_bridge_68(PlayerPreferenceStore.State var0, Object var1) {
      return var0.equals(var1);
   }

   private static boolean _jvm_bridge_69() {
      return SqlStorage.mysql();
   }

   private static void _jvm_bridge_70(PreparedStatement var0, String var1, PlayerPreferenceStore.State var2) {
      bind(var0, var1, var2);
   }

   private static int _jvm_bridge_71(GameplayPreferences.Flag var0) {
      return var0.ordinal();
   }

   private static Pattern _jvm_bridge_72() {
      return _f_50f912();
   }

   private static String _jvm_bridge_73(String var0) {
      return kolbasa4326017958(var0);
   }

   private static PlayerPreferenceStore.State _jvm_bridge_74() {
      return _f_9ce516();
   }

   private static boolean _jvm_bridge_75(PlayerPreferenceStore.State var0, Object var1) {
      return var0.equals(var1);
   }

   private static Runnable _jvm_bridge_76(PlayerPreferenceStore var0, String var1, PlayerPreferenceStore.State var2) {
      return _lambda_bridge_30(var0, var1, var2);
   }

   private static PlayerPreferenceStore.State _jvm_bridge_77(PlayerPreferenceStore.State var0, String var1) {
      return var0.withRequester(var1);
   }

   private static int _jvm_bridge_78(PlayerPreferenceStore.State var0) {
      return var0.flags();
   }

   private static int _jvm_bridge_79(PlayerPreferenceStore.State var0) {
      return var0.flags();
   }

   private static PlayerPreferenceStore.State _jvm_bridge_80(PlayerPreferenceStore.State var0, int var1) {
      return var0.withFlags(var1);
   }

   private static int _jvm_bridge_81(PlayerPreferenceStore.State var0) {
      return var0.flags();
   }

   private static PlayerPreferenceStore.State _jvm_bridge_82(PlayerPreferenceStore.State var0, int var1) {
      return var0.withFlags(var1);
   }

   private static PlayerPreferenceStore.State _jvm_bridge_83(PlayerPreferenceStore.State var0, int var1) {
      return var0.withStyle(var1);
   }

   private static void _jvm_bridge_84(PlayerPreferenceStore var0, String var1, PlayerPreferenceStore.State var2) {
      var0.persist(var1, var2);
   }

   private static ThreadFactory _jvm_bridge_85() {
      return PlayerPreferenceStore::kolbasa2194608537;
   }

   private static Runnable _jvm_bridge_86(PlayerPreferenceStore var0, String var1, PlayerPreferenceStore.State var2) {
      return var0::kolbasa1709538642;
   }

   private static UnaryOperator _jvm_bridge_87(int var0) {
      return PlayerPreferenceStore::kolbasa9605784321;
   }

   private static UnaryOperator _jvm_bridge_88(int var0) {
      return PlayerPreferenceStore::kolbasa3684921750;
   }

   private static UnaryOperator _jvm_bridge_89(boolean var0, int var1) {
      return PlayerPreferenceStore::kolbasa9840762153;
   }

   private static UnaryOperator _jvm_bridge_90(String var0) {
      return PlayerPreferenceStore::kolbasa1369047825;
   }

   private static int _jvm_bridge_91(PlayerPreferenceStore.State var0) {
      return var0.style();
   }

   private static int _jvm_bridge_92(PlayerPreferenceStore.State var0) {
      return var0.flags();
   }

   private static String _jvm_bridge_93(PlayerPreferenceStore.State var0) {
      return var0.requester();
   }

   private static String _jvm_bridge_94(String var0) {
      return kolbasa4326017958(var0);
   }

   private static PlayerPreferenceStore.State _jvm_bridge_95() {
      return _f_57e9f4();
   }

   private static Connection _jvm_bridge_96(String var0) {
      return SqlStorage.open(var0);
   }

   private static void _jvm_bridge_97(PreparedStatement var0, String var1, PlayerPreferenceStore.State var2) {
      bind(var0, var1, var2);
   }

   private static PlayerPreferenceStore.State _jvm_bridge_98(PlayerPreferenceStore var0, Player var1) {
      return var0.state(var1);
   }

   private static int _jvm_bridge_99(PlayerPreferenceStore.State var0) {
      return var0.style();
   }

   private static int _jvm_bridge_100(PlayerPreferenceStore var0, Player var1) {
      return var0.style(var1);
   }

   private static UnaryOperator _jvm_bridge_101(int var0) {
      return _lambda_bridge_31(var0);
   }

   private static PlayerPreferenceStore.State _jvm_bridge_102(PlayerPreferenceStore var0, Player var1, UnaryOperator var2) {
      return var0.kolbasa5137026984(var1, var2);
   }

   private static PlayerPreferenceStore.State _jvm_bridge_103(PlayerPreferenceStore var0, Player var1) {
      return var0.state(var1);
   }

   private static int _jvm_bridge_104(PlayerPreferenceStore.State var0) {
      return var0.flags();
   }

   private static int _jvm_bridge_105(GameplayPreferences.Flag var0) {
      return kolbasa1098652374(var0);
   }

   private static int _jvm_bridge_106(GameplayPreferences.Flag var0) {
      return kolbasa1098652374(var0);
   }

   private static UnaryOperator _jvm_bridge_107(int var0) {
      return _lambda_bridge_32(var0);
   }

   private static PlayerPreferenceStore.State _jvm_bridge_108(PlayerPreferenceStore var0, Player var1, UnaryOperator var2) {
      return var0.kolbasa5137026984(var1, var2);
   }

   private static int _jvm_bridge_109(PlayerPreferenceStore.State var0) {
      return var0.flags();
   }

   private static int _jvm_bridge_110(GameplayPreferences.Flag var0) {
      return kolbasa1098652374(var0);
   }

   private static UnaryOperator _jvm_bridge_111(boolean var0, int var1) {
      return _lambda_bridge_33(var0, var1);
   }

   private static PlayerPreferenceStore.State _jvm_bridge_112(PlayerPreferenceStore var0, Player var1, UnaryOperator var2) {
      return var0.kolbasa5137026984(var1, var2);
   }

   private static PlayerPreferenceStore.State _jvm_bridge_113(PlayerPreferenceStore var0, Player var1) {
      return var0.state(var1);
   }

   private static String _jvm_bridge_114(PlayerPreferenceStore.State var0) {
      return var0.requester();
   }

   private static String _jvm_bridge_115(String var0) {
      return kolbasa2068971354(var0);
   }

   private static UnaryOperator _jvm_bridge_116(String var0) {
      return _lambda_bridge_34(var0);
   }

   private static PlayerPreferenceStore.State _jvm_bridge_117(PlayerPreferenceStore var0, Player var1, UnaryOperator var2) {
      return var0.kolbasa5137026984(var1, var2);
   }

   private static record State(int style, int flags, @Nullable String requester) {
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
      private static String[] _c_8a22d;
      private static byte[][] _b_d0148e;

      PlayerPreferenceStore.State withStyle(int var1) {
         return this._native_api_14(var1);
      }

      PlayerPreferenceStore.State withFlags(int var1) {
         return this._native_api_15(var1);
      }

      PlayerPreferenceStore.State withRequester(@Nullable String var1) {
         return this._native_api_16(var1);
      }

      @Override
      public final String toString() {
         return this._native_api_17();
      }

      @Override
      public final int hashCode() {
         return this._native_api_18();
      }

      @Override
      public final boolean equals(Object var1) {
         return this._native_api_19(var1);
      }

      public int style() {
         return this._native_api_20();
      }

      public int flags() {
         return this._native_api_21();
      }

      @Nullable
      public String requester() {
         return this._native_api_22();
      }

      private static void _sec_428b82() {
      }

      static {
         _native_clinit_23();
      }

      private static String _str_577ac6(int var0, int var1) {
         String var2 = _c_8a22d[var0];
         switch (var2 != null ? -1562412686 : -423926661) {
            case -1562412686:
               return var2;
            case -423926661:
               byte[] var3 = _b_d0148e[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  56,
                  -34,
                  -112,
                  -25,
                  13,
                  112,
                  -33,
                  -121,
                  70,
                  -12,
                  -20,
                  20,
                  -103,
                  -71,
                  52,
                  117,
                  79,
                  -8,
                  -5,
                  89,
                  -46,
                  -23,
                  10,
                  -122,
                  27,
                  -125,
                  -85,
                  -16,
                  -12,
                  87,
                  -52,
                  -78
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -1972671942 : -15961320) {
                     case -1972671942:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (1941567730) {
                           case 1941567730:
                              continue;
                           default:
                              throw null;
                        }
                     case -15961320:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_8a22d[var0] = var7;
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
         _b_d0148e[0] = new byte[]{-49, -58, -4, -89, -71, 125, -72, -53, -2, -73, -115, 85, 52, -80};
         _b_d0148e[1] = new byte[]{-67, -45, -40, 53, -112, 121, -61, 85, -61, -20, -75, -56, 0, -68, 124, -73, -124, -14, -90, -117, 85, -16, 68, 88};
         _b_d0148e[2] = new byte[]{-97, -13, -124, -117, -23, 79, -35, -23, -68};
         _b_d0148e[3] = new byte[]{82, -18, 90, 125, 40, 77, 22};
         _b_d0148e[4] = new byte[]{-26, -106, 36, -37, -57};
         _b_d0148e[5] = new byte[]{11, -126, -5, -67, 62, 45};
      }

      private PlayerPreferenceStore.State _native_api_14(int var1) {
         switch ((6548 * 6549 & 1) != 0 ? -1679341894 : 1981106767) {
            case -1679341894:
               throw null;
            case 1981106767:
               return new PlayerPreferenceStore.State(var1, this.flags, this.requester);
            default:
               throw null;
         }
      }

      private PlayerPreferenceStore.State _native_api_15(int var1) {
         switch ((6574 * 6575 & 1) != 0 ? -1021607357 : 1156317946) {
            case -1021607357:
               throw null;
            case 1156317946:
               return new PlayerPreferenceStore.State(this.style, var1, this.requester);
            default:
               throw null;
         }
      }

      private PlayerPreferenceStore.State _native_api_16(String var1) {
         switch ((4792 * 4793 & 1) != 0 ? 2137498270 : -954903077) {
            case -954903077:
               return new PlayerPreferenceStore.State(this.style, this.flags, var1);
            case 2137498270:
               throw null;
            default:
               throw null;
         }
      }

      private String _native_api_17() {
         switch ((3121 * 3122 & 1) != 0 ? 803855590 : -1016261366) {
            case -1016261366:
               return _jvm_bridge_24(this);
            case 803855590:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_18() {
         switch ((5084 * 5085 & 1) != 0 ? 108624515 : 482456444) {
            case 108624515:
               throw null;
            case 482456444:
               return _jvm_bridge_25(this);
            default:
               throw null;
         }
      }

      private boolean _native_api_19(Object var1) {
         switch ((2733 * 2734 & 1) != 0 ? 1131294077 : -1784722796) {
            case -1784722796:
               return _jvm_bridge_26(this, var1);
            case 1131294077:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_20() {
         switch ((5878 * 5879 & 1) != 0 ? -463138314 : -2129891519) {
            case -2129891519:
               return this.style;
            case -463138314:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_21() {
         switch ((3972 * 3973 & 1) != 0 ? 550058490 : 1808075893) {
            case 550058490:
               throw null;
            case 1808075893:
               return this.flags;
            default:
               throw null;
         }
      }

      private String _native_api_22() {
         switch ((4513 * 4514 & 1) != 0 ? 2107428327 : 1906847692) {
            case 1906847692:
               return this.requester;
            case 2107428327:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_23() {
         _c_8a22d = new String[6];
         _b_d0148e = new byte[6][];
         _str_chunk_0();
         _sec_428b82();
      }

      private static String _jvm_bridge_24(PlayerPreferenceStore.State var0) {
         return ("PlayerPreferenceStore.State[style=" + (var0).style() + ", flags=" + (var0).flags() + ", requester=" + (var0).requester() + "]");
      }

      private static int _jvm_bridge_25(PlayerPreferenceStore.State var0) {
         return java.util.Objects.hash((var0).style(), (var0).flags(), (var0).requester());
      }

      private static boolean _jvm_bridge_26(PlayerPreferenceStore.State var0, Object var1) {
         return ((var1) instanceof PlayerPreferenceStore.State _o && java.util.Objects.equals((var0).style(), _o.style()) && java.util.Objects.equals((var0).flags(), _o.flags()) && java.util.Objects.equals((var0).requester(), _o.requester()));
      }
   }
}
