class Solution {
    public String frequencySort(String s) {
              Map<Character,Integer> freq= new HashMap<>();
        for(char c: s.toCharArray()){
            freq.merge(c, 1, Integer::sum);
        }

  List<Map.Entry<Character,Integer>> enteries= new ArrayList<>(freq.entrySet());
  enteries.sort((a,b)->b.getValue()-a.getValue());

  StringBuilder sb= new StringBuilder();

  for(Map.Entry<Character,Integer> entry: enteries){
    for(int i=0;i<entry.getValue();i++){
        sb.append(entry.getKey());
    }
  }
  return sb.toString();
        
    }
}