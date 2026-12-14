class Solution {
    public String replaceDigits(String s) {
        char a[] = s.toCharArray();
        int digit = 0;
        char ch = ' ';
        for(int i=0;i<s.length();i++){
            if(i%2 == 0){
                //char
                ch = s.charAt(i);
            }
            else{
                //Assuming that the digits are from 0-9
                digit = s.charAt(i) - '0';
                a[i] = (char) (ch + digit);
            }
        }
        return new String(a);
    }
}