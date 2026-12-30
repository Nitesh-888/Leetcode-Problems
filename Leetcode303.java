public class Leetcode303 {
    class NumArray {
        int[] nums;
        public NumArray(int[] nums) {
            this.nums=nums;
        }
        
        public int sumRange(int left, int right) {
            int sum=0;
            for(int i=left; i<=right; i++){
                sum+=nums[i];
            }
            return sum;
        }
    }
    class NumArray1{
        int[] nums;
        int[] preffSum;
        public NumArray1(int[] nums) {
            this.nums=nums;
            preffSum=new int[nums.length];
            calPreffSum(nums);
        }
        private void calPreffSum(int[] nums){
            preffSum[0]=nums[0];
            for(int i=1; i<nums.length; i++){
                preffSum[i]=preffSum[i-1]+nums[i];
            }
        }
        public int sumRange(int left, int right) {
            return preffSum[right]-preffSum[left]+nums[left];
        }
    }
}
