class Solution {
    public int secondHighest(String s) {
       int max1=-1;
       int max2=-1;
       for(int i=0;i< s.length();i++){
        char ch=s.charAt(i);
        if(Character.isDigit(ch)){
            int num=ch-'0';
            if(num>max1){
                max2=max1;
                max1=num;
            }
           else if(num > max2 && num !=max1){
                max2=num;
            }
        }
       }
       if(max1 == max2) return -1; 
       return max2;
    }
}