class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
       List<List<String>> mainList = new LinkedList<>();
        HashMap<List<Integer>, List<String>> map = new HashMap<>();
        
        for (int i = 0; i< strs.length; i++){
            List<Integer> array = new ArrayList<>(Collections.nCopies(26, 0));
            String str = strs[i];
            for (int j = 0; j< str.length(); j++){
                array.set(str.charAt(j)-'a',array.get(str.charAt(j)-'a')+1);
            }

            List<String> l = new LinkedList<>();
            if (!map.containsKey(array)){
                l.add(str);
                map.put(array, l);
            }
            else{map.get(array).add(str);}


        }
        for (List a : map.keySet()){
            mainList.add(map.get(a));
        }
        return mainList;
    }
}
