class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> mp = new HashMap<>();
        
        for(int i = 0 ; i < strs.length ; i ++){
            String s = strs[i];
            char[] c = s.toCharArray();

            Arrays.sort(c);
            

           mp.computeIfAbsent(Arrays.toString(c), k -> new ArrayList<>()).add(s);

        }

        List<List <String>> ls = new ArrayList<>();

        for(List<String> mv : mp.values()){
            ls.add(mv);
        }

        return ls;
        
    }
}
