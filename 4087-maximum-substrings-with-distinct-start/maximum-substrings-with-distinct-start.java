class Solution {
    public int maxDistinct(String s) {
        List<Character> list = new ArrayList<>();
        int count = 0;
        for(char c:s.toCharArray()){
            if(list.contains(c)){
                continue;
            }
            else
            {
                count++;
                list.add(c);
            }
        }
        return count;
    }
}