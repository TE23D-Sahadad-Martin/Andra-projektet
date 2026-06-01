public class JsonParser {

    // Hämtar värdet för en given nyckel ur ett JSON-objekt
    public static String getValue(String key, String json) {
        String search = "\"" + key + "\":";
        int startIndex = json.indexOf(search);

        if (startIndex == -1) {
            return "";
        }

        startIndex += search.length();

        
        while (startIndex < json.length() && json.charAt(startIndex) == ' ') {
            startIndex++;
        }

       
        if (json.charAt(startIndex) == '"') {
            startIndex++;
            int endIndex = json.indexOf('"', startIndex);
            return json.substring(startIndex, endIndex);
        } else {
            // Tal eller boolean
            int endIndex = startIndex;
            while (endIndex < json.length()
                   && json.charAt(endIndex) != ','
                   && json.charAt(endIndex) != '}') {
                endIndex++;
            }
            return json.substring(startIndex, endIndex).trim();
        }
    }

   
    public static String[] splitObjects(String jsonArray) {
        int start = jsonArray.indexOf('[');
        int end = jsonArray.lastIndexOf(']');

        if (start == -1 || end == -1) {
            return new String[0];
        }

        String content = jsonArray.substring(start + 1, end).trim();

       
        int count = 0;
        int depth = 0;
        for (int i = 0; i < content.length(); i++) {
            char c = content.charAt(i);
            if (c == '{') depth++;
            if (c == '}') {
                depth--;
                if (depth == 0) count++;
            }
        }

        
        String[] objects = new String[count];
        int index = 0;
        int objStart = -1;
        depth = 0;

        for (int i = 0; i < content.length(); i++) {
            char c = content.charAt(i);
            if (c == '{') {
                if (depth == 0) objStart = i;
                depth++;
            }
            if (c == '}') {
                depth--;
                if (depth == 0 && objStart != -1) {
                    objects[index] = content.substring(objStart, i + 1);
                    index++;
                }
            }
        }

        return objects;
    }
}