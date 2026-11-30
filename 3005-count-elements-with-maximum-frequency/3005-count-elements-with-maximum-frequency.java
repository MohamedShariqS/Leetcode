class Solution {
    public int maxFrequencyElements(int[] nums) {
        int[]freq= new int[101];
        int highest=0;
        for(int i=0;i<nums.length;i++){
            int curr= nums[i];
            freq[curr]++;
            highest= Math.max(freq[curr],highest);
        }
        int count=0;
        for(int i=0;i<freq.length;i++){
            if(freq[i]==highest){
                count+=freq[i];   
            }
        }

    return count;
    }
}