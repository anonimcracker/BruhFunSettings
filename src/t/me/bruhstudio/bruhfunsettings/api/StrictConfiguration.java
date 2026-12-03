package t.me.bruhstudio.bruhfunsettings.api;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import org.bukkit.configuration.Configuration;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfigurationOptions;
import t.me.bruhstudio.bruhfunsettings.config.api.BoostedConfiguration;

public final class StrictConfiguration extends BoostedConfiguration {
   private static final ThreadLocal<StrictConfiguration> INTERNAL_READ = new ThreadLocal<>();
   private static String[] _c_98ea76 = new String[6];
   private static byte[][] _b_abef7e = new byte[6][];

   public StrictConfiguration(Object var1) {
      this.options().pathSeparator('\u001f');
      SettingsSnapshot.fill(this, var1);
      this.options().pathSeparator('.');
   }

   public Object get(String var1, Object var2) {
      return this._native_api_43(var1, var2);
   }

   private <T> T required(String var1, Class<T> var2) {
      return this._native_api_44(var1, var2);
   }

   private Number number(String var1) {
      return this._native_api_45(var1);
   }

   private IllegalArgumentException invalid(String var1, String var2) {
      return this._native_api_46(var1, var2);
   }

   public String getString(String var1) {
      return this._native_api_47(var1);
   }

   public String getString(String var1, String var2) {
      return this._native_api_48(var1, var2);
   }

   public boolean getBoolean(String var1) {
      return this._native_api_49(var1);
   }

   public boolean getBoolean(String var1, boolean var2) {
      return this._native_api_50(var1, var2);
   }

   public double getDouble(String var1) {
      return this._native_api_51(var1);
   }

   public double getDouble(String var1, double var2) {
      return this._native_api_52(var1, var2);
   }

   public int getInt(String var1) {
      return this._native_api_53(var1);
   }

   public int getInt(String var1, int var2) {
      return this._native_api_54(var1, var2);
   }

   public long getLong(String var1) {
      return this._native_api_55(var1);
   }

   public long getLong(String var1, long var2) {
      return this._native_api_56(var1, var2);
   }

   public List<?> getList(String var1) {
      return this._native_api_57(var1);
   }

   public List<?> getList(String var1, List<?> var2) {
      return this._native_api_58(var1, var2);
   }

   private <T> List<T> typedList(String var1, Class<T> var2) {
      return this._native_api_59(var1, var2);
   }

   private <T> List<T> numbers(String var1, boolean var2, double var3, double var5, Function<Number, T> var7) {
      return this._native_api_60(var1, var2, var3, var5, var7);
   }

   public List<String> getStringList(String var1) {
      return this._native_api_61(var1);
   }

   public List<Boolean> getBooleanList(String var1) {
      return this._native_api_62(var1);
   }

   public List<Double> getDoubleList(String var1) {
      return this._native_api_63(var1);
   }

   public List<Float> getFloatList(String var1) {
      return this._native_api_64(var1);
   }

   public List<Integer> getIntegerList(String var1) {
      return this._native_api_65(var1);
   }

   public List<Long> getLongList(String var1) {
      return this._native_api_66(var1);
   }

   public List<Byte> getByteList(String var1) {
      return this._native_api_67(var1);
   }

   public List<Short> getShortList(String var1) {
      return this._native_api_68(var1);
   }

   public List<Character> getCharacterList(String var1) {
      return this._native_api_69(var1);
   }

   public List<Map<?, ?>> getMapList(String var1) {
      return this._native_api_70(var1);
   }

   public ConfigurationSection getConfigurationSection(String var1) {
      return this._native_api_71(var1);
   }

   static {
      _str_chunk_0();
      _sec_e2e95e();
   }

   private static Function _lambda_bridge_31() {
      return _jvm_bridge_72();
   }

   private static Function _lambda_bridge_32() {
      return _jvm_bridge_73();
   }

   private static Function _lambda_bridge_33() {
      return _jvm_bridge_74();
   }

   private static Function _lambda_bridge_34() {
      return _jvm_bridge_75();
   }

   private static Function _lambda_bridge_35() {
      return _jvm_bridge_76();
   }

   private static Function _lambda_bridge_36() {
      return _jvm_bridge_77();
   }

   private static void _sec_e2e95e() {
   }

   private static ThreadLocal _f_68c4bd() {
      return INTERNAL_READ;
   }

   private static ThreadLocal _f_42a49e() {
      return INTERNAL_READ;
   }

   private static ThreadLocal _f_b8963a() {
      return INTERNAL_READ;
   }

   private static ThreadLocal _f_29362c() {
      return INTERNAL_READ;
   }

   private static ThreadLocal _f_49c7cf() {
      return INTERNAL_READ;
   }

   private static ThreadLocal _f_a1fc63() {
      return INTERNAL_READ;
   }

   private static ThreadLocal _f_dd42c5() {
      return INTERNAL_READ;
   }

