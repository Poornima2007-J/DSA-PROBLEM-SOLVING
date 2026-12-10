class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        if (ransomNote.length() > magazine.length()) {
            return false;
        }

        Map<Character, Integer> map = new HashMap<>();

        for (char ch : magazine.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

       
        for (char ch : ransomNote.toCharArray()) {
            int available = map.getOrDefault(ch, 0);
            if (available == 0) {
                return false;
            }
            map.put(ch, available - 1);
        }

        return true;
    }
}