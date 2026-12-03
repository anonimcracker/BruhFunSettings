package t.me.bruhstudio.bruhfunsettings.config.api;

import java.math.BigInteger;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.api.ConstructNode;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.nodes.Node;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.nodes.ScalarNode;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.nodes.Tag;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.resolver.ScalarResolver;
import t.me.bruhstudio.bruhfunsettings.libs.boostedyaml.libs.org.snakeyaml.engine.v2.schema.JsonSchema;

final class Yaml11Schema extends JsonSchema {
   static final Yaml11Schema INSTANCE = new Yaml11Schema();
   static final Tag MERGE = new Tag("tag:yaml.org,2002:merge");
   static final Tag TIMESTAMP = new Tag("tag:yaml.org,2002:timestamp");
   private static final Pattern BOOL = Pattern.compile("^(?:y|Y|yes|Yes|YES|n|N|no|No|NO|true|True|TRUE|false|False|FALSE|on|On|ON|off|Off|OFF)$");
   private static final Pattern INT = Pattern.compile(
      "^(?:[-+]?0b[0-1_]+|[-+]?0[0-7_]+|[-+]?(?:0|[1-9][0-9_]*)|[-+]?0x[0-9a-fA-F_]+|[-+]?[1-9][0-9_]*(?::[0-5]?[0-9])+)$"
   );
   private static final Pattern FLOAT = Pattern.compile(
      "^(?:[-+]?(?:[0-9][0-9_]*)?\\.[0-9_]*(?:[eE][-+][0-9]+)?|[-+]?[0-9][0-9_]*(?::[0-5]?[0-9])+\\.[0-9_]*|[-+]?\\.(?:inf|Inf|INF)|\\.(?:nan|NaN|NAN))$"
   );
   private static final Pattern DATE = Pattern.compile(
      "^(?:[0-9]{4}-[0-9]{2}-[0-9]{2}|[0-9]{4}-[0-9]{1,2}-[0-9]{1,2}(?:[Tt]|[ \\t]+)[0-9]{1,2}:[0-9]{2}:[0-9]{2}(?:\\.[0-9]*)?(?:[ \\t]*(?:Z|[-+][0-9]{1,2}(?::[0-9]{2})?))?)$"
   );
   private static final Pattern DATE_PARTS = Pattern.compile(
      "^([0-9]{4})-([0-9]{1,2})-([0-9]{1,2})(?:(?:[Tt]|[ \\t]+)([0-9]{1,2}):([0-9]{2}):([0-9]{2})(?:\\.([0-9]*))?(?:[ \\t]*(Z|[-+][0-9]{1,2}(?::[0-9]{2})?))?)?$"
   );
   private static final Set<String> YAML11_BOOLS = Set.of(
      "y", "Y", "yes", "Yes", "YES", "n", "N", "no", "No", "NO", "true", "True", "TRUE", "false", "False", "FALSE", "on", "On", "ON", "off", "Off", "OFF"
   );
   private static final ScalarResolver FAST_RESOLVER = (var0, var1) -> {
      if (Boolean.TRUE.equals(var1) && var0 != null) {
         int var2 = var0.length();
         if (var2 == 0) {
            return Tag.NULL;
         } else {
            char var3 = var0.charAt(0);
            switch (var3) {
               case '+':
               case '-':
               case '0':
               case '1':
               case '2':
               case '3':
               case '4':
               case '5':
               case '6':
               case '7':
               case '8':
               case '9':
                  if (var2 >= 8 && var3 >= '0' && var0.indexOf(45) >= 4 && DATE.matcher(var0).matches()) {
                     return TIMESTAMP;
                  } else if (INT.matcher(var0).matches()) {
                     return Tag.INT;
                  } else {
                     if (FLOAT.matcher(var0).matches()) {
                        return Tag.FLOAT;
                     }

                     return Tag.STR;
                  }
               case ',':
               case '/':
               case ':':
               case ';':
               case '=':
               case '>':
               case '?':
               case '@':
               case 'A':
               case 'B':
               case 'C':
               case 'D':
               case 'E':
               case 'G':
               case 'H':
               case 'I':
               case 'J':
               case 'K':
               case 'L':
               case 'M':
               case 'P':
               case 'Q':
               case 'R':
               case 'S':
               case 'U':
               case 'V':
               case 'W':
               case 'X':
               case 'Z':
               case '[':
               case '\\':
               case ']':
               case '^':
               case '_':
               case '`':
               case 'a':
               case 'b':
               case 'c':
               case 'd':
               case 'e':
               case 'g':
               case 'h':
               case 'i':
               case 'j':
               case 'k':
               case 'l':
               case 'm':
               case 'p':
               case 'q':
               case 'r':
               case 's':
               case 'u':
               case 'v':
               case 'w':
               case 'x':
               case 'z':
               case '{':
               case '|':
               case '}':
               default:
                  return Tag.STR;
               case '.':
                  if (var2 != 4
                     || !".inf".equals(var0)
                        && !".Inf".equals(var0)
                        && !".INF".equals(var0)
                        && !".nan".equals(var0)
                        && !".NaN".equals(var0)
                        && !".NAN".equals(var0)) {
                     return FLOAT.matcher(var0).matches() ? Tag.FLOAT : Tag.STR;
                  } else {
                     return Tag.FLOAT;
                  }
               case '<':
                  return "<<".equals(var0) ? MERGE : Tag.STR;
               case 'F':
               case 'N':
               case 'O':
               case 'T':
               case 'Y':
               case 'f':
               case 'n':
               case 'o':
               case 't':
               case 'y':
                  if (!"null".equals(var0) && !"Null".equals(var0) && !"NULL".equals(var0)) {
                     return var2 <= 5 && YAML11_BOOLS.contains(var0) ? Tag.BOOL : Tag.STR;
                  }

                  return Tag.NULL;
               case '~':
                  return var2 == 1 ? Tag.NULL : Tag.STR;
            }
         }
      } else {
         return Tag.STR;
      }
   };

