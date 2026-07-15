import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Task3 {
    public static void main(String[] args) {
        if (args.length < 3) {
            System.err.println("Ошибка: необходимо передать tests.json values.json report.json");
            System.exit(1);
        }

        String testsPath = args[0];
        String valuesPath = args[1];
        String reportPath = args[2];

        try {
            String testsContent = new String(Files.readAllBytes(Paths.get(testsPath)), "UTF-8");
            String valuesContent = new String(Files.readAllBytes(Paths.get(valuesPath)), "UTF-8");

            Map<Integer, String> valuesMap = parseValuesJson(valuesContent);
            String updatedContent = fillValuesInJson(testsContent, valuesMap);

            Files.write(Paths.get(reportPath), updatedContent.getBytes("UTF-8"));

        } catch (IOException e) {
            System.err.println("Ошибка при работе с файлами: " + e.getMessage());
            System.exit(1);
        }
    }

    private static Map<Integer, String> parseValuesJson(String content) {
        Map<Integer, String> map = new HashMap<>();
        Pattern objectPattern = Pattern.compile("\\{\\s*\"id\"\\s*:\\s*(\\d+)\\s*,\\s*\"value\"\\s*:\\s*\"([^\"]*)\"\\s*\\}");
        Matcher matcher = objectPattern.matcher(content);

        while (matcher.find()) {
            int id = Integer.parseInt(matcher.group(1));
            String value = matcher.group(2);
            map.put(id, value);
        }
        return map;
    }

    private static String fillValuesInJson(String json, Map<Integer, String> valuesMap) {
        StringBuilder result = new StringBuilder();
        Pattern pattern = Pattern.compile("\"id\"\\s*:\\s*(\\d+)(.*?)\"value\"\\s*:\\s*\"\"");
        Matcher matcher = pattern.matcher(json);

        int lastIndex = 0;
        while (matcher.find()) {
            result.append(json, lastIndex, matcher.start());

            int id = Integer.parseInt(matcher.group(1));
            String intermediateText = matcher.group(2);
            String replacementValue = valuesMap.getOrDefault(id, "");

            result.append("\"id\": ").append(id)
                  .append(intermediateText)
                  .append("\"value\": \"").append(replacementValue).append("\"");

            lastIndex = matcher.end();
        }
        result.append(json.substring(lastIndex));

        return result.toString();
    }
}