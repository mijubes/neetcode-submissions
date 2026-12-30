class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,ArrayList<String>> map= new HashMap<>();
        for(int a=0;a<strs.length;a++) {
            char[] letters = strs[a].toCharArray();
            Arrays.sort(letters);
            String temp = new String(letters);
            if (!map.containsKey(temp))
                map.put(temp, new ArrayList<>());
            map.get(temp).add(strs[a]);
        }

        ArrayList<List<String>> ans = new ArrayList<List<String>>();
        for (Map.Entry<String, ArrayList<String>> entry : map.entrySet()) {
            ans.add(entry.getValue());
        }
        return ans;
    }
}
