class Solution {
    public String encode(List<String> strs) {
        String s = "";

        for (int i = 0; i < strs.size(); i++) {
            s += Integer.toString(strs.get(i).length()) + "#" + strs.get(i);
        }

        return s;
    }

    public List<String> decode(String str) {
        List<String> ls = new ArrayList<>();

        int i = 0;

        while (i < str.length()) {
            String s2 = "";
            while (Character.isDigit(str.charAt(i))) {
                s2 += str.charAt(i);
                i++;
            }
            i++;
            String s3 = "";

            for (int j = 0; j < Integer.parseInt(s2); j++) {
                s3 += str.charAt(i);
                i++;
            }
            ls.add(s3);
        }

        return ls;
    }
}
