class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> mpp = new HashMap<>();
        for(String str: strs){
            char[] arr = str.toCharArray();
            Arrays.sort(arr);
            String revStr = new String(arr);
            mpp.putIfAbsent(revStr, new ArrayList<>());
            if(mpp.containsKey(revStr)){
                mpp.get(revStr).add(str);
            }
        }
        return new ArrayList<>(mpp.values());
    }
}