   private static String _str_fac92a(int var0, int var1) {
      String var2 = _c_98ea76[var0];
      switch (var2 != null ? 737050365 : -1541913938) {
         case -1541913938:
            byte[] var3 = _b_abef7e[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               23,
               58,
               -96,
               126,
               -55,
               -20,
               -127,
               80,
               -87,
               117,
               -50,
               -33,
               -92,
               121,
               -123,
               116,
               -124,
               -18,
               -115,
               12,
               -90,
               19,
               23,
               68,
               86,
               72,
               -116,
               -65,
               -103,
               -63,
               -56,
               -65
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1465607207 : 1418673986) {
                  case -1465607207:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (34070299) {
                        case 34070299:
                           continue;
                        default:
                           throw null;
                     }
                  case 1418673986:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_98ea76[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 737050365:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_abef7e[0] = new byte[]{-11, -96, -75, 70, 104, 99, -97, 100, 4, -76, -42, -26, 28, -14};
      _b_abef7e[1] = new byte[]{-75, -48, -110, -44, 115, 2, -25, -6, 11, -118, -19, 123, 26, -101, -73, -50, 104, 3, -86, -90, 6, -19, 35, -30};
      _b_abef7e[2] = new byte[]{-77, -19, -50, 106, 46, 41, -7, 70, 80};
      _b_abef7e[3] = new byte[]{72, -29, 17, -100, -39, 56, 51};
      _b_abef7e[4] = new byte[]{45, 28, 108, 58, -25};
      _b_abef7e[5] = new byte[]{57, 12, -68, 92, -25, -37};
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private Object _native_api_43(String var1, Object var2) {
      if ((4864 * 4865 & 1) != 0) {
         throw null;
      } else if (var1 != null && var1.indexOf(_jvm_bridge_78(this).pathSeparator()) >= 0 && _jvm_bridge_79(this) == null) {
         StrictConfiguration var3 = (StrictConfiguration)_jvm_bridge_80().get();
         _jvm_bridge_81().set(this);
         boolean var7 = false /* VF: Semaphore variable */;

         Object var4;
         try {
            var7 = true;
            var4 = super.get(var1, var2);
            var7 = false;
         } finally {
            if (var7) {
               if (var3 == null) {
                  _jvm_bridge_84().remove();
               } else {
                  _jvm_bridge_85().set(var3);
               }
            }
         }

         if (var3 == null) {
            _jvm_bridge_82().remove();
         } else {
            _jvm_bridge_83().set(var3);
         }

         return var4 != null && !(var4 instanceof String) && !(var4 instanceof Number) && !(var4 instanceof Boolean) && !(var4 instanceof Character)
            ? super.get(var1, var2)
            : var4;
      } else {
         return super.get(var1, var2);
      }
   }

   private <T> T _native_api_44(String var1, Class<T> var2) {
      switch ((1430 * 1431 & 1) != 0 ? 134286261 : -2047389435) {
         case -2047389435:
            Object var3 = super.get(var1);
            switch (!var2.isInstance(var3) ? -1883250381 : 1115534369) {
               case -1883250381:
                  throw _jvm_bridge_86(
                     this,
                     var1,
                     new String(
                        new char[]{
                           (char)('쬩' ^ '켔'),
                           (char)('雞' ^ '鋫'),
                           (char)(11066 ^ 12040),
                           (char)(5994 ^ 4959),
                           (char)(23966 ^ 23006),
                           (char)(7681 ^ 6716),
                           (char)(22321 ^ 21370),
                           (char)(22161 ^ 21160),
                           (char)(19594 ^ 19626),
                           (char)(27751 ^ 26719),
                           (char)('ꀫ' ^ 'ꐐ'),
                           (char)('둴' ^ '끌'),
                           (char)('씽' ^ '씝'),
                           (char)(14443 ^ 15445),
                           (char)(5151 ^ 4189),
                           (char)(14296 ^ 13209),
                           (char)(30315 ^ 29224),
                           (char)('휂' ^ '퍀'),
                           (char)(7364 ^ 6277),
                           (char)(14373 ^ 15463),
                           (char)(20202 ^ 19160),
                           (char)('颭' ^ '鳮'),
                           (char)(12597 ^ 13691),
                           (char)('\ue485' ^ '\ue0cc'),
                           (char)('訂' ^ '踺'),
                           (char)(13080 ^ 14113),
                           (char)(24494 ^ 24462),
                           (char)('ꎧ' ^ '\ua7e5'),
                           (char)(32369 ^ 31305),
                           (char)('벖' ^ '뢩')
                        }
                     )
                  );
               case 1115534369:
                  return (T)var2.cast(var3);
               default:
                  throw null;
            }
         case 134286261:
            throw null;
         default:
            throw null;
      }
   }

   private Number _native_api_45(String var1) {
      switch ((5144 * 5145 & 1) != 0 ? -154422381 : -1054424861) {
         case -1054424861:
            Number var2 = (Number)_jvm_bridge_87(this, var1, Number.class);
            switch (!Double.isFinite(var2.doubleValue()) ? -991741320 : -1911940789) {
               case -1911940789:
                  return var2;
               case -991741320:
                  throw _jvm_bridge_88(
                     this,
                     var1,
                     new String(
                        new char[]{
                           (char)('꼸' ^ 'ꬆ'),
                           (char)('饉' ^ '鵿'),
                           (char)('컯' ^ '쫗'),
                           (char)(16502 ^ 17474),
                           (char)('댖' ^ '뜦'),
                           (char)(16100 ^ 15071),
                           (char)('蝘' ^ '荦'),
                           (char)('藹' ^ '膸'),
                           (char)(6824 ^ 7908),
                           (char)('윏' ^ '윯'),
                           (char)(26321 ^ 25323),
                           (char)(11774 ^ 10688),
                           (char)(6764 ^ 7761),
                           (char)('롋' ^ '뱾'),
                           (char)('랧' ^ '돠'),
                           (char)(23690 ^ 22711),
                           (char)('\udcb6' ^ '\ud888'),
                           (char)(4977 ^ 5956),
                           (char)(7038 ^ 7006),
                           (char)('鑯' ^ '逨'),
                           (char)(15129 ^ 16161),
                           (char)(21308 ^ 22397),
                           (char)('춉' ^ '즲'),
                           (char)('ꫯ' ^ '껑')
                        }
                     )
                  );
               default:
                  throw null;
            }
         case -154422381:
            throw null;
         default:
            throw null;
      }
   }

   private IllegalArgumentException _native_api_46(String var1, String var2) {
      switch ((6025 * 6026 & 1) != 0 ? 1085810184 : -1286838047) {
         case -1286838047:
            return new IllegalArgumentException(
               new String(
                     new char[]{
                        (char)('肉' ^ '蒴'),
                        (char)('꜄' ^ 'ꌱ'),
                        (char)(12686 ^ 13756),
                        (char)(11342 ^ 10363),
                        (char)('췬' ^ '즬'),
                        (char)('頻' ^ '鰆'),
                        (char)(5131 ^ 4155),
                        (char)(6860 ^ 7811),
                        (char)('걐' ^ '거'),
                        (char)('칪' ^ '쩗'),
                        (char)('뙢' ^ '뉒'),
                        (char)(25354 ^ 26443),
                        (char)(26523 ^ 25561),
                        (char)('铫' ^ '邫'),
                        (char)(16376 ^ 15302),
                        (char)(21110 ^ 22095),
                        (char)(10812 ^ 11782),
                        (char)('ꀱ' ^ 'ꐁ'),
                        (char)(29568 ^ 29600)
                     }
                  )
                  + var1
                  + new String(new char[]{(char)(25202 ^ 25160), (char)('\ueb13' ^ '\ueb33')})
                  + var2
            );
         case 1085810184:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_47(String var1) {
      switch ((473 * 474 & 1) != 0 ? -792995392 : 1411488612) {
         case -792995392:
            throw null;
         case 1411488612:
            return (String)_jvm_bridge_89(this, var1, String.class);
         default:
            throw null;
      }
   }

   private String _native_api_48(String var1, String var2) {
      switch ((4425 * 4426 & 1) != 0 ? 1440344554 : 1692660367) {
         case 1440344554:
            throw null;
         case 1692660367:
            return _jvm_bridge_90(this, var1);
         default:
            throw null;
      }
   }

   private boolean _native_api_49(String var1) {
      switch ((4418 * 4419 & 1) != 0 ? -1293819938 : 831848513) {
         case -1293819938:
            throw null;
         case 831848513:
            return (Boolean)_jvm_bridge_91(this, var1, Boolean.class);
         default:
            throw null;
      }
   }

   private boolean _native_api_50(String var1, boolean var2) {
      switch ((9544 * 9545 & 1) != 0 ? 1992150089 : -96007539) {
         case -96007539:
            return _jvm_bridge_92(this, var1);
         case 1992150089:
            throw null;
         default:
            throw null;
      }
   }

   private double _native_api_51(String var1) {
      switch ((8231 * 8232 & 1) != 0 ? 1463487953 : -1573881862) {
         case -1573881862:
            return _jvm_bridge_93(this, var1).doubleValue();
         case 1463487953:
            throw null;
         default:
            throw null;
      }
   }

   private double _native_api_52(String var1, double var2) {
      switch ((49 * 50 & 1) != 0 ? 1799036140 : 93380195) {
         case 93380195:
            return _jvm_bridge_94(this, var1);
         case 1799036140:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_53(String var1) {
      switch ((9188 * 9189 & 1) != 0 ? 1145518428 : 2028687712) {
         case 1145518428:
            throw null;
         case 2028687712:
            long var2 = _jvm_bridge_95(this, var1);
            switch (var2 >= (3932914799083800643L ^ -3932914800316364733L) ? -837137316 : 259988781) {
               case -837137316:
                  switch (var2 <= (5058357606709642149L ^ 5058357605406948442L) ? -1360158365 : -1411796124) {
                     case -1411796124:
                        break;
                     case -1360158365:
                        return (int)var2;
                     default:
                        throw null;
                  }
               case 259988781:
                  throw _jvm_bridge_96(
                     this,
                     var1,
                     new String(
                        new char[]{
                           (char)(40561 ^ 39478),
                           (char)(20395 ^ 19347),
                           (char)(54457 ^ 53496),
                           (char)(52178 ^ 53225),
                           (char)(9645 ^ 8595),
                           (char)(33246 ^ 33278),
                           (char)(27562 ^ 28568),
                           (char)(27616 ^ 28637),
                           (char)(53757 ^ 54728),
                           (char)(29703 ^ 29735),
                           (char)(51323 ^ 52303),
                           (char)(40139 ^ 39155),
                           (char)(48240 ^ 47168),
                           (char)(48439 ^ 47368),
                           (char)(12749 ^ 13821),
                           (char)(39782 ^ 40785),
                           (char)(19209 ^ 20279),
                           (char)(26163 ^ 25102),
                           (char)(20827 ^ 21867),
                           (char)(6312 ^ 6280),
                           (char)(7600 ^ 7641),
                           (char)(31298 ^ 31276),
                           (char)(33301 ^ 33377)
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

   private int _native_api_54(String var1, int var2) {
      switch ((246 * 247 & 1) != 0 ? -171749129 : 735858753) {
         case -171749129:
            throw null;
         case 735858753:
            return _jvm_bridge_97(this, var1);
         default:
            throw null;
      }
   }

   private long _native_api_55(String var1) {
      switch ((4016 * 4017 & 1) != 0 ? -1860734412 : 1505657879) {
         case -1860734412:
            throw null;
         case 1505657879:
            Number var2 = _jvm_bridge_98(this, var1);
            switch (!(var2 instanceof Byte) ? 658325971 : -880787487) {
               case 658325971:
                  switch (!(var2 instanceof Short) ? 2044806710 : -1415819001) {
                     case -1415819001:
                        break;
                     case 2044806710:
                        switch (!(var2 instanceof Integer) ? -309207485 : 1822933167) {
                           case -309207485:
                              switch (!(var2 instanceof Long) ? 244281313 : 1340327928) {
                                 case 244281313:
                                    throw _jvm_bridge_99(
                                       this,
                                       var1,
                                       new String(
                                          new char[]{
                                             (char)(18761 ^ 19831),
                                             (char)('쟶' ^ '쏀'),
                                             (char)(19359 ^ 20391),
                                             (char)(15774 ^ 14762),
                                             (char)('듸' ^ '냈'),
                                             (char)(9628 ^ 8615),
                                             (char)('총' ^ '줣'),
                                             (char)(15777 ^ 14816),
                                             (char)(13370 ^ 12406),
                                             (char)(20039 ^ 20071),
                                             (char)(10992 ^ 11958),
                                             (char)(21663 ^ 20650),
                                             (char)(29850 ^ 28833),
                                             (char)(30575 ^ 29521),
                                             (char)(9313 ^ 8276),
                                             (char)('譫' ^ '譋'),
                                             (char)('밣' ^ '롤'),
                                             (char)('퐟' ^ '퀧'),
                                             (char)(26766 ^ 27855),
                                             (char)('\ue82d' ^ '\uec16'),
                                             (char)('쬁' ^ '켿')
                                          }
                                       )
                                    );
                                 case 1340327928:
                                    return var2.longValue();
                                 default:
                                    throw null;
                              }
                           case 1822933167:
                              return var2.longValue();
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case -880787487:
                  return var2.longValue();
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private long _native_api_56(String var1, long var2) {
      switch ((8379 * 8380 & 1) != 0 ? -971207534 : -546183650) {
         case -971207534:
            throw null;
         case -546183650:
            return _jvm_bridge_100(this, var1);
         default:
            throw null;
      }
   }

   private List<?> _native_api_57(String var1) {
      switch ((8253 * 8254 & 1) != 0 ? -1434722449 : -2002487367) {
         case -2002487367:
            return (List<?>)_jvm_bridge_101(this, var1, List.class);
         case -1434722449:
            throw null;
         default:
            throw null;
      }
   }

   private List<?> _native_api_58(String var1, List<?> var2) {
      switch ((7041 * 7042 & 1) != 0 ? -936195418 : -1079426745) {
         case -1079426745:
            return _jvm_bridge_102(this, var1);
         case -936195418:
            throw null;
         default:
            throw null;
      }
   }

   private <T> List<T> _native_api_59(String var1, Class<T> var2) {
      switch ((7831 * 7832 & 1) != 0 ? 1130807064 : 1388165022) {
         case 1130807064:
            throw null;
         case 1388165022:
            ArrayList var3 = new ArrayList();
            Iterator var4 = _jvm_bridge_103(this, var1).iterator();

            while (true) {
               switch (var4.hasNext() ? 425250972 : 161134587) {
                  case 161134587:
                     return var3;
                  case 425250972:
                     Object var5 = var4.next();
                     switch (!var2.isInstance(var5) ? -1182623039 : -70603381) {
                        case -1182623039:
                           throw _jvm_bridge_104(
                              this,
                              var1,
                              new String(
                                 new char[]{
                                    (char)(4552 ^ 5621),
                                    (char)('\uec0a' ^ '\ue83f'),
                                    (char)('蚅' ^ '芷'),
                                    (char)('ퟛ' ^ '폮'),
                                    (char)(23216 ^ 24304),
                                    (char)('\ud9fa' ^ '\uddc7'),
                                    (char)(23275 ^ 24224),
                                    (char)('錇' ^ '霾'),
                                    (char)(28532 ^ 28500),
                                    (char)('뭛' ^ '뼙'),
                                    (char)(24207 ^ 23223),
                                    (char)('规' ^ '跻'),
                                    (char)(16625 ^ 16593),
                                    (char)('궜' ^ '꧑'),
                                    (char)('뇥' ^ '뗞'),
                                    (char)(24895 ^ 25866),
                                    (char)(6934 ^ 7978),
                                    (char)('뷆' ^ '맳'),
                                    (char)(11807 ^ 10786),
                                    (char)(26989 ^ 27951),
                                    (char)(25536 ^ 26608),
                                    (char)('\ue13a' ^ '\ue11a'),
                                    (char)('閥' ^ '釤'),
                                    (char)(17082 ^ 18053),
                                    (char)(32177 ^ 31113),
                                    (char)('騞' ^ '鹟'),
                                    (char)(19686 ^ 18652),
                                    (char)('镃' ^ '酳')
                                 }
                              )
                           );
                        case -70603381:
                           var3.add(var2.cast(var5));
                           switch (-1227888901) {
                              case -1227888901:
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

   private <T> List<T> _native_api_60(String var1, boolean var2, double var3, double var5, Function<Number, T> var7) {
      switch ((7126 * 7127 & 1) != 0 ? 2109697877 : -363358026) {
         case -363358026:
            ArrayList var8 = new ArrayList();
            Iterator var9 = _jvm_bridge_105(this, var1, Number.class).iterator();

            while (true) {
               switch (var9.hasNext() ? -912280502 : -14421025) {
                  case -912280502:
                     Number var10 = (Number)var9.next();
                     double var11 = var10.doubleValue();
                     switch (Double.isFinite(var11) ? -1222175876 : -1170668304) {
                        case -1222175876:
                           switch (!(var11 < var3) ? 580258020 : 92402688) {
                              case 92402688:
                                 break;
                              case 580258020:
                                 switch (!(var11 > var5) ? -1663845093 : 1178876531) {
                                    case -1663845093:
                                       switch (var2 ? -1215853356 : -1078390071) {
                                          case -1215853356:
                                             label102:
                                             switch (!(var10 instanceof Byte) ? 1319369750 : -318773880) {
                                                case -318773880:
                                                   break;
                                                case 1319369750:
                                                   switch (!(var10 instanceof Short) ? -799104854 : 1588949894) {
                                                      case -799104854:
                                                         switch (!(var10 instanceof Integer) ? -1072708834 : 1986876679) {
                                                            case -1072708834:
                                                               switch (!(var10 instanceof Long) ? -207621805 : -1519725838) {
                                                                  case -1519725838:
                                                                     break label102;
                                                                  case -207621805:
                                                                     throw _jvm_bridge_106(
                                                                        this,
                                                                        var1,
                                                                        new String(
                                                                           new char[]{
                                                                              (char)('蜜' ^ '茡'),
                                                                              (char)('쯺' ^ '쿏'),
                                                                              (char)('蠄' ^ '谶'),
                                                                              (char)('顳' ^ '鱆'),
                                                                              (char)(13979 ^ 13019),
                                                                              (char)('믵' ^ '뿈'),
                                                                              (char)('\ue841' ^ '\uec7f'),
                                                                              (char)('ꓢ' ^ 'ꃗ'),
                                                                              (char)(8253 ^ 8221),
                                                                              (char)(5517 ^ 4554),
                                                                              (char)(27771 ^ 26691),
                                                                              (char)(31309 ^ 32268),
                                                                              (char)(17876 ^ 16879),
                                                                              (char)(23381 ^ 24427),
                                                                              (char)(26301 ^ 26269),
                                                                              (char)(21678 ^ 20719),
                                                                              (char)(12774 ^ 13785),
                                                                              (char)(20274 ^ 19210),
                                                                              (char)(18086 ^ 17127),
                                                                              (char)('\udbe3' ^ '\udfd9'),
                                                                              (char)('춳' ^ '즃')
                                                                           }
                                                                        )
                                                                     );
                                                                  default:
                                                                     throw null;
                                                               }
                                                            case 1986876679:
                                                               break label102;
                                                            default:
                                                               throw null;
                                                         }
                                                      case 1588949894:
                                                         break label102;
                                                      default:
                                                         throw null;
                                                   }
                                                default:
                                                   throw null;
                                             }
                                          case -1078390071:
                                             var8.add(var7.apply(var10));
                                             switch (-1286695154) {
                                                case -1286695154:
                                                   continue;
                                                default:
                                                   throw null;
                                             }
                                          default:
                                             throw null;
                                       }
                                    case 1178876531:
                                       throw _jvm_bridge_106(
                                          this,
                                          var1,
                                          new String(
                                             new char[]{
                                                (char)('蜜' ^ '茡'),
                                                (char)('쯺' ^ '쿏'),
                                                (char)('蠄' ^ '谶'),
                                                (char)('顳' ^ '鱆'),
                                                (char)(13979 ^ 13019),
                                                (char)('믵' ^ '뿈'),
                                                (char)('\ue841' ^ '\uec7f'),
                                                (char)('ꓢ' ^ 'ꃗ'),
                                                (char)(8253 ^ 8221),
                                                (char)(5517 ^ 4554),
                                                (char)(27771 ^ 26691),
                                                (char)(31309 ^ 32268),
                                                (char)(17876 ^ 16879),
                                                (char)(23381 ^ 24427),
                                                (char)(26301 ^ 26269),
                                                (char)(21678 ^ 20719),
                                                (char)(12774 ^ 13785),
                                                (char)(20274 ^ 19210),
                                                (char)(18086 ^ 17127),
                                                (char)('\udbe3' ^ '\udfd9'),
                                                (char)('춳' ^ '즃')
                                             }
                                          )
                                       );
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        case -1170668304:
                           break;
                        default:
                           throw null;
                     }

                     throw _jvm_bridge_106(
                        this,
                        var1,
                        new String(
                           new char[]{
                              (char)('蜜' ^ '茡'),
                              (char)('쯺' ^ '쿏'),
                              (char)('蠄' ^ '谶'),
                              (char)('顳' ^ '鱆'),
                              (char)(13979 ^ 13019),
                              (char)('믵' ^ '뿈'),
                              (char)('\ue841' ^ '\uec7f'),
                              (char)('ꓢ' ^ 'ꃗ'),
                              (char)(8253 ^ 8221),
                              (char)(5517 ^ 4554),
                              (char)(27771 ^ 26691),
                              (char)(31309 ^ 32268),
                              (char)(17876 ^ 16879),
                              (char)(23381 ^ 24427),
                              (char)(26301 ^ 26269),
                              (char)(21678 ^ 20719),
                              (char)(12774 ^ 13785),
                              (char)(20274 ^ 19210),
                              (char)(18086 ^ 17127),
                              (char)('\udbe3' ^ '\udfd9'),
                              (char)('춳' ^ '즃')
                           }
                        )
                     );
                  case -14421025:
                     return var8;
                  default:
                     throw null;
               }
            }
         case 2109697877:
            throw null;
         default:
            throw null;
      }
   }

   private List<String> _native_api_61(String var1) {
      switch ((6121 * 6122 & 1) != 0 ? 88958166 : 296435935) {
         case 88958166:
            throw null;
         case 296435935:
            return _jvm_bridge_107(this, var1, String.class);
         default:
            throw null;
      }
   }

   private List<Boolean> _native_api_62(String var1) {
      switch ((2994 * 2995 & 1) != 0 ? -2127293246 : -296207197) {
         case -2127293246:
            throw null;
         case -296207197:
            return _jvm_bridge_108(this, var1, Boolean.class);
         default:
            throw null;
      }
   }

   private List<Double> _native_api_63(String var1) {
      switch ((151 * 152 & 1) != 0 ? 337698079 : 2121396155) {
         case 337698079:
            throw null;
         case 2121396155:
            return _jvm_bridge_110(this, var1, ((322363005 ^ 322363005) != 0), -Double.MAX_VALUE, Double.MAX_VALUE, _jvm_bridge_109());
         default:
            throw null;
      }
   }

   private List<Float> _native_api_64(String var1) {
      switch ((454 * 455 & 1) != 0 ? -1530683141 : 1890494892) {
         case -1530683141:
            throw null;
         case 1890494892:
            return _jvm_bridge_112(
               this, var1, (((166293698 ^ -166293698) + ((166293698 & -166293698) << 1)) != 0), -Float.MAX_VALUE, Float.MAX_VALUE, _jvm_bridge_111()
            );
         default:
            throw null;
      }
   }

   private List<Integer> _native_api_65(String var1) {
      switch ((616 * 617 & 1) != 0 ? 1699494747 : -476106007) {
         case -476106007:
            return _jvm_bridge_114(this, var1, ((-95664798 + 95664799) != 0), -2.1474836E9F, 2.147483647E9, _jvm_bridge_113());
         case 1699494747:
            throw null;
         default:
            throw null;
      }
   }

   private List<Long> _native_api_66(String var1) {
      switch ((8421 * 8422 & 1) != 0 ? 118117675 : -1228875962) {
         case -1228875962:
            return _jvm_bridge_116(
               this, var1, (((254265475 ^ -254265474) + ((254265475 & -254265474) << 1)) != 0), -9.223372E18F, 9.223372E18F, _jvm_bridge_115()
            );
         case 118117675:
            throw null;
         default:
            throw null;
      }
   }

   private List<Byte> _native_api_67(String var1) {
      switch ((4234 * 4235 & 1) != 0 ? 738742214 : -1769036060) {
         case -1769036060:
            return _jvm_bridge_118(this, var1, (((101409601 ^ -101409600) + ((101409601 & -101409600) << 1)) != 0), -128.0, 127.0, _jvm_bridge_117());
         case 738742214:
            throw null;
         default:
            throw null;
      }
   }

   private List<Short> _native_api_68(String var1) {
      switch ((195 * 196 & 1) != 0 ? -856999922 : -297570250) {
         case -856999922:
            throw null;
         case -297570250:
            return _jvm_bridge_120(this, var1, ((1706982462 ^ 1706982463) != 0), -32768.0, 32767.0, _jvm_bridge_119());
         default:
            throw null;
      }
   }

   private List<Character> _native_api_69(String var1) {
      switch ((1949 * 1950 & 1) != 0 ? -1519124330 : -1371619852) {
         case -1519124330:
            throw null;
         case -1371619852:
            ArrayList var2 = new ArrayList();
            Iterator var3 = _jvm_bridge_121(this, var1).iterator();

            while (true) {
               switch (var3.hasNext() ? 1890715961 : 1350189918) {
                  case 1350189918:
                     return var2;
                  case 1890715961:
                     Object var4 = var3.next();
                     label70:
                     switch (var4 instanceof Character ? 1477089647 : -1806189498) {
                        case -1806189498:
                           switch (var4 instanceof String ? -1224640530 : -127890546) {
                              case -1224640530:
                                 String var6 = (String)var4;
                                 switch (var6.length() != (140337518 ^ -140337517) + ((140337518 & -140337517) << 1) ? 1739706646 : -1615066215) {
                                    case -1615066215:
                                       var2.add(var6.charAt(1829806915 ^ 1829806915));
                                       switch (-544547382) {
                                          case -544547382:
                                             break label70;
                                          default:
                                             throw null;
                                       }
                                    case 1739706646:
                                       throw _jvm_bridge_122(
                                          this,
                                          var1,
                                          new String(
                                             new char[]{
                                                (char)(18742 ^ 19720),
                                                (char)('쳻' ^ '죍'),
                                                (char)('Ꝑ' ^ 'ꍨ'),
                                                (char)(29966 ^ 28986),
                                                (char)(28258 ^ 27218),
                                                (char)(10922 ^ 11921),
                                                (char)('줪' ^ '쵫'),
                                                (char)(18891 ^ 19844),
                                                (char)('뫉' ^ '뫩'),
                                                (char)('艵' ^ '蘴'),
                                                (char)('\ue50d' ^ '\ue135'),
                                                (char)('읉' ^ '썵'),
                                                (char)('\ud961' ^ '\udd53'),
                                                (char)('뫳' ^ '뻍'),
                                                (char)(29921 ^ 28890),
                                                (char)(21121 ^ 21153),
                                                (char)(30952 ^ 31913),
                                                (char)(23145 ^ 24150),
                                                (char)('餹' ^ '鴁'),
                                                (char)('줜' ^ '쵝'),
                                                (char)(10930 ^ 11912),
                                                (char)('뀼' ^ '됌')
                                             }
                                          )
                                       );
                                    default:
                                       throw null;
                                 }
                              case -127890546:
                                 throw _jvm_bridge_122(
                                    this,
                                    var1,
                                    new String(
                                       new char[]{
                                          (char)(18742 ^ 19720),
                                          (char)('쳻' ^ '죍'),
                                          (char)('Ꝑ' ^ 'ꍨ'),
                                          (char)(29966 ^ 28986),
                                          (char)(28258 ^ 27218),
                                          (char)(10922 ^ 11921),
                                          (char)('줪' ^ '쵫'),
                                          (char)(18891 ^ 19844),
                                          (char)('뫉' ^ '뫩'),
                                          (char)('艵' ^ '蘴'),
                                          (char)('\ue50d' ^ '\ue135'),
                                          (char)('읉' ^ '썵'),
                                          (char)('\ud961' ^ '\udd53'),
                                          (char)('뫳' ^ '뻍'),
                                          (char)(29921 ^ 28890),
                                          (char)(21121 ^ 21153),
                                          (char)(30952 ^ 31913),
                                          (char)(23145 ^ 24150),
                                          (char)('餹' ^ '鴁'),
                                          (char)('줜' ^ '쵝'),
                                          (char)(10930 ^ 11912),
                                          (char)('뀼' ^ '됌')
                                       }
                                    )
                                 );
                              default:
                                 throw null;
                           }
                        case 1477089647:
                           Character var5 = (Character)var4;
                           switch (1441244415) {
                              case 1441244415:
                                 var2.add(var5);
                                 break label70;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }

                     switch (-1363008139) {
                        case -1363008139:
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

   private List<Map<?, ?>> _native_api_70(String var1) {
      switch ((3903 * 3904 & 1) != 0 ? -2020803743 : 1155479298) {
         case -2020803743:
            throw null;
         case 1155479298:
            ArrayList var2 = new ArrayList();
            Iterator var3 = _jvm_bridge_123(this, var1).iterator();

            while (true) {
               switch (var3.hasNext() ? 24441497 : -368529365) {
                  case -368529365:
                     return var2;
                  case 24441497:
                     Object var4 = var3.next();
                     switch (var4 instanceof Map ? -1060006434 : -1925243744) {
                        case -1925243744:
                           throw _jvm_bridge_124(
                              this,
                              var1,
                              new String(
                                 new char[]{
                                    (char)(7363 ^ 6397),
                                    (char)('Ꜻ' ^ 'ꌌ'),
                                    (char)('\ue51e' ^ '\ue126'),
                                    (char)(23741 ^ 22665),
                                    (char)('갆' ^ '꠶'),
                                    (char)(26145 ^ 25114),
                                    (char)(16531 ^ 17571),
                                    (char)(19528 ^ 18441),
                                    (char)('\ud866' ^ '\udc2a'),
                                    (char)('胣' ^ '胃'),
                                    (char)(19813 ^ 18724),
                                    (char)('럙' ^ '돬'),
                                    (char)('ꊵ' ^ 'ꚏ'),
                                    (char)('뇻' ^ '떽'),
                                    (char)(11433 ^ 10385),
                                    (char)('숧' ^ '왨'),
                                    (char)(13274 ^ 13306),
                                    (char)(26285 ^ 25324),
                                    (char)('\ue02b' ^ '\ue414'),
                                    (char)('贤' ^ '褜'),
                                    (char)('\ud93b' ^ '\udd7a'),
                                    (char)('芴' ^ '蚎'),
                                    (char)(28847 ^ 29855)
                                 }
                              )
                           );
                        case -1060006434:
                           Map var5 = (Map)var4;
                           switch (-80322409) {
                              case -80322409:
                                 var2.add(var5);
                                 switch (1644763754) {
                                    case 1644763754:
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
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private ConfigurationSection _native_api_71(String var1) {
      switch ((6126 * 6127 & 1) != 0 ? -384379905 : 2069384100) {
         case -384379905:
            throw null;
         case 2069384100:
            ConfigurationSection var2 = super.getConfigurationSection(var1);
            switch (var2 != null ? -1412025083 : 1367454465) {
               case -1412025083:
                  label46:
                  switch (_jvm_bridge_125().get() == this ? 863075066 : 555628708) {
                     case 555628708:
                        return new StrictConfiguration(var2);
                     case 863075066:
                        switch (var2.getRoot() == this ? 110594030 : 598500310) {
                           case 110594030:
                              break label46;
                           case 598500310:
                              return new StrictConfiguration(var2);
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 1367454465:
                  switch (632736042) {
                     case 632736042:
                        return var2;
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

   private static Function _jvm_bridge_72() {
      return Number::doubleValue;
   }

   private static Function _jvm_bridge_73() {
      return Number::floatValue;
   }

   private static Function _jvm_bridge_74() {
      return Number::intValue;
   }

   private static Function _jvm_bridge_75() {
      return Number::longValue;
   }

   private static Function _jvm_bridge_76() {
      return Number::byteValue;
   }

   private static Function _jvm_bridge_77() {
      return Number::shortValue;
   }

   private static YamlConfigurationOptions _jvm_bridge_78(StrictConfiguration var0) {
      return var0.options();
   }

   private static Configuration _jvm_bridge_79(StrictConfiguration var0) {
      return var0.getDefaults();
   }

   private static ThreadLocal _jvm_bridge_80() {
      return _f_68c4bd();
   }

   private static ThreadLocal _jvm_bridge_81() {
      return _f_42a49e();
   }

   private static ThreadLocal _jvm_bridge_82() {
      return _f_b8963a();
   }

   private static ThreadLocal _jvm_bridge_83() {
      return _f_29362c();
   }

   private static ThreadLocal _jvm_bridge_84() {
      return _f_49c7cf();
   }

   private static ThreadLocal _jvm_bridge_85() {
      return _f_a1fc63();
   }

   private static IllegalArgumentException _jvm_bridge_86(StrictConfiguration var0, String var1, String var2) {
      return var0.invalid(var1, var2);
   }

   private static Object _jvm_bridge_87(StrictConfiguration var0, String var1, Class var2) {
      return var0.required(var1, var2);
   }

   private static IllegalArgumentException _jvm_bridge_88(StrictConfiguration var0, String var1, String var2) {
      return var0.invalid(var1, var2);
   }

   private static Object _jvm_bridge_89(StrictConfiguration var0, String var1, Class var2) {
      return var0.required(var1, var2);
   }

   private static String _jvm_bridge_90(StrictConfiguration var0, String var1) {
      return var0.getString(var1);
   }

   private static Object _jvm_bridge_91(StrictConfiguration var0, String var1, Class var2) {
      return var0.required(var1, var2);
   }

   private static boolean _jvm_bridge_92(StrictConfiguration var0, String var1) {
      return var0.getBoolean(var1);
   }

   private static Number _jvm_bridge_93(StrictConfiguration var0, String var1) {
      return var0.number(var1);
   }

   private static double _jvm_bridge_94(StrictConfiguration var0, String var1) {
      return var0.getDouble(var1);
   }

   private static long _jvm_bridge_95(StrictConfiguration var0, String var1) {
      return var0.getLong(var1);
   }

   private static IllegalArgumentException _jvm_bridge_96(StrictConfiguration var0, String var1, String var2) {
      return var0.invalid(var1, var2);
   }

   private static int _jvm_bridge_97(StrictConfiguration var0, String var1) {
      return var0.getInt(var1);
   }

   private static Number _jvm_bridge_98(StrictConfiguration var0, String var1) {
      return var0.number(var1);
   }

   private static IllegalArgumentException _jvm_bridge_99(StrictConfiguration var0, String var1, String var2) {
      return var0.invalid(var1, var2);
   }

   private static long _jvm_bridge_100(StrictConfiguration var0, String var1) {
      return var0.getLong(var1);
   }

   private static Object _jvm_bridge_101(StrictConfiguration var0, String var1, Class var2) {
      return var0.required(var1, var2);
   }

   private static List _jvm_bridge_102(StrictConfiguration var0, String var1) {
      return var0.getList(var1);
   }

   private static List _jvm_bridge_103(StrictConfiguration var0, String var1) {
      return var0.getList(var1);
   }

   private static IllegalArgumentException _jvm_bridge_104(StrictConfiguration var0, String var1, String var2) {
      return var0.invalid(var1, var2);
   }

   private static List _jvm_bridge_105(StrictConfiguration var0, String var1, Class var2) {
      return var0.typedList(var1, var2);
   }

   private static IllegalArgumentException _jvm_bridge_106(StrictConfiguration var0, String var1, String var2) {
      return var0.invalid(var1, var2);
   }

   private static List _jvm_bridge_107(StrictConfiguration var0, String var1, Class var2) {
      return var0.typedList(var1, var2);
   }

   private static List _jvm_bridge_108(StrictConfiguration var0, String var1, Class var2) {
      return var0.typedList(var1, var2);
   }

   private static Function _jvm_bridge_109() {
      return _lambda_bridge_31();
   }

   private static List _jvm_bridge_110(StrictConfiguration var0, String var1, boolean var2, double var3, double var5, Function var7) {
      return var0.numbers(var1, var2, var3, var5, var7);
   }

   private static Function _jvm_bridge_111() {
      return _lambda_bridge_32();
   }

   private static List _jvm_bridge_112(StrictConfiguration var0, String var1, boolean var2, double var3, double var5, Function var7) {
      return var0.numbers(var1, var2, var3, var5, var7);
   }

   private static Function _jvm_bridge_113() {
      return _lambda_bridge_33();
   }

   private static List _jvm_bridge_114(StrictConfiguration var0, String var1, boolean var2, double var3, double var5, Function var7) {
      return var0.numbers(var1, var2, var3, var5, var7);
   }

   private static Function _jvm_bridge_115() {
      return _lambda_bridge_34();
   }

   private static List _jvm_bridge_116(StrictConfiguration var0, String var1, boolean var2, double var3, double var5, Function var7) {
      return var0.numbers(var1, var2, var3, var5, var7);
   }

   private static Function _jvm_bridge_117() {
      return _lambda_bridge_35();
   }

   private static List _jvm_bridge_118(StrictConfiguration var0, String var1, boolean var2, double var3, double var5, Function var7) {
      return var0.numbers(var1, var2, var3, var5, var7);
   }

   private static Function _jvm_bridge_119() {
      return _lambda_bridge_36();
   }

   private static List _jvm_bridge_120(StrictConfiguration var0, String var1, boolean var2, double var3, double var5, Function var7) {
      return var0.numbers(var1, var2, var3, var5, var7);
   }

   private static List _jvm_bridge_121(StrictConfiguration var0, String var1) {
      return var0.getList(var1);
   }

   private static IllegalArgumentException _jvm_bridge_122(StrictConfiguration var0, String var1, String var2) {
      return var0.invalid(var1, var2);
   }

   private static List _jvm_bridge_123(StrictConfiguration var0, String var1) {
      return var0.getList(var1);
   }

   private static IllegalArgumentException _jvm_bridge_124(StrictConfiguration var0, String var1, String var2) {
      return var0.invalid(var1, var2);
   }

   private static ThreadLocal _jvm_bridge_125() {
      return _f_dd42c5();
   }
}
