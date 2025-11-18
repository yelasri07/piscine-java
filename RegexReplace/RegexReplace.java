import java.util.regex.Pattern;

public class RegexReplace {
    public static String removeUnits(String s) {
        if (s == null) return null;
        if (!Pattern.matches("^\\d*cm\\s.*\\d€(\\s*|\\s+.*)$", s)) return s;

        s = s.replaceAll("cm", "");
        s = s.replaceAll("€", "");

        return s;
    }
    
    public static String obfuscateEmail(String s) {
        if (s == null) return null;

        String result = "";
        int arobasIndex = s.indexOf("@");
        String firstPart = s.substring(0, arobasIndex);
        String secondPart = s.substring(arobasIndex + 1, s.length());

        if (Pattern.matches(".*(\\.|-|_).*", firstPart)) {
            int hideNextIndex = 0;
            for (int i = 0 ; i < firstPart.length(); i++) {
                if (firstPart.charAt(i) == '.' || firstPart.charAt(i) == '-' || firstPart.charAt(i) == '_') {
                    hideNextIndex = i;
                    break;
                }
            }

            String prefix = firstPart.substring(0, hideNextIndex + 1);
            String suffix = firstPart.substring(hideNextIndex + 1).replaceAll(".", "*");
            firstPart = prefix + suffix;
        } else if (firstPart.length() > 3) {
            firstPart = firstPart.substring(0, 3) + firstPart.substring(3).replaceAll(".", "*");
        }

        result = firstPart + "@";

        int point1 = secondPart.indexOf(".");
        int point2 = secondPart.lastIndexOf(".");
        if (point1 == point2) {
            String domaineName = secondPart.substring(point1 + 1);
            secondPart = secondPart.substring(0, point1).replaceAll(".", "*") +  "." + (!domaineName.matches("(com|org|net)") ? domaineName.replaceAll(".", "*") : domaineName);
        } else {
            secondPart = secondPart.substring(0, point1).replaceAll(".", "*") + secondPart.substring(point1, point2 + 1) + secondPart.substring(point2).replaceAll(".", "*"); 
        }

        result += secondPart;

        return result;
    }
}   
