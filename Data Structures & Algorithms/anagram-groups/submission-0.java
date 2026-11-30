class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for(String stri : strs){
            char[] chars = stri.toCharArray();
            Arrays.sort(chars);
            String str = new String(chars);
            if (map.containsKey(str)){
                map.get(str).add(stri);
            } else {
                map.put(str, new ArrayList<>());
                map.get(str).add(stri);
            }
        }
        return new ArrayList<>(map.values());
    }
}
