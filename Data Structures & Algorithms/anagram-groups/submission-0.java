class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> mainList = new LinkedList<>();
        HashMap<String, List<Integer>> map = new HashMap<>();
        for (int i = 0; i< strs.length; i++){
            char[] arrayOfChar = strs[i].toCharArray();
            Arrays.sort(arrayOfChar);
            String str = new String(arrayOfChar);
            if (!map.containsKey(str)){
                List<Integer> indices = new LinkedList<>();
                indices.add(i);
                map.put(str, indices);
            }
            else{map.get(str).add(i);}
        }
        for (String c : map.keySet()){
            List<String> l = new LinkedList<>();
            for (int i = 0; i<map.get(c).size(); i++){
                l.add(strs[map.get(c).get(i)]);
            }

            mainList.add(l);
        }
        return mainList;
    }
}
