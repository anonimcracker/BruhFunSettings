package t.me.bruhstudio.bruhfunsettings.config.helper;

import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.logging.Logger;
import java.util.stream.Stream;
import org.bukkit.Material;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.block.implementation.Section;
import t.me.bruhstudio.bruhfunsettings.util.TimeUtil;

public final class Values {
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
   private final Section root;
   private final Logger log;
   private final String file;
   private static String[] _c_8be937;
   private static byte[][] _b_20c13;

   public Values(Section var1, Logger var2, String var3) {
      this.root = var1;
      this.log = var2;
      this.file = var3;
   }

   public String string(String var1) {
      return this._native_api_23(var1);
   }

   public String required(String var1) {
      return this._native_api_24(var1);
   }

   public int integer(String var1) {
      return this._native_api_25(var1);
   }

   public double number(String var1) {
      return this._native_api_26(var1);
   }

   public boolean flag(String var1) {
      return this._native_api_27(var1);
   }

   public long ticks(String var1) {
      return this._native_api_28(var1);
   }

   public long durationSeconds(String var1) {
      return this._native_api_29(var1);
   }

   @Nullable
   public Material material(String var1) {
      return this._native_api_30(var1);
   }

   public List<String> strings(String var1) {
      return this._native_api_31(var1);
   }

   public Values section(String var1) {
      return this._native_api_32(var1);
   }

   public boolean has(String var1) {
      return this._native_api_33(var1);
   }

   public Section raw() {
      return this._native_api_34();
   }

   private Duration duration(String var1) {
      return this._native_api_35(var1);
   }

   private ConfigException invalid(String var1, String var2) {
      return this._native_api_36(var1, var2);
   }

   private static Predicate _lambda_bridge_15(Class var0) {
      return _jvm_bridge_37(var0);
   }

   private static Function _lambda_bridge_16(Class var0) {
      return _jvm_bridge_38(var0);
   }

   private static void _sec_c57041() {
   }

   static {
      _native_clinit_39();
   }

