class L33 {
    public int binSer(int[] nums, int target, int st, int end){
        while(st<=end){
            int mid=st+(end-st)/2;
            if(nums[mid]<target){
                st=mid+1;
            }else if(nums[mid]>target){
                end=mid-1;
            }else{
                return mid;
            }
        }
        return -1;
    }
    public int search(int[] nums, int target) {
        int n=nums.length;
        int st=0, end=n-1;
        for(int i=1; i<n; i++){
            if(nums[i]<nums[i-1]){
                st=i;
                end=i-1;
                break;
            }
        }
        int idx=binSer(nums, target, 0, end);
        if(idx==-1){
            return binSer(nums, target, st, n-1);
        }

        return idx;
    }

    // Another optimized way
    public static int Search(int[] nums, int target){
        int st=0;
        int end=nums.length-1;
        while(st<=end){
            int mid=st+(end-st)/2;
            if(nums[mid]==target) return mid;
            if(nums[st] <= nums[mid]){ 
                //left half sorted
                if(nums[st] <= target && target<nums[mid]){
                    end=mid-1;
                } else{
                    st=mid+1;
                }

            } else { 
                //right half sorted
                if(nums[mid]<target && target<=nums[end]){
                    st=mid+1;
                }else{
                    end=mid-1;
                }

            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int [] n={5,4};
        System.out.println(Search(n, 4));
    }
}
