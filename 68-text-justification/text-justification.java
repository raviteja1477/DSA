
class Solution {
    public List<String> fullJustify(String[] words, int maxWidth) {

        List<String> ans = new ArrayList<>();
        int n = words.length;
        int i = 0;

        while (i < n) {

            int j = i;
            int len = 0;

            // Find maximum words that fit in one line
            while (j < n && len + words[j].length() + (j - i) <= maxWidth) {
                len += words[j].length();
                j++;
            }

            int count = j - i;
            int spaces = maxWidth - len;

            StringBuilder sb = new StringBuilder();

            // Last line or only one word
            if (j == n || count == 1) {

                for (int k = i; k < j; k++) {
                    sb.append(words[k]);

                    if (k < j - 1) {
                        sb.append(" ");
                    }
                }

                while (sb.length() < maxWidth) {
                    sb.append(" ");
                }

            } else {

                int gap = spaces / (count - 1);
                int extra = spaces % (count - 1);

                for (int k = i; k < j; k++) {
                    sb.append(words[k]);

                    if (k < j - 1) {
                        int total = gap;

                        if (extra > 0) {
                            total++;
                            extra--;
                        }

                        for (int s = 0; s < total; s++) {
                            sb.append(" ");
                        }
                    }
                }
            }

            ans.add(sb.toString());
            i = j;
        }

        return ans;
    }
}
