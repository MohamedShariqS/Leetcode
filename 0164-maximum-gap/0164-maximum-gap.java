class Solution {
    public int maximumGap(int[] nums) {
        if(nums.length<2){
            return 0;
        }
        Arrays.sort(nums);
        int[] d= new int[nums.length-1];
        for(int i=0;i<nums.length-1;i++){
            d[i]= nums[i+1]-nums[i];
        }
        int max= d[0];
        for(int i=1;i<d.length;i++){
            max=Math.max(max,d[i]);
        }
        return max;
    }
}