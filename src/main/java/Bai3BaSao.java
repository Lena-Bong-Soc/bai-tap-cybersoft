public class Bai3BaSao {
        public static String minWindow(String s, String t) {
            if (s.length() < t.length()) return "";

            int[] need = new int[128]; // Bảng ASCII

            // Đếm số lần xuất hiện các ký tự trong t
            for (int i = 0; i < t.length(); i++) {
                char c = t.charAt(i);
                need[c]++;
            }

            int left = 0, count = t.length();
            int minLen = Integer.MAX_VALUE, start = 0;

            // Duyệt qua từng ký tự của s
            for (int right = 0; right < s.length(); right++) {
                char c = s.charAt(right);
                if (need[c] > 0) count--;
                need[c]--;

                // Khi đã tìm đủ ký tự
                while (count == 0) {
                    if (right - left + 1 < minLen) {
                        minLen = right - left + 1;
                        start = left;
                    }

                    char lc = s.charAt(left);
                    need[lc]++;
                    if (need[lc] > 0) count++;
                    left++;
                }
            }

            return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
        }

        public static void main(String[] args) {
            String s = "ADOBECODEBANC";
            String t = "ABC";
            System.out.println(minWindow(s, t)); // Output: BANC
        }
    }


