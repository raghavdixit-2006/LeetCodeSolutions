class Solution {
    public List<List<String>> groupAnagrams(String[] arr) {
        List<List<String>> list = new ArrayList<>();
        Map<String, List<String>> map = new HashMap<>();
        int n = arr.length;
        String[] str = new String[n];

        for(int i = 0; i < n; i++){
            char[] ch = arr[i].toCharArray();
            Arrays.sort(ch);
            String temp = new String(ch);
            str[i] = temp;
        }

        for(int i = 0; i < n; i++){
            if(!map.containsKey(str[i])){
                map.put(str[i], new ArrayList<>());
            }
            map.get(str[i]).add(arr[i]);
        }
        
        for(String keys : map.keySet()){
            list.add(map.get(keys));
        }
        return list;
    }
}