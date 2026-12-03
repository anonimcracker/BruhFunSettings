package t.me.bruhstudio.bruhfunsettings.config.api;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.BiConsumer;
import org.bukkit.configuration.InvalidConfigurationException;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.YamlDocument;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.block.Block;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.block.Comments;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.block.implementation.Section;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.block.implementation.TerminatedBlock;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.engine.ExtendedConstructor;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.engine.ExtendedRepresenter;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.api.ConstructNode;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.api.Dump;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.api.DumpSettings;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.api.LoadSettings;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.api.LoadSettingsBuilder;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.api.RepresentToNode;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.api.YamlUnicodeReader;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.common.ScalarStyle;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.composer.Composer;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.nodes.MappingNode;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.nodes.Node;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.nodes.NodeTuple;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.nodes.SequenceNode;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.nodes.Tag;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.parser.ParserImpl;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.scanner.StreamReader;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.schema.Schema;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.route.Route;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.serialization.YamlSerializer;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.settings.dumper.DumperSettings;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.settings.general.GeneralSettings;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.settings.loader.LoaderSettings;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.utils.format.NodeRole;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.utils.supplier.MapSupplier;

final class BoostedYamlBackend {
   private static final YamlSerializer RAW = new YamlSerializer() {
      private static String[] _c_52f83f;
      private static byte[][] _b_1df07c;

      @Override
      public Object deserialize(Map<Object, Object> var1) {
         return this._native_api_9(var1);
      }

      @Override
      public <T> Map<Object, Object> serialize(T var1, MapSupplier var2) {
         return this._native_api_10((MapSupplier)var1, var2);
      }

      @Override
      public Set<Class<?>> getSupportedClasses() {
         return this._native_api_11();
      }

      @Override
      public Set<Class<?>> getSupportedParentClasses() {
         return this._native_api_12();
      }

      private static void _sec_81e21f() {
      }

      static {
         _native_clinit_13();
      }

      private static String _str_257668(int var0, int var1) {
         String var2 = _c_52f83f[var0];
         switch (var2 != null ? 998607652 : 1777694259) {
            case 998607652:
               return var2;
            case 1777694259:
               byte[] var3 = _b_1df07c[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  87,
                  -11,
                  -67,
                  -32,
                  -122,
                  79,
                  -120,
                  -6,
                  -93,
                  115,
                  -122,
                  123,
                  38,
                  -88,
                  119,
                  -69,
                  64,
                  110,
                  67,
                  -120,
                  103,
                  -14,
                  -91,
                  56,
                  -121,
                  -72,
                  -12,
                  42,
                  -77,
                  20,
                  110,
                  92
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 821964565 : 1248124468) {
                     case 821964565:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-1893421961) {
                           case -1893421961:
                              continue;
                           default:
                              throw null;
                        }
                     case 1248124468:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_52f83f[var0] = var7;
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
         _b_1df07c[0] = new byte[]{100, -97, -113, -58, -10, 48, -79, -48, -33, 66, -71, 92, 79, -45};
         _b_1df07c[1] = new byte[]{-59, 53, -83, 84, 12, -117, -52, 78, 49, -90, -121, -63, -88, 96, 103, 31, -100, -87, 70, 60, -9, 38, -77, -128};
         _b_1df07c[2] = new byte[]{79, -59, -12, -22, -35, 109, -41, -14, -26};
         _b_1df07c[3] = new byte[]{1, -3, 42, 28, -97, 74, 28};
         _b_1df07c[4] = new byte[]{75, 103, 87, -70, -114};
         _b_1df07c[5] = new byte[]{-58, -121, -117, -36, 23, 60};
      }

      private Object _native_api_9(Map<Object, Object> var1) {
         switch ((698 * 699 & 1) != 0 ? -1733952082 : 151798893) {
            case -1733952082:
               throw null;
            case 151798893:
               return null;
            default:
               throw null;
         }
      }

      private <T> Map<Object, Object> _native_api_10(T var1, MapSupplier var2) {
         switch ((971 * 972 & 1) != 0 ? -333370208 : 55765109) {
            case -333370208:
               throw null;
            case 55765109:
               return null;
            default:
               throw null;
         }
      }

      private Set<Class<?>> _native_api_11() {
         switch ((347 * 348 & 1) != 0 ? -1982341029 : -1251894235) {
            case -1982341029:
               throw null;
            case -1251894235:
               return Collections.emptySet();
            default:
               throw null;
         }
      }

      private Set<Class<?>> _native_api_12() {
         switch ((3827 * 3828 & 1) != 0 ? -129438461 : 1595363901) {
            case -129438461:
               throw null;
            case 1595363901:
               return Collections.emptySet();
            default:
               throw null;
         }
      }

      private static void _native_clinit_13() {
         _c_52f83f = new String[6];
         _b_1df07c = new byte[6][];
         _str_chunk_0();
         _sec_81e21f();
      }
   };
   private static final GeneralSettings GENERAL = GeneralSettings.builder()
      .setUseDefaults(false)
      .setKeyFormat(GeneralSettings.KeyFormat.OBJECT)
      .setSerializer(RAW)
      .build();
   private static String[] _c_e80583 = new String[8];
   private static byte[][] _b_5b9601 = new byte[8][];

   static BoostedYamlBackend.Document parse(String var0, int var1) throws InvalidConfigurationException {
      return _native_api_18(var0, var1);
   }

   static BoostedYamlBackend.Document parse(String var0, int var1, boolean var2) throws InvalidConfigurationException {
      return _native_api_19(var0, var1, var2);
   }

   static BoostedYamlBackend.Document empty() {
      return _native_api_20();
   }

   static Object parseValue(String var0) throws InvalidConfigurationException {
      return _native_api_21(var0);
   }

   static Map<Object, Object> raw(Section var0) {
      return _native_api_22(var0);
   }

   static String dumpValue(Object var0) {
      return _native_api_23(var0);
   }

   private static void copyNodeComments(Block<?> var0, NodeRole var1, Node var2) {
      _native_api_24(var0, var1, var2);
   }

   private static void validateTree(Node var0, IdentityHashMap<Node, Boolean> var1, IdentityHashMap<Node, Boolean> var2, int var3) {
      _native_api_25(var0, var1, var2, var3);
   }

   static {
      _str_chunk_0();
      _sec_56808e();
   }

   private static BiConsumer _lambda_bridge_11(Map var0) {
      return _jvm_bridge_27(var0);
   }

   private static void _sec_56808e() {
   }

   private static GeneralSettings _f_6f8aa8() {
      return GENERAL;
   }

   private static GeneralSettings _f_2c574e() {
      return GENERAL;
   }

   private static String _str_73c93(int var0, int var1) {
      String var2 = _c_e80583[var0];
      switch (var2 != null ? -1146604651 : -1002037495) {
         case -1146604651:
            return var2;
         case -1002037495:
            byte[] var3 = _b_5b9601[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               122, 43, 32, -73, 25, 0, 88, -76, 14, 94, -73, -121, 101, -114, 83, 10, 66, 119, 73, 54, -36, 110, -65, -12, 94, 30, 95, -3, 93, -128, 102, 71
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 569021791 : 244282299) {
                  case 244282299:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_e80583[var0] = var7;
                     return var7;
                  case 569021791:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1675648084) {
                        case 1675648084:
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
      _b_5b9601[0] = new byte[]{78, -120, 17, -83, 8, -92, 123, -17, 42, -46, -67, -80, 56, 39, 123, 18, 74, -41, 107, 35, -43, -103, -40};
      _b_5b9601[1] = new byte[]{
         -112,
         119,
         49,
         39,
         -45,
         74,
         67,
         39,
         -45,
         71,
         -100,
         35,
         -112,
         -5,
         1,
         -116,
         -107,
         32,
         79,
         -78,
         13,
         57,
         -88,
         99,
         -58,
         70,
         65,
         113,
         -124,
         -54,
         113,
         -47,
         -30,
         115,
         32,
         55,
         -127,
         87,
         69,
         37,
         -106,
         20,
         -80,
         18,
         -83,
         -40,
         83,
         -101,
         -97,
         42
      };
      _b_5b9601[2] = new byte[]{-123, 70, 110, -107, -91, 120, 29, -102, -66, 104, -12, -92, -64, -14};
      _b_5b9601[3] = new byte[]{61, -83, -76, 127, 70, -126, -104, 124, 73, -51, 50, 65, 62, 0, -57, -46, 75, -10, -56, -2, -103, -4, 45, 48};
      _b_5b9601[4] = new byte[]{76, 123, -50, -63, 108, 66, -96, -64, 101};
      _b_5b9601[5] = new byte[]{80, 20, 16, -66, 124, 50, 107};
      _b_5b9601[6] = new byte[]{102, 17, 73, 24, 17};
      _b_5b9601[7] = new byte[]{65, 58, -105, -9, 34, 16};
   }

   private static BoostedYamlBackend.Document _native_api_18(String var0, int var1) {
      switch ((5284 * 5285 & 1) != 0 ? -1143302835 : 858221098) {
         case -1143302835:
            throw null;
         case 858221098:
            return _jvm_bridge_28(var0, var1, ((-56869872 + 56869873) != 0));
         default:
            throw null;
      }
   }

   private static BoostedYamlBackend.Document _native_api_19(String var0, int var1, boolean var2) {
      if ((6989 * 6990 & 1) != 0) {
         throw null;
      } else {
         try {
            LoaderSettings var3 = _jvm_bridge_36(
               _jvm_bridge_35(
                  _jvm_bridge_34(
                     _jvm_bridge_33(
                        _jvm_bridge_32(_jvm_bridge_31(_jvm_bridge_30(_jvm_bridge_29(), Yaml11Schema.INSTANCE), var1), var2), -515141780 ^ -1632341869
                     )
                  ),
                  (((179515700 ^ -179515700) + ((179515700 & -179515700) << 1)) != 0)
               )
            );
            return new BoostedYamlBackend.Document(new ByteArrayInputStream(var0.getBytes(StandardCharsets.UTF_8)), var3);
         } catch (RuntimeException | IOException var5) {
            String var4 = var5.getMessage();
            throw new InvalidConfigurationException(
               new String(
                     new char[]{
                        (char)(28254 ^ 28183),
                        (char)('뇓' ^ '놽'),
                        (char)('鏲' ^ '鎄'),
                        (char)('銼' ^ '鋝'),
                        (char)(23448 ^ 23540),
                        (char)(23653 ^ 23564),
                        (char)('\ue182' ^ '\ue1e6'),
                        (char)('雥' ^ '雅'),
                        (char)(30134 ^ 30191),
                        (char)('雭' ^ '隬'),
                        (char)('ꤧ' ^ 'ꥪ'),
                        (char)('뗛' ^ '떗'),
                        (char)('눝' ^ '눽'),
                        (char)(14568 ^ 14476),
                        (char)(28102 ^ 28073),
                        (char)(25534 ^ 25565),
                        (char)(7831 ^ 7906),
                        (char)(26522 ^ 26615),
                        (char)(28238 ^ 28203),
                        (char)(30991 ^ 31073),
                        (char)(20048 ^ 20004),
                        (char)('뵗' ^ '뵭'),
                        (char)(25996 ^ 26028)
                     }
                  )
                  + var4,
               var5
            );
         }
      }
   }

   private static BoostedYamlBackend.Document _native_api_20() {
      if ((8386 * 8387 & 1) != 0) {
         throw null;
      } else {
         try {
            return _jvm_bridge_37("", 1995035630 + 152448017);
         } catch (InvalidConfigurationException var1) {
            throw new IllegalStateException(var1);
         }
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static Object _native_api_21(String var0) {
      if ((7680 * 7681 & 1) != 0) {
         throw null;
      } else {
         try {
            LoadSettings var1 = _jvm_bridge_47(
               _jvm_bridge_45(
                  _jvm_bridge_44(
                     _jvm_bridge_43(
                        _jvm_bridge_42(
                           _jvm_bridge_41(
                              _jvm_bridge_40(_jvm_bridge_39(_jvm_bridge_38(), Yaml11Schema.INSTANCE), 2036975932 + 110507715),
                              (((229991109 ^ -229991108) + ((229991109 & -229991108) << 1)) != 0)
                           ),
                           (116731755 ^ 2030751892) + ((116731755 & 2030751892) << 1)
                        )
                     ),
                     (((61565417 ^ -61565417) + ((61565417 & -61565417) << 1)) != 0)
                  )
               ),
               _jvm_bridge_46()
            );
            Composer var2 = new Composer(
               var1, new ParserImpl(var1, new StreamReader(var1, new YamlUnicodeReader(new ByteArrayInputStream(var0.getBytes(StandardCharsets.UTF_8)))))
            );
            if (!_jvm_bridge_48(var2)) {
               return null;
            } else {
               Node var3 = _jvm_bridge_49(var2);
               if (_jvm_bridge_50(var2)) {
                  throw new IllegalArgumentException(
                     new String(
                        new char[]{
                           (char)(26776 ^ 26837),
                           (char)('퇿' ^ '톊'),
                           (char)(19021 ^ 18977),
                           (char)(16437 ^ 16449),
                           (char)(15562 ^ 15523),
                           (char)(20889 ^ 20969),
                           (char)('鵝' ^ '鴱'),
                           (char)(29592 ^ 29693),
                           (char)('\ueab3' ^ '\uea93'),
                           (char)(30585 ^ 30496),
                           (char)(23661 ^ 23596),
                           (char)('膰' ^ '臽'),
                           (char)(21229 ^ 21153),
                           (char)(13802 ^ 13770),
                           (char)(22467 ^ 22439),
                           (char)(8982 ^ 9081),
                           (char)('蜒' ^ '蝱'),
                           (char)('蘇' ^ '虲'),
                           (char)(23776 ^ 23693),
                           (char)('묗' ^ '뭲'),
                           (char)(8317 ^ 8211),
                           (char)('\ueb22' ^ '\ueb56'),
                           (char)(19723 ^ 19832),
                           (char)(22335 ^ 22303),
                           (char)('꿴' ^ '꾕'),
                           (char)(4097 ^ 4211),
                           (char)(31098 ^ 31007),
                           (char)('霜' ^ '霼'),
                           (char)('롴' ^ '렚'),
                           (char)('铄' ^ '钫'),
                           (char)(10255 ^ 10363),
                           (char)(7493 ^ 7525),
                           (char)('\ue15a' ^ '\ue129'),
                           (char)(32362 ^ 32287),
                           (char)('쟒' ^ '잢'),
                           (char)('\ud982' ^ '\ud9f2'),
                           (char)('뀫' ^ '끄'),
                           (char)(23894 ^ 23844),
                           (char)(8126 ^ 8138),
                           (char)(7717 ^ 7744),
                           (char)(23788 ^ 23688)
                        }
                     )
                  );
               } else if (_jvm_bridge_52(_jvm_bridge_51(var3), Tag.COMMENT)) {
                  return null;
               } else {
                  _jvm_bridge_53(var3, new IdentityHashMap(), new IdentityHashMap(), (108091234 ^ -108091234) + ((108091234 & -108091234) << 1));
                  BoostedYamlBackend.CompatibilityConstructor var4 = new BoostedYamlBackend.CompatibilityConstructor(var1);
                  boolean var10 = false /* VF: Semaphore variable */;

                  Object var5;
                  try {
                     var10 = true;
                     var5 = _jvm_bridge_54(var4, Optional.of(var3));
                     var10 = false;
                  } finally {
                     if (var10) {
                        _jvm_bridge_56(var4);
                     }
                  }

                  _jvm_bridge_55(var4);
                  return var5;
               }
            }
         } catch (RuntimeException var12) {
            String var7 = var12.getMessage();
            throw new InvalidConfigurationException(_str_73c93(0, 2068303229) + var7, var12);
         }
      }
   }

   private static Map<Object, Object> _native_api_22(Section var0) {
      switch ((2095 * 2096 & 1) != 0 ? 614750665 : 561926909) {
         case 561926909:
            LinkedHashMap var1 = new LinkedHashMap();
            ((Map)_jvm_bridge_57(var0)).forEach(_jvm_bridge_58(var1));
            return var1;
         case 614750665:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_23(Object var0) {
      switch ((7697 * 7698 & 1) != 0 ? -3831431 : 1176851315) {
         case -3831431:
            throw null;
         case 1176851315:
            DumperSettings var1 = _jvm_bridge_61(_jvm_bridge_60(_jvm_bridge_59(), Yaml11Schema.INSTANCE));
            DumpSettings var2 = _jvm_bridge_62(var1);
            return _jvm_bridge_64(new Dump(var2, new BoostedYamlBackend.DateRepresenter(BoostedYamlBackend.Document.class, _jvm_bridge_63(), var1, var2)), var0);
         default:
            throw null;
      }
   }

   private static void _native_api_24(Block<?> var0, NodeRole var1, Node var2) {
      switch ((4599 * 4600 & 1) != 0 ? -1018986030 : -712709326) {
         case -1018986030:
            throw null;
         case -712709326:
            _jvm_bridge_66(var0, var1, Comments.Position.BEFORE, _jvm_bridge_65(var2));
            _jvm_bridge_68(var0, var1, Comments.Position.INLINE, _jvm_bridge_67(var2));
            _jvm_bridge_70(var0, var1, Comments.Position.AFTER, _jvm_bridge_69(var2));
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_25(Node var0, IdentityHashMap<Node, Boolean> var1, IdentityHashMap<Node, Boolean> var2, int var3) {
      switch ((6138 * 6139 & 1) != 0 ? -842213195 : -1767029297) {
         case -1767029297:
            switch (var3 > (-1189775328 ^ -1189775292) ? 161274665 : 2119525371) {
               case 161274665:
                  throw new IllegalArgumentException(
                     new String(
                        new char[]{
                           (char)('꘍' ^ 'Ꙕ'),
                           (char)(20866 ^ 20931),
                           (char)('ꑄ' ^ 'ꐉ'),
                           (char)('퍽' ^ '팱'),
                           (char)('釋' ^ '釫'),
                           (char)(30571 ^ 30469),
                           (char)('\uddd9' ^ '\uddbc'),
                           (char)(6952 ^ 7003),
                           (char)('\uee37' ^ '\uee43'),
                           (char)('钏' ^ '铦'),
                           (char)('쟫' ^ '입'),
                           (char)(31445 ^ 31410),
                           (char)(28109 ^ 28141),
                           (char)(15515 ^ 15615),
                           (char)(31681 ^ 31652),
                           (char)(16451 ^ 16435),
                           (char)('혖' ^ '홢'),
                           (char)('覞' ^ '觶'),
                           (char)('됳' ^ '됓'),
                           (char)(19835 ^ 19742),
                           (char)('촂' ^ '쵺'),
                           (char)('펳' ^ '폐'),
                           (char)('맏' ^ '릪'),
                           (char)(32574 ^ 32603),
                           (char)('ꐁ' ^ 'ꑥ'),
                           (char)('釼' ^ '醏'),
                           (char)('꾌' ^ '꾬'),
                           (char)(18010 ^ 18027),
                           (char)(32380 ^ 32332),
                           (char)('ꫨ' ^ '\uaad8')
                        }
                     )
                  );
               case 2119525371:
                  switch (var2.containsKey(var0) ? 1370726886 : 1495697874) {
                     case 1370726886:
                        return;
                     case 1495697874:
                        switch (var1.put(var0, Boolean.TRUE) != null ? -1403359319 : 2079566585) {
                           case -1403359319:
                              throw new IllegalArgumentException(_str_73c93(1, -445498952));
                           case 2079566585:
                              label92:
                              switch (var0 instanceof MappingNode ? 2065337496 : -1951303219) {
                                 case -1951303219:
                                    switch (var0 instanceof SequenceNode ? -2133712914 : -1841959379) {
                                       case -2133712914:
                                          SequenceNode var5 = (SequenceNode)var0;
                                          Iterator var8 = _jvm_bridge_76(var5).iterator();

                                          while (true) {
                                             switch (var8.hasNext() ? 2044341269 : -1676765589) {
                                                case -1676765589:
                                                   break label92;
                                                case 2044341269:
                                                   Node var9 = (Node)var8.next();
                                                   _jvm_bridge_77(var9, var1, var2, var3 + -94015001 + 94015002);
                                                   switch (-807838154) {
                                                      case -807838154:
                                                         continue;
                                                      default:
                                                         throw null;
                                                   }
                                                default:
                                                   throw null;
                                             }
                                          }
                                       case -1841959379:
                                          break label92;
                                       default:
                                          throw null;
                                    }
                                 case 2065337496:
                                    MappingNode var4 = (MappingNode)var0;
                                    Iterator var6 = _jvm_bridge_71(var4).iterator();

                                    while (true) {
                                       switch (var6.hasNext() ? 752812554 : 299288743) {
                                          case 299288743:
                                             switch (1788978574) {
                                                case 1788978574:
                                                   break label92;
                                                default:
                                                   throw null;
                                             }
                                          case 752812554:
                                             NodeTuple var7 = (NodeTuple)var6.next();
                                             _jvm_bridge_73(_jvm_bridge_72(var7), var1, var2, var3 + (-1921794732 ^ -1921794731));
                                             _jvm_bridge_75(_jvm_bridge_74(var7), var1, var2, var3 + (68365128 ^ -68365127) + ((68365128 & -68365127) << 1));
                                             switch (-846252470) {
                                                case -846252470:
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

                              var1.remove(var0);
                              var2.put(var0, Boolean.TRUE);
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
         case -842213195:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_26(Map var0, Object var1, Block var2) {
      switch ((1913 * 1914 & 1) != 0 ? 323382433 : 1448535105) {
         case 323382433:
            throw null;
         case 1448535105:
            var0.put(var1, switch (var2 instanceof Section ? -175994564 : 84072240) {
               case -175994564 -> {
                  Section var3 = (Section)var2;
                  yield _jvm_bridge_78(var3);
                  switch (1100565671) {
                     case 1100565671:
                     default:
                        throw null;
                  }
               }
               case 84072240 -> _jvm_bridge_79(var2);
               default -> throw null;
            });
            return;
         default:
            throw null;
      }
   }

   private static BiConsumer _jvm_bridge_27(Map var0) {
      return (var1, var2) -> _native_api_26(var0, var1, var2);
   }

   private static BoostedYamlBackend.Document _jvm_bridge_28(String var0, int var1, boolean var2) {
      return parse(var0, var1, var2);
   }

   private static LoadSettingsBuilder _jvm_bridge_29() {
      return LoadSettings.builder();
   }

   private static LoadSettingsBuilder _jvm_bridge_30(LoadSettingsBuilder var0, Schema var1) {
      return var0.setSchema(var1);
   }

   private static LoadSettingsBuilder _jvm_bridge_31(LoadSettingsBuilder var0, int var1) {
      return var0.setCodePointLimit(var1);
   }

   private static LoadSettingsBuilder _jvm_bridge_32(LoadSettingsBuilder var0, boolean var1) {
      return var0.setAllowDuplicateKeys(var1);
   }

   private static LoadSettingsBuilder _jvm_bridge_33(LoadSettingsBuilder var0, int var1) {
      return var0.setMaxAliasesForCollections(var1);
   }

   private static LoaderSettings.Builder _jvm_bridge_34(LoadSettingsBuilder var0) {
      return LoaderSettings.builder(var0);
   }

   private static LoaderSettings.Builder _jvm_bridge_35(LoaderSettings.Builder var0, boolean var1) {
      return var0.setCreateFileIfAbsent(var1);
   }

   private static LoaderSettings _jvm_bridge_36(LoaderSettings.Builder var0) {
      return var0.build();
   }

   private static BoostedYamlBackend.Document _jvm_bridge_37(String var0, int var1) {
      return parse(var0, var1);
   }

   private static LoadSettingsBuilder _jvm_bridge_38() {
      return LoadSettings.builder();
   }

   private static LoadSettingsBuilder _jvm_bridge_39(LoadSettingsBuilder var0, Schema var1) {
      return var0.setSchema(var1);
   }

   private static LoadSettingsBuilder _jvm_bridge_40(LoadSettingsBuilder var0, int var1) {
      return var0.setCodePointLimit(var1);
   }

   private static LoadSettingsBuilder _jvm_bridge_41(LoadSettingsBuilder var0, boolean var1) {
      return var0.setAllowDuplicateKeys(var1);
   }

   private static LoadSettingsBuilder _jvm_bridge_42(LoadSettingsBuilder var0, int var1) {
      return var0.setMaxAliasesForCollections(var1);
   }

   private static LoaderSettings.Builder _jvm_bridge_43(LoadSettingsBuilder var0) {
      return LoaderSettings.builder(var0);
   }

   private static LoaderSettings.Builder _jvm_bridge_44(LoaderSettings.Builder var0, boolean var1) {
      return var0.setCreateFileIfAbsent(var1);
   }

   private static LoaderSettings _jvm_bridge_45(LoaderSettings.Builder var0) {
      return var0.build();
   }

   private static GeneralSettings _jvm_bridge_46() {
      return _f_6f8aa8();
   }

   private static LoadSettings _jvm_bridge_47(LoaderSettings var0, GeneralSettings var1) {
      return var0.buildEngineSettings(var1);
   }

   private static boolean _jvm_bridge_48(Composer var0) {
      return var0.hasNext();
   }

   private static Node _jvm_bridge_49(Composer var0) {
      return var0.next();
   }

   private static boolean _jvm_bridge_50(Composer var0) {
      return var0.hasNext();
   }

   private static Tag _jvm_bridge_51(Node var0) {
      return var0.getTag();
   }

   private static boolean _jvm_bridge_52(Tag var0, Object var1) {
      return var0.equals(var1);
   }

   private static void _jvm_bridge_53(Node var0, IdentityHashMap var1, IdentityHashMap var2, int var3) {
      validateTree(var0, var1, var2, var3);
   }

   private static Object _jvm_bridge_54(BoostedYamlBackend.CompatibilityConstructor var0, Optional var1) {
      return var0.constructSingleDocument(var1);
   }

   private static void _jvm_bridge_55(BoostedYamlBackend.CompatibilityConstructor var0) {
      var0.clear();
   }

   private static void _jvm_bridge_56(BoostedYamlBackend.CompatibilityConstructor var0) {
      var0.clear();
   }

   private static Object _jvm_bridge_57(Section var0) {
      return var0.getStoredValue();
   }

   private static BiConsumer _jvm_bridge_58(Map var0) {
      return _lambda_bridge_11(var0);
   }

   private static DumperSettings.Builder _jvm_bridge_59() {
      return DumperSettings.builder();
   }

   private static DumperSettings.Builder _jvm_bridge_60(DumperSettings.Builder var0, Schema var1) {
      return var0.setSchema(var1);
   }

   private static DumperSettings _jvm_bridge_61(DumperSettings.Builder var0) {
      return var0.build();
   }

   private static DumpSettings _jvm_bridge_62(DumperSettings var0) {
      return var0.buildEngineSettings();
   }

   private static GeneralSettings _jvm_bridge_63() {
      return _f_2c574e();
   }

   private static String _jvm_bridge_64(Dump var0, Object var1) {
      return var0.dumpToString(var1);
   }

   private static List _jvm_bridge_65(Node var0) {
      return var0.getBlockComments();
   }

   private static void _jvm_bridge_66(Block var0, NodeRole var1, Comments.Position var2, List var3) {
      Comments.set(var0, var1, var2, var3);
   }

   private static List _jvm_bridge_67(Node var0) {
      return var0.getInLineComments();
   }

   private static void _jvm_bridge_68(Block var0, NodeRole var1, Comments.Position var2, List var3) {
      Comments.set(var0, var1, var2, var3);
   }

   private static List _jvm_bridge_69(Node var0) {
      return var0.getEndComments();
   }

   private static void _jvm_bridge_70(Block var0, NodeRole var1, Comments.Position var2, List var3) {
      Comments.set(var0, var1, var2, var3);
   }

   private static List _jvm_bridge_71(MappingNode var0) {
      return var0.getValue();
   }

   private static Node _jvm_bridge_72(NodeTuple var0) {
      return var0.getKeyNode();
   }

   private static void _jvm_bridge_73(Node var0, IdentityHashMap var1, IdentityHashMap var2, int var3) {
      validateTree(var0, var1, var2, var3);
   }

   private static Node _jvm_bridge_74(NodeTuple var0) {
      return var0.getValueNode();
   }

   private static void _jvm_bridge_75(Node var0, IdentityHashMap var1, IdentityHashMap var2, int var3) {
      validateTree(var0, var1, var2, var3);
   }

   private static List _jvm_bridge_76(SequenceNode var0) {
      return var0.getValue();
   }

   private static void _jvm_bridge_77(Node var0, IdentityHashMap var1, IdentityHashMap var2, int var3) {
      validateTree(var0, var1, var2, var3);
   }

   private static Map _jvm_bridge_78(Section var0) {
      return raw(var0);
   }

   private static Object _jvm_bridge_79(Block var0) {
      return var0.getStoredValue();
   }

   private static final class CompatibilityConstructor extends ExtendedConstructor {
      private final Set<MappingNode> flattened = Collections.newSetFromMap(new IdentityHashMap<>());
      private static String[] _c_9b8421;
      private static byte[][] _b_69f014;

      private CompatibilityConstructor(LoadSettings var1) {
         super(var1, BoostedYamlBackend.RAW);
         this.tagConstructors
            .put(
               new Tag(
                  new String(
                     new char[]{
                        (char)('ꢣ' ^ '꣗'),
                        (char)('詁' ^ '訠'),
                        (char)('틀' ^ '튧'),
                        (char)(10984 ^ 10962),
                        (char)(6248 ^ 6161),
                        (char)(12856 ^ 12889),
                        (char)('豾' ^ '谓'),
                        (char)(23746 ^ 23726),
                        (char)(26971 ^ 26997),
                        (char)(6204 ^ 6227),
                        (char)('ꯤ' ^ 'ꮖ'),
                        (char)(21548 ^ 21579),
                        (char)('ꢤ' ^ 'ꢈ'),
                        (char)('鰅' ^ '鰷'),
                        (char)(11160 ^ 11176),
                        (char)('\udcab' ^ '\udc9b'),
                        (char)('\ue5b4' ^ '\ue586'),
                        (char)('몟' ^ '몥'),
                        (char)(31794 ^ 31837),
                        (char)('깟' ^ '긲'),
                        (char)('퉷' ^ '툖'),
                        (char)('쨰' ^ '쩀')
                     }
                  )
               ),
               _lambda_bridge_7(this)
            );
         this.tagConstructors
            .put(
               new Tag(
                  new String(
                     new char[]{
                        (char)('酜' ^ '鄨'),
                        (char)(27700 ^ 27733),
                        (char)(21911 ^ 22000),
                        (char)('鯠' ^ '鯚'),
                        (char)('釪' ^ '醓'),
                        (char)(31186 ^ 31155),
                        (char)('쭀' ^ '쬭'),
                        (char)('貈' ^ '賤'),
                        (char)('졪' ^ '졄'),
                        (char)('슉' ^ '싦'),
                        (char)(13998 ^ 14044),
                        (char)('饽' ^ '餚'),
                        (char)('鎿' ^ '鎓'),
                        (char)('킏' ^ '킽'),
                        (char)('髾' ^ '髎'),
                        (char)('ꀚ' ^ 'ꀪ'),
                        (char)('鍤' ^ '鍖'),
                        (char)('肢' ^ '肘'),
                        (char)(22033 ^ 22113),
                        (char)('퉦' ^ '툇'),
                        (char)('썝' ^ '쌴'),
                        (char)(31744 ^ 31858),
                        (char)('픂' ^ '핱')
                     }
                  )
               ),
               _lambda_bridge_8(this)
            );
      }

      Object value(Node var1) {
         return this._native_api_15(var1);
      }

      private static List<NodeTuple> orderedPairs(Node var0) {
         return _native_api_16(var0);
      }

      @Override
      protected void flattenMapping(MappingNode var1) {
         this._native_api_17(var1);
      }

      private void merge(MappingNode var1, Map<Object, NodeTuple> var2) {
         this._native_api_18(var1, var2);
      }

      private static ConstructNode _lambda_bridge_7(BoostedYamlBackend.CompatibilityConstructor var0) {
         return _jvm_bridge_21(var0);
      }

      private static ConstructNode _lambda_bridge_8(BoostedYamlBackend.CompatibilityConstructor var0) {
         return _jvm_bridge_22(var0);
      }

      private static void _sec_120efa() {
      }

      static {
         _native_clinit_23();
      }

      private static String _str_bdf29f(int var0, int var1) {
         String var2 = _c_9b8421[var0];
         switch (var2 != null ? -1814806480 : -134797639) {
            case -1814806480:
               return var2;
            case -134797639:
               byte[] var3 = _b_69f014[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  5,
                  44,
                  94,
                  121,
                  -106,
                  -46,
                  122,
                  -50,
                  98,
                  -104,
                  82,
                  26,
                  -90,
                  36,
                  45,
                  -106,
                  19,
                  -34,
                  48,
                  -90,
                  86,
                  -95,
                  -66,
                  93,
                  -114,
                  106,
                  57,
                  54,
                  -64,
                  85,
                  125,
                  -28
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 538932912 : -726663181) {
                     case -726663181:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_9b8421[var0] = var7;
                        return var7;
                     case 538932912:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-462647140) {
                           case -462647140:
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
         _b_69f014[0] = new byte[]{
            112,
            -126,
            -73,
            14,
            -122,
            114,
            -126,
            -75,
            55,
            37,
            -67,
            97,
            -74,
            -122,
            -58,
            -7,
            3,
            126,
            -56,
            -103,
            22,
            15,
            93,
            48,
            -98,
            -56,
            -42,
            68,
            -110,
            -1,
            -123,
            -37,
            88,
            -106,
            -89,
            18,
            -122,
            126,
            -97,
            -65,
            38,
            54,
            -79,
            107,
            -74,
            -114,
            -33,
            -24,
            64,
            101,
            -42,
            -64,
            70,
            1,
            90,
            39,
            -98,
            -56,
            -46,
            89,
            -128,
            -13,
            -103,
            -100,
            21,
            -122,
            -70,
            18,
            -44,
            100
         };
         _b_69f014[1] = new byte[]{
            104,
            -36,
            -71,
            -71,
            -9,
            78,
            -28,
            34,
            43,
            58,
            -117,
            -2,
            -86,
            -103,
            -26,
            100,
            75,
            46,
            -19,
            72,
            20,
            5,
            97,
            -75,
            -52,
            -102,
            -26,
            -105,
            -127,
            -28,
            -77,
            69,
            70,
            -114,
            -64,
            -103,
            -102,
            113,
            -95,
            62,
            59,
            45,
            -126,
            -8,
            -17,
            -44,
            -4,
            113,
            31,
            99,
            -17,
            87,
            9
         };
         _b_69f014[2] = new byte[]{-90, 122, -36, 63, 118, -111, -13, -124, -114, -107, -35, 93, 95, 99};
         _b_69f014[3] = new byte[]{-54, 83, 7, -43, 65, -87, 119, 98, -83, -14, 26, -72, 117, 83, 116, 42, -110, -90, 124, 10, -101, -54, -31, -3};
         _b_69f014[4] = new byte[]{-109, 115, 116, 107, 67, -97, 70, -34, -87};
         _b_69f014[5] = new byte[]{-106, 47, -102, 20, 74, -36, -67};
         _b_69f014[6] = new byte[]{-40, 110, -6, -78, 95};
         _b_69f014[7] = new byte[]{-75, 107, 37, 93, 38, -108};
      }

      private Object _native_api_15(Node var1) {
         switch ((307 * 308 & 1) != 0 ? 97305870 : 1016736877) {
            case 97305870:
               throw null;
            case 1016736877:
               Object var2 = _jvm_bridge_24(this, var1);

               return switch (var2 == null ? 1497193621 : 971486846) {
                  case 1497193621 -> {
                     switch (_jvm_bridge_26(_jvm_bridge_25(var1), Tag.NULL) ? -272838692 : 603144318) {
                        case -272838692:
                           break;
                        case 603144318:
                           yield _jvm_bridge_27(this, var1);
                        default:
                           throw null;
                     }
                  }
                  case 971486846 -> {
                     yield var2;
                     switch (-970003084) {
                        case -970003084:
                        default:
                           throw null;
                     }
                  }
                  default -> throw null;
               };
            default:
               throw null;
         }
      }

      private static List<NodeTuple> _native_api_16(Node var0) {
         switch ((9395 * 9396 & 1) != 0 ? 1984549192 : -68293357) {
            case -68293357:
               switch (var0 instanceof SequenceNode ? -22118221 : 760000411) {
                  case -22118221:
                     SequenceNode var1 = (SequenceNode)var0;
                     switch (-940927051) {
                        case -940927051:
                           ArrayList var2 = new ArrayList(_jvm_bridge_28(var1).size());
                           Iterator var3 = _jvm_bridge_29(var1).iterator();

                           while (true) {
                              switch (var3.hasNext() ? 365508919 : 679571359) {
                                 case 365508919:
                                    Node var4 = (Node)var3.next();
                                    switch (var4 instanceof MappingNode ? -711556703 : 421013713) {
                                       case -711556703:
                                          MappingNode var5 = (MappingNode)var4;
                                          switch (_jvm_bridge_30(var5).size() != (208567775 ^ -208567774) + ((208567775 & -208567774) << 1)
                                             ? -383791233
                                             : -787091091) {
                                             case -787091091:
                                                var2.add((NodeTuple)_jvm_bridge_31(var5).getFirst());
                                                switch (-1406961619) {
                                                   case -1406961619:
                                                      continue;
                                                   default:
                                                      throw null;
                                                }
                                             case -383791233:
                                                break;
                                             default:
                                                throw null;
                                          }
                                       case 421013713:
                                          throw new IllegalArgumentException(_str_bdf29f(0, 529190704));
                                       default:
                                          throw null;
                                    }
                                 case 679571359:
                                    return var2;
                                 default:
                                    throw null;
                              }
                           }
                        default:
                           throw null;
                     }
                  case 760000411:
                     throw new IllegalArgumentException(
                        new String(
                           new char[]{
                              (char)(17678 ^ 17743),
                              (char)(28099 ^ 28077),
                              (char)(24615 ^ 24583),
                              (char)('셊' ^ '섥'),
                              (char)('\uedd6' ^ '\ueda4'),
                              (char)('ꓹ' ^ '꒝'),
                              (char)(17488 ^ 17461),
                              (char)('馲' ^ '駀'),
                              (char)('轖' ^ '輳'),
                              (char)('\ude6d' ^ '\ude09'),
                              (char)(29120 ^ 29152),
                              (char)('쓃' ^ '쒮'),
                              (char)(19151 ^ 19118),
                              (char)(31531 ^ 31579),
                              (char)(19434 ^ 19402),
                              (char)(32427 ^ 32452),
                              (char)(17348 ^ 17334),
                              (char)(19870 ^ 19902),
                              (char)(11571 ^ 11587),
                              (char)(31763 ^ 31858),
                              (char)(10726 ^ 10639),
                              (char)(16429 ^ 16479),
                              (char)('걓' ^ '갠'),
                              (char)(9528 ^ 9496),
                              (char)(14672 ^ 14630),
                              (char)(24523 ^ 24490),
                              (char)('\udea0' ^ '\udecc'),
                              (char)('톪' ^ '퇟'),
                              (char)(5434 ^ 5471),
                              (char)('쵞' ^ '쵾'),
                              (char)('꩘' ^ 'ꨵ'),
                              (char)(16260 ^ 16369),
                              (char)('ꔑ' ^ 'ꕢ'),
                              (char)(32229 ^ 32145),
                              (char)('菌' ^ '菬'),
                              (char)(26861 ^ 26767),
                              (char)(9568 ^ 9477),
                              (char)('홪' ^ '홊'),
                              (char)('좗' ^ '죶'),
                              (char)(19278 ^ 19310),
                              (char)(15061 ^ 15014),
                              (char)(29807 ^ 29706),
                              (char)(15206 ^ 15127),
                              (char)('\ue583' ^ '\ue5f6'),
                              (char)('ꚫ' ^ 'ꛎ'),
                              (char)('붚' ^ '뷴'),
                              (char)(4158 ^ 4189),
                              (char)('ꛗ' ^ 'ꚲ')
                           }
                        )
                     );
                  default:
                     throw null;
               }
            case 1984549192:
               throw null;
            default:
               throw null;
         }
      }

      private void _native_api_17(MappingNode var1) {
         switch ((9353 * 9354 & 1) != 0 ? 43283203 : -1273268954) {
            case -1273268954:
               switch (!this.flattened.add(var1) ? 432027920 : -1656982233) {
                  case -1656982233:
                     ArrayList var2 = new ArrayList(_jvm_bridge_32(var1));
                     ArrayList var3 = new ArrayList();
                     Iterator var4 = var2.iterator();

                     while (true) {
                        switch (var4.hasNext() ? -1953171639 : -99040703) {
                           case -1953171639:
                              NodeTuple var14 = (NodeTuple)var4.next();
                              switch (!_jvm_bridge_35(_jvm_bridge_34(_jvm_bridge_33(var14)), Yaml11Schema.MERGE) ? 919053048 : 2009763775) {
                                 case 919053048:
                                    var3.add(var14);
                                 case 2009763775:
                                    switch (1824943256) {
                                       case 1824943256:
                                          continue;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case -99040703:
                              _jvm_bridge_36(var1, var3);
                              super.flattenMapping(var1);
                              Set var13 = Collections.newSetFromMap(new IdentityHashMap());
                              var13.addAll(_jvm_bridge_37(var1));
                              LinkedHashMap var5 = new LinkedHashMap();
                              Iterator var6 = var2.iterator();

                              while (true) {
                                 switch (var6.hasNext() ? 887278792 : -43519617) {
                                    case -43519617:
                                       _jvm_bridge_48(var1, new ArrayList(var5.values()));
                                       return;
                                    case 887278792:
                                       NodeTuple var7 = (NodeTuple)var6.next();
                                       label137:
                                       switch (!_jvm_bridge_40(_jvm_bridge_39(_jvm_bridge_38(var7)), Yaml11Schema.MERGE) ? 1121667292 : 468345446) {
                                          case 468345446:
                                             Node var10 = _jvm_bridge_43(var7);
                                             switch (var10 instanceof MappingNode ? -1013474287 : 277862265) {
                                                case -1013474287:
                                                   MappingNode var9 = (MappingNode)var10;
                                                   _jvm_bridge_44(this, var9, var5);
                                                   switch (-1764789728) {
                                                      case -1764789728:
                                                         break label137;
                                                      default:
                                                         throw null;
                                                   }
                                                case 277862265:
                                                   var10 = _jvm_bridge_45(var7);
                                                   switch (var10 instanceof SequenceNode ? 1136075566 : -831407333) {
                                                      case -831407333:
                                                         throw new IllegalArgumentException(_str_bdf29f(1, -2118201300));
                                                      case 1136075566:
                                                         SequenceNode var8 = (SequenceNode)var10;
                                                         Iterator var16 = _jvm_bridge_46(var8).iterator();

                                                         while (true) {
                                                            switch (var16.hasNext() ? -2074377998 : 389350968) {
                                                               case -2074377998:
                                                                  Node var11 = (Node)var16.next();
                                                                  switch (var11 instanceof MappingNode ? -2103148773 : 2092010285) {
                                                                     case -2103148773:
                                                                        MappingNode var12 = (MappingNode)var11;
                                                                        switch (-1383115696) {
                                                                           case -1383115696:
                                                                              _jvm_bridge_47(this, var12, var5);
                                                                              switch (-2122372261) {
                                                                                 case -2122372261:
                                                                                    continue;
                                                                                 default:
                                                                                    throw null;
                                                                              }
                                                                           default:
                                                                              throw null;
                                                                        }
                                                                     case 2092010285:
                                                                        throw new IllegalArgumentException(
                                                                           new String(
                                                                              new char[]{
                                                                                 (char)(4246 ^ 4311),
                                                                                 (char)(5879 ^ 5847),
                                                                                 (char)(13394 ^ 13323),
                                                                                 (char)(21204 ^ 21141),
                                                                                 (char)(4943 ^ 4866),
                                                                                 (char)('\ue1e7' ^ '\ue1ab'),
                                                                                 (char)('螷' ^ '螗'),
                                                                                 (char)('誈' ^ '諥'),
                                                                                 (char)('ꓛ' ^ '꒾'),
                                                                                 (char)(22237 ^ 22191),
                                                                                 (char)('룂' ^ '뢥'),
                                                                                 (char)('肢' ^ '胇'),
                                                                                 (char)(18817 ^ 18849),
                                                                                 (char)(27434 ^ 27481),
                                                                                 (char)(20489 ^ 20588),
                                                                                 (char)(13863 ^ 13910),
                                                                                 (char)('\ue052' ^ '\ue027'),
                                                                                 (char)('\udb5d' ^ '\udb38'),
                                                                                 (char)(15419 ^ 15445),
                                                                                 (char)(25176 ^ 25147),
                                                                                 (char)('뻳' ^ '뺖'),
                                                                                 (char)('쥕' ^ '쥵'),
                                                                                 (char)('긬' ^ '깁'),
                                                                                 (char)('쑫' ^ '쐞'),
                                                                                 (char)(8669 ^ 8622),
                                                                                 (char)(20956 ^ 20904),
                                                                                 (char)('蹃' ^ '蹣'),
                                                                                 (char)('눞' ^ '뉽'),
                                                                                 (char)('鶆' ^ '鷩'),
                                                                                 (char)('갘' ^ '걶'),
                                                                                 (char)(10752 ^ 10868),
                                                                                 (char)(4648 ^ 4681),
                                                                                 (char)(22682 ^ 22771),
                                                                                 (char)(16929 ^ 16975),
                                                                                 (char)(6250 ^ 6218),
                                                                                 (char)(23604 ^ 23643),
                                                                                 (char)('\ue715' ^ '\ue77b'),
                                                                                 (char)('면' ^ '먘'),
                                                                                 (char)('膶' ^ '臏'),
                                                                                 (char)(30083 ^ 30115),
                                                                                 (char)(12523 ^ 12422),
                                                                                 (char)(31711 ^ 31678),
                                                                                 (char)(16683 ^ 16731),
                                                                                 (char)('ꎫ' ^ 'ꏘ')
                                                                              }
                                                                           )
                                                                        );
                                                                     default:
                                                                        throw null;
                                                                  }
                                                               case 389350968:
                                                                  switch (-1491442923) {
                                                                     case -1491442923:
                                                                        break label137;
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
                                                default:
                                                   throw null;
                                             }
                                          case 1121667292:
                                             switch (var13.contains(var7) ? -70039443 : 93638646) {
                                                case -70039443:
                                                   var5.put(_jvm_bridge_42(this, _jvm_bridge_41(var7)), var7);
                                                   switch (534769256) {
                                                      case 534769256:
                                                         break label137;
                                                      default:
                                                         throw null;
                                                   }
                                                case 93638646:
                                                   break label137;
                                                default:
                                                   throw null;
                                             }
                                          default:
                                             throw null;
                                       }

                                       switch (-1721632667) {
                                          case -1721632667:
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
                  case 432027920:
                     return;
                  default:
                     throw null;
               }
            case 43283203:
               throw null;
            default:
               throw null;
         }
      }

      private void _native_api_18(MappingNode var1, Map<Object, NodeTuple> var2) {
         switch ((2296 * 2297 & 1) != 0 ? -1634388064 : 484037491) {
            case -1634388064:
               throw null;
            case 484037491:
               _jvm_bridge_49(this, var1);
               Iterator var3 = _jvm_bridge_50(var1).iterator();

               while (true) {
                  switch (var3.hasNext() ? -478864558 : -1037069880) {
                     case -1037069880:
                        return;
                     case -478864558:
                        NodeTuple var4 = (NodeTuple)var3.next();
                        var2.putIfAbsent(_jvm_bridge_52(this, _jvm_bridge_51(var4)), var4);
                        switch (-1816475565) {
                           case -1816475565:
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

      private Object _native_api_19(Node var1) {
         switch ((3608 * 3609 & 1) != 0 ? 943555501 : 619431866) {
            case 619431866:
               ArrayList var2 = new ArrayList();
               Iterator var3 = _jvm_bridge_53(var1).iterator();

               while (true) {
                  switch (var3.hasNext() ? 536414044 : 234084308) {
                     case 234084308:
                        return var2;
                     case 536414044:
                        NodeTuple var4 = (NodeTuple)var3.next();
                        Object[] var10001 = new Object[-19570474 + 19570476];
                        var10001[(157099295 ^ -157099295) + ((157099295 & -157099295) << 1)] = _jvm_bridge_55(this, _jvm_bridge_54(var4));
                        var10001[-835198285 ^ -835198286] = _jvm_bridge_57(this, _jvm_bridge_56(var4));
                        var2.add(var10001);
                        switch (1188352208) {
                           case 1188352208:
                              continue;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
            case 943555501:
               throw null;
            default:
               throw null;
         }
      }

      private Object _native_api_20(Node var1) {
         switch ((4344 * 4345 & 1) != 0 ? 1856094809 : -976491348) {
            case -976491348:
               LinkedHashMap var2 = new LinkedHashMap();
               Iterator var3 = _jvm_bridge_58(var1).iterator();

               while (true) {
                  switch (var3.hasNext() ? 1024804456 : -88747057) {
                     case -88747057:
                        return var2;
                     case 1024804456:
                        NodeTuple var4 = (NodeTuple)var3.next();
                        var2.put(_jvm_bridge_60(this, _jvm_bridge_59(var4)), _jvm_bridge_62(this, _jvm_bridge_61(var4)));
                        switch (-1687476501) {
                           case -1687476501:
                              continue;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
            case 1856094809:
               throw null;
            default:
               throw null;
         }
      }

      private static ConstructNode _jvm_bridge_21(BoostedYamlBackend.CompatibilityConstructor var0) {
         return var1 -> this._native_api_20(var1);
      }

      private static ConstructNode _jvm_bridge_22(BoostedYamlBackend.CompatibilityConstructor var0) {
         return var1 -> this._native_api_19(var1);
      }

      private static void _native_clinit_23() {
         _c_9b8421 = new String[8];
         _b_69f014 = new byte[8][];
         _str_chunk_0();
         _sec_120efa();
      }

      private static Object _jvm_bridge_24(BoostedYamlBackend.CompatibilityConstructor var0, Node var1) {
         return var0.getConstructed(var1);
      }

      private static Tag _jvm_bridge_25(Node var0) {
         return var0.getTag();
      }

      private static boolean _jvm_bridge_26(Tag var0, Object var1) {
         return var0.equals(var1);
      }

      private static Object _jvm_bridge_27(BoostedYamlBackend.CompatibilityConstructor var0, Node var1) {
         return var0.constructObject(var1);
      }

      private static List _jvm_bridge_28(SequenceNode var0) {
         return var0.getValue();
      }

      private static List _jvm_bridge_29(SequenceNode var0) {
         return var0.getValue();
      }

      private static List _jvm_bridge_30(MappingNode var0) {
         return var0.getValue();
      }

      private static List _jvm_bridge_31(MappingNode var0) {
         return var0.getValue();
      }

      private static List _jvm_bridge_32(MappingNode var0) {
         return var0.getValue();
      }

      private static Node _jvm_bridge_33(NodeTuple var0) {
         return var0.getKeyNode();
      }

      private static Tag _jvm_bridge_34(Node var0) {
         return var0.getTag();
      }

      private static boolean _jvm_bridge_35(Tag var0, Object var1) {
         return var0.equals(var1);
      }

      private static void _jvm_bridge_36(MappingNode var0, List var1) {
         var0.setValue(var1);
      }

      private static List _jvm_bridge_37(MappingNode var0) {
         return var0.getValue();
      }

      private static Node _jvm_bridge_38(NodeTuple var0) {
         return var0.getKeyNode();
      }

      private static Tag _jvm_bridge_39(Node var0) {
         return var0.getTag();
      }

      private static boolean _jvm_bridge_40(Tag var0, Object var1) {
         return var0.equals(var1);
      }

      private static Node _jvm_bridge_41(NodeTuple var0) {
         return var0.getKeyNode();
      }

      private static Object _jvm_bridge_42(BoostedYamlBackend.CompatibilityConstructor var0, Node var1) {
         return var0.constructObject(var1);
      }

      private static Node _jvm_bridge_43(NodeTuple var0) {
         return var0.getValueNode();
      }

      private static void _jvm_bridge_44(BoostedYamlBackend.CompatibilityConstructor var0, MappingNode var1, Map var2) {
         var0.merge(var1, var2);
      }

      private static Node _jvm_bridge_45(NodeTuple var0) {
         return var0.getValueNode();
      }

      private static List _jvm_bridge_46(SequenceNode var0) {
         return var0.getValue();
      }

      private static void _jvm_bridge_47(BoostedYamlBackend.CompatibilityConstructor var0, MappingNode var1, Map var2) {
         var0.merge(var1, var2);
      }

      private static void _jvm_bridge_48(MappingNode var0, List var1) {
         var0.setValue(var1);
      }

      private static void _jvm_bridge_49(BoostedYamlBackend.CompatibilityConstructor var0, MappingNode var1) {
         var0.flattenMapping(var1);
      }

      private static List _jvm_bridge_50(MappingNode var0) {
         return var0.getValue();
      }

      private static Node _jvm_bridge_51(NodeTuple var0) {
         return var0.getKeyNode();
      }

      private static Object _jvm_bridge_52(BoostedYamlBackend.CompatibilityConstructor var0, Node var1) {
         return var0.constructObject(var1);
      }

      private static List _jvm_bridge_53(Node var0) {
         return orderedPairs(var0);
      }

      private static Node _jvm_bridge_54(NodeTuple var0) {
         return var0.getKeyNode();
      }

      private static Object _jvm_bridge_55(BoostedYamlBackend.CompatibilityConstructor var0, Node var1) {
         return var0.constructObject(var1);
      }

      private static Node _jvm_bridge_56(NodeTuple var0) {
         return var0.getValueNode();
      }

      private static Object _jvm_bridge_57(BoostedYamlBackend.CompatibilityConstructor var0, Node var1) {
         return var0.constructObject(var1);
      }

      private static List _jvm_bridge_58(Node var0) {
         return orderedPairs(var0);
      }

      private static Node _jvm_bridge_59(NodeTuple var0) {
         return var0.getKeyNode();
      }

      private static Object _jvm_bridge_60(BoostedYamlBackend.CompatibilityConstructor var0, Node var1) {
         return var0.constructObject(var1);
      }

      private static Node _jvm_bridge_61(NodeTuple var0) {
         return var0.getValueNode();
      }

      private static Object _jvm_bridge_62(BoostedYamlBackend.CompatibilityConstructor var0, Node var1) {
         return var0.constructObject(var1);
      }
   }

   private static final class DateRepresenter extends ExtendedRepresenter {
      private static String[] _c_8e5d00;
      private static byte[][] _b_71d920;

      private DateRepresenter(Class<?> var1, GeneralSettings var2, DumperSettings var3, DumpSettings var4) {
         super(var1, var2, var3, var4);
         this.parentClassRepresenters.put(Date.class, _lambda_bridge_3(this));
         this.parentClassRepresenters.put(Calendar.class, _lambda_bridge_4(this));
      }

      private static RepresentToNode _lambda_bridge_3(BoostedYamlBackend.DateRepresenter var0) {
         return _jvm_bridge_13(var0);
      }

      private static RepresentToNode _lambda_bridge_4(BoostedYamlBackend.DateRepresenter var0) {
         return _jvm_bridge_14(var0);
      }

      private static void _sec_a489f9() {
      }

      static {
         _native_clinit_15();
      }

      private static String _str_ff37ba(int var0, int var1) {
         String var2 = _c_8e5d00[var0];
         switch (var2 != null ? -1630633560 : 906402746) {
            case -1630633560:
               return var2;
            case 906402746:
               byte[] var3 = _b_71d920[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -38, 91, -107, -42, -63, 66, -14, -20, -14, 66, 86, 47, 11, 71, 81, 46, 120, 76, 86, 72, -36, 1, -122, -120, -54, 45, 20, 84, 57, 13, 56, -67
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -990934932 : -2094622346) {
                     case -2094622346:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_8e5d00[var0] = var7;
                        return var7;
                     case -990934932:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-1514781437) {
                           case -1514781437:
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
         _b_71d920[0] = new byte[]{120, -67, 75, -20, 32, -79, 39, -38, 31, -1, -123, 20, -13, -80};
         _b_71d920[1] = new byte[]{102, -53, 110, 126, 101, -42, 93, 68, 78, -57, -68, -119, -85, -33, -86, -106, -118, -37, -72, -32, 98, -123, 123, 44};
         _b_71d920[2] = new byte[]{72, -38, 49, -64, 16, -47, 64, -8, 61};
         _b_71d920[3] = new byte[]{-98, 106, -18, 54, -54, 126, -118};
         _b_71d920[4] = new byte[]{-5, 16, -109, -112, -12};
         _b_71d920[5] = new byte[]{97, 55, 79, -10, 122, 47};
      }

      private Node _native_api_11(Object var1) {
         switch ((2512 * 2513 & 1) != 0 ? -1495169288 : -413753811) {
            case -1495169288:
               throw null;
            case -413753811:
               return _jvm_bridge_16(this, Yaml11Schema.TIMESTAMP, DateTimeFormatter.ISO_INSTANT.format(((Calendar)var1).toInstant()), ScalarStyle.PLAIN);
            default:
               throw null;
         }
      }

      private Node _native_api_12(Object var1) {
         switch ((3614 * 3615 & 1) != 0 ? 1616821587 : -1519319483) {
            case -1519319483:
               return _jvm_bridge_17(
                  this, Yaml11Schema.TIMESTAMP, DateTimeFormatter.ISO_INSTANT.format(Instant.ofEpochMilli(((Date)var1).getTime())), ScalarStyle.PLAIN
               );
            case 1616821587:
               throw null;
            default:
               throw null;
         }
      }

      private static RepresentToNode _jvm_bridge_13(BoostedYamlBackend.DateRepresenter var0) {
         return var1 -> this._native_api_12(var1);
      }

      private static RepresentToNode _jvm_bridge_14(BoostedYamlBackend.DateRepresenter var0) {
         return var1 -> this._native_api_11(var1);
      }

      private static void _native_clinit_15() {
         _c_8e5d00 = new String[6];
         _b_71d920 = new byte[6][];
         _str_chunk_0();
         _sec_a489f9();
      }

      private static Node _jvm_bridge_16(BoostedYamlBackend.DateRepresenter var0, Tag var1, String var2, ScalarStyle var3) {
         return var0.representScalar(var1, var2, var3);
      }

      private static Node _jvm_bridge_17(BoostedYamlBackend.DateRepresenter var0, Tag var1, String var2, ScalarStyle var3) {
         return var0.representScalar(var1, var2, var3);
      }
   }

   static final class Document extends YamlDocument {
      private boolean hasDocument;
      private boolean commentsOnly;
      private Object rawRoot;
      private IdentityHashMap<Block<?>, Object> rawBlocks;
      private static String[] _c_e64040;
      private static byte[][] _b_5254f8;

      private Document(InputStream var1, LoaderSettings var2) throws IOException {
         super(var1, null, BoostedYamlBackend.GENERAL, var2);
      }

      boolean hasDocument() {
         return this._native_api_14();
      }

      boolean commentsOnly() {
         return this._native_api_15();
      }

      Map<Object, Object> rawValues() throws InvalidConfigurationException {
         return this._native_api_16();
      }

      Object rawValue(Block<?> var1) {
         return this._native_api_17(var1);
      }

      @Override
      public void reload(InputStream var1, LoaderSettings var2) throws IOException {
         this._native_api_18(var1, var2);
      }

      private void populate(Section var1, MappingNode var2, BoostedYamlBackend.CompatibilityConstructor var3) {
         this._native_api_19(var1, var2, var3);
      }

      @Override
      public String dump(DumperSettings var1) {
         return this._native_api_20(var1);
      }

      private static void _sec_b41a0a() {
      }

      static {
         _native_clinit_21();
      }

      private static String _str_67961a(int var0, int var1) {
         String var2 = _c_e64040[var0];
         switch (var2 != null ? 2115092190 : 1900562953) {
            case 1900562953:
               byte[] var3 = _b_5254f8[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -58,
                  35,
                  93,
                  -112,
                  -4,
                  114,
                  69,
                  -105,
                  -73,
                  73,
                  5,
                  65,
                  -119,
                  61,
                  26,
                  57,
                  -104,
                  11,
                  94,
                  -75,
                  -60,
                  82,
                  10,
                  -79,
                  -126,
                  -68,
                  -24,
                  -16,
                  -15,
                  -67,
                  24,
                  -120
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -147931186 : -216398408) {
                     case -216398408:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_e64040[var0] = var7;
                        return var7;
                     case -147931186:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (410054279) {
                           case 410054279:
                              continue;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
            case 2115092190:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_5254f8[0] = new byte[]{-113, 53, 69, -62, -115, 110, 91, -128, -58, 16, 4, 64, -76, 42, 29, 63, -91, 19, 22, -118, -72, 91};
         _b_5254f8[1] = new byte[]{5, -37, 101, 25, 124, -97, 118, 18, 59, -22, 48, -55, 16, -44};
         _b_5254f8[2] = new byte[]{6, 28, 46, -73, 36, 73, 98, -80, 119, 99, 103, 104, 85, 10, 105, 14, 22, 51, 56, -110, 6, 121, 127, -102};
         _b_5254f8[3] = new byte[]{114, -70, -31, 77, 11, -7, -17, 72, 94};
         _b_5254f8[4] = new byte[]{-7, -13, -116, -1, -116, -81, -105};
         _b_5254f8[5] = new byte[]{-80, 32, 67, -108, -98};
         _b_5254f8[6] = new byte[]{41, 124, 12, 63, 19, 44};
      }

      private boolean _native_api_14() {
         switch ((7880 * 7881 & 1) != 0 ? 1975161860 : 826998993) {
            case 826998993:
               return this.hasDocument;
            case 1975161860:
               throw null;
            default:
               throw null;
         }
      }

      private boolean _native_api_15() {
         switch ((937 * 938 & 1) != 0 ? -948453944 : -630032435) {
            case -948453944:
               throw null;
            case -630032435:
               return this.commentsOnly;
            default:
               throw null;
         }
      }

      private Map<Object, Object> _native_api_16() {
         switch ((2085 * 2086 & 1) != 0 ? -1349399629 : -1798828225) {
            case -1798828225:
               switch (!(this.rawRoot instanceof Map) ? 683770659 : -974081085) {
                  case -974081085:
                     return (Map<Object, Object>)this.rawRoot;
                  case 683770659:
                     throw new InvalidConfigurationException(
                        new String(
                           new char[]{
                              (char)(22307 ^ 22391),
                              (char)(4233 ^ 4326),
                              (char)('跽' ^ '趍'),
                              (char)(21260 ^ 21292),
                              (char)('쐙' ^ '쑵'),
                              (char)('르' ^ '뤑'),
                              (char)('錨' ^ '鍞'),
                              (char)('贳' ^ '赖'),
                              (char)(12362 ^ 12326),
                              (char)(25712 ^ 25680),
                              (char)(25539 ^ 25504),
                              (char)('덨' ^ '댇'),
                              (char)('ꣿ' ^ 'ꢑ'),
                              (char)('误' ^ '讜'),
                              (char)('쯢' ^ '쮖'),
                              (char)(29560 ^ 29450),
                              (char)('ꙭ' ^ 'ꘘ'),
                              (char)(12313 ^ 12410),
                              (char)(14696 ^ 14620),
                              (char)(5703 ^ 5666),
                              (char)(16431 ^ 16459),
                              (char)(18515 ^ 18547),
                              (char)(19617 ^ 19704),
                              (char)(5042 ^ 5107),
                              (char)(9304 ^ 9237),
                              (char)(6420 ^ 6488),
                              (char)(30531 ^ 30563),
                              (char)(21474 ^ 21396),
                              (char)(16801 ^ 16832),
                              (char)(12392 ^ 12292),
                              (char)(23257 ^ 23212),
                              (char)(29243 ^ 29278),
                              (char)('颢' ^ '颂'),
                              (char)(25596 ^ 25493),
                              (char)('퉋' ^ '툸'),
                              (char)(20614 ^ 20646),
                              (char)(30079 ^ 29969),
                              (char)(21866 ^ 21765),
                              (char)('앋' ^ '씿'),
                              (char)('聄' ^ '聤'),
                              (char)(28162 ^ 28259),
                              (char)('낥' ^ '낅'),
                              (char)(4786 ^ 4863),
                              (char)('馌' ^ '駭'),
                              (char)('躐' ^ '軠')
                           }
                        )
                     );
                  default:
                     throw null;
               }
            case -1349399629:
               throw null;
            default:
               throw null;
         }
      }

      private Object _native_api_17(Block<?> var1) {
         switch ((2935 * 2936 & 1) != 0 ? -510873092 : -811508909) {
            case -811508909:
               return this.rawBlocks.get(var1);
            case -510873092:
               throw null;
            default:
               throw null;
         }
      }

      // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      private void _native_api_18(InputStream var1, LoaderSettings var2) {
         if ((2651 * 2652 & 1) != 0) {
            throw null;
         } else {
            LoadSettings var3 = _jvm_bridge_23(var2, _jvm_bridge_22(this));
            Composer var4 = new Composer(var3, new ParserImpl(var3, new StreamReader(var3, new YamlUnicodeReader(var1))));
            if (!_jvm_bridge_24(var4)) {
               _jvm_bridge_25(this);
               _jvm_bridge_26(this, this);
               this.hasDocument = ((-123627475 + 123627475) != 0);
               this.rawRoot = new LinkedHashMap();
            } else {
               Node var5 = _jvm_bridge_27(var4);
               if (_jvm_bridge_28(var4)) {
                  throw new IllegalArgumentException(
                     new String(
                        new char[]{
                           (char)('跷' ^ '趺'),
                           (char)(4733 ^ 4616),
                           (char)('\ue9d2' ^ '\ue9be'),
                           (char)(15337 ^ 15261),
                           (char)('鬤' ^ '魍'),
                           (char)('뿤' ^ '뾔'),
                           (char)(23436 ^ 23520),
                           (char)(27890 ^ 27799),
                           (char)('\ue30b' ^ '\ue32b'),
                           (char)(31674 ^ 31715),
                           (char)(31123 ^ 31186),
                           (char)(31052 ^ 30977),
                           (char)('ꚿ' ^ '꛳'),
                           (char)('멕' ^ '멵'),
                           (char)('뷍' ^ '붩'),
                           (char)(23181 ^ 23266),
                           (char)(22295 ^ 22388),
                           (char)(23033 ^ 22924),
                           (char)('쫃' ^ '쪮'),
                           (char)('ꕠ' ^ 'ꔅ'),
                           (char)('趸' ^ '跖'),
                           (char)(14494 ^ 14570),
                           (char)('훕' ^ '횦'),
                           (char)('\ue425' ^ '\ue405'),
                           (char)(5767 ^ 5862),
                           (char)(10528 ^ 10578),
                           (char)(28589 ^ 28616),
                           (char)('ꛙ' ^ '\ua6f9'),
                           (char)(16770 ^ 16876),
                           (char)(11636 ^ 11547),
                           (char)(22432 ^ 22484),
                           (char)(16657 ^ 16689),
                           (char)('蕰' ^ '蔃'),
                           (char)('콍' ^ '켸'),
                           (char)('걨' ^ '갘'),
                           (char)(16535 ^ 16615),
                           (char)(9964 ^ 9859),
                           (char)(11642 ^ 11528),
                           (char)(28793 ^ 28685),
                           (char)(31655 ^ 31682),
                           (char)('詄' ^ '訠')
                        }
                     )
                  );
               } else if (var5 instanceof MappingNode var6) {
                  if (_jvm_bridge_30(_jvm_bridge_29(var5), Tag.COMMENT)) {
                     _jvm_bridge_31(this);
                     _jvm_bridge_32(this, this);
                     _jvm_bridge_33(this, NodeRole.VALUE, var5);
                     this.hasDocument = (((85426856 ^ -85426855) + ((85426856 & -85426855) << 1)) != 0);
                     this.commentsOnly = ((-164161974 + 164161975) != 0);
                     this.rawRoot = new LinkedHashMap();
                  } else {
                     _jvm_bridge_34(var5, new IdentityHashMap(), new IdentityHashMap(), (198793109 ^ -198793109) + ((198793109 & -198793109) << 1));
                     BoostedYamlBackend.CompatibilityConstructor var7 = new BoostedYamlBackend.CompatibilityConstructor(var3);
                     boolean var11 = false /* VF: Semaphore variable */;

                     try {
                        var11 = true;
                        Object var8 = _jvm_bridge_35(var7, Optional.of(var5));
                        _jvm_bridge_36(this);
                        _jvm_bridge_37(this, this);
                        _jvm_bridge_38(this, NodeRole.VALUE, var6);
                        this.rawBlocks = new IdentityHashMap<>();
                        _jvm_bridge_39(this, this, var6, var7);
                        this.rawRoot = var8;
                        this.hasDocument = ((-1417417407 ^ -1417417408) != 0);
                        var11 = false;
                     } finally {
                        if (var11) {
                           _jvm_bridge_41(var7);
                        }
                     }

                     _jvm_bridge_40(var7);
                  }
               } else {
                  throw new IllegalArgumentException(_str_67961a(0, 1919449373));
               }
            }
         }
      }

      private void _native_api_19(Section var1, MappingNode var2, BoostedYamlBackend.CompatibilityConstructor var3) {
         switch ((8535 * 8536 & 1) != 0 ? -476713038 : 989273015) {
            case -476713038:
               throw null;
            case 989273015:
               Iterator var4 = _jvm_bridge_42(var2).iterator();

               while (true) {
                  switch (var4.hasNext() ? 645252028 : -1133900049) {
                     case -1133900049:
                        return;
                     case 645252028:
                        NodeTuple var5 = (NodeTuple)var4.next();
                        Object var6 = _jvm_bridge_44(var3, _jvm_bridge_43(var5));
                        Object var7 = _jvm_bridge_46(var3, _jvm_bridge_45(var5));
                        Node var10 = _jvm_bridge_47(var5);

                        Object var8 = switch (var10 instanceof MappingNode ? 111540871 : 1479872152) {
                           case 111540871 -> {
                              MappingNode var9 = (MappingNode)var10;

                              Object var10000 = switch (var6 == null ? -516924423 : 1474737267) {
                                 case -516924423 -> {
                                    yield BoostedYamlBackend.NullRouteKey.INSTANCE;
                                    switch (-774041432) {
                                       case -774041432:
                                       default:
                                          throw null;
                                    }
                                 }
                                 case 1474737267 -> var6;
                                 default -> throw null;
                              };

                              var10 = (Node)var10000;

                              Section var13 = new Section;
                              Route var10004 = switch (_jvm_bridge_48(var1) ? -919249999 : 218816697) {
                                 case -919249999 -> {
                                    yield _jvm_bridge_49(var10);
                                    switch (-456612296) {
                                       case -456612296:
                                       default:
                                          throw null;
                                    }
                                 }
                                 case 218816697 -> _jvm_bridge_50(var1).add(var10);
                                 default -> throw null;
                              };

                              var13./* $VF: Unable to resugar constructor */<init>(this, var1, var10004, null, Map.of());
                              Section var11 = var13;
                              _jvm_bridge_51(this, var11, var9, var3);
                              yield var11;
                              switch (1006891523) {
                                 case 1006891523:
                                 default:
                                    throw null;
                              }
                           }
                           case 1479872152 -> new TerminatedBlock(null, var7);
                           default -> throw null;
                        };

                        _jvm_bridge_53((Block)var8, NodeRole.KEY, _jvm_bridge_52(var5));
                        _jvm_bridge_55((Block)var8, NodeRole.VALUE, _jvm_bridge_54(var5));
                        this.rawBlocks.put((Block<?>)var8, var7);
                        ((Map)_jvm_bridge_56(var1)).put(var6, var8);
                        switch (1360762234) {
                           case 1360762234:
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

      private String _native_api_20(DumperSettings var1) {
         switch ((7447 * 7448 & 1) != 0 ? -693224010 : 825104290) {
            case -693224010:
               throw null;
            case 825104290:
               DumpSettings var2 = _jvm_bridge_57(var1);
               return _jvm_bridge_59(new Dump(var2, new BoostedYamlBackend.DateRepresenter(this.getClass(), _jvm_bridge_58(this), var1, var2)), this);
            default:
               throw null;
         }
      }

      private static void _native_clinit_21() {
         _c_e64040 = new String[7];
         _b_5254f8 = new byte[7][];
         _str_chunk_0();
         _sec_b41a0a();
      }

      private static GeneralSettings _jvm_bridge_22(BoostedYamlBackend.Document var0) {
         return var0.getGeneralSettings();
      }

      private static LoadSettings _jvm_bridge_23(LoaderSettings var0, GeneralSettings var1) {
         return var0.buildEngineSettings(var1);
      }

      private static boolean _jvm_bridge_24(Composer var0) {
         return var0.hasNext();
      }

      private static void _jvm_bridge_25(BoostedYamlBackend.Document var0) {
         var0.clear();
      }

      private static void _jvm_bridge_26(BoostedYamlBackend.Document var0, YamlDocument var1) {
         var0.initEmpty(var1);
      }

      private static Node _jvm_bridge_27(Composer var0) {
         return var0.next();
      }

      private static boolean _jvm_bridge_28(Composer var0) {
         return var0.hasNext();
      }

      private static Tag _jvm_bridge_29(Node var0) {
         return var0.getTag();
      }

      private static boolean _jvm_bridge_30(Tag var0, Object var1) {
         return var0.equals(var1);
      }

      private static void _jvm_bridge_31(BoostedYamlBackend.Document var0) {
         var0.clear();
      }

      private static void _jvm_bridge_32(BoostedYamlBackend.Document var0, YamlDocument var1) {
         var0.initEmpty(var1);
      }

      private static void _jvm_bridge_33(Block var0, NodeRole var1, Node var2) {
         BoostedYamlBackend.copyNodeComments(var0, var1, var2);
      }

      private static void _jvm_bridge_34(Node var0, IdentityHashMap var1, IdentityHashMap var2, int var3) {
         BoostedYamlBackend.validateTree(var0, var1, var2, var3);
      }

      private static Object _jvm_bridge_35(BoostedYamlBackend.CompatibilityConstructor var0, Optional var1) {
         return var0.constructSingleDocument(var1);
      }

      private static void _jvm_bridge_36(BoostedYamlBackend.Document var0) {
         var0.clear();
      }

      private static void _jvm_bridge_37(BoostedYamlBackend.Document var0, YamlDocument var1) {
         var0.initEmpty(var1);
      }

      private static void _jvm_bridge_38(Block var0, NodeRole var1, Node var2) {
         BoostedYamlBackend.copyNodeComments(var0, var1, var2);
      }

      private static void _jvm_bridge_39(BoostedYamlBackend.Document var0, Section var1, MappingNode var2, BoostedYamlBackend.CompatibilityConstructor var3) {
         var0.populate(var1, var2, var3);
      }

      private static void _jvm_bridge_40(BoostedYamlBackend.CompatibilityConstructor var0) {
         var0.clear();
      }

      private static void _jvm_bridge_41(BoostedYamlBackend.CompatibilityConstructor var0) {
         var0.clear();
      }

      private static List _jvm_bridge_42(MappingNode var0) {
         return var0.getValue();
      }

      private static Node _jvm_bridge_43(NodeTuple var0) {
         return var0.getKeyNode();
      }

      private static Object _jvm_bridge_44(BoostedYamlBackend.CompatibilityConstructor var0, Node var1) {
         return var0.value(var1);
      }

      private static Node _jvm_bridge_45(NodeTuple var0) {
         return var0.getValueNode();
      }

      private static Object _jvm_bridge_46(BoostedYamlBackend.CompatibilityConstructor var0, Node var1) {
         return var0.value(var1);
      }

      private static Node _jvm_bridge_47(NodeTuple var0) {
         return var0.getValueNode();
      }

      private static boolean _jvm_bridge_48(Section var0) {
         return var0.isRoot();
      }

      private static Route _jvm_bridge_49(Object var0) {
         return Route.fromSingleKey(var0);
      }

      private static Route _jvm_bridge_50(Section var0) {
         return var0.getRoute();
      }

      private static void _jvm_bridge_51(BoostedYamlBackend.Document var0, Section var1, MappingNode var2, BoostedYamlBackend.CompatibilityConstructor var3) {
         var0.populate(var1, var2, var3);
      }

      private static Node _jvm_bridge_52(NodeTuple var0) {
         return var0.getKeyNode();
      }

      private static void _jvm_bridge_53(Block var0, NodeRole var1, Node var2) {
         BoostedYamlBackend.copyNodeComments(var0, var1, var2);
      }

      private static Node _jvm_bridge_54(NodeTuple var0) {
         return var0.getValueNode();
      }

      private static void _jvm_bridge_55(Block var0, NodeRole var1, Node var2) {
         BoostedYamlBackend.copyNodeComments(var0, var1, var2);
      }

      private static Object _jvm_bridge_56(Section var0) {
         return var0.getStoredValue();
      }

      private static DumpSettings _jvm_bridge_57(DumperSettings var0) {
         return var0.buildEngineSettings();
      }

      private static GeneralSettings _jvm_bridge_58(BoostedYamlBackend.Document var0) {
         return var0.getGeneralSettings();
      }

      private static String _jvm_bridge_59(Dump var0, Object var1) {
         return var0.dumpToString(var1);
      }
   }

   private static enum NullRouteKey {
      INSTANCE;

      private static final BoostedYamlBackend.NullRouteKey[] $VALUES = $values();
      private static String[] _c_6d0842 = new String[1];
      private static byte[][] _b_99fa31 = new byte[1][];

      private static BoostedYamlBackend.NullRouteKey[] $values() {
         return _native_api_13();
      }

      static {
         _str_chunk_0();
      }

      private static BoostedYamlBackend.NullRouteKey[] _f_7c3451() {
         return $VALUES;
      }

      private static BoostedYamlBackend.NullRouteKey _f_208f5e() {
         return INSTANCE;
      }

      private static String _str_313cba(int var0, int var1) {
         String var2 = _c_6d0842[var0];
         switch (var2 != null ? 1335325602 : 463343169) {
            case 463343169:
               byte[] var3 = _b_99fa31[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -5,
                  51,
                  -75,
                  44,
                  -59,
                  60,
                  -107,
                  -14,
                  -82,
                  -114,
                  68,
                  -47,
                  44,
                  72,
                  8,
                  -56,
                  94,
                  -65,
                  30,
                  -63,
                  79,
                  52,
                  38,
                  12,
                  125,
                  20,
                  18,
                  28,
                  -15,
                  -107,
                  -16,
                  21
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -1991488233 : 206482201) {
                     case -1991488233:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (1234919282) {
                           case 1234919282:
                              continue;
                           default:
                              throw null;
                        }
                     case 206482201:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_6d0842[var0] = var7;
                        return var7;
                     default:
                        throw null;
                  }
               }
            case 1335325602:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_99fa31[0] = new byte[]{-18, -27, -50, 71, -40, -22, -2, -120};
      }

      private static BoostedYamlBackend.NullRouteKey[] _native_api_11() {
         switch ((1116 * 1117 & 1) != 0 ? 1042269980 : 668248685) {
            case 668248685:
               return (BoostedYamlBackend.NullRouteKey[])_jvm_bridge_14().clone();
            case 1042269980:
               throw null;
            default:
               throw null;
         }
      }

      private static BoostedYamlBackend.NullRouteKey _native_api_12(String var0) {
         switch ((6145 * 6146 & 1) != 0 ? -1247266987 : 1111758950) {
            case -1247266987:
               throw null;
            case 1111758950:
               return Enum.valueOf(BoostedYamlBackend.NullRouteKey.class, var0);
            default:
               throw null;
         }
      }

      private static BoostedYamlBackend.NullRouteKey[] _native_api_13() {
         switch ((3918 * 3919 & 1) != 0 ? -187679380 : 414934941) {
            case -187679380:
               throw null;
            case 414934941:
               BoostedYamlBackend.NullRouteKey[] var10000 = new BoostedYamlBackend.NullRouteKey[-214673483 ^ -214673484];
               var10000[-256108762 + 256108762] = _jvm_bridge_15();
               return var10000;
            default:
               throw null;
         }
      }

      private static BoostedYamlBackend.NullRouteKey[] _jvm_bridge_14() {
         return _f_7c3451();
      }

      private static BoostedYamlBackend.NullRouteKey _jvm_bridge_15() {
         return _f_208f5e();
      }
   }
}
