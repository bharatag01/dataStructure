//sort each word and put them as key and if key is present then insert as value infront of it else add as key and value also*/
class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        
        HashMap<String,List<String>> map=new HashMap<>();

        for(int i=0;i<strs.length;i++)
        {
            char val[]=strs[i].toCharArray();
            Arrays.sort(val);
            String key=new String(val);

            if(!map.containsKey(key))
            {
                map.put(key,new ArrayList());
            }
            map.get(key).add(strs[i]);
        }

        return new ArrayList<>(map.values());

    }
}
