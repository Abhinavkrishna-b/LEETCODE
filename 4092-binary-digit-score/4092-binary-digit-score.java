class Solution {
    public int calculateScore(int a, int b) {
        int s1 = 0;
        int s2 = 0;
        int t1 = a, t2 = b;
        while(t1 > 0){
            if(t1%2 == 1)   s1++;
            t1/=2;
        }
        while(t2 > 0){
            if(t2%2 == 1)   s2++;
            t2/=2;
        }
        if(s1 >=s2) return s1*s2;
        else    return s2/s1;
    }
}