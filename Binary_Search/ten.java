public class ten{
    public double median(int[] arr1, int[] arr2) {
   if(arr1.length> arr2.length){
            return median(arr2,arr1);
        }
        int n1 = arr1.length;
        int n2 = arr2.length;
        int low = 0;
        int high = n1;
        int left = (n1+n2+1)/2;

        while(low<=high){
            int cut1 = low + (high-low)/2;
            int cut2 = left-cut1;

            int l1 = (cut1==0) ? Integer.MIN_VALUE : arr1[cut1-1];
            int r1 = (cut1==n1) ? Integer.MAX_VALUE : arr1[cut1];

            int l2 = (cut2==0) ? Integer.MIN_VALUE : arr2[cut2-1];
            int r2 = (cut2==n2) ? Integer.MAX_VALUE : arr2[cut2];

            if(l1<=r2 && l2<=r1){
                if((n1+n2)%2==1){
                    return Math.max(l1,l2);
                }else{
                    return (Math.max(l1,l2) + Math.min(r1,r2))/2.0;
                }
            }else if(l1>r2){
                high = cut1-1;
            }else{
                low = cut1+1;
            }
        }
        return 0;


    }
}