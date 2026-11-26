class Solution {
    public boolean canAliceWin(int n) {
        if(n<10) return false;
        int stone=9;
        n=n-10;
        int count=0;
        while(n>=stone){
            if(n>=stone){
                count++;
                n-=stone;
                stone--;
            }
        }  
        return (count%2==0)?true:false;   
    }
}