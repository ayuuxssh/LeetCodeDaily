class Solution {
    public String trafficSignal(int timer) {
        StringBuilder sb = new StringBuilder();
        if(timer==0)
        {
            sb.append("Green");
        }
        else if(timer ==30)
        {
            sb.append("Orange");
        }
        else if(timer>30 && timer<=90)
        {
            sb.append("Red");
        }
        else
        {
            sb.append("Invalid");
        }
        return sb.toString();
    }
}