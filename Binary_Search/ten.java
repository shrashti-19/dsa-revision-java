public class ten{
    public double median(int[] arr1, int[] arr2) {
        int i=0;
        int j=0;
        int n1 = arr1.length;
        int n2 = arr2.length;
        int[]merged = new int[n1+n2];
        int idx=0;

        while(i<n1 && j<n2){
            if(arr1[i]<=arr2[j]){
                merged[idx++] = arr1[i];
                i++;
            }else{
                merged[idx++] = arr2[j];
                j++;
            }
        }
        while(i<n1){
            merged[idx++] = arr1[i];
            i++;
        }
        while(j<n2){
            merged[idx++] = arr2[j];
            j++;
        }

        int N = merged.length; //merged array length
        if(N%2!=0){
            return merged[N/2];
        }else{
            int sum = merged[N/2-1] + merged[N/2];
            return sum/2.0;
        }



    }
}