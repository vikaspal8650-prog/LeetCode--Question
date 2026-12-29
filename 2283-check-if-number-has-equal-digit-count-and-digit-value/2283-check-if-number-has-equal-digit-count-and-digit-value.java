class Solution {
    public boolean digitCount(String num) {
        int [] help= new int[10];
        for(int i=0;i<num.length();i++){
            int temp=num.charAt(i)-'0';
            help[temp]++;
        }
        for(int i=0;i<num.length();i++){
            int n=num.charAt(i)-'0';
            if(n != help[i]) return false;
        }
        return true;
    }
}