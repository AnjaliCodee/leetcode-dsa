package Backtracking;

import java.util.*;
class Solution {
    public List<Integer> grayCode(int n) {
        List<Integer> result=new ArrayList<>();
        int totalElements=1<<n;
        for(int i=0;i<totalElements;i++){
            result.add(i^(i>>1));
        }
        return result;
    }
}
