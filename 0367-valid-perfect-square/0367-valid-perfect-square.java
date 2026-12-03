class Solution {
    public boolean isPerfectSquare(int num) {
        int low=1;
        int high=num;

        while(low<=high){
            int mid = low+(high-low)/2;
            long squre= (long)mid*mid;

            if(squre==num){
                return true;
            }
            else if(squre>num){
                high=mid-1;
            }
            else{
                low=mid+1;
            }

            
        }
        return false;
    }
}