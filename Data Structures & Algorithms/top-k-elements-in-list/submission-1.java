class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        //maxHeap implementation
        
        HashMap<Integer, Integer> map = new HashMap<>();
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) 
            -> Integer.compare(map.get(b), map.get(a)));

        for(int i = 0; i < nums.length; i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        for(int key : map.keySet()){
            maxHeap.offer(key);
        }
        
        int[] res = new int[k];
        for(int i = 0; i < k; i++){
            res[i] = maxHeap.poll();
        }
        return res;
    }
}
