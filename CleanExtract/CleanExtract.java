public class CleanExtract {
    public static String extract(String s) {
        String[] arr = s.split("\\|");
        
        String result = new String();
        for (String str: arr) {
            if (!str.contains(".")) {
                if (!str.strip().isEmpty()) result += str.strip() + " ";
                continue;
            }

            int first_point = str.indexOf(".");
            int last_point = str.lastIndexOf(".");
            if (first_point == last_point) last_point = str.length();

            String current_str = str.substring(first_point + 1, last_point).strip();
            if (!current_str.isEmpty()) result += current_str + " ";
        }
        
        return result.strip();
    }
}
