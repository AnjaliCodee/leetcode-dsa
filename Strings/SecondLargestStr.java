class Solution {
    public int secondHighest(String s) {
        int i=-1,j=-1;
        for(char c:s.toCharArray()){
            if(Character.isDigit(c)){
                int num=c-'0';
                if(num>i){
                    j=i;
                    i=num;
                }else if(num<i && num>j){
                    j=num;
                }
            }
        }
        return j;
    }
}
