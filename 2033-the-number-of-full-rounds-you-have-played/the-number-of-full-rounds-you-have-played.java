class Solution {
    public int numberOfRounds(String loginTime, String logoutTime) {
        String [] a = loginTime.split(":");
        String [] b = logoutTime.split(":");

        int t1 = Integer.parseInt(a[0])*60+Integer.parseInt(a[1]);
        int t2 = Integer.parseInt(b[0])*60+Integer.parseInt(b[1]);
        if(t1>t2)
        {
            t2 = t2+24*60;
        }
        if(t1%15!=0)
        {
            t1 = t1+15-t1%15;
        }
        return (t2-t1)/15 ;        
    }
}