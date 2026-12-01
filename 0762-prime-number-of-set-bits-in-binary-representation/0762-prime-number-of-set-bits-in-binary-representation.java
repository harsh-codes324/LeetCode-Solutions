class Solution {
    public int countPrimeSetBits(int left, int right) {
        int ans=0;

        for(int i=left;i<=right;i++){
                int num=i;
                int count=0;
                while(num>0){
                if(num%2==1){
                    count++;
                }
                num=num/2;

                }

                // check prime
                boolean isPrime=true;
                if(count<2){
                    isPrime=false;

                }

                for(int j=2;j<count;j++){
                    if(count%j==0){
                        isPrime=false;
                        break;
                    }

                }

                if(isPrime){
                    ans++;
                }
        }
                return ans;
}
}    
