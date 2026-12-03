class Solution {
    public boolean isAnagram(String s, String t) {
        char[] sChar = s.toCharArray();
        char[] tChar = t.toCharArray();
        int num = 0;

        Arrays.sort(sChar);
        Arrays.sort(tChar);

        StringBuilder sb = new StringBuilder();
        sb.append(sChar);
        sb.append(tChar);

        if (sChar.length == tChar.length) {
        for (int i = 0; i < sChar.length; i++) {
            if (sb.charAt(i) != sb.charAt(i + sChar.length)) {
                num++;
                break;
            }

        }
        }
        else {
            return false;
        }
        if (num == 0) {
            return true;
        }
        else {
            return false;

        }

    }
}
