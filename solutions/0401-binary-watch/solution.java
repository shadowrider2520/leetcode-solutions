import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> readBinaryWatch(int turnedOn) {
        List<String> results = new ArrayList<>();
        String currentPath = "";

        backtrack(turnedOn,0,0,0,results);
        return results;
    }

    public void backtrack(
        int turnedOn,int startIndex,int hour,int minute,List<String> results) {
            int [] LED_VALUES = {8,4,2,1,32,16,8,4,2,1};
            if (hour>11 || minute>59) {
                return;
            }
            if (turnedOn==0) {
                results.add(hour + ":" + (minute<10?"0" + minute:minute));
                return;
            }

            for (int i = startIndex;i<=10-turnedOn;i++) {
                if (i<4) {
                    backtrack(turnedOn-1,i+1,LED_VALUES[i]+hour,minute,results);
                }
                else {
                    backtrack(turnedOn-1,i+1,hour,minute+LED_VALUES[i],results);
                }
            }
            
    }
}
