class KthLargest {

    int[] karray;

    public KthLargest(int k, int[] nums) {
        karray = new int[k];

        for (int i=0; i<k; i++){
            karray[i] = Integer.MIN_VALUE;
        }

        for(int i=0; i<nums.length; i++){
            add(nums[i]);
        }
    }
    
    public int add(int val) {
        int low=0; int high=karray.length;
        while (low<high){
            int mid = (low+high)/2;
            if (karray[mid]>=val){
                high = mid;
            }else{
                low = low+1;
            }
        }

        if (low-1>=0){
            for (int i=0; i<low; i++){
                if ((i+1)<karray.length){
                    karray[i] = karray[i+1];
                }
            }
            karray[low-1] = val; 
        }


        return karray[0];
    }
}
