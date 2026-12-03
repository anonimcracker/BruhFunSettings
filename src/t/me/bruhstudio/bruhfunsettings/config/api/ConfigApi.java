package t.me.bruhstudio.bruhfunsettings.config.api;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.logging.Logger;
import org.bukkit.Bukkit;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.YamlConfiguration;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.DumperOptions.FlowStyle;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.YamlDocument;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.settings.Settings;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.settings.loader.LoaderSettings;

public final class ConfigApi {
   private static final ThreadLocal<Yaml> YAML_IO = ThreadLocal.withInitial(() -> {
      LoaderOptions var0 = new LoaderOptions();
      var0.setAllowDuplicateKeys(true);
      var0.setMaxAliasesForCollections(256);
      var0.setCodePointLimit(33554432);
      DumperOptions var1 = new DumperOptions();
      var1.setDefaultFlowStyle(FlowStyle.BLOCK);
      var1.setPrettyFlow(true);
      return new Yaml(var0);
   });

   private ConfigApi() {
   }

   public static BoostedConfiguration createConfiguration() {
      return new BoostedConfiguration();
   }

   public static Object parseValue(String var0) throws InvalidConfigurationException {
      if (var0 != null && !var0.isBlank()) {
         try {
            return YAML_IO.get().load(var0);
         } catch (Exception var2) {
            throw new InvalidConfigurationException("Invalid YAML value", var2);
         }
      } else {
         return null;
      }
   }

   public static Object loadValue(Reader var0) throws IOException, InvalidConfigurationException {
      return parseValue(read(var0));
   }

   public static YamlConfiguration loadConfiguration(File var0) {
      BoostedConfiguration var1 = new BoostedConfiguration();
      if (var0 != null && var0.exists()) {
         try {
            var1.load(var0);
         } catch (Exception var3) {
            logger().warning("Cannot load " + var0 + ": " + var3.getMessage());
         }
      }

      return var1;
   }

   public static YamlConfiguration loadConfiguration(Reader var0) {
      BoostedConfiguration var1 = new BoostedConfiguration();
      if (var0 != null) {
         try {
            var1.load(var0);
         } catch (Exception var3) {
            logger().warning("Cannot load YAML reader: " + var3.getMessage());
         }
      }

      return var1;
   }

   public static Map<Object, Object> parseMap(String var0) throws InvalidConfigurationException {
      return parseMap(var0, false);
   }

   public static Map<Object, Object> parseMap(String var0, boolean var1) throws InvalidConfigurationException {
      return parseMapInternal(var0, false);
   }

   public static Map<Object, Object> parseMapStrictRoot(String var0, boolean var1) throws InvalidConfigurationException {
      return parseMapInternal(var0, true);
   }

   public static Map<Object, Object> parseMapNative(String var0, boolean var1) throws InvalidConfigurationException {
      return parseMapInternal(var0, var1);
   }

   public static Map<Object, Object> parseMapNative(String var0) throws InvalidConfigurationException {
      return parseMapInternal(var0, false);
   }

   public static Map<Object, Object> loadMapNative(Reader var0, boolean var1) throws IOException, InvalidConfigurationException {
      return parseMapInternal(read(var0), var1);
   }

   public static Map<Object, Object> loadMapNative(File var0, boolean var1) throws IOException, InvalidConfigurationException {
      return parseMapInternal(Files.readString(var0.toPath(), StandardCharsets.UTF_8), var1);
   }

   public static Map<Object, Object> loadMap(File var0) throws IOException, InvalidConfigurationException {
      return loadMapNative(var0, false);
   }

   public static Map<Object, Object> loadMap(File var0, boolean var1) throws IOException, InvalidConfigurationException {
      return loadMapNative(var0, var1);
   }

   public static Map<Object, Object> loadMap(Reader var0) throws IOException, InvalidConfigurationException {
      return loadMapNative(var0, false);
   }

   public static Map<Object, Object> loadMap(Reader var0, boolean var1) throws IOException, InvalidConfigurationException {
      return loadMapNative(var0, var1);
   }

   public static Map<Object, Object> loadMapStrictRoot(Reader var0, boolean var1) throws IOException, InvalidConfigurationException {
      return loadMapNative(var0, true);
   }

   public static Map<Object, Object> loadMapStrictRoot(File var0, boolean var1) throws IOException, InvalidConfigurationException {
      return loadMapNative(var0, true);
   }

   private static Map<Object, Object> parseMapInternal(String var0, boolean var1) throws InvalidConfigurationException {
      if (var0 != null && !var0.isBlank()) {
         try {
            Object var2 = YAML_IO.get().load(var0);
            if (var2 == null) {
               return new LinkedHashMap<>();
            } else if (var2 instanceof Map var3) {
               return new LinkedHashMap<>(var3);
            } else if (var1) {
               throw new InvalidConfigurationException("Root YAML element must be a mapping");
            } else {
               return new LinkedHashMap<>();
            }
         } catch (InvalidConfigurationException var4) {
            throw var4;
         } catch (Exception var5) {
            throw new InvalidConfigurationException("Invalid YAML map", var5);
         }
      } else {
         return new LinkedHashMap<>();
      }
   }

   public static String dumpMap(Map<?, ?> var0) {
      return var0 != null && !var0.isEmpty() ? YAML_IO.get().dump(var0) : "";
   }

   public static String dumpValue(Object var0) {
      return var0 == null ? "null" : YAML_IO.get().dump(var0);
   }

   public static YamlDocument boostedDocument(File var0, InputStream var1, Settings... var2) throws IOException {
      return YamlDocument.create(var0, var1, withFastLoader(var2));
   }

   public static YamlDocument boostedDocument(InputStream var0, InputStream var1, Settings... var2) throws IOException {
      return YamlDocument.create(var0, var1, withFastLoader(var2));
   }

   public static YamlDocument boostedDocument(File var0, Settings... var1) throws IOException {
      return YamlDocument.create(var0, withFastLoader(var1));
   }

   public static YamlDocument boostedDocument(InputStream var0, Settings... var1) throws IOException {
      return YamlDocument.create(var0, withFastLoader(var1));
   }

   private static Settings[] withFastLoader(Settings[] var0) {
      for (Settings var4 : var0) {
         if (var4 instanceof LoaderSettings) {
            return var0;
         }
      }

      LoaderSettings var5 = LoaderSettings.builder().setSchema(Yaml11Schema.INSTANCE).setAllowDuplicateKeys(true).build();
      Settings[] var6 = Arrays.copyOf(var0, var0.length + 1);
      var6[var0.length] = var5;
      return var6;
   }

   private static Logger logger() {
      try {
         return Bukkit.getLogger();
      } catch (Throwable var1) {
         return Logger.getLogger("BruhFunSettings");
      }
   }

   private static String read(Reader var0) throws IOException {
      StringBuilder var1 = new StringBuilder();
      char[] var2 = new char[4096];

      int var3;
      while ((var3 = var0.read(var2)) >= 0) {
         var1.append(var2, 0, var3);
      }

      return var1.toString();
   }
}
