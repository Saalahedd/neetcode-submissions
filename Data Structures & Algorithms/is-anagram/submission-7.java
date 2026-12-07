class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()){
            return false;
        }
        List<Character> list = new ArrayList<>(s.length());

        for (int i = 0; i< s.length();i++){
            list.add(s.charAt(i));
        }
        for (int i = 0; i< s.length(); i++){
            char c = t.charAt(i);
            int c_index = list.indexOf(c);
            if (list.contains(c)){
                list.remove(c_index);
            }
        }
        if (list.size() == 0){
            return true;
        }
        else{return false;}
        
        
    }
}
