class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
      ArrayList<Integer> list=new ArrayList<>();
      int[] help =  new int[101];
      for(int i=0;i< bulbs.size(); i++){
        help[bulbs.get(i)]++;

      } 
      for(int i=0;i< help.length;i++){
        if(help[i]%2 != 0 && help[i] !=0)
        list.add(i);

      }
      Collections.sort(list);
      return list;
    }
}