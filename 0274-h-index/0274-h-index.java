//0 1 2 5 6 7
//h = n-i
class Solution {
    public int hIndex(int[] citations) {
        Arrays.sort(citations);
        int n = citations.length;
        for(int i=0;i<citations.length;i++){
            int  h = n-i;
            if(citations[i] >= h){
                return h;
            }
        }
        return 0;
    }
}