class Solution {
    public int findPoisonedDuration(int[] timeSeries, int duration) {
        if (timeSeries.length==0) {
            return 0;
        }
        int totalTime = 0;
       for (int i = 0;i<timeSeries.length-1;i++) {
        int start = timeSeries[i];
        if (start+duration>timeSeries[i+1]) {
            totalTime+=timeSeries[i+1]-start;
        }
        else {
            totalTime+=duration;
        }
       }
       totalTime+=duration;
       return totalTime; 
    }
}
