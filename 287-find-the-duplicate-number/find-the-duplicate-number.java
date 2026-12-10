class Solution {
    public int findDuplicate(int[] nums) {

       HashMap<Integer, Integer> map = new HashMap<>();

        for(int num:nums)
        {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int Maxfreq=0;
        int Maxelement=0;

        for(int key: map.keySet())
        {
            if (map.get(key) > Maxfreq) {
                Maxfreq = map.get(key)       ;
                Maxelement = key;
            }
        }
        return Maxelement;



    }
}