class Solution {
    public boolean isAnagram(String s, String t) {

        //if has different length
        if(s.length() != t.length()){
            return false;
        }
        List<Character> chars = new ArrayList<>();
        for(char c : s.toCharArray()){
            chars.add(c);
        }

        for(int i = 0; i< s.length();i++){
            chars.remove(Character.valueOf(t.charAt(i)));
        }
        if(chars.isEmpty()){
            return true;
        }else{
            return false;
        }

    }
}