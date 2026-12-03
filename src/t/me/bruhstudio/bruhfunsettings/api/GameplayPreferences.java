package t.me.bruhstudio.bruhfunsettings.api;

import java.nio.charset.StandardCharsets;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;

public interface GameplayPreferences {
   boolean enabled(Player var1, GameplayPreferences.Flag var2);

   boolean toggle(Player var1, GameplayPreferences.Flag var2);

   void enabled(Player var1, GameplayPreferences.Flag var2, boolean var3);

   @Nullable
   String teleportRequester(Player var1);

   void teleportRequester(Player var1, @Nullable String var2);

   public static enum Flag {
      AUTO_BOTTLE_EXP,
      CLAN_CHAT,
      CLAN_TPA;

      private static final GameplayPreferences.Flag[] $VALUES = $values();
      private static String[] _c_2c9c16 = new String[3];
      private static byte[][] _b_848330 = new byte[3][];

      private static GameplayPreferences.Flag[] $values() {
         return _native_api_15();
      }

      static {
         _str_chunk_0();
      }

      private static GameplayPreferences.Flag[] _f_4972da() {
         return $VALUES;
      }

      private static GameplayPreferences.Flag _f_f5cadb() {
         return AUTO_BOTTLE_EXP;
      }

      private static GameplayPreferences.Flag _f_af7829() {
         return CLAN_CHAT;
      }

      private static GameplayPreferences.Flag _f_3bb373() {
         return CLAN_TPA;
      }

      private static String _str_b54bfc(int var0, int var1) {
         String var2 = _c_2c9c16[var0];
         switch (var2 != null ? -1187876533 : -838969261) {
            case -1187876533:
               return var2;
            case -838969261:
               byte[] var3 = _b_848330[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -6,
                  37,
                  49,
                  95,
                  -33,
                  -99,
                  -49,
                  123,
                  -41,
                  104,
                  -52,
                  -42,
                  118,
                  112,
                  -84,
                  -76,
                  -58,
                  -93,
                  -125,
                  17,
                  -42,
                  116,
                  11,
                  89,
                  -74,
                  42,
                  -47,
                  4,
                  34,
                  33,
                  4,
                  -112
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 948288769 : 1658645670) {
                     case 948288769:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (1148399452) {
                           case 1148399452:
                              continue;
                           default:
                              throw null;
                        }
                     case 1658645670:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_2c9c16[var0] = var7;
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
         _b_848330[0] = new byte[]{70, 18, 124, 106, 125, -67, -103, 85, 126, 70, -112, -13, -50, 74, -27};
         _b_848330[1] = new byte[]{18, 104, 64, -11, 43, -33, -73, -34, 40};
         _b_848330[2] = new byte[]{87, -15, 6, 87, 110, 81, -23, 124};
      }

      private static GameplayPreferences.Flag[] _native_api_13() {
         switch ((5841 * 5842 & 1) != 0 ? -1652410085 : 1415312583) {
            case -1652410085:
               throw null;
            case 1415312583:
               return (GameplayPreferences.Flag[])_jvm_bridge_16().clone();
            default:
               throw null;
         }
      }

      private static GameplayPreferences.Flag _native_api_14(String var0) {
         switch ((3722 * 3723 & 1) != 0 ? -582097640 : 1334601636) {
            case -582097640:
               throw null;
            case 1334601636:
               return Enum.valueOf(GameplayPreferences.Flag.class, var0);
            default:
               throw null;
         }
      }

      private static GameplayPreferences.Flag[] _native_api_15() {
         switch ((8644 * 8645 & 1) != 0 ? 1404922545 : 1423661759) {
            case 1404922545:
               throw null;
            case 1423661759:
               GameplayPreferences.Flag[] var10000 = new GameplayPreferences.Flag[1390439364 ^ 1390439367];
               var10000[-1586313910 ^ -1586313910] = _jvm_bridge_17();
               var10000[-542931579 ^ -542931580] = _jvm_bridge_18();
               var10000[(178684853 ^ -178684851) + ((178684853 & -178684851) << 1)] = _jvm_bridge_19();
               return var10000;
            default:
               throw null;
         }
      }

      private static GameplayPreferences.Flag[] _jvm_bridge_16() {
         return _f_4972da();
      }

      private static GameplayPreferences.Flag _jvm_bridge_17() {
         return _f_f5cadb();
      }

      private static GameplayPreferences.Flag _jvm_bridge_18() {
         return _f_af7829();
      }

      private static GameplayPreferences.Flag _jvm_bridge_19() {
         return _f_3bb373();
      }
   }
}
