class Solution {
    public String replaceDigits(String s) {
       StringBuilder sb=new StringBuilder();
       int n=s.length();
       for(int i=1;i<s.length();i++){
        if(i%2 !=0){
            char ch=s.charAt(i-1);
            sb.append(ch);
            int ch1=(int)(ch-'0')+(int)(s.charAt(i)-'a');
            char ch2=(char)(ch1+97);
            sb.append(ch2);

        }
       }
       if(n%2!=0){
        sb.append(s.charAt(n-1));
       } 
       return sb.toString();
    }
}