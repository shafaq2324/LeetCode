class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> res = new ArrayList<>();
        int cd1 = Integer.MIN_VALUE;
        int cd2 = Integer.MIN_VALUE;
        int cnt1 = 0;
        int cnt2 = 0;
        for(int n: nums){
            if(n == cd1) cnt1++;
            else if(n == cd2) cnt2++;
            else if(cnt1 == 0 && cd2 != n){
                cd1 = n;
                cnt1 = 1;
            }
            else if(cnt2 == 0 && cd1 != n){
                cd2 = n;
                cnt2 = 1;
            }
            else{
                cnt1--;
                cnt2--;
            }
        }
        cnt1 = 0;
        cnt2 = 0;
        for(int n: nums){
            if(cd1 == n) cnt1++;
            else if(cd2 == n) cnt2++;
        }
        int th = nums.length / 3;
        if(cnt1 > th) res.add(cd1);
        if(cnt2 > th) res.add(cd2);
        return res;
    }
}