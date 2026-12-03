package t.me.bruhstudio.bruhfunsettings.setting.config;

import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import t.me.bruhstudio.bruhfunsettings.api.SettingsScope;

final class DocumentScope implements SettingsScope {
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
   private final SettingsDocument document;
   private final String prefix;
   private final SettingsRegistry.Renderer renderer;
   private static String[] _c_b9f6de;
   private static byte[][] _b_e7fd97;

   DocumentScope(SettingsDocument var1, String var2, SettingsRegistry.Renderer var3) {
      this.document = var1;
      this.prefix = var2;
      this.renderer = var3;
   }

   @Override
   public boolean contains(String var1) {
      return this._native_api_28(var1);
   }

   @Override
   public Object raw(String var1) {
      return this._native_api_29(var1);
   }

   @Override
   public void reload() {
      this._native_api_30();
   }

   @Override
   public AutoCloseable onReload(Runnable var1) {
      return this._native_api_31(var1);
   }

   @Override
   public SettingsScope section(String var1) {
      return this._native_api_32(var1);
   }

   @Override
   public Set<String> keys(String var1) {
      return this._native_api_33(var1);
   }

   @Override
   public String string(String var1) {
      return this._native_api_34(var1);
   }

   @Override
   public int integer(String var1) {
      return this._native_api_35(var1);
   }

   @Override
   public long longNumber(String var1) {
      return this._native_api_36(var1);
   }

   @Override
   public double decimal(String var1) {
      return this._native_api_37(var1);
   }

   @Override
   public boolean flag(String var1) {
      return this._native_api_38(var1);
   }

   @Override
   public List<String> strings(String var1) {
      return this._native_api_39(var1);
   }

   @Override
   public String text(Player var1, String var2, Map<String, String> var3) {
      return this._native_api_40(var1, var2, var3);
   }

   private String key(String var1) {
      return this._native_api_41(var1);
   }

   private Object require(String var1) {
      return this._native_api_42(var1);
   }

   private IllegalArgumentException error(String var1, String var2) {
      return this._native_api_43(var1, var2);
   }

   private static Consumer _lambda_bridge_19(LinkedHashSet var0) {
      return _jvm_bridge_46(var0);
   }

   private static Predicate _lambda_bridge_20() {
      return _jvm_bridge_47();
   }

   private static Function _lambda_bridge_21(Class var0) {
      return _jvm_bridge_48(var0);
   }

   private static void _sec_dd7bc4() {
   }

   static {
      _native_clinit_49();
   }

