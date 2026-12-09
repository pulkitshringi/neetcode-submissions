class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> mpp = new HashMap<>();
        for(String str: strs){
            int[] arr = new int[26];
            for(char s: str.toCharArray()){
                arr[s-'a']++;
            }
            String key = Arrays.toString(arr);
            mpp.putIfAbsent(key, new ArrayList<>());
            if(mpp.containsKey(key)){
                mpp.get(key).add(str);
            };
        }
        return new ArrayList<>(mpp.values());
    }
}
