class Solution {
    public int numberOfRounds(String loginTime, String logoutTime) {
        int loginmin=0;
        int logoutmin=0;
        loginmin=Integer.parseInt(loginTime.substring(0,2))*60;
        loginmin+=Integer.parseInt(loginTime.substring(3,5));
        logoutmin=Integer.parseInt(logoutTime.substring(0,2))*60;
        logoutmin+=Integer.parseInt(logoutTime.substring(3,5));
        if(logoutmin<loginmin){
            logoutmin+=1440;
        }
        loginmin=((loginmin+14)/15)*15;
        logoutmin=((logoutmin/15)*15);
        int rem=logoutmin-loginmin;
        return Math.max(0,rem/15);
        
    }
}