package t.me.bruhstudio.bruhfunsettings.config.api;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.configuration.serialization.ConfigurationSerialization;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.Yaml;

public class BoostedConfiguration extends YamlConfiguration {
   private static final Field F_CONSTRUCTOR;
   private static final Field F_CONSTRUCTED_OBJECTS;
   private static final Field F_RECURSIVE_OBJECTS;

   public void loadFromString(String var1) throws InvalidConfigurationException {
      if (var1 != null && !var1.isEmpty()) {
         try {
            super.loadFromString(var1);
         } catch (InvalidConfigurationException var11) {
            try {
               LoaderOptions var3 = new LoaderOptions();
               var3.setAllowDuplicateKeys(true);
               var3.setMaxAliasesForCollections(256);
               var3.setCodePointLimit(33554432);
               Object var4 = new Yaml(var3).load(var1.indexOf(9) >= 0 ? var1.replace("\t", "  ") : var1);
               this.map.clear();
               if (var4 instanceof Map var5) {
                  this.convertMapsToSections(var5, this);
               }
            } catch (Throwable var10) {
               throw var11;
            }
         } finally {
            this.clearAstCache();
         }
      } else {
         this.map.clear();
      }
   }

   private void clearAstCache() {
      if (F_CONSTRUCTOR != null) {
         try {
            Object var1 = F_CONSTRUCTOR.get(this);
            if (var1 == null) {
               return;
            }

            if (F_CONSTRUCTED_OBJECTS != null && F_CONSTRUCTED_OBJECTS.get(var1) instanceof Map var3 && !var3.isEmpty()) {
               var3.clear();
            }

            if (F_RECURSIVE_OBJECTS != null && F_RECURSIVE_OBJECTS.get(var1) instanceof Set var6 && !var6.isEmpty()) {
               var6.clear();
            }
         } catch (Throwable var4) {
         }
      }
   }

   public String saveToString() {
      return super.saveToString();
   }

   private void convertMapsToSections(Map<?, ?> var1, ConfigurationSection var2) {
      for (Entry var4 : var1.entrySet()) {
         String var5 = String.valueOf(var4.getKey());
         Object var6 = var4.getValue();
         if (var6 instanceof Map) {
            Map var7 = (Map)var6;
            if (var7.containsKey("==")) {
               var2.set(var5, decode(var7));
            } else {
               this.convertMapsToSections(var7, var2.createSection(var5));
            }
         } else {
            var2.set(var5, decode(var6));
         }
      }
   }

   private static Object decode(Object var0) {
      if (var0 instanceof Map var6) {
         LinkedHashMap var7 = new LinkedHashMap();

         for (Entry var9 : var6.entrySet()) {
            var7.put(String.valueOf(var9.getKey()), decode(var9.getValue()));
         }

         if (var7.containsKey("==")) {
            try {
               return ConfigurationSerialization.deserializeObject(var7);
            } catch (Throwable var5) {
            }
         }

         return var7;
      } else if (!(var0 instanceof List var1)) {
         return var0;
      } else {
         ArrayList var2 = new ArrayList(var1.size());

         for (Object var4 : var1) {
            var2.add(decode(var4));
         }

         return var2;
      }
   }

   static Object encode(Object var0, IdentityHashMap<Object, Boolean> var1) {
      return var0;
   }

   static {
      Field var0 = null;
      Field var1 = null;
      Field var2 = null;

      try {
         var0 = YamlConfiguration.class.getDeclaredField("constructor");
         var0.setAccessible(true);
         Class var3 = Class.forName("org.yaml.snakeyaml.constructor.BaseConstructor");
         var1 = var3.getDeclaredField("constructedObjects");
         var1.setAccessible(true);
         var2 = var3.getDeclaredField("recursiveObjects");
         var2.setAccessible(true);
      } catch (Throwable var4) {
      }

      F_CONSTRUCTOR = var0;
      F_CONSTRUCTED_OBJECTS = var1;
      F_RECURSIVE_OBJECTS = var2;
   }
}
