package t.me.bruhstudio.bruhfunsettings.setting.config;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import org.bukkit.configuration.file.YamlConfiguration;

final class SettingsWriter {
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
   private static String[] _c_bed6c1;
   private static byte[][] _b_20aa17;

   private SettingsWriter() {
   }

   static void save(YamlConfiguration var0, Path var1) throws IOException {
      _native_api_6(var0, var1);
   }

   private static void _sec_6d7932() {
   }

   static {
      _native_clinit_7();
   }

   private static String _str_f3fd84(int var0, int var1) {
      String var2 = _c_bed6c1[var0];
      switch (var2 != null ? -245525632 : -1864010136) {
         case -1864010136:
            byte[] var3 = _b_20aa17[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -32,
               -82,
               33,
               64,
               16,
               39,
               97,
               -14,
               110,
               71,
               57,
               -40,
               -56,
               58,
               96,
               -30,
               14,
               -115,
               -113,
               -111,
               5,
               -57,
               107,
               -69,
               74,
               -4,
               -116,
               79,
               55,
               117,
               -37,
               -4
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1953095065 : 1032862333) {
                  case 1032862333:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_bed6c1[var0] = var7;
                     return var7;
                  case 1953095065:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (688525760) {
                        case 688525760:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case -245525632:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_20aa17[0] = new byte[]{-47, 39, 92, 94, 98, -69, 23, -32, 16, -107, 73, -57, -93, -94};
      _b_20aa17[1] = new byte[]{36, -55, 123, -52, -52, 68, 111, 126, -86, 53, 114, 90, 16, 85, 58, 126, -124, -19, -64, 29, -61, -76, 55, 59};
      _b_20aa17[2] = new byte[]{33, -123, 38, 114, -110, 30, 112, -62, -14};
      _b_20aa17[3] = new byte[]{-29, -94, -7, -124, 92, 38, -70};
      _b_20aa17[4] = new byte[]{31, 109, -118, 34, -5};
      _b_20aa17[5] = new byte[]{104, -20, 69, 68, -104, 100};
   }

   private static void _native_api_6(YamlConfiguration var0, Path var1) {
      if ((8699 * 8700 & 1) != 0) {
         throw null;
      } else {
         Files.createDirectories(var1.getParent());
         Path var2 = Files.createTempFile(
            var1.getParent(),
            new String(
               new char[]{
                  (char)('\ued6b' ^ '\ued45'),
                  (char)('꼂' ^ '꽱'),
                  (char)('\ue3be' ^ '\ue3db'),
                  (char)('鶄' ^ '鷰'),
                  (char)('ꀀ' ^ 'ꁴ'),
                  (char)(22020 ^ 22125),
                  (char)('쨑' ^ '쩿'),
                  (char)(5359 ^ 5256),
                  (char)('꿿' ^ '꾌'),
                  (char)(26050 ^ 26095)
               }
            ),
            new String(new char[]{(char)(7322 ^ 7348), (char)(24761 ^ 24781), (char)(14665 ^ 14628), (char)(23592 ^ 23640)})
         );

         try {
            var0.save(var2.toFile());
            CopyOption[] var10002 = new CopyOption[623828197 ^ 623828199];
            var10002[2043694933 ^ 2043694933] = StandardCopyOption.ATOMIC_MOVE;
            var10002[-165527496 ^ -165527495] = StandardCopyOption.REPLACE_EXISTING;
            Files.move(var2, var1, var10002);
         } finally {
            Files.deleteIfExists(var2);
         }
      }
   }

   private static void _native_clinit_7() {
      _c_bed6c1 = new String[6];
      _b_20aa17 = new byte[6][];
      _str_chunk_0();
      _sec_6d7932();
   }
}
