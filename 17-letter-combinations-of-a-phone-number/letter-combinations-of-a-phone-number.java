
class Solution {
    public List<String> letterCombinations(String digits) {

        List<String> result = new ArrayList<>();

        if(digits.length() == 0) {
            return result;
        }

        String[] map = {
            "", "", "abc", "def",
            "ghi", "jkl", "mno",
            "pqrs", "tuv", "wxyz"
        };

        solve(digits, 0, "", result, map);

        return result;
    }

    public static void solve(String digits, int index,
                             String current,
                             List<String> result,
                             String[] map) {

        // Base case
        if(index == digits.length()) {
            result.add(current);
            return;
        }

        // Get letters for current digit
        int digit = digits.charAt(index) - '0';

        String letters = map[digit];

        // Explore all letters
        for(int i = 0; i < letters.length(); i++) {

            char ch = letters.charAt(i);

            solve(digits, index + 1,
                  current + ch, result, map);
        }
    }
}
