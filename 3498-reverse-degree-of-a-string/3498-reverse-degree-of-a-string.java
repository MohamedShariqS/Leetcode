class Solution {
    public int reverseDegree(String s) {
        int sum=0;
        for(int i=0;i<s.length();i++){
            char ch= s.charAt(i);
            int pos= 26-((int)ch-97);
            sum+=pos*(i+1);
        }
        return sum;
    }
}