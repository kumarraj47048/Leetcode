class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n=nums.length;
        PriorityQueue<Pair> pq=new PriorityQueue<>((a,b)->Integer.compare(a.count,b.count));

        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i:nums){
            map.put(i,map.getOrDefault(i,0)+1);
        }

        for(int key:map.keySet()){
            pq.add(new Pair(key,map.get(key)));
            if(pq.size()>k) pq.poll();
        }

        int ans[]=new int[k];

        for(int i=0;i<k;i++){
            ans[i]=pq.poll().key;
        }

        return ans;
        
    }
}
class Pair{
    int key;
    int count;
    Pair(int key, int count){
        this.key=key;
        this.count=count;
    }
}