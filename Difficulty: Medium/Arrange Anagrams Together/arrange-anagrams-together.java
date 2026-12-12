class Solution{
    public ArrayList<ArrayList<String>> anagrams(String[] arr){
        LinkedHashMap<String, ArrayList<String>> map = new LinkedHashMap<>();
        for(String s : arr)
        {
            int[] freq = new int[26];
            for(int i = 0; i < s.length(); i++)
            {
                freq[s.charAt(i) - 'a']++;
            }

            StringBuilder sb = new StringBuilder(52);
            for(int i = 0; i < 26; i++)
            {
                sb.append('#').append(freq[i]);
            }

            String key = sb.toString();
            ArrayList<String> group = map.get(key);
            if(group == null)
            {
                group = new ArrayList<>();
                map.put(key, group);
            }
            group.add(s);
        }

        return new ArrayList<>(map.values());
    }
}