   private static String _str_c239c9(int var0, int var1) {
      String var2 = _c_b9f6de[var0];
      switch (var2 != null ? -1301929767 : 306763937) {
         case -1301929767:
            return var2;
         case 306763937:
            byte[] var3 = _b_e7fd97[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -5, -86, 92, -7, 0, -23, 73, 41, 120, 24, 70, -84, -124, 91, -30, -74, -100, 40, -89, -16, 70, 114, 47, 24, 23, -53, -50, -59, 31, 11, -104, 63
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -2108127380 : -1686682884) {
                  case -2108127380:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-844113775) {
                        case -844113775:
                           continue;
                        default:
                           throw null;
                     }
                  case -1686682884:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_b9f6de[var0] = var7;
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
      _b_e7fd97[0] = new byte[]{-118, 61, 120, -123, 50, 107, 102, 89, 70, -44, 111, -47, -81, -35};
      _b_e7fd97[1] = new byte[]{-37, -1, 93, 23, 56, -72, 28, -57, 88, 88, 86, 76, -72, 6, -29, 72, -14, 122, -77, 30, 100, 51, 40, -6};
      _b_e7fd97[2] = new byte[]{69, 49, 3, -87, -3, 96, 0, 123, -101};
      _b_e7fd97[3] = new byte[]{-41, -36, -34, 95, 99, -110, -56};
      _b_e7fd97[4] = new byte[]{20, -17, -95, -7, -5};
      _b_e7fd97[5] = new byte[]{-85, -49, 127, -97, 80, -115};
   }

   private boolean _native_api_28(String var1) {
      switch ((5741 * 5742 & 1) != 0 ? -1994999799 : -1723367684) {
         case -1994999799:
            throw null;
         case -1723367684:
            return _jvm_bridge_51(this.document, _jvm_bridge_50(this, var1));
         default:
            throw null;
      }
   }

   private Object _native_api_29(String var1) {
      switch ((2462 * 2463 & 1) != 0 ? 1601884906 : -927800948) {
         case -927800948:
            return _jvm_bridge_53(_jvm_bridge_52(this, var1));
         case 1601884906:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_30() {
      switch ((3666 * 3667 & 1) != 0 ? -201050152 : -120055924) {
         case -201050152:
            throw null;
         case -120055924:
            _jvm_bridge_54(this.document);
            return;
         default:
            throw null;
      }
   }

   private AutoCloseable _native_api_31(Runnable var1) {
      switch ((8210 * 8211 & 1) != 0 ? -2098428170 : 1400996397) {
         case -2098428170:
            throw null;
         case 1400996397:
            return _jvm_bridge_55(this.document, var1);
         default:
            throw null;
      }
   }

   private SettingsScope _native_api_32(String var1) {
      switch ((8762 * 8763 & 1) != 0 ? 509333978 : -110131671) {
         case -110131671:
            _jvm_bridge_56(this, var1);
            return new DocumentScope(this.document, _jvm_bridge_57(this, var1), this.renderer);
         case 509333978:
            throw null;
         default:
            throw null;
      }
   }

   private Set<String> _native_api_33(String var1) {
      switch ((7058 * 7059 & 1) != 0 ? 1517688813 : 1622615648) {
         case 1517688813:
            throw null;
         case 1622615648:
            Object var2 = _jvm_bridge_58(this, var1);
            switch (var2 instanceof ConfigurationSection ? 594431285 : 732834685) {
               case 594431285:
                  ConfigurationSection var3 = (ConfigurationSection)var2;
                  return Collections.unmodifiableSet(new LinkedHashSet<>(var3.getKeys(((-38604892 + 38604892) != 0))));
               case 732834685:
                  switch (var2 instanceof Map ? -1178831846 : 775627287) {
                     case -1178831846:
                        Map var4 = (Map)var2;
                        LinkedHashSet var5 = new LinkedHashSet();
                        var4.keySet().forEach(_jvm_bridge_59(var5));
                        return Collections.unmodifiableSet(var5);
                     case 775627287:
                        throw _jvm_bridge_60(
                           this,
                           var1,
                           new String(
                              new char[]{
                                 (char)(7128 ^ 8166),
                                 (char)(12034 ^ 11060),
                                 (char)('앯' ^ '셗'),
                                 (char)('ꭊ' ^ '꽾'),
                                 (char)('騻' ^ '鸋'),
                                 (char)('꧟' ^ '귤'),
                                 (char)('놾' ^ '떎'),
                                 (char)(16264 ^ 15305),
                                 (char)(7694 ^ 6722),
                                 (char)('\ue9f6' ^ '\ue9d6'),
                                 (char)(12057 ^ 11096),
                                 (char)(23055 ^ 24122),
                                 (char)('\ud9cf' ^ '\uddf5'),
                                 (char)('믹' ^ '뾿'),
                                 (char)(8359 ^ 9375),
                                 (char)(26573 ^ 25474)
                              }
                           )
                        );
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

   private String _native_api_34(String var1) {
      switch ((5693 * 5694 & 1) != 0 ? -1086389956 : -1608454312) {
         case -1608454312:
            Object var2 = _jvm_bridge_61(this, var1);
            switch (var2 instanceof String ? 1339923197 : 1377591503) {
               case 1339923197:
                  return (String)var2;
               case 1377591503:
                  throw _jvm_bridge_62(
                     this,
                     var1,
                     new String(
                        new char[]{
                           (char)(9804 ^ 8818),
                           (char)(16751 ^ 17753),
                           (char)(13730 ^ 12698),
                           (char)(15927 ^ 14851),
                           (char)(26682 ^ 27658),
                           (char)('ꗡ' ^ 'ꇚ'),
                           (char)('脸' ^ '蔈'),
                           (char)(11652 ^ 10693),
                           (char)('骛' ^ '黗'),
                           (char)(27686 ^ 27654),
                           (char)('謼' ^ '载'),
                           (char)(31091 ^ 32049),
                           (char)('\ue61d' ^ '\ue25d'),
                           (char)('頯' ^ '鰑'),
                           (char)(30398 ^ 29316),
                           (char)('谴' ^ '蠄')
                        }
                     )
                  );
               default:
                  throw null;
            }
         case -1086389956:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_35(String var1) {
      switch ((5878 * 5879 & 1) != 0 ? 1111111672 : 2125682727) {
         case 1111111672:
            throw null;
         case 2125682727:
            long var2 = _jvm_bridge_63(this, var1);
            switch (var2 >= (4239879523747485564L ^ -4239879525645953156L) ? -2112846217 : 2053058957) {
               case -2112846217:
                  switch (var2 <= (-1196019908445614166L ^ -1196019909680549803L) ? 1186704513 : -888457803) {
                     case -888457803:
                        break;
                     case 1186704513:
                        return (int)var2;
                     default:
                        throw null;
                  }
               case 2053058957:
                  throw _jvm_bridge_64(
                     this,
                     var1,
                     new String(
                        new char[]{
                           (char)(46421 ^ 45331),
                           (char)(7391 ^ 6378),
                           (char)(37692 ^ 38663),
                           (char)(25311 ^ 26337),
                           (char)(20024 ^ 18957),
                           (char)(26500 ^ 26532),
                           (char)(58947 ^ 57860),
                           (char)(5535 ^ 4519),
                           (char)(28848 ^ 29937),
                           (char)(13337 ^ 12322),
                           (char)(39941 ^ 38971),
                           (char)(9394 ^ 9362),
                           (char)(55069 ^ 54063),
                           (char)(35643 ^ 36614),
                           (char)(53936 ^ 54917),
                           (char)(55562 ^ 55594),
                           (char)(39541 ^ 40513),
                           (char)(8521 ^ 9585),
                           (char)(9390 ^ 8350),
                           (char)(27045 ^ 28058),
                           (char)(6980 ^ 8052),
                           (char)(7210 ^ 6173),
                           (char)(18162 ^ 17100),
                           (char)(45847 ^ 46890),
                           (char)(11409 ^ 10401),
                           (char)(21885 ^ 21853),
                           (char)(5762 ^ 5867),
                           (char)(24678 ^ 24584),
                           (char)(7847 ^ 7891)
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

   private long _native_api_36(String var1) {
      switch ((3540 * 3541 & 1) != 0 ? -1893704379 : -571704118) {
         case -1893704379:
            throw null;
         case -571704118:
            Object var2 = _jvm_bridge_65(this, var1);
            switch (!(var2 instanceof Byte) ? 1721371896 : 1236921831) {
               case 1721371896:
                  switch (!(var2 instanceof Short) ? 831904569 : 1258839265) {
                     case 831904569:
                        switch (!(var2 instanceof Integer) ? 1281660329 : 647996740) {
                           case 647996740:
                              break;
                           case 1281660329:
                              switch (!(var2 instanceof Long) ? -1458443016 : -642844684) {
                                 case -1458443016:
                                    throw _jvm_bridge_66(
                                       this,
                                       var1,
                                       new String(
                                          new char[]{
                                             (char)(25339 ^ 26309),
                                             (char)('쪬' ^ '캚'),
                                             (char)(16107 ^ 15059),
                                             (char)('鏒' ^ '韦'),
                                             (char)('뢕' ^ '벥'),
                                             (char)(23031 ^ 24012),
                                             (char)('\udd02' ^ '\ud93c'),
                                             (char)(22386 ^ 21299),
                                             (char)('\udfed' ^ '\udba1'),
                                             (char)(6844 ^ 6812),
                                             (char)(29903 ^ 28809),
                                             (char)('셷' ^ '앂'),
                                             (char)('됇' ^ '뀼'),
                                             (char)('蓎' ^ '胰'),
                                             (char)('\udc29' ^ '\ud81c'),
                                             (char)('먼' ^ '먜'),
                                             (char)(18081 ^ 17126),
                                             (char)(5462 ^ 4462),
                                             (char)('풃' ^ '탂'),
                                             (char)('轮' ^ '譕'),
                                             (char)(29832 ^ 28854)
                                          }
                                       )
                                    );
                                 case -642844684:
                                    return ((Number)var2).longValue();
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 1258839265:
                        break;
                     default:
                        throw null;
                  }
               case 1236921831:
                  return ((Number)var2).longValue();
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private double _native_api_37(String var1) {
      switch ((4948 * 4949 & 1) != 0 ? 985017150 : 404765898) {
         case 404765898:
            Object var3 = _jvm_bridge_67(this, var1);
            switch (var3 instanceof Number ? -717845567 : -1997348621) {
               case -717845567:
                  Number var2 = (Number)var3;
                  switch (Double.isFinite(var2.doubleValue()) ? -714763522 : 896334221) {
                     case -714763522:
                        return var2.doubleValue();
                     case 896334221:
                        break;
                     default:
                        throw null;
                  }
               case -1997348621:
                  throw _jvm_bridge_68(
                     this,
                     var1,
                     new String(
                        new char[]{
                           (char)(22431 ^ 21409),
                           (char)(6094 ^ 5112),
                           (char)(15990 ^ 14926),
                           (char)('ꕇ' ^ 'ꅳ'),
                           (char)('속' ^ '얽'),
                           (char)('뤀' ^ '봻'),
                           (char)(32025 ^ 31015),
                           (char)(17784 ^ 16697),
                           (char)(8963 ^ 10063),
                           (char)('퇛' ^ '퇻'),
                           (char)(11151 ^ 12213),
                           (char)('눆' ^ '똸'),
                           (char)(23372 ^ 24433),
                           (char)(23048 ^ 24125),
                           (char)('Ꙇ' ^ 'ꈁ'),
                           (char)('괾' ^ '꤃'),
                           (char)('蟱' ^ '菏'),
                           (char)(32674 ^ 31639),
                           (char)('诘' ^ '诸'),
                           (char)(6406 ^ 7489),
                           (char)(19885 ^ 18837),
                           (char)('쮀' ^ '쿁'),
                           (char)('댡' ^ '뜚'),
                           (char)(23625 ^ 22647)
                        }
                     )
                  );
               default:
                  throw null;
            }
         case 985017150:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_38(String var1) {
      switch ((2443 * 2444 & 1) != 0 ? -1276026172 : 799351326) {
         case -1276026172:
            throw null;
         case 799351326:
            Object var2 = _jvm_bridge_69(this, var1);
            switch (var2 instanceof Boolean ? 123368053 : -518579912) {
               case -518579912:
                  throw _jvm_bridge_70(
                     this,
                     var1,
                     new String(
                        new char[]{
                           (char)('쎛' ^ '장'),
                           (char)('\ueeff' ^ '\ueac9'),
                           (char)('\ue038' ^ '\ue400'),
                           (char)(19203 ^ 20279),
                           (char)('뻺' ^ '뫊'),
                           (char)(32464 ^ 31467),
                           (char)('\ue331' ^ '\ue770'),
                           (char)(6371 ^ 7340),
                           (char)(19209 ^ 19241),
                           (char)(15972 ^ 15878),
                           (char)(26882 ^ 26989),
                           (char)('鳨' ^ '鲇'),
                           (char)(10184 ^ 10148),
                           (char)('\uec7c' ^ '\uec19'),
                           (char)(20708 ^ 20613),
                           (char)(31953 ^ 31935)
                        }
                     )
                  );
               case 123368053:
                  return (Boolean)var2;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private List<String> _native_api_39(String var1) {
      switch ((4960 * 4961 & 1) != 0 ? -684810180 : -863604178) {
         case -863604178:
            Object var3 = _jvm_bridge_71(this, var1);
            switch (var3 instanceof List ? 23816266 : 1783475821) {
               case 23816266:
                  List var2 = (List)var3;
                  switch (!var2.stream().anyMatch(_jvm_bridge_72()) ? -1237491004 : 1354868902) {
                     case -1237491004:
                        Stream var10000 = var2.stream();
                        Objects.requireNonNull(String.class);
                        return var10000.<String>map(_jvm_bridge_73(String.class)).toList();
                     case 1354868902:
                        break;
                     default:
                        throw null;
                  }
               case 1783475821:
                  throw _jvm_bridge_74(
                     this,
                     var1,
                     new String(
                        new char[]{
                           (char)('ꌽ' ^ '꜃'),
                           (char)('차' ^ '젞'),
                           (char)('쳍' ^ '죵'),
                           (char)(7702 ^ 6690),
                           (char)(6438 ^ 7446),
                           (char)(18567 ^ 19644),
                           (char)('ꐏ' ^ 'ꁎ'),
                           (char)('츷' ^ '쩸'),
                           (char)('\ue41e' ^ '\ue43e'),
                           (char)('ꡞ' ^ '갟'),
                           (char)('긕' ^ 'ꨪ'),
                           (char)('\uebf5' ^ '\uefcd'),
                           (char)(6738 ^ 7699),
                           (char)('\ue2f3' ^ '\ue6cd'),
                           (char)('\ue43e' ^ '\ue004'),
                           (char)(30239 ^ 30271),
                           (char)(28923 ^ 29882),
                           (char)('쑌' ^ '쀎'),
                           (char)('ꄘ' ^ 'ꕘ'),
                           (char)(31804 ^ 30722),
                           (char)(23211 ^ 24209)
                        }
                     )
                  );
               default:
                  throw null;
            }
         case -684810180:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_40(Player var1, String var2, Map<String, String> var3) {
      switch ((1802 * 1803 & 1) != 0 ? 203790225 : -1848436310) {
         case -1848436310:
            return this.renderer.render(var1, _jvm_bridge_75(this, var2), var3);
         case 203790225:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_41(String var1) {
      switch ((5613 * 5614 & 1) != 0 ? 1604545878 : -1641765155) {
         case -1641765155:
            switch (var1 == null ? 161809571 : 1373322718) {
               case 161809571:
                  throw new IllegalArgumentException(
                     new String(
                        new char[]{
                           (char)(5843 ^ 4844),
                           (char)('蔖' ^ '腕'),
                           (char)(11789 ^ 10831),
                           (char)('\ue3ec' ^ '\ue7a0'),
                           (char)('釕' ^ '釵'),
                           (char)('\udf7f' ^ '\udb42'),
                           (char)(17401 ^ 18377),
                           (char)('ꪕ' ^ '껔'),
                           (char)(28576 ^ 27618),
                           (char)('\ue2c2' ^ '\ue682'),
                           (char)('\ue8bc' ^ '\uec82'),
                           (char)(6586 ^ 7555),
                           (char)('\ueb58' ^ '\uef62'),
                           (char)(19161 ^ 20193),
                           (char)('\ueb0f' ^ '\ueb2f'),
                           (char)(16701 ^ 17664),
                           (char)('鲁' ^ '颴'),
                           (char)('\uea91' ^ '\ueab1'),
                           (char)(22569 ^ 23658),
                           (char)('飲' ^ '鳈'),
                           (char)(11470 ^ 10494),
                           (char)(23201 ^ 24214),
                           (char)('봇' ^ '뤷'),
                           (char)(31774 ^ 30755)
                        }
                     )
                  );
               case 1373322718:
                  switch (this.prefix.isEmpty() ? -1017802562 : 773461066) {
                     case -1017802562:
                        switch (-1996395218) {
                           case -1996395218:
                              return var1;
                           default:
                              throw null;
                        }
                     case 773461066:
                        switch (var1.isEmpty() ? -2123872207 : -947760225) {
                           case -2123872207:
                              switch (-1552665657) {
                                 case -1552665657:
                                    return this.prefix;
                                 default:
                                    throw null;
                              }
                           case -947760225:
                              String var2 = this.prefix;
                              return var2 + new String(new char[]{(char)(20971 ^ 20933)}) + var1;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 1604545878:
            throw null;
         default:
            throw null;
      }
   }

   private Object _native_api_42(String var1) {
      switch ((1919 * 1920 & 1) != 0 ? -1753314198 : -594354783) {
         case -1753314198:
            throw null;
         case -594354783:
            return _jvm_bridge_77(this.document, _jvm_bridge_76(this, var1));
         default:
            throw null;
      }
   }

   private IllegalArgumentException _native_api_43(String var1, String var2) {
      switch ((6638 * 6639 & 1) != 0 ? 1072220728 : -491855116) {
         case -491855116:
            return _jvm_bridge_79(this.document, _jvm_bridge_78(this, var1), var2);
         case 1072220728:
            throw null;
         default:
            throw null;
      }
   }

   private static boolean _native_api_44(Object var0) {
      switch ((8811 * 8812 & 1) != 0 ? -2013903365 : -840034645) {
         case -2013903365:
            throw null;
         case -840034645:
            return ((switch (!(var0 instanceof String) ? 2042616200 : 127881966) {
               case 127881966 -> -98103969 + 98103969;
               case 2042616200 -> {
                  yield -112939683 + 112939684;
                  switch (-90488848) {
                     case -90488848:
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

   private static void _native_api_45(LinkedHashSet var0, Object var1) {
      switch ((6629 * 6630 & 1) != 0 ? 195789051 : -1191563351) {
         case -1191563351:
            var0.add(String.class.cast(var1));
            return;
         case 195789051:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _jvm_bridge_46(LinkedHashSet var0) {
      return var1 -> _native_api_45(var0, var1);
   }

   private static Predicate _jvm_bridge_47() {
      return var0 -> _native_api_44(var0);
   }

   private static Function _jvm_bridge_48(Class var0) {
      return var0::cast;
   }

   private static void _native_clinit_49() {
      _c_b9f6de = new String[6];
      _b_e7fd97 = new byte[6][];
      _str_chunk_0();
      _sec_dd7bc4();
   }

   private static String _jvm_bridge_50(DocumentScope var0, String var1) {
      return var0.key(var1);
   }

   private static boolean _jvm_bridge_51(SettingsDocument var0, String var1) {
      return var0.contains(var1);
   }

   private static Object _jvm_bridge_52(DocumentScope var0, String var1) {
      return var0.require(var1);
   }

   private static Object _jvm_bridge_53(Object var0) {
      return SettingsTree.copy(var0);
   }

   private static void _jvm_bridge_54(SettingsDocument var0) {
      var0.reload();
   }

   private static AutoCloseable _jvm_bridge_55(SettingsDocument var0, Runnable var1) {
      return var0.subscribe(var1);
   }

   private static Set _jvm_bridge_56(DocumentScope var0, String var1) {
      return var0.keys(var1);
   }

   private static String _jvm_bridge_57(DocumentScope var0, String var1) {
      return var0.key(var1);
   }

   private static Object _jvm_bridge_58(DocumentScope var0, String var1) {
      return var0.require(var1);
   }

   private static Consumer _jvm_bridge_59(LinkedHashSet var0) {
      return _lambda_bridge_19(var0);
   }

   private static IllegalArgumentException _jvm_bridge_60(DocumentScope var0, String var1, String var2) {
      return var0.error(var1, var2);
   }

   private static Object _jvm_bridge_61(DocumentScope var0, String var1) {
      return var0.require(var1);
   }

   private static IllegalArgumentException _jvm_bridge_62(DocumentScope var0, String var1, String var2) {
      return var0.error(var1, var2);
   }

   private static long _jvm_bridge_63(DocumentScope var0, String var1) {
      return var0.longNumber(var1);
   }

   private static IllegalArgumentException _jvm_bridge_64(DocumentScope var0, String var1, String var2) {
      return var0.error(var1, var2);
   }

   private static Object _jvm_bridge_65(DocumentScope var0, String var1) {
      return var0.require(var1);
   }

   private static IllegalArgumentException _jvm_bridge_66(DocumentScope var0, String var1, String var2) {
      return var0.error(var1, var2);
   }

   private static Object _jvm_bridge_67(DocumentScope var0, String var1) {
      return var0.require(var1);
   }

   private static IllegalArgumentException _jvm_bridge_68(DocumentScope var0, String var1, String var2) {
      return var0.error(var1, var2);
   }

   private static Object _jvm_bridge_69(DocumentScope var0, String var1) {
      return var0.require(var1);
   }

   private static IllegalArgumentException _jvm_bridge_70(DocumentScope var0, String var1, String var2) {
      return var0.error(var1, var2);
   }

   private static Object _jvm_bridge_71(DocumentScope var0, String var1) {
      return var0.require(var1);
   }

   private static Predicate _jvm_bridge_72() {
      return _lambda_bridge_20();
   }

   private static Function _jvm_bridge_73(Class var0) {
      return _lambda_bridge_21(var0);
   }

   private static IllegalArgumentException _jvm_bridge_74(DocumentScope var0, String var1, String var2) {
      return var0.error(var1, var2);
   }

   private static String _jvm_bridge_75(DocumentScope var0, String var1) {
      return var0.string(var1);
   }

   private static String _jvm_bridge_76(DocumentScope var0, String var1) {
      return var0.key(var1);
   }

   private static Object _jvm_bridge_77(SettingsDocument var0, String var1) {
      return var0.require(var1);
   }

   private static String _jvm_bridge_78(DocumentScope var0, String var1) {
      return var0.key(var1);
   }

   private static IllegalArgumentException _jvm_bridge_79(SettingsDocument var0, String var1, String var2) {
      return var0.error(var1, var2);
   }
}
