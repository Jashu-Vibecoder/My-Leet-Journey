class Solution {
    public String generateTag(String s) {
        if (s.isBlank()) {
            return "#";
        }

        StringBuilder str = new StringBuilder();
        str.append("#");

        int i = 0;

        while (i < s.length() && s.charAt(i) == ' ') {
            i++;
        }

        if (i == s.length()) {
            return "#";
        }

        str.append(Character.toLowerCase(s.charAt(i)));
        i++;

        while (i < s.length()) {
            if (str.length() == 100) {
                return str.toString();
            }

            if (s.charAt(i) == ' ') {
                while (i < s.length() && s.charAt(i) == ' ') {
                    i++;
                }

                if (i >= s.length()) {
                    break;
                }

                str.append(Character.toUpperCase(s.charAt(i)));
                i++;
                continue;
            }

            str.append(Character.toLowerCase(s.charAt(i)));
            i++;
        }

        return str.toString();
    }
}