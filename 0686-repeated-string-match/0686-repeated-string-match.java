//Most important - the stop condition and the brute force string matching algorithm
class Solution {
    public int repeatedStringMatch(String a, String b) {
        StringBuilder sb = new StringBuilder(a);
        int minCount = 0;
        boolean found = false;
        while(true){
            minCount++;
            boolean m = isMatch(b, sb.toString());
            if(m){
                return minCount;
            }
            //This stop condition is very important
            if(sb.length() > b.length() + a.length() && m == false){
                break;
            }
            sb.append(a);
        }
        return -1;
    }

    //Brute force pattern matching algorithm O(n*m)
    public boolean isMatch(String s1, String s2){
        if(s1.length() > s2.length())   return false;

        boolean match = false;
        int n = s1.length(), m = s2.length();
        //This loop iterates the s2
        for(int i=0;i<m-n+1;i++){
            int j=0;
            //This loops iterates over s1 and checks isMatch
            while(j<s1.length()){
                if(s1.charAt(j) == s2.charAt(i+j))//i+j is important
                    j++;
                else    break;
            }
            if(j >= s1.length()){
                match = true;
                break;
            }
        }
        return match;
    }
}
//Time- O(n * (n*m))
//Space- O(1)