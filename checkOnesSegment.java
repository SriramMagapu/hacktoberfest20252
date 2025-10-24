class Solution {
    public boolean checkOnesSegment(String s) {
        int streak=0;
        int count=0;
        for(char c : s.toCharArray()){
            if(c == '1'){
                streak++;
            }
            else if(streak > 0){
                count++;
                streak=0;
            }
        }
        if(streak > 0) count++;
        return count <=1;
    }
}
