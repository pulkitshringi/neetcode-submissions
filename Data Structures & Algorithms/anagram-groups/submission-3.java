class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> mpp = new HashMap<>();
        for(String str: strs){
            char[] arr = str.toCharArray();
            Arrays.sort(arr);
            mpp.putIfAbsent(new String(arr), new ArrayList<>());
            if(mpp.containsKey(new String(arr))){
                mpp.get(new String(arr)).add(str);
            }
        }
        return new ArrayList<>(mpp.values());
    }
}
