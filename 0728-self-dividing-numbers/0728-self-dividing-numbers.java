class Solution {
    public boolean check(int i){
        int temp=i;
        while(i>0){
            int ld=i%10;
            if(ld==0) return false;
            if( temp%ld !=0) return false;
            i/=10;

        }
        return true;
    }
    public List<Integer> selfDividingNumbers(int left, int right) {
       ArrayList<Integer> ans=new ArrayList<>();
       for(int i=left; i <= right; i++){
        if(check(i))
              ans.add(i);
       } 
       return ans;
    }
}