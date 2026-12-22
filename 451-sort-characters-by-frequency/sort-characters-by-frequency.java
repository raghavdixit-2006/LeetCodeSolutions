class Solution {
    public String frequencySort(String s) {
        Map<Character, Integer> map = new HashMap<>();
        
        for(char ch : s.toCharArray()){
            if(map.containsKey(ch)){
                map.put(ch, map.get(ch)+1);
            } else{
                map.put(ch, 1);
            }
        }

        PriorityQueue<Character> pq = new PriorityQueue<>((a,b) -> map.get(b)-map.get(a));

        for(char ch : map.keySet()){
            pq.offer(ch);
        }
        StringBuilder sb = new StringBuilder();
        while(!pq.isEmpty()){
            char ch = pq.poll();
            for(int j = 0; j < map.get(ch); j++){
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}