   private Yaml11Schema() {
   }

   @Override
   public ScalarResolver getScalarResolver() {
      return FAST_RESOLVER;
   }

   @Override
   public Map<Tag, ConstructNode> getSchemaTagConstructors() {
      HashMap var1 = new HashMap<>(super.getSchemaTagConstructors());
      var1.put(Tag.INT, var0 -> integer(scalar(var0)));
      var1.put(Tag.FLOAT, var0 -> floating(scalar(var0)));
      var1.put(Tag.BOOL, var0 -> {
         String var1x = scalar(var0);
         return "y".equalsIgnoreCase(var1x) || "yes".equalsIgnoreCase(var1x) || "true".equalsIgnoreCase(var1x) || "on".equalsIgnoreCase(var1x);
      });
      var1.put(TIMESTAMP, var0 -> timestamp(scalar(var0)));
      return var1;
   }

   private static String scalar(Node var0) {
      return ((ScalarNode)var0).getValue();
   }

   private static Number integer(String var0) {
      byte var1 = 1;
      byte var2 = 0;
      if (!var0.isEmpty() && (var0.charAt(0) == '+' || var0.charAt(0) == '-')) {
         if (var0.charAt(0) == '-') {
            var1 = -1;
         }

         var2 = 1;
      }

      String var3 = var0.substring(var2).replace("_", "");
      byte var4 = 10;
      if (var3.startsWith("0x") || var3.startsWith("0X")) {
         var4 = 16;
         var3 = var3.substring(2);
      } else if (!var3.startsWith("0b") && !var3.startsWith("0B")) {
         if (var3.length() > 1 && var3.startsWith("0")) {
            var4 = 8;
            var3 = var3.substring(1);
         } else if (var3.indexOf(58) >= 0) {
            String[] var5 = var3.split(":");
            long var6 = 0L;

            for (String var11 : var5) {
               var6 = var6 * 60L + Long.parseLong(var11);
            }

            BigInteger var13 = BigInteger.valueOf(var1 < 0 ? -var6 : var6);
            return narrow(var13);
         }
      } else {
         var4 = 2;
         var3 = var3.substring(2);
      }

      BigInteger var12 = new BigInteger(var3, var4);
      if (var1 < 0) {
         var12 = var12.negate();
      }

      return narrow(var12);
   }

   private static Number narrow(BigInteger var0) {
      if (var0.bitLength() <= 31) {
         return var0.intValue();
      } else {
         return (Number)(var0.bitLength() <= 63 ? var0.longValue() : var0);
      }
   }

   private static Double floating(String var0) {
      String var1 = var0.replace("_", "");
      if (".inf".equalsIgnoreCase(var1) || "+.inf".equalsIgnoreCase(var1)) {
         return Double.POSITIVE_INFINITY;
      } else if ("-.inf".equalsIgnoreCase(var1)) {
         return Double.NEGATIVE_INFINITY;
      } else if (".nan".equalsIgnoreCase(var1)) {
         return Double.NaN;
      } else if (var1.indexOf(58) < 0) {
         return Double.valueOf(var1);
      } else {
         byte var2 = 1;
         if (var1.startsWith("-")) {
            var2 = -1;
            var1 = var1.substring(1);
         } else if (var1.startsWith("+")) {
            var1 = var1.substring(1);
         }

         String[] var3 = var1.split(":");
         double var4 = 0.0;

         for (int var6 = 0; var6 < var3.length; var6++) {
            var4 = var4 * 60.0 + Double.parseDouble(var3[var6]);
         }

         return (double)var2 * var4;
      }
   }

   private static Date timestamp(String var0) {
      Matcher var1 = DATE_PARTS.matcher(var0);
      if (!var1.matches()) {
         return new Date();
      } else {
         Calendar var2 = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
         var2.clear();
         var2.set(Integer.parseInt(var1.group(1)), Integer.parseInt(var1.group(2)) - 1, Integer.parseInt(var1.group(3)));
         if (var1.group(4) != null) {
            var2.set(11, Integer.parseInt(var1.group(4)));
            var2.set(12, Integer.parseInt(var1.group(5)));
            var2.set(13, Integer.parseInt(var1.group(6)));
            if (var1.group(7) != null && !var1.group(7).isEmpty()) {
               String var3 = (var1.group(7) + "000").substring(0, 3);
               var2.set(14, Integer.parseInt(var3));
            }

            if (var1.group(8) != null && !"Z".equals(var1.group(8))) {
               String var7 = var1.group(8);
               int var4 = var7.startsWith("-") ? -1 : 1;
               String[] var5 = var7.substring(1).split(":");
               int var6 = Integer.parseInt(var5[0]) * 60 + (var5.length > 1 ? Integer.parseInt(var5[1]) : 0);
               var2.add(12, -var4 * var6);
            }
         }

         return var2.getTime();
      }
   }
}