   private static String _str_41aa06(int var0, int var1) {
      String var2 = _c_8be937[var0];
      switch (var2 != null ? 586692952 : -1002874168) {
         case -1002874168:
            byte[] var3 = _b_20c13[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -93,
               -25,
               98,
               -64,
               73,
               -110,
               97,
               -83,
               -15,
               -108,
               57,
               33,
               90,
               74,
               -115,
               11,
               56,
               51,
               95,
               90,
               92,
               -118,
               -51,
               -54,
               90,
               -91,
               11,
               -48,
               -98,
               -67,
               89,
               -37
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -333450345 : -1773861494) {
                  case -1773861494:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_8be937[var0] = var7;
                     return var7;
                  case -333450345:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1385047492) {
                        case 1385047492:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 586692952:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_20c13[0] = new byte[]{-76, 105, 15, -60, 29, 9, 7, -91, -87, 65, 89, 36, 23, -43};
      _b_20c13[1] = new byte[]{-35, -49, 40, 86, 47, -66, 127, 59, -113, -87, 98, -71, 56, 106, -57, -115, 8, 28, 0, -52, 32, -74, -127, 80};
      _b_20c13[2] = new byte[]{9, -24, 117, -24, -96, -113, 96, -121, 6};
      _b_20c13[3] = new byte[]{-45, 33, -86, 30, 118, 89, -86};
      _b_20c13[4] = new byte[]{-102, -7, -39, -72, 100};
      _b_20c13[5] = new byte[]{-33, 109, 9, -34, 53, 25};
   }

   private String _native_api_23(String var1) {
      switch ((1488 * 1489 & 1) != 0 ? -1431540450 : -2063596277) {
         case -2063596277:
            String var2 = _jvm_bridge_40(this.root, var1);
            switch (var2 != null ? -1837770457 : 1161003522) {
               case -1837770457:
                  return var2;
               case 1161003522:
                  throw _jvm_bridge_41(
                     this,
                     var1,
                     new String(
                        new char[]{
                           (char)(22782 ^ 23744),
                           (char)(12821 ^ 13859),
                           (char)('鎦' ^ '鞞'),
                           (char)(14225 ^ 13221),
                           (char)('\udd66' ^ '\ud956'),
                           (char)(29031 ^ 30044),
                           (char)(4405 ^ 5381),
                           (char)(20951 ^ 21910),
                           (char)(31098 ^ 32054),
                           (char)(23759 ^ 23791),
                           (char)(6509 ^ 7468),
                           (char)(30884 ^ 31974),
                           (char)(19560 ^ 18472),
                           (char)('\ue130' ^ '\ue50e'),
                           (char)('餅' ^ '鴿'),
                           (char)('\uef39' ^ '\ueb09')
                        }
                     )
                  );
               default:
                  throw null;
            }
         case -1431540450:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_24(String var1) {
      switch ((8673 * 8674 & 1) != 0 ? 338715975 : 1818569006) {
         case 338715975:
            throw null;
         case 1818569006:
            String var2 = _jvm_bridge_42(this.root, var1);
            switch (var2 != null ? 1416008602 : -840500362) {
               case 1416008602:
                  switch (!var2.isBlank() ? 796763762 : -982711877) {
                     case -982711877:
                        break;
                     case 796763762:
                        return var2.trim();
                     default:
                        throw null;
                  }
               case -840500362:
                  String var3 = this.file;
                  throw new ConfigException(
                     var3
                        + new String(
                           new char[]{
                              (char)('鹞' ^ '鹤'),
                              (char)('쮔' ^ '쮴'),
                              (char)('굄' ^ 'ꥺ'),
                              (char)('쌘' ^ '윩'),
                              (char)(11891 ^ 10812),
                              (char)('鶪' ^ '馝'),
                              (char)(16446 ^ 17422),
                              (char)(13260 ^ 14222),
                              (char)('쩄' ^ '칱'),
                              (char)(19544 ^ 18531),
                              (char)(25617 ^ 24669),
                              (char)(26780 ^ 27809),
                              (char)('\ue0eb' ^ '\ue4a0'),
                              (char)(13722 ^ 12707),
                              (char)(17484 ^ 17516),
                              (char)('輌' ^ '謶'),
                              (char)(16807 ^ 17820),
                              (char)('\uaac5' ^ '꺋'),
                              (char)(18869 ^ 19954),
                              (char)(8950 ^ 8918)
                           }
                        )
                        + var1
                        + new String(
                           new char[]{
                              (char)(12930 ^ 12962),
                              (char)(8134 ^ 7160),
                              (char)(27599 ^ 28557),
                              (char)(29848 ^ 28889),
                              (char)('쇝' ^ '얞'),
                              (char)(28974 ^ 30060),
                              (char)('믞' ^ '뾟'),
                              (char)('雚' ^ '銘'),
                              (char)('긛' ^ 'ꨩ'),
                              (char)('ꄮ' ^ 'ꕭ'),
                              (char)(8801 ^ 9812),
                              (char)('꠆' ^ '걄')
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

   private int _native_api_25(String var1) {
      switch ((4792 * 4793 & 1) != 0 ? 31066342 : 1770525093) {
         case 31066342:
            throw null;
         case 1770525093:
            switch (_jvm_bridge_43(this.root, var1) ? -1541296001 : -1164253938) {
               case -1541296001:
                  return _jvm_bridge_44(this.root, var1);
               case -1164253938:
                  throw _jvm_bridge_45(
                     this,
                     var1,
                     new String(
                        new char[]{
                           (char)(17769 ^ 16727),
                           (char)(23810 ^ 22836),
                           (char)(23084 ^ 24084),
                           (char)(52145 ^ 53125),
                           (char)(19065 ^ 20041),
                           (char)(31174 ^ 32253),
                           (char)(20513 ^ 21535),
                           (char)(18536 ^ 19497),
                           (char)(5394 ^ 4446),
                           (char)(26277 ^ 26245),
                           (char)(16331 ^ 15245),
                           (char)(56762 ^ 55695),
                           (char)(39730 ^ 40713),
                           (char)(43501 ^ 44499),
                           (char)(29268 ^ 30305),
                           (char)(26779 ^ 26811),
                           (char)(45144 ^ 46111),
                           (char)(32790 ^ 33838),
                           (char)(45282 ^ 46243),
                           (char)(34730 ^ 33681),
                           (char)(11893 ^ 10827)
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

   private double _native_api_26(String var1) {
      switch ((6346 * 6347 & 1) != 0 ? -1943906059 : 1440469812) {
         case -1943906059:
            throw null;
         case 1440469812:
            switch (_jvm_bridge_46(this.root, var1) ? -122522580 : 1769457924) {
               case -122522580:
                  switch (Double.isFinite(_jvm_bridge_47(this.root, var1)) ? 1151871532 : 1866819085) {
                     case 1151871532:
                        return _jvm_bridge_48(this.root, var1);
                     case 1866819085:
                        break;
                     default:
                        throw null;
                  }
               case 1769457924:
                  throw _jvm_bridge_49(
                     this,
                     var1,
                     new String(
                        new char[]{
                           (char)(9967 ^ 8913),
                           (char)('쉒' ^ '왤'),
                           (char)(20732 ^ 21700),
                           (char)('\ua4cf' ^ 'ꃻ'),
                           (char)('띳' ^ '덃'),
                           (char)('팗' ^ '휬'),
                           (char)(16164 ^ 15130),
                           (char)('鲝' ^ '飜'),
                           (char)('ꧥ' ^ '궩'),
                           (char)(31754 ^ 31786),
                           (char)('쫧' ^ '컝'),
                           (char)('茴' ^ '蜊'),
                           (char)('\uef8d' ^ '\uebb0'),
                           (char)(15194 ^ 16239),
                           (char)(20915 ^ 22004),
                           (char)(14056 ^ 13013),
                           (char)(15927 ^ 14857),
                           (char)(20927 ^ 21898),
                           (char)(22497 ^ 22465),
                           (char)(12798 ^ 13753),
                           (char)('銃' ^ '隻'),
                           (char)('鹔' ^ '騕'),
                           (char)(19960 ^ 18883),
                           (char)(19290 ^ 20324)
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

   private boolean _native_api_27(String var1) {
      switch ((2498 * 2499 & 1) != 0 ? -974463871 : 2052002922) {
         case -974463871:
            throw null;
         case 2052002922:
            switch (_jvm_bridge_50(this.root, var1) ? 719725466 : -1383876227) {
               case -1383876227:
                  throw _jvm_bridge_52(
                     this,
                     var1,
                     new String(
                        new char[]{
                           (char)(13146 ^ 14180),
                           (char)('\uea15' ^ '\uee23'),
                           (char)('\ue530' ^ '\ue108'),
                           (char)('\ue93e' ^ '\ued0a'),
                           (char)(9965 ^ 8925),
                           (char)('\ued87' ^ '\ue9bc'),
                           (char)(24675 ^ 25634),
                           (char)('쬲' ^ '콽'),
                           (char)(9962 ^ 9930),
                           (char)(17287 ^ 17381),
                           (char)('봴' ^ '뵛'),
                           (char)(27163 ^ 27252),
                           (char)(20575 ^ 20531),
                           (char)('萧' ^ '葂'),
                           (char)(29721 ^ 29816),
                           (char)('딠' ^ '땎')
                        }
                     )
                  );
               case 719725466:
                  return _jvm_bridge_51(this.root, var1);
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private long _native_api_28(String var1) {
      switch ((908 * 909 & 1) != 0 ? -1535686647 : 1290344142) {
         case -1535686647:
            throw null;
         case 1290344142:
            Duration var2 = _jvm_bridge_53(this, var1);
            return var2.toMillis() / (-8159346640831023915L ^ -8159346640831023897L);
         default:
            throw null;
      }
   }

   private long _native_api_29(String var1) {
      switch ((2870 * 2871 & 1) != 0 ? 359375319 : 1784359764) {
         case 359375319:
            throw null;
         case 1784359764:
            Duration var2 = _jvm_bridge_54(this, var1);
            return var2.toSeconds();
         default:
            throw null;
      }
   }

   private Material _native_api_30(String var1) {
      switch ((7410 * 7411 & 1) != 0 ? -845015754 : -503527276) {
         case -845015754:
            throw null;
         case -503527276:
            String var2 = _jvm_bridge_55(this.root, var1);
            switch (var2 != null ? 1186353657 : -480572654) {
               case 1186353657:
                  switch (!var2.isBlank() ? 177562015 : -1433377484) {
                     case -1433377484:
                        break;
                     case 177562015:
                        Material var3 = Material.matchMaterial(var2.trim().toUpperCase(Locale.ROOT));
                        switch (var3 == null ? -652276692 : -434729129) {
                           case -652276692:
                              throw _jvm_bridge_56(
                                 this,
                                 var1,
                                 new String(
                                    new char[]{
                                       (char)('쿀' ^ '쯽'),
                                       (char)(31308 ^ 32377),
                                       (char)(13915 ^ 12905),
                                       (char)(6671 ^ 7738),
                                       (char)('끠' ^ '될'),
                                       (char)(19358 ^ 20387),
                                       (char)(18184 ^ 17219),
                                       (char)('ꈖ' ^ '\ua62f'),
                                       (char)(25048 ^ 25080),
                                       (char)(29748 ^ 28680),
                                       (char)('訁' ^ '踱'),
                                       (char)(14492 ^ 15582),
                                       (char)('\ue83b' ^ '\uec0e'),
                                       (char)(20259 ^ 19299),
                                       (char)('\ud87a' ^ '\udc42'),
                                       (char)('쳫' ^ '죛'),
                                       (char)('\udcdf' ^ '\ud8e4')
                                    }
                                 )
                              );
                           case -434729129:
                              return var3;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case -480572654:
                  throw _jvm_bridge_57(
                     this,
                     var1,
                     new String(
                        new char[]{
                           (char)('\uecf2' ^ '\ue8cc'),
                           (char)(5405 ^ 4395),
                           (char)(32327 ^ 31359),
                           (char)(29813 ^ 28737),
                           (char)('ꁱ' ^ 'ꑁ'),
                           (char)('\udf8a' ^ '\udbb1'),
                           (char)('멱' ^ '븰'),
                           (char)('긴' ^ 'ꩻ'),
                           (char)(19240 ^ 19208),
                           (char)(16449 ^ 17533),
                           (char)('\udc78' ^ '\ud848'),
                           (char)(16389 ^ 17479),
                           (char)(4143 ^ 5146),
                           (char)(18225 ^ 17265),
                           (char)('\ued4f' ^ '\ue977'),
                           (char)('ꨣ' ^ '긓'),
                           (char)(5077 ^ 6126)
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

   private List<String> _native_api_31(String var1) {
      switch ((5531 * 5532 & 1) != 0 ? 959378578 : -321562112) {
         case -321562112:
            Object var3 = _jvm_bridge_58(this.root, var1);
            switch (var3 instanceof List ? -608850192 : -331405877) {
               case -608850192:
                  List var2 = (List)var3;
                  Stream var10000 = var2.stream();
                  Objects.requireNonNull(String.class);
                  switch (var10000.allMatch(_jvm_bridge_59(String.class)) ? -44029061 : 878818692) {
                     case -44029061:
                        var10000 = var2.stream();
                        Objects.requireNonNull(String.class);
                        return var10000.<String>map(_jvm_bridge_60(String.class)).toList();
                     case 878818692:
                        break;
                     default:
                        throw null;
                  }
               case -331405877:
                  throw _jvm_bridge_61(
                     this,
                     var1,
                     new String(
                        new char[]{
                           (char)(7505 ^ 6511),
                           (char)('雱' ^ '鋇'),
                           (char)('鲺' ^ '颂'),
                           (char)('뿣' ^ '믗'),
                           (char)('첛' ^ '좫'),
                           (char)('뷡' ^ '맚'),
                           (char)(10797 ^ 11884),
                           (char)('鉑' ^ '阞'),
                           (char)('鱤' ^ '鱄'),
                           (char)(26975 ^ 27934),
                           (char)('떛' ^ '놤'),
                           (char)('틼' ^ '후'),
                           (char)('ꁘ' ^ 'ꐙ'),
                           (char)(20073 ^ 19031),
                           (char)('걨' ^ 'ꡒ'),
                           (char)('뵅' ^ '뵥'),
                           (char)(11060 ^ 12149),
                           (char)('ꩂ' ^ '글'),
                           (char)('쀵' ^ '쑵'),
                           (char)(32468 ^ 31466),
                           (char)(20072 ^ 19026)
                        }
                     )
                  );
               default:
                  throw null;
            }
         case 959378578:
            throw null;
         default:
            throw null;
      }
   }

   private Values _native_api_32(String var1) {
      switch ((4558 * 4559 & 1) != 0 ? 1819911790 : 1909350610) {
         case 1819911790:
            throw null;
         case 1909350610:
            Section var2 = _jvm_bridge_62(this.root, var1);
            switch (var2 != null ? 551491804 : -908140854) {
               case -908140854:
                  String var3 = this.file;
                  throw new ConfigException(
                     var3
                        + new String(
                           new char[]{
                              (char)('짻' ^ '직'),
                              (char)('쟚' ^ '쟺'),
                              (char)('飞' ^ '鳠'),
                              (char)(17687 ^ 16678),
                              (char)(6575 ^ 7648),
                              (char)('십' ^ '웚'),
                              (char)('콅' ^ '쭵'),
                              (char)('씧' ^ '셥'),
                              (char)('섖' ^ '씣'),
                              (char)(15690 ^ 14705),
                              (char)(24676 ^ 25640),
                              (char)(21502 ^ 22467),
                              (char)('\ue76a' ^ '\ue35a'),
                              (char)(23651 ^ 22572),
                              (char)('ꎣ' ^ 'ꎃ'),
                              (char)(21310 ^ 22399),
                              (char)('봗' ^ '뤢'),
                              (char)('쐀' ^ '쀺'),
                              (char)(22907 ^ 23869),
                              (char)('꣎' ^ '곶'),
                              (char)('衋' ^ '谄'),
                              (char)(30090 ^ 30122)
                           }
                        )
                        + var1
                        + new String(
                           new char[]{
                              (char)('욡' ^ '욁'),
                              (char)('ꡰ' ^ '걎'),
                              (char)(7331 ^ 6369),
                              (char)('\ued65' ^ '\ue924'),
                              (char)(21128 ^ 22219),
                              (char)('\uaaff' ^ '꺽'),
                              (char)('\ua7e0' ^ 'ꎡ'),
                              (char)(28484 ^ 27398),
                              (char)('꼇' ^ 'ꬵ'),
                              (char)(22206 ^ 21245),
                              (char)('줏' ^ '촺'),
                              (char)(19261 ^ 20351)
                           }
                        )
                  );
               case 551491804:
                  return new Values(var2, this.log, this.file);
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private boolean _native_api_33(String var1) {
      switch ((1365 * 1366 & 1) != 0 ? -1927484228 : 669444508) {
         case -1927484228:
            throw null;
         case 669444508:
            return _jvm_bridge_63(this.root, var1);
         default:
            throw null;
      }
   }

   private Section _native_api_34() {
      switch ((4269 * 4270 & 1) != 0 ? 102512317 : 1499252013) {
         case 102512317:
            throw null;
         case 1499252013:
            return this.root;
         default:
            throw null;
      }
   }

   private Duration _native_api_35(String var1) {
      switch ((7068 * 7069 & 1) != 0 ? 1977093004 : 356111898) {
         case 356111898:
            String var2 = _jvm_bridge_64(this.root, var1);
            Duration var3 = _jvm_bridge_65(var2);
            switch (var3 != null ? 899559892 : -1568030458) {
               case -1568030458:
                  throw _jvm_bridge_66(
                     this,
                     var1,
                     new String(
                        new char[]{
                           (char)('쨖' ^ '츫'),
                           (char)(32253 ^ 31176),
                           (char)(13031 ^ 14037),
                           (char)(26952 ^ 28029),
                           (char)('麴' ^ '髴'),
                           (char)('\ue1fd' ^ '\ue5c0'),
                           (char)('\udbd1' ^ '\udfe1'),
                           (char)(22029 ^ 21058),
                           (char)(8018 ^ 8050),
                           (char)(26267 ^ 25263),
                           (char)(7361 ^ 6394),
                           (char)('퀎' ^ '퐶'),
                           (char)('\ued4b' ^ '\ue909'),
                           (char)(23174 ^ 24243),
                           (char)(20085 ^ 19022),
                           (char)(8689 ^ 9661),
                           (char)('숕' ^ '온'),
                           (char)(28098 ^ 27132),
                           (char)('뎫' ^ '럪'),
                           (char)('꼒' ^ 'ꭐ'),
                           (char)(8031 ^ 6931)
                        }
                     )
                  );
               case 899559892:
                  return var3;
               default:
                  throw null;
            }
         case 1977093004:
            throw null;
         default:
            throw null;
      }
   }

   private ConfigException _native_api_36(String var1, String var2) {
      switch ((4336 * 4337 & 1) != 0 ? 253605596 : -1435652270) {
         case -1435652270:
            String var3 = this.file;
            return new ConfigException(
               var3
                  + new String(new char[]{(char)(11068 ^ 11014), (char)('趡' ^ '趁')})
                  + var1
                  + new String(new char[]{(char)('\ue2e5' ^ '\ue2c9'), (char)('\ue8bd' ^ '\ue89d')})
                  + var2
            );
         case 253605596:
            throw null;
         default:
            throw null;
      }
   }

   private static Predicate _jvm_bridge_37(Class var0) {
      return var0::isInstance;
   }

   private static Function _jvm_bridge_38(Class var0) {
      return var0::cast;
   }

   private static void _native_clinit_39() {
      _c_8be937 = new String[6];
      _b_20c13 = new byte[6][];
      _str_chunk_0();
      _sec_c57041();
   }

   private static String _jvm_bridge_40(Section var0, String var1) {
      return var0.getString(var1);
   }

   private static ConfigException _jvm_bridge_41(Values var0, String var1, String var2) {
      return var0.invalid(var1, var2);
   }

   private static String _jvm_bridge_42(Section var0, String var1) {
      return var0.getString(var1);
   }

   private static boolean _jvm_bridge_43(Section var0, String var1) {
      return var0.isInt(var1);
   }

   private static Integer _jvm_bridge_44(Section var0, String var1) {
      return var0.getInt(var1);
   }

   private static ConfigException _jvm_bridge_45(Values var0, String var1, String var2) {
      return var0.invalid(var1, var2);
   }

   private static boolean _jvm_bridge_46(Section var0, String var1) {
      return var0.isNumber(var1);
   }

   private static Double _jvm_bridge_47(Section var0, String var1) {
      return var0.getDouble(var1);
   }

   private static Double _jvm_bridge_48(Section var0, String var1) {
      return var0.getDouble(var1);
   }

   private static ConfigException _jvm_bridge_49(Values var0, String var1, String var2) {
      return var0.invalid(var1, var2);
   }

   private static boolean _jvm_bridge_50(Section var0, String var1) {
      return var0.isBoolean(var1);
   }

   private static Boolean _jvm_bridge_51(Section var0, String var1) {
      return var0.getBoolean(var1);
   }

   private static ConfigException _jvm_bridge_52(Values var0, String var1, String var2) {
      return var0.invalid(var1, var2);
   }

   private static Duration _jvm_bridge_53(Values var0, String var1) {
      return var0.duration(var1);
   }

   private static Duration _jvm_bridge_54(Values var0, String var1) {
      return var0.duration(var1);
   }

   private static String _jvm_bridge_55(Section var0, String var1) {
      return var0.getString(var1);
   }

   private static ConfigException _jvm_bridge_56(Values var0, String var1, String var2) {
      return var0.invalid(var1, var2);
   }

   private static ConfigException _jvm_bridge_57(Values var0, String var1, String var2) {
      return var0.invalid(var1, var2);
   }

   private static Object _jvm_bridge_58(Section var0, String var1) {
      return var0.get(var1);
   }

   private static Predicate _jvm_bridge_59(Class var0) {
      return _lambda_bridge_15(var0);
   }

   private static Function _jvm_bridge_60(Class var0) {
      return _lambda_bridge_16(var0);
   }

   private static ConfigException _jvm_bridge_61(Values var0, String var1, String var2) {
      return var0.invalid(var1, var2);
   }

   private static Section _jvm_bridge_62(Section var0, String var1) {
      return var0.getSection(var1);
   }

   private static boolean _jvm_bridge_63(Section var0, String var1) {
      return var0.contains(var1);
   }

   private static String _jvm_bridge_64(Section var0, String var1) {
      return var0.getString(var1);
   }

   private static Duration _jvm_bridge_65(String var0) {
      return TimeUtil.parse(var0);
   }

   private static ConfigException _jvm_bridge_66(Values var0, String var1, String var2) {
      return var0.invalid(var1, var2);
   }
}
