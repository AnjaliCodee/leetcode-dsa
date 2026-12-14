package Arrays;

class TeemoAttack {
    public int findPoisonedDuration(int[] timeSeries, int duration) {
        if (timeSeries==null || timeSeries.length==0 || duration==0){
            return 0;
        }
        int totalSeconds=0;
        for(int i=0;i<timeSeries.length-1;i++){
            int gap=timeSeries[i+1]-timeSeries[i];
            totalSeconds+=Math.min(duration,gap);
        }
        totalSeconds+=duration;
        return totalSeconds;
    }
